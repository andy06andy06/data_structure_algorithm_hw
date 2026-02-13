import edu.princeton.cs.algs4.Point2D;
//import org.json.simple.JSONArray;
//import org.json.simple.JSONObject;
//import org.json.simple.parser.JSONParser;
//import org.json.simple.parser.ParseException;
//
//import java.awt.*;
//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;
//
//import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.lang.Math;
import edu.princeton.cs.algs4.GrahamScan;


class Airport {
    // Output the smallest average distance with optimal selection of airport location.
    public double airport(List<int[]> houses) {
        int house_number = houses.size();
        Point2D[] house = new Point2D[house_number];
        List<Point2D> convex = new ArrayList<>();
        double avgDistance = 10000000;

        for(int i=0; i<house_number; i++){
            house[i] = new Point2D(houses.get(i)[0], houses.get(i)[1]);
        }
        GrahamScan GS = new GrahamScan(house);

        for(Point2D p : GS.hull()){
            convex.add(p);
        }
        convex.add(convex.get(0));

        for(int j=0; j<convex.size()-1; j++) {
            double distance = 0;
            double dx = convex.get(j + 1).x()-convex.get(j).x();
            double dy = convex.get(j + 1).y()-convex.get(j).y();
            double bottomLength = Math.sqrt(dx*dx + dy*dy);
            for(int w=0; w<house_number; w++){
                distance += Math.abs(Point2D.area2(convex.get(j + 1), convex.get(j), house[w])/bottomLength);
            }
            if(avgDistance > distance/house_number){
                avgDistance = distance/house_number;
            }
        }
        return avgDistance;
    }
}

//    public static void main(String[] args) {
//        test t = new test(args);
//        System.out.println(new Airport().airport(new ArrayList<int[]>(){{
//            add(new int[]{0,0});
//            add(new int[]{1,0});
//            add(new int[]{0,1});
//        }}));
//    }
//}
//
//class test{
//    public test(String[] args){
//        Airport sol = new Airport();
//        JSONParser jsonParser = new JSONParser();
//        try (FileReader reader = new FileReader("/Users/andy0606/IdeaProjects/HW4/airport.json")){
//            JSONArray all = (JSONArray) jsonParser.parse(reader);
//            for(Object CaseInList : all){
//                JSONArray a = (JSONArray) CaseInList;
//                int q_cnt = 0, wa = 0,ac = 0;
//                for (Object o : a) {
//                    q_cnt++;
//                    JSONObject person = (JSONObject) o;
//                    JSONArray arg_hou = (JSONArray) person.get("houses");
//                    double Answer = (double) person.get("answer");
//                    ArrayList<int[]> HOU = new ArrayList<int[]>();
//                    double Answer_W = 0;
//                    for(int i=0;i<arg_hou.size();i++){
//                        String spl = arg_hou.get(i).toString();
//                        String fir = "";
//                        String sec = "";
//                        String[] two = new String[2];
//                        two = spl.split(",");
//                        fir = two[0].replace("[","");
//                        sec = two[1].replace("]","");
//                        int[] hou = new int[2];
//                        hou[0] = Integer.parseInt(fir);
//                        hou[1] = Integer.parseInt(sec);
//                        HOU.add(hou);
//                    }
//                    Answer_W = sol.airport(HOU);
//                    if(Math.abs(Answer_W-Answer)<1e-4){
//                        System.out.println(q_cnt+": AC");
//                    }
//                    else {
//                        wa++;
//                        System.out.println(q_cnt+": WA");
//                        System.out.println("your answer : "+Answer_W);
//                        System.out.println("true answer : "+Answer);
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
