
package FindMyTrain;

import java.util.ArrayList;
import java.util.List;

public class Station {

    private String stationId;
    private String stationname;
    private List<Platform> platformList;

    // Constructor
    public Station(String stationId, String stationname) {
        this.stationId = stationId;
        this.stationname = stationname;
        this.platformList = new ArrayList<>();
    }

    // Getter and Setter
    public String getStationId() {
        return stationId;
    }

    public void setStationId(String stationId) {
        this.stationId = stationId;
    }

    public String getStationname() {
        return stationname;
    }

    public void setStationname(String stationname) {
        this.stationname = stationname;
    }

    public List<Platform> getPlatformsList() {
        return platformList;
    }

    public void setPlatformsList(List<Platform> platformList) {
        this.platformList = platformList;
    }

    // toString
    @Override
    public String toString() {
        return "Station{" +
                "stationId='" + stationId + '\'' +
                ", stationname='" + stationname + '\'' +
                ", platformList=" + platformList +
                '}';
    }
}
