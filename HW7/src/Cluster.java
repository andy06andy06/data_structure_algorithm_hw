//import org.json.simple.JSONArray;
//import org.json.simple.JSONObject;
//import org.json.simple.parser.JSONParser;
//import org.json.simple.parser.ParseException;
//
//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;
//import edu.princeton.cs.algs4.RectHV;
import java.util.*;
import edu.princeton.cs.algs4.Point2D;

class Cluster {
    public class Point {
        public Point2D xy;
        public double weight;
        public Point(Point2D p, double w) {
            this.xy = p;
            this.weight = w;
        }
    }
    public List<double[]> cluster(List<int[]> points, int cluster_num) {
        ArrayList<Point> p = new ArrayList<Point>();
        for(int[] i: points) {
            p.add(new Point(new Point2D(i[0], i[1]), 1));
        }
        int cluster = p.size();

        while(cluster_num < cluster) {
            double minDistance = 1e15;
            Point[] shortest_pair = new Point[2];
            for (int i = 0; i < p.size(); i++) {
                for (int j = i+1; j < p.size(); j++) {
                    double dx = p.get(i).xy.x() - p.get(j).xy.x();
                    double dy = p.get(i).xy.y() - p.get(j).xy.y();
                    double distance = Math.sqrt(dx * dx + dy * dy);
                    if (distance < minDistance) {
                        minDistance = distance;
                        shortest_pair[0] = p.get(i);
                        shortest_pair[1] = p.get(j);
                    }
                }
            }
            double addedWeight = shortest_pair[0].weight + shortest_pair[1].weight;
            double weighting1 = shortest_pair[0].weight;
            double weighting2 = shortest_pair[1].weight;
            Point averagePoint = new Point(new Point2D((weighting1*shortest_pair[0].xy.x()+weighting2*shortest_pair[1].xy.x())/addedWeight, (weighting1*shortest_pair[0].xy.y()+weighting2*shortest_pair[1].xy.y())/addedWeight), addedWeight);
            p.add(averagePoint);
            p.remove(shortest_pair[0]);
            p.remove(shortest_pair[1]);
            cluster--;
        }

        ArrayList<double[]> ans = new ArrayList<double[]>();
        for(int k=0; k<p.size(); k++) {
            double[] peko = new double[2];
            peko[0] = p.get(k).xy.x();
            peko[1] = p.get(k).xy.y();
            ans.add(peko);
        }

        ans.sort((point1, point2) -> {
            double cmp1 = point1[0] - point2[0];
            double cmp2 = point1[1] - point2[1];
            if (cmp1 != 0) {
                if (cmp1 > 0) return 1;
                if (cmp1 < 0) return -1;
            }
            if (cmp2 != 0) {
                if (cmp2 > 0) return 1;
                if (cmp2 < 0) return -1;
            }
            return 0;
        });
        return ans;
    }

//    public static void main(String[] args) {
//        test t = new test(args);
//        List<double[]> out = new Cluster().cluster(new ArrayList<int[]>(){{
//            add(new int[]{0,1});
//            add(new int[]{0,2});
//            add(new int[]{3,1});
//            add(new int[]{3,2});
//        }}, 2);
//        for(double[] o: out)
//            System.out.println(Arrays.toString(o));
//
//    }
}
//class test{
//    public test(String[] args){
//        Cluster sol = new Cluster();
//        JSONParser jsonParser = new JSONParser();
//        try (FileReader reader = new FileReader("/Users/andy0606/IdeaProjects/HW7/test.json")){
//            JSONArray all = (JSONArray) jsonParser.parse(reader);
//            for(Object CaseInList : all){
//                JSONArray a = (JSONArray) CaseInList;
//                int q_cnt = 0, wa = 0,ac = 0;
//                for (Object o : a) {
//                    q_cnt++;
//                    JSONObject person = (JSONObject) o;
//                    JSONArray point = (JSONArray) person.get("points");
//                    Long clusterNumber = (Long) person.get("cluster_num");
//                    JSONArray arg_ans = (JSONArray) person.get("answer");
//                    int points_x[] = new int[point.size()];
//                    int points_y[] = new int[point.size()];
//                    double Answer_x[] = new double[arg_ans.size()];
//                    double Answer_y[] = new double[arg_ans.size()];
//                    List<double[]> ansClus = new ArrayList<double[]>();
//                    ArrayList<int[]> pointList = new ArrayList<int[]>();
//                    for(int i=0;i<clusterNumber;i++){
//                        String ansStr = arg_ans.get(i).toString();
//                        ansStr = ansStr.replace("[","");ansStr = ansStr.replace("]","");
//                        String[] parts = ansStr.split(",");
//                        Answer_x[i] = Double.parseDouble(parts[0]);
//                        Answer_y[i] = Double.parseDouble(parts[1]);
//                    }
//                    for(int i=0;i< point.size();i++){
//                        String ansStr = point.get(i).toString();
//                        ansStr = ansStr.replace("[","");ansStr = ansStr.replace("]","");
//                        String[] parts = ansStr.split(",");
//                        pointList.add(new int[]{Integer.parseInt(parts[0]),Integer.parseInt(parts[1])});
//                    }
//                    ansClus = sol.cluster(pointList,Integer.parseInt(clusterNumber.toString()));
//                    if(ansClus.size()!=clusterNumber){
//                        wa++;
//                        System.out.println(q_cnt+": WA");
//                        break;
//                    } else{
//                        for(int i=0;i<clusterNumber;i++){
//                            if(ansClus.get(i)[0]!=Answer_x[i] || ansClus.get(i)[1]!=Answer_y[i]){
//                                wa++;
//                                System.out.println(q_cnt+": WA");
//                                break;
//                            }
//                        }
//                        System.out.println(q_cnt+": AC");
//                    }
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