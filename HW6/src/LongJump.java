import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.NoSuchElementException;


class LongJump {
    public class Node {
        public int key;
        public Node left, right;
        public int size;

        public Node(int key) {
            this.key = key;
            this.size = key;
        }
    }
    class BST {
        public Node root;
        public int winnerDistance;

        public int size() {
            return size(root);
        }

        public int size(Node x) {
            if (x == null) return 0;
            return x.size;
        }

        public void put(int key) {
            root = put(root, key);
        }

        public Node put(Node x, int key) {
            if (x == null) return new Node(key);
            int cmp = key-x.key;
            if      (cmp < 0) x.left  = put(x.left,  key);
            else if (cmp > 0) x.right = put(x.right, key);
            x.size = x.key + size(x.left) + size(x.right);
            return x;
        }

        public Node floor(Node x, int key) {
            if (x == null) return null;
            int cmp = key-x.key;
            if (cmp == 0) {
                winnerDistance -= size(x.left);
                return x;
            }
            if (cmp <  0) {
                return floor(x.left, key);
            }
            winnerDistance -= (size(x.left) + x.key);
            Node t = floor(x.right, key);
            if (t != null) return t;
            else return x;
        }

        public Node ceiling(Node x, int key) {
            if (x == null) return null;
            int cmp = key-x.key;
            if (cmp == 0) {
                winnerDistance -= size(x.right);
                return x;
            }
            if (cmp < 0) {
                Node t = ceiling(x.left, key);
                winnerDistance -= (size(x.right) + x.key);
                if (t != null) return t;
                else return x;
            }
            return ceiling(x.right, key);
        }
    }
    int playerNumber;
    BST B = new BST();
    public LongJump(int[] playerList){
        playerNumber = playerList.length;
        for(int i = 0 ; i < playerNumber; i++){
            B.put(playerList[i]);
        }
    }
    // Add new player in the competition with different distance
    public void addPlayer(int distance){
        B.put(distance);
    }
    // return the winners total distance in range[from, to]
    public int winnerDistances(int from, int to) {
        B.winnerDistance = 0 ;
        Node T = B.root;
        while(T.key<from || T.key>to){
            if(T.key > to)
                T = T.left;
            else
                T = T.right;
            if(T == null) break;
        }
        if(T == null) return 0;
        else B.winnerDistance = T.size;

        B.ceiling(T, to);
        B.floor(T, from);
        return B.winnerDistance;
    }
    public static void main(String[] args) {
        test t = new test(args);
        LongJump solution = new LongJump(new int[]{2,5,6});
        System.out.println(solution.winnerDistances(3,10));
        solution.addPlayer(10);
        solution.addPlayer(8);
        solution.addPlayer(13);
        System.out.println(solution.winnerDistances(2,19));
    }
}

class test{
    public test(String[] args) {
        LongJump g;
        JSONParser jsonParser = new JSONParser();
        try (FileReader reader = new FileReader("/Users/andy0606/IdeaProjects/HW6/LongJump.json")) {
            JSONArray all = (JSONArray) jsonParser.parse(reader);
            int count = 0;
            for (Object CaseInList : all) {
                count++;
                JSONArray a = (JSONArray) CaseInList;
                int testSize = 0;
                int waSize = 0;
                System.out.print("Case ");
                System.out.println(count);
                //Board Setup
                JSONObject argsSetting = (JSONObject) a.get(0);
                a.remove(0);

                JSONArray argSettingArr = (JSONArray) argsSetting.get("args");

                int[] arr=new int[argSettingArr.size()];
                for(int k=0;k<argSettingArr.size();k++) {
                    arr[k] = (int)(long) argSettingArr.get(k);
                }
                g = new LongJump(arr);

                for (Object o : a) {
                    JSONObject person = (JSONObject) o;

                    String func = person.get("func").toString();
                    JSONArray arg = (JSONArray) person.get("args");

                    switch (func) {
                        case "addPlayer" -> g.addPlayer(Integer.parseInt(arg.get(0).toString()));
                        case "winnerDistances" -> {
                            testSize++;
                            Integer t_ans = (int)(long)person.get("answer");
                            Integer r_ans = g.winnerDistances(Integer.parseInt(arg.get(0).toString()),
                                    Integer.parseInt(arg.get(1).toString()));
                            if (t_ans.equals(r_ans)) {
                                System.out.println("winnerDistances : AC");
                            } else {
                                waSize++;
                                System.out.println("winnerDistances : WA");
                                System.out.println("Your answer : "+r_ans);
                                System.out.println("True answer : "+t_ans);
                            }
                        }
                    }

                }
                System.out.println("Score: " + (testSize - waSize) + " / " + testSize + " ");
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}