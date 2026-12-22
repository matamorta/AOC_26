import java.util.*;

public class Main {
    public static void main(String[] args) {
    
      String order = "roygbv";
      String input = "yybboovybrybvvroyorobrbvyyvyobvbyooyryoybbbyyborybobrbyoyovbbrvybovybvroyyobbvrobbrovryvvbovybrvobbyyybovbyyyoyrobrroryrboboyrvyrbroyyvooroyooobyboovrbbbbbovobbyroobrovyrvyrybobyybyybvovooovyvrorbvbvbyoyvbovrooyvvyovyyvrbvvyboyrbrvbrovbovrbvvoooryyvvoooybyyvrryroybbbbovvrrbvboobvobvvvvooobvbyrovovboooyorrbvrvoooybyyvoovobbyvooybybbovrobbvrbboyybvbobvvyvvbrbybobybbrvvbbvbvyoobovvyboboyobboovoooboyoobbvobbbybbooyyovyyvovbvoyvrooyorobrbobboyobrybrooovyyrrboovbbbvryyorboyyyboyybbvbbvvrbrobyoooyovooyybooooybvobbbobvoyyrrobybvbybboybybybyyobovyorbobbvvvvbvrvvoyovovobvvoobyryrrvyybyvoyooyyoboyyvyoobvrrrvrybbrbbvbbyyvoyooyvobvbrvbobryrvobvvvooyvoryybbbbyroryoooybbvbrvrbvooroyoboobyvobvvvyybyvoroobyoyboooybrorbrbrrvbvoybrvovooyyoobbvbvvbvoovvbyborvovborbbbbbrbvbybovyyryvobrbyvyvbvryvrboybororobybybbbooybvbbvboyrbbbryboyvvybvbvyvvovybyyoyrrbrbvryovvbybovvobbvoyoobyoyvoyoybbybvbybyyobyorvvobybovvyvbroyororbybvvbyrbboyrovoyobbbb";
/* Testdaten
roygbv = 11.
vbgyor = 30.
vvvvvv = 35
*/
      int full = order.length();

      int steps = 0;
      int prev_pos = 1;
      int pos = 1;

      for(char c : input.toCharArray()){
        pos = order.indexOf(c) + 1;
        if(pos > prev_pos){
          steps += pos - prev_pos;
        } else if(pos < prev_pos){
          steps += (full - prev_pos) + pos;
        } else{
          steps += full;
        }
        //System.out.println("prev_pos : " + prev_pos + " pos : " + pos + " steps: " + steps);
        prev_pos = pos;
      }

      System.out.println(steps);
    }
}