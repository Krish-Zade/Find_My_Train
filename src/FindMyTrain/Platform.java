package FindMyTrain;

public class Platform{
    private String platformnumber;
    private Train train;

    public Platform(String platformnumber) {
        this.platformnumber = platformnumber;
    }

    public String getPlatformNumber() {
        return platformnumber;
    }

    public void setPlatformnumber(String platformnumber) {
        this.platformnumber = platformnumber;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    @Override
    public String toString() {
        return "Platform{" +
                "platformnumber='" + platformnumber + '\'' +
                ", train=" + train +
                '}';
    }
}
