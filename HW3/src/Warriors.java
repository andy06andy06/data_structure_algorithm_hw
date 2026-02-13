import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import java.util.Arrays;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.util.Stack;

class warrior{
    int Strength;
    int Range;
    int Index;
    warrior(int str,int rng, int i){
        Strength=str;
        Range=rng;
        Index=i;
    }
}

class Warriors {
    Stack<warrior> left = new Stack<>();
    Stack<warrior> right = new Stack<>();

    public int[] warriors(int[] strength, int[] range){

        int warriorsAmount = strength.length;
        int[] result = new int[2*warriorsAmount];

        for(int i=0; i<warriorsAmount; i++){

            int rightPointer = warriorsAmount-1-i;
            warrior warriorLeft = new warrior(strength[i], range[i], i);
            warrior warriorRight = new warrior(strength[rightPointer], range[rightPointer], rightPointer);

            if(left.isEmpty()){
                left.push(warriorLeft);
                if(warriorLeft.Range<warriorLeft.Index) {
                    result[2*i] = warriorLeft.Index-warriorLeft.Range;
                }
                else result[2*i] = 0;
            }
            else {
                while (!left.isEmpty()){
                    warrior leftTopWarrior = left.peek();

                    if (leftTopWarrior.Strength < strength[i]){
                        left.pop();
                        if(left.isEmpty()){
                            if(warriorLeft.Range<warriorLeft.Index) {
                                result[2*i] = warriorLeft.Index-warriorLeft.Range;
                            }
                            else result[2*i] = 0;
                            left.push(warriorLeft);
                            break;
                        }
                    }
                    else{
                        if(warriorLeft.Range<Math.abs(leftTopWarrior.Index-warriorLeft.Index)) {
                            result[2*i] = warriorLeft.Index-warriorLeft.Range;
                        }
                        else result[2*i] = leftTopWarrior.Index+1;
                        left.push(warriorLeft);
                        break;
                    }
                }
            }
            if(right.isEmpty()){
                right.push(warriorRight);
                if(warriorRight.Range<warriorsAmount-warriorRight.Index-1) {
                    result[2*rightPointer+1] = warriorRight.Index+warriorRight.Range;
                }
                else result[2*rightPointer+1] = warriorsAmount-1;
            }
            else{
                while(!right.isEmpty()){
                    warrior rightTopWarrior = right.peek();
                    if (rightTopWarrior.Strength < strength[rightPointer]){
                        right.pop();
                        if(right.isEmpty()){
                            if(warriorRight.Range<warriorsAmount-warriorRight.Index-1) {
                                result[2*rightPointer+1] = warriorRight.Index+warriorRight.Range;
                            }
                            else result[2*rightPointer+1] = warriorsAmount-1;
                            right.push(warriorRight);
                            break;
                        }
                    }
                    else{
                        if(warriorRight.Range<Math.abs(rightTopWarrior.Index-warriorRight.Index)) {
                            result[2*rightPointer+1] = warriorRight.Index+warriorRight.Range;
                        }
                        else result[2*rightPointer+1] = rightTopWarrior.Index-1;
                        right.push(warriorRight);
                        break;
                    }
                }
            }

        }
        System.out.println(Arrays.toString(result));
        return result;
    }

    public static void main(String[] args) {
        test t = new test(args);
        Warriors sol = new Warriors();
        Arrays.toString(sol.warriors(new int[] {11, 13, 11, 7, 15}, new int[] { 1,  8,  1, 7,  2}));
    }
}
class test{
    public test(String[] args){
        Warriors sol = new Warriors();
        JSONParser jsonParser = new JSONParser();
        try (FileReader reader = new FileReader("/Users/andy0606/IdeaProjects/HW3/warriors.json")){
            JSONArray all = (JSONArray) jsonParser.parse(reader);
            for(Object CaseInList : all){
                JSONArray a = (JSONArray) CaseInList;
                int q_cnt = 0, wa = 0,ac = 0;
                for (Object o : a) {
                    q_cnt++;
                    JSONObject person = (JSONObject) o;
                    JSONArray arg_str = (JSONArray) person.get("strength");
                    JSONArray arg_rng = (JSONArray) person.get("attack_range");
                    JSONArray arg_ans = (JSONArray) person.get("answer");
                    int STH[] = new int[arg_str.size()];
                    int RNG[] = new int[arg_str.size()];
                    int Answer[] = new int[arg_ans.size()];
                    int Answer_W[] = new int[arg_ans.size()];
                    for(int i=0;i<arg_ans.size();i++){
                        Answer[i]=(Integer.parseInt(arg_ans.get(i).toString()));
                        if(i<arg_str.size()){
                            STH[i]=(Integer.parseInt(arg_str.get(i).toString()));
                            RNG[i]=(Integer.parseInt(arg_rng.get(i).toString()));
                        }
                    }
                    Answer_W = sol.warriors(STH,RNG);
                    for(int i=0;i<arg_ans.size();i++){
                        if(Answer_W[i]==Answer[i]){
                            if(i==arg_ans.size()-1){
                                System.out.println(q_cnt+": AC");
                            }
                        }else {
                            wa++;
                            System.out.println(q_cnt+": WA");
                            break;
                        }
                    }

                }
                System.out.println("Score: "+(q_cnt-wa)+"/"+q_cnt);

            }
        }catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
