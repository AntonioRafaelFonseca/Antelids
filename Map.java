import java.util.ArrayList;

public class Map {
    public ArrayList<ArrayList<Integer>> mapData = new ArrayList<>(); 

    public Map() {
        for(int i = 0; i < 50; i++) {
          ArrayList<Integer> a = new ArrayList<>();
          for(int j = 0; j < 50;j++)
          {
            a.add(1);
          }
          mapData.add(a);
        }
    }
}