
package FindMyTrain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrainSystem {

   private Map<String, Station> stations = new HashMap<>();
   private Map<String, Train> trains = new HashMap<>();
   private List<Schedule> schedules = new ArrayList<>();

   public void addStations(Station station) {
      stations.put(station.getStationId(), station);
   }

   public void addTrain(Train train) {
      trains.put(train.getTrainId(), train);
   }

   public void addSchedules(Schedule schedule) {
      schedules.add(schedule);
   }

   // Search trains using Station Names
   public List<Schedule> findMyTrains(
           String startStationName, String endStationName) {

      List<Schedule> res = new ArrayList<>();

      for (Schedule schedule : schedules) {

         if (schedule.getStartStation().getStationname()
                 .equalsIgnoreCase(startStationName)
                 &&
                 schedule.getEndStation().getStationname()
                         .equalsIgnoreCase(endStationName)) {

            res.add(schedule);
         }
      }

      return res;
   }
}
