package model;

public class Courier {
    private int courierId;
    private int senderId;
    private String receiverName;
    private String destination;
    private double weight;
    private String status;
    private String bookingDate;

    public Courier(int courierId, int senderId, String receiverName, String destination,
                   double weight, String status, String bookingDate) {
        this.courierId = courierId;
        this.senderId = senderId;
        this.receiverName = receiverName;
        this.destination = destination;
        this.weight = weight;
        this.status = status;
        this.bookingDate = bookingDate;
    }

    // Getters & Setters
    public int getCourierId() { return courierId; }
    public void setCourierId(int courierId) { this.courierId = courierId; }

    public int getSenderId() { return senderId; }
    public void setSenderId(int senderId) { this.senderId = senderId; }

    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }

    @Override
    public String toString() {
        return "Courier [ID=" + courierId + ", SenderID=" + senderId +
               ", Receiver=" + receiverName + ", Destination=" + destination +
               ", Weight=" + weight + ", Status=" + status +
               ", Date=" + bookingDate + "]";
    }
}
