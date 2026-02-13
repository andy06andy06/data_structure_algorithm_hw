import java.util.*;
//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;

import edu.princeton.cs.algs4.WeightedQuickUnionUF;
//import org.json.simple.JSONArray;
//import org.json.simple.JSONObject;
//import org.json.simple.parser.JSONParser;
//import org.json.simple.parser.ParseException;
import java.util.ArrayList;
class BoardGame {
    char [] board;
    int width;
    int height;
    WeightedQuickUnionUF uf;
    List<Integer> save = new ArrayList<Integer>();
    int count ;
    public BoardGame(int h, int w){
        board = new char[h*w];
        width = w;
        height = h;
        uf = new WeightedQuickUnionUF(h*w);
    }// create a board of size h*w
    public void putStone(int[] x, int[] y, char stoneType){
        for(int i=0; i< x.length; i++){
            int id = x[i]*width+y[i];
            int up_id = (x[i]-1)*width+y[i];
            int down_id = (x[i]+1)*width+y[i];
            int right_id = x[i]*width+y[i]+1;
            int left_id = x[i]*width+y[i]-1;
            int oldRoot = uf.find(id);
            board[id] = stoneType;
            save.add(id);
            try{
                if(board[up_id]==stoneType){
                    uf.union(id, up_id);
                }
            }
            catch(Exception ArrayIndexOutOfBoundsException) {
            }
            try{
                if(board[down_id]==stoneType){
                    uf.union(id, down_id);
                }
            }
            catch(Exception ArrayIndexOutOfBoundsException){
            }
            try{
                if(board[right_id]==stoneType){
                    uf.union(id, right_id);
                }
            }
            catch(Exception ArrayIndexOutOfBoundsException){
            }
            try{
                if(board[left_id]==stoneType){
                    uf.union(id, left_id);
                }
            }
            catch(Exception ArrayIndexOutOfBoundsException){
            }
        }
    } // put stones of the specified type on the board according to the coordinates
    public boolean surrounded(int x, int y){
        int id = x*width+y;
        if(id%width==0 || id%width==width-1 || id>0&&id<width || id<height*width&&id>height*width-width){
            return false;
        }
        for(int i=0;i<save.size();i++){
            if(uf.find(id)==uf.find(save.get(i))){
                if(save.get(i)%width==0 || save.get(i)%width==width-1 || save.get(i)>0&&save.get(i)<width || save.get(i)<height*width&&save.get(i)>height*width-width){
                    return false;
                }
                try{
                    if(board[save.get(i)+1]==0 || board[save.get(i)-1]==0 || board[save.get(i)+width]==0 || board[save.get(i)-width]==0){
                        return false;
                    }
                }
                catch(Exception ArrayIndexOutOfBoundsException){}
            }
        }
        return true;
    } // Answer if the stone and its connected stones are surrounded by another type of stones
    public char getStoneType(int x, int y){
        return '0';
    } // Get the type of the stone at (x,y)
    public int countConnectedRegions(){
        ArrayList<Integer> union_group = new ArrayList<Integer>();
        Set<Integer> set = new LinkedHashSet<>();
        for(int i=0;i<save.size();i++){
            union_group.add(uf.find(save.get(i)));
        }
        set.addAll(union_group);
        union_group.clear();
        union_group.addAll(set);
        return union_group.size();
    } // Get the number of connected regions in the board, including both types of the stones
    public void showBoardGame(){
        System.out.println("");
        for(int i=0;i<height;i++){
            for(int j=0;j<width;j++){
                if(board[i*width+j]!='O' && board[i*width+j]!='X')
                    System.out.print(".");
                else
                    System.out.print(board[i*width+j]);

                System.out.print(" ");
            }
            System.out.print("\n");
        }
        System.out.println("");
    }



//    public static void test(String[] args){
//        BoardGame g;
//        JSONParser jsonParser = new JSONParser();
//        try (FileReader reader = new FileReader("/Users/andy0606/IdeaProjects/HW1/BoardGame.json")){ //args[0])){
//            JSONArray all = (JSONArray) jsonParser.parse(reader);
//            int count = 0;
//            for(Object CaseInList : all){
//                count++;
//                JSONArray a = (JSONArray) CaseInList;
//                int testSize = 0; int waSize = 0;
//                System.out.print("Case ");
//                System.out.println(count);
//                //Board Setup
//                JSONObject argsSeting = (JSONObject) a.get(0);
//                a.remove(0);
//
//                JSONArray argSettingArr = (JSONArray) argsSeting.get("args");
//                g = new BoardGame(
//                        Integer.parseInt(argSettingArr.get(0).toString())
//                        ,Integer.parseInt(argSettingArr.get(1).toString()));
//
//                for (Object o : a)
//                {
//                    JSONObject person = (JSONObject) o;
//
//                    String func =  person.get("func").toString();
//                    JSONArray arg = (JSONArray) person.get("args");
//
////                    g.showBoardGame();
//                    switch(func){
//                        case "putStone":
//                            int xArray[] = JSONArraytoIntArray((JSONArray) arg.get(0));
//                            int yArray[] = JSONArraytoIntArray((JSONArray) arg.get(1));
//                            String stonetype =  (String) arg.get(2);
//
//                            g.putStone(xArray,yArray,stonetype.charAt(0));
//                            break;
//                        case "surrounded":
//                            Boolean answer = (Boolean) person.get("answer");
//                            testSize++;
//                            System.out.print(testSize + ": " + func + " / ");
//                            Boolean ans = g.surrounded(
//                                    Integer.parseInt(arg.get(0).toString()),
//                                    Integer.parseInt(arg.get(1).toString())
//                            );
//                            if(ans==answer){
//                                System.out.println("AC");
//                            }else{
//                                waSize++;
//                                System.out.println("WA");
//                            }
//                            break;
//                        case "countConnectedRegions":
//                            testSize++;
//                            int ans2 = Integer.parseInt(arg.get(0).toString());
//                            int ansCR = g.countConnectedRegions();
//                            System.out.print(testSize + ": " + func + " / ");
//                            if(ans2==ansCR){
//                                System.out.println("AC");
//                            }else{
//                                waSize++;
//                                System.out.println("WA");
//                            }
//                    }
//
//                }
//                System.out.println("Score: " + (testSize-waSize) + " / " + testSize + " ");
//            }
//        } catch (FileNotFoundException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static int[] JSONArraytoIntArray(JSONArray x){
//        int sizeLim = x.size();
//        int MyInt[] = new int[sizeLim];
//        for(int i=0;i<sizeLim;i++){
//            MyInt[i]= Integer.parseInt(x.get(i).toString());
//        }
//        return MyInt;
//    }
//
//    public static void main(String[] args) {//mian
//        test(args);
//    }

}
