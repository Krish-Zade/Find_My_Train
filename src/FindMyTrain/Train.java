package FindMyTrain;

public class Train {

    private String trainid;
    private String trainname;
    private String type;

    public Train(String trainid, String trainname, String type) {
        this.trainid = trainid;
        this.trainname = trainname;
        this.type = type;
    }

    public String getTrainId() {
        return trainid;
    }

    public void setTrainid(String trainid) {
        this.trainid = trainid;
    }

    public String getTrainName() {
        return trainname;
    }

    public void setTrainame(String trainname) {
        this.trainname = trainname;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Train{" +
                "trainid='" + trainid + '\'' +
                ", trainname='" + trainname + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
