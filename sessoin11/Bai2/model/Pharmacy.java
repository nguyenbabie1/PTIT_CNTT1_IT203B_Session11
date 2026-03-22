package Sessoin11.Bai2.model;

public class Pharmacy {
    private int id;
    private String medicineName;
    private int stock;

    public Pharmacy(int id, String medicineName, int stock) {
        this.id = id;
        this.medicineName = medicineName;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getMedicineName() { return medicineName; }
    public int getStock() { return stock; }
}