//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;
//import org.json.simple.JSONArray;
//import org.json.simple.JSONObject;
//import org.json.simple.parser.JSONParser;
//import org.json.simple.parser.ParseException;
import java.util.ArrayList;
import edu.princeton.cs.algs4.MinPQ;

class traveller {
    int Number;
    int RecoverDate;
    int DepartDate;
    int ArriveDate;
    int Flight;
    traveller(int num, int recover, int depart, int arrival, int flight){
        Number = num;
        RecoverDate = recover;
        DepartDate = depart;
        ArriveDate = arrival;
        Flight = flight;
    }
}
class Event implements Comparable<Event>{
    int TravellersNumber;
    int FromCity;
    int ToCity;
    int MainDate;
    int SupportDate;
    int Type; //virus:1 , travelDepart:2 , travelArrive:3
    int Flight;

    public Event(int numberOfTraveller, int fromCity, int toCity, int maindate, int supportdate, int type, int flight){
        MainDate = maindate;
        SupportDate = supportdate;
        ToCity = toCity;
        FromCity = fromCity;
        TravellersNumber = numberOfTraveller;
        Type = type;
        Flight = flight;
    }

    public int compareTo(Event E){
        if(this.MainDate < E.MainDate){
            return -1;
        }
        else if(this.MainDate > E.MainDate){
            return 1;
        }
        else {
            if(this.Type < E.Type){
                return -1;
            }
            else if (this.Type > E.Type){
                return 1;
            }
        }
        return 0;
    }
}
class CovidSimulation {
    int cityNumber;
    int flight = 1;
    MinPQ<Event> eventPQ = new MinPQ<>();
    ArrayList<traveller> travellerList = new ArrayList<>();
    int[] population;
    int[] infectedDay;
    int[] recoveryDate;
    boolean[] isInfected;
    public void checkInfect(int cityID, int currentDate){
        if(recoveryDate[cityID] <= currentDate)
           isInfected[cityID] = false;
        else
            isInfected[cityID] = true;
    }
    public CovidSimulation(int[] Num_Of_Citizen){
        cityNumber = Num_Of_Citizen.length;

        infectedDay = new int[cityNumber];
        recoveryDate = new int[cityNumber];
        isInfected = new boolean[cityNumber];

        population = Num_Of_Citizen;
    }
    public void virusAttackPlan(int city, int date){
        Event virusEvent = new Event(-1, -1, city, date, -1, 1, -1);
        eventPQ.insert(virusEvent);
    }
    public void TravelPlan(int NumberOfTraveller, int FromCity, int ToCity, int DateOfDeparture, int DateOfArrival){
        Event departEvent = new Event(NumberOfTraveller, FromCity, ToCity, DateOfDeparture, DateOfArrival, 3, flight); // depart
        eventPQ.insert(departEvent);

        Event arriveEvent = new Event(NumberOfTraveller, FromCity, ToCity, DateOfArrival, DateOfDeparture, 2, flight); // arrive
        eventPQ.insert(arriveEvent);

        flight++;
    }
    public int CityWithTheMostPatient(int date){
        while(!eventPQ.isEmpty() && eventPQ.min().MainDate <= date){
            Event nowEvent = eventPQ.delMin();

            if(nowEvent.Type == 1) { //virusAttack Plan
                if(recoveryDate[nowEvent.ToCity] <= nowEvent.MainDate) {
                    infectedDay[nowEvent.ToCity] = nowEvent.MainDate;
                    recoveryDate[nowEvent.ToCity] = nowEvent.MainDate + 4;
                }
            }
            else if(nowEvent.Type == 3) { //depart Plan
                population[nowEvent.FromCity] -= nowEvent.TravellersNumber;
                traveller departTraveller = new traveller(nowEvent.TravellersNumber, recoveryDate[nowEvent.FromCity], nowEvent.MainDate, nowEvent.SupportDate, nowEvent.Flight);
                travellerList.add(departTraveller);
            }
            else if(nowEvent.Type == 2) { //arrive Plan
                for(int j=0;j< travellerList.size();j++){
                    traveller currentTraveller = travellerList.get(j);
                    if(currentTraveller.Flight == nowEvent.Flight){
                        population[nowEvent.ToCity] += nowEvent.TravellersNumber;
                        if(currentTraveller.RecoverDate > nowEvent.MainDate){
                            if(recoveryDate[nowEvent.ToCity] > nowEvent.MainDate && currentTraveller.RecoverDate >= recoveryDate[nowEvent.ToCity]){
                                if(currentTraveller.RecoverDate - infectedDay[nowEvent.ToCity] <= 7)
                                    recoveryDate[nowEvent.ToCity] = currentTraveller.RecoverDate;
                                else
                                    recoveryDate[nowEvent.ToCity] = infectedDay[nowEvent.ToCity] + 7;
                            }
                            else{
                                recoveryDate[nowEvent.ToCity] = nowEvent.MainDate + 4;
                                infectedDay[nowEvent.ToCity] = nowEvent.MainDate;
                            }
                        }
                        break;
                    }
                }
            }
        }
        int max = 0;
        int CityWIthMostPatient = -1;
        for(int q=0;q<population.length;q++){
            checkInfect(q, date);
            if(isInfected[q] && population[q] >= max){ //city is infected
                    max = population[q];
                    CityWIthMostPatient = q;
            }
        }
        return CityWIthMostPatient;
    }

//    public static void main(String[] args){
//        test t = new test(args);
//        CovidSimulation sol = new CovidSimulation(new int[] {10, 100, 15, 25, 10, 13});
//
//        sol.virusAttackPlan(0, 1);
//        sol.virusAttackPlan(4, 3);
//        sol.TravelPlan(3, 0, 3, 3, 4);
//        sol.TravelPlan(3, 4, 0, 3, 4);
//        System.out.println(sol.CityWithTheMostPatient(2));
//        // output = 0
//
//        sol.virusAttackPlan(5, 5);
//        sol.TravelPlan(1, 5, 0, 5, 6);
//        System.out.println(sol.CityWithTheMostPatient(4));
//        // output = 3
//        System.out.println(sol.CityWithTheMostPatient(8));
//        // output = 5
//    }
}
//class test {
//    public test(String[] args) {
//        CovidSimulation g;
//        JSONParser jsonParser = new JSONParser();
//        try (FileReader reader = new FileReader("/Users/andy0606/IdeaProjects/HW5-2/test_data.json")){
//            JSONArray all = (JSONArray) jsonParser.parse(reader);
//            int waSize = 0;
//            int count = 0;
//            for(Object CaseInList : all){
//                JSONArray a = (JSONArray) CaseInList;
//                //Board Setup
//                JSONObject argsSetting = (JSONObject) a.get(0);
//                a.remove(0);
//
//                JSONArray argSettingArr = (JSONArray) argsSetting.get("args");
//                int citySetting[] = new int[argSettingArr.size()];
//                for(int i=0;i<argSettingArr.size();i++){
//                    citySetting[i]=(Integer.parseInt(argSettingArr.get(i).toString()));
//                }
//                g = new CovidSimulation(citySetting);
//
//                for (Object o : a)
//                {
//                    JSONObject person = (JSONObject) o;
//                    String func =  person.get("func").toString();
//                    JSONArray arg = (JSONArray) person.get("args");
//
//                    switch(func){
//                        case "virusPlan":
//                            g.virusAttackPlan(Integer.parseInt(arg.get(0).toString()),
//                                    Integer.parseInt(arg.get(1).toString()));
//                            break;
//                        case "TravelPlan":
//                            g.TravelPlan(Integer.parseInt(arg.get(0).toString()),Integer.parseInt(arg.get(1).toString()),Integer.parseInt(arg.get(2).toString()),
//                                    Integer.parseInt(arg.get(3).toString()),Integer.parseInt(arg.get(4).toString()));
//                            break;
//
//                        case "CityMax":
//                            count++;
//                            int ans_sol = g.CityWithTheMostPatient(Integer.parseInt(arg.get(0).toString()));
//                            Long answer = (Long) person.get("answer");
//                            int ans = Integer.parseInt(answer.toString());
//                            if(ans_sol==ans){
//                                System.out.println(count+": AC");
//                            }else{
//                                waSize++;
//                                System.out.println(count+": WA");
//                            }
//                    }
//
//                }
//            }
//            System.out.println("Score: " + (count-waSize) + " / " + count + " ");
//        }catch (FileNotFoundException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
//    }
//
//}
