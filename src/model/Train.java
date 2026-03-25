package model;

public class Train {
    private String trainName;
    private String source;
    private String destination;
    private int seats;

    public Train(String trainName, String source, String destination, int seats) {
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
    }

    public String getTrainName() { return trainName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getSeats() { return seats; }
}