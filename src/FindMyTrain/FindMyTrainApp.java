
package FindMyTrain;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FindMyTrainApp {

    public static void main(String[] args) {

        TrainSystem system = new TrainSystem();

        // Adding Stations
        Station station1 = new Station("S00333", "Agra");
        Station station2 = new Station("S00444", "Lucknow");

        // Adding Trains
        Train train1 = new Train("12408", "Duranto Exp", "Express");
        Train train2 = new Train("12608", "Intercity", "Passenger");

        // Adding Platforms
        Platform p1 = new Platform("1");
        Platform p2 = new Platform("2");

        p1.setTrain(train1);
        p2.setTrain(train2);

        List<Platform> platformList = new ArrayList<>();

        platformList.add(p1);
        platformList.add(p2);

        station1.setPlatformsList(platformList);

        // Adding Schedules
        Schedule s1 = new Schedule(
                train1, station1, station2,
                "9:00 AM", "9:05 AM", p1
        );

        Schedule s2 = new Schedule(
                train2, station1, station2,
                "10:00 AM", "10:05 AM", p2
        );

        // Adding data to TrainSystem
        system.addStations(station1);
        system.addStations(station2);

        system.addTrain(train1);
        system.addTrain(train2);

        system.addSchedules(s1);
        system.addSchedules(s2);

        // Searching Train
        Scanner sc = new Scanner(System.in);

        System.out.println("========== FIND MY TRAIN ==========");

        System.out.print("Enter Source Station Name: ");
        String source = sc.nextLine().trim();

        System.out.print("Enter Destination Station Name: ");
        String des = sc.nextLine().trim();

        // Search by Station Name
        List<Schedule> result = system.findMyTrains(source, des);

        // Display Results
        if (result.isEmpty()) {

            System.out.println("\nNo trains found!");

        } else {

            System.out.println("\n========== TRAIN DETAILS ==========");

            for (Schedule schedule : result) {

                System.out.println("Train ID: "
                        + schedule.getTrain().getTrainId());

                System.out.println("Train Name: "
                        + schedule.getTrain().getTrainName());

                System.out.println("Train Type: "
                        + schedule.getTrain().getType());

                System.out.println("Source Station: "
                        + schedule.getStartStation().getStationname());

                System.out.println("Destination Station: "
                        + schedule.getEndStation().getStationname());

                System.out.println("Platform Number: "
                        + schedule.getPlatform().getPlatformNumber());

                System.out.println("Arrival Time: "
                        + schedule.getArrivalTime());

                System.out.println("Departure Time: "
                        + schedule.getDepartureTime());

                System.out.println("-----------------------------------");
            }
        }

        sc.close();
    }
}
