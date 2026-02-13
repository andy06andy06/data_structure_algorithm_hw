import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import edu.princeton.cs.algs4.Merge;
import edu.princeton.cs.algs4.Point2D;
import edu.princeton.cs.algs4.WeightedQuickUnionUF;

class Percolation {
    char [] grid;
    WeightedQuickUnionUF uf, uf2, uf3;
    int id, up_id, down_id, right_id, left_id, up_root_id, down_root_id, sideLength;
    Node [] firsts, lasts;
    Point2D[] percolateArray, percolateRegion;
    int [] size;
    private static class Node {
        private Point2D site;
        private Node next;
    }
    private Node first, last;
    private boolean checkPoint = false;
    public void enqueue(Point2D item){
        last = new Node();
        last.site = item;
        last.next = null;
        first = last;
    }
    public Percolation(int N){
        grid = new char[N*N];
        sideLength = N;
        uf = new WeightedQuickUnionUF(N*N+2);
        uf2 = new WeightedQuickUnionUF(N*N+1);
        uf3 = new WeightedQuickUnionUF(N*N);
        up_root_id = sideLength*sideLength;
        down_root_id = sideLength*sideLength+1;
        size = new int[N*N];
        firsts = new Node [N*N];
        lasts = new Node [N*N];
    }// create N-by-N grid, with all sites blocked
    public void open(int i, int j){
        first = null;
        last = null;
        Point2D loc = new Point2D(i,j);
        id = i*sideLength+j;
        up_id = (i-1)*sideLength+j;
        down_id = (i+1)*sideLength+j;
        right_id = i*sideLength+j+1;
        left_id = i*sideLength+j-1;
        grid[id] = 'O';
        size[id] = 1;

        enqueue(loc);
        firsts[id] = first;
        lasts[id] = last;

        try{
            if(grid[up_id]=='O' && uf3.find(id)!=uf3.find(up_id)){
                int upId = uf3.find(up_id);
                Node oldLast = lasts[id];
                oldLast.next = firsts[upId];
                lasts[id] = lasts[upId];

                firsts[up_id] = firsts[id];
                size[uf3.find(id)] += size[uf3.find(up_id)];
                size[uf3.find(up_id)] = size[uf3.find(id)];
                uf.union(id, up_id);
                uf2.union(id, up_id);
                uf3.union(id, up_id);
            }
        }
        catch(Exception ArrayIndexOutOfBoundsException){
        }
        try{
            if(grid[down_id]=='O' && uf3.find(id)!=uf3.find(down_id)){
                Node oldLast = lasts[id];
                oldLast.next = firsts[uf3.find(down_id)];
                lasts[id] = lasts[uf3.find(down_id)];

                firsts[down_id] = firsts[id];
                size[uf3.find(id)] += size[uf3.find(down_id)];
                size[uf3.find(down_id)] = size[uf3.find(id)];
                uf.union(id, down_id);
                uf2.union(id, down_id);
                uf3.union(id, down_id);
            }
        }
        catch(Exception ArrayIndexOutOfBoundsException){
        }
        try{
            if(grid[right_id]=='O' && j!=sideLength-1 && uf3.find(id)!=uf3.find(right_id)){
                Node oldLast = lasts[id];
                oldLast.next = firsts[uf3.find(right_id)];
                lasts[id] = lasts[uf3.find(right_id)];

                firsts[right_id] = firsts[id];
                size[uf3.find(id)] += size[uf3.find(right_id)];
                size[uf3.find(right_id)] = size[uf3.find(id)];
                uf.union(id, right_id);
                uf2.union(id, right_id);
                uf3.union(id, right_id);
            }
        }
        catch(Exception ArrayIndexOutOfBoundsException){
        }
        try{
            if(grid[left_id]=='O' && j!=0 && uf3.find(id)!=uf3.find(left_id)){
                Node oldLast = lasts[id];
                oldLast.next = firsts[uf3.find(left_id)];
                lasts[id] = lasts[uf3.find(left_id)];

                firsts[left_id] = firsts[id];
                size[uf3.find(id)] += size[uf3.find(left_id)];
                size[uf3.find(left_id)] = size[uf3.find(id)];
                uf.union(id, left_id);
                uf2.union(id, left_id);
                uf3.union(id, left_id);
            }
        }
        catch(Exception ArrayIndexOutOfBoundsException){
        }
        firsts[uf3.find(id)] = firsts[id];
        lasts[uf3.find(id)] = lasts[id];
        if(i==0){
            uf.union(id, up_root_id);
            uf2.union(id, up_root_id);
        }
        if(i==sideLength-1){
            uf.union(id, down_root_id);
        }

        if (percolates() && !checkPoint){
            Node current = firsts[id];
            percolateArray = new Point2D[size[uf3.find(id)]];
            int countList = 0;
            while(current != null){
                percolateArray[countList] = current.site;
                current = current.next;
                countList++;
            }
            checkPoint = true;
        }
    }// open site (row i, column j) if it is not open already
    public boolean isOpen(int i, int j){
        return grid[i*sideLength+j]=='O';
    }// is site (row i, column j) open?
    public boolean isFull(int i, int j){
        return uf2.find(i*sideLength+j)==uf2.find(up_root_id);
    }// is site (row i, column j) full?
    public boolean percolates(){
        return uf.find(down_root_id)==uf.find(up_root_id);
    }// does the system percolate?
    public Point2D[] PercolatedRegion() {
        percolateRegion = new Point2D[size[uf3.find(id)]];
        for(int q=0;q<size[uf3.find(id)];q++){
            percolateRegion = percolateArray;
        }
        Merge.sort(percolateRegion);
        return percolateRegion;
    }// print the sites of the percolated region in order

    public static void test(String[] args){
        Percolation g;
        JSONParser jsonParser = new JSONParser();
        try (FileReader reader = new FileReader("/Users/andy0606/IdeaProjects/HW2/percolationsmall.json")){
            JSONArray all = (JSONArray) jsonParser.parse(reader);
            int count = 0;
            for(Object CaseInList : all){
                count++;
                JSONArray a = (JSONArray) CaseInList;
                int testSize = 0; int waSize = 0;
                System.out.print("Case ");
                System.out.println(count);
                //Board Setup
                JSONObject argsSeting = (JSONObject) a.get(0);
                a.remove(0);

                JSONArray argSettingArr = (JSONArray) argsSeting.get("args");
                g = new Percolation(
                        Integer.parseInt(argSettingArr.get(0).toString()));

                for (Object o : a)
                {
                    JSONObject person = (JSONObject) o;

                    String func =  person.get("func").toString();
                    JSONArray arg = (JSONArray) person.get("args");
                    switch(func){
                        case "open":
                            g.open(Integer.parseInt(arg.get(0).toString()),
                                    Integer.parseInt(arg.get(1).toString()));
                            break;
                        case "isOpen":
                            testSize++;
                            String true_isop = (Boolean)person.get("answer")?"1":"0";
                            String ans_isop = g.isOpen(Integer.parseInt(arg.get(0).toString()),
                                    Integer.parseInt(arg.get(1).toString()))?"1":"0";
                            if(true_isop.equals(ans_isop)){
                                System.out.println("isOpen : AC");
                            }else{
                                waSize++;
                                System.out.println("isOpen : WA");
                            }
                            break;
                        case "isFull":
                            testSize++;
                            String true_isfu =  (Boolean)person.get("answer")?"1":"0";
                            String ans_isfu = g.isFull(Integer.parseInt(arg.get(0).toString()),
                                    Integer.parseInt(arg.get(1).toString()))?"1":"0";
                            if(true_isfu.equals(ans_isfu)){
                                System.out.println("isFull : AC");
                            }else{
                                waSize++;
                                System.out.println("isFull : WA");
                            }
                            break;
                        case "percolates":
                            testSize++;
                            String true_per = (Boolean)person.get("answer")?"1":"0";
                            String ans_per = g.percolates()?"1":"0";
                            if(true_per.equals(ans_per)){
                                System.out.println("percolates : AC");
                            }else{
                                waSize++;
                                System.out.println("percolates : WA");
                            }
                            break;
                        case "PercolatedRegion":
                            testSize++;
                            String true_reg = person.get("args").toString();
                            String reg = "[";
                            Point2D[] pr = g.PercolatedRegion();
                            for (int i = 0; i < pr.length; i++) {
                                reg = reg + ((int)pr[i].x() + "," + (int)pr[i].y());
                                if(i != pr.length - 1){
                                    reg =reg + ",";
                                }
                            }
                            reg = reg +"]";
                            if(true_reg.equals(reg)){
                                System.out.println("PercolatedRegion : AC");
                            }else{
                                waSize++;
                                System.out.println("PercolatedRegion : WA");
                            }
                            break;
                    }

                }
                System.out.println("Score: " + (testSize-waSize) + " / " + testSize + " ");
            }
        }catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
    public static void main(String args[]){
        test(args);
        /*Percolation s = new Percolation(3);
        s.open(1,1);
        System.out.println(s.isFull(1, 1));
        System.out.println(s.percolates());
        s.open(0,1);
        s.open(2,0);
        System.out.println(s.isFull(1, 1));
        System.out.println(s.isFull(0, 1));
        System.out.println(s.isFull(2, 0));
        System.out.println(s.percolates());
        s.open(2,1);
        System.out.println(s.isFull(1, 1));
        System.out.println(s.isFull(0, 1));
        System.out.println(s.isFull(2, 0));
        System.out.println(s.isFull(2, 1));
        System.out.println(s.percolates());*/
    }
}