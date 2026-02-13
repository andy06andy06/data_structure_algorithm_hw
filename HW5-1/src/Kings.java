//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;
//
//
//import org.json.simple.JSONArray;
//import org.json.simple.JSONObject;
//import org.json.simple.parser.JSONParser;
//import org.json.simple.parser.ParseException;
import java.util.*;
import edu.princeton.cs.algs4.Merge;
class King implements Comparable<King>{
    int Strength;
    int Range;
    int Index;
    King(int str,int rng, int i){
        Strength=str;
        Range=rng;
        Index=i;
    }
    public int compareTo(King K){
        if(Strength==K.Strength)
            return 0;
        else if(Strength>K.Strength)
            return -1;
        else
            return 1;
    }
}
class Kings {
    Stack<King> left = new Stack<>();
    Stack<King> right = new Stack<>();
    int kingsAmount, warriorsAmount;
    King[] kingsArray, finalKing;
    boolean[] isKing;
    int[] K;
    public Kings(int[] strength, int[] range){
        warriorsAmount = strength.length;
        kingsArray = new King[warriorsAmount];
        isKing = new boolean[warriorsAmount];
        Arrays.fill(isKing, Boolean.TRUE);
        kingsAmount = warriorsAmount;

        for(int i=0; i<warriorsAmount; i++){

            int rightPointer = warriorsAmount-1-i;
            King kingLeft = new King(strength[i], range[i], i);
            King kingRight = new King(strength[rightPointer], range[rightPointer], rightPointer);
            kingsArray[i] = kingLeft;

            if(left.isEmpty()){
                left.push(kingLeft);
            }
            else {
                while (!left.isEmpty()){
                    King leftTopKing = left.peek();

                    if (leftTopKing.Strength < strength[i]){
                        King popKing = left.pop();
                        if(Math.abs(kingLeft.Index- popKing.Index) <= kingLeft.Range){
                            if(isKing[popKing.Index]){
                                isKing[popKing.Index] = false;
                                kingsAmount--;
                            }
                        }
                        if(left.isEmpty()){
                            left.push(kingLeft);
                            break;
                        }
                    }
                    else{
                        left.push(kingLeft);
                        break;
                    }
                }
            }
            if(right.isEmpty()){
                right.push(kingRight);
            }
            else{
                while(!right.isEmpty()){
                    King rightTopKing = right.peek();
                    if (rightTopKing.Strength < strength[rightPointer]){
                        King popKing = right.pop();
                        if(Math.abs(kingRight.Index - popKing.Index) <= kingRight.Range){
                            if(isKing[popKing.Index]){
                                isKing[popKing.Index] = false;
                                kingsAmount--;
                            }
                        }
                        if(right.isEmpty()){
                            right.push(kingRight);
                            break;
                        }
                    }
                    else{
                        right.push(kingRight);
                        break;
                    }
                }
            }
        }
        K = new int[kingsAmount];
        finalKing = new King[kingsAmount];
        int j = 0;
        for(int i=0;i<warriorsAmount;i++){
            if(isKing[i]){
                finalKing[j] = kingsArray[i];
                K[j] = i;
                j++;
            }
        }
    }

    public int[] topKKings(int N){
        Merge.sort(finalKing);
        int[] topK;
        if(N>=kingsAmount){
            topK = new int[kingsAmount];
            for (int k = 0; k < kingsAmount; k++){
                topK[k] = finalKing[k].Index;
            }
            return topK;
        }
        else{
            topK = new int[N];
            for (int k = 0; k < N; k++) {
                topK[k] = finalKing[k].Index;
            }
            return topK;
        }
    }

//    public static void main(String[] args){
//        test t = new test(args);
//        Kings sol = new Kings(new int[] {15, 3, 26, 2, 5, 19, 12, 8}, new int[] { 1, 6, 1, 3, 2, 0, 1, 5});
//        System.out.println(Arrays.toString(sol.topKKings(3)));
//    }
}
//class test{
//    public test(String[] args){
//        Kings sol;
//        JSONParser jsonParser = new JSONParser();
//        try (FileReader reader = new FileReader("/Users/andy0606/IdeaProjects/HW5-1/t.json")){
//            JSONArray all = (JSONArray) jsonParser.parse(reader);
//            for(Object CaseInList : all){
//                JSONArray a = (JSONArray) CaseInList;
//                int q_cnt = 0, wa = 0,ac = 0;
//                for (Object o : a) {
//                    q_cnt++;
//                    JSONObject person = (JSONObject) o;
//                    JSONArray arg_str = (JSONArray) person.get("strength");
//                    JSONArray arg_rng = (JSONArray) person.get("attack_range");
//                    Long arg_k = (Long) person.get("k");
//                    JSONArray arg_ans = (JSONArray) person.get("answer");
//                    int STH[] = new int[arg_str.size()];
//                    int RNG[] = new int[arg_str.size()];
//                    int k = Integer.parseInt(arg_k.toString());
//
//                    int Answer[] = new int[arg_ans.size()];
//                    int Answer_W[] = new int[arg_ans.size()];
//                    for(int i=0;i<arg_ans.size();i++){
//                        Answer[i]=(Integer.parseInt(arg_ans.get(i).toString()));
//                    }
//                    for(int i=0;i<arg_str.size();i++){
//                        STH[i]=(Integer.parseInt(arg_str.get(i).toString()));
//                        RNG[i]=(Integer.parseInt(arg_rng.get(i).toString()));
//                    }
//                    sol = new Kings(STH,RNG);
//                    Answer_W = sol.topKKings(k);
//                    for(int i=0;i<arg_ans.size();i++){
//                        if(Answer_W[i]==Answer[i]){
//                            if(i==arg_ans.size()-1){
//                                System.out.println(q_cnt+": AC");
//                            }
//                        }else {
//                            wa++;
//                            System.out.println(q_cnt+": WA");
//                            break;
//                        }
//                    }
//
//                }
//                System.out.println("Score: "+(q_cnt-wa)+"/"+q_cnt);
//
//            }
//        }catch (FileNotFoundException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
//    }
//}
