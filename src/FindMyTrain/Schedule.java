
package FindMyTrain;

public class Schedule {

    private Train train;
    private Station startStation;
    private Station endStation;
    private String arrivalTime;
    private String departureTime;
    private Platform platform;

    public Schedule(Train train, Station startStation,
                    Station endStation, String arrivalTime,
                    String departureTime, Platform platform) {

        this.train = train;
        this.startStation = startStation;
        this.endStation = endStation;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.platform = platform;
    }

    public Train getTrain() {
        return train;
    }

    public Station getStartStation() {
        return startStation;
    }

    public Station getEndStation() {
        return endStation;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public Platform getPlatform() {
        return platform;
    }
}
