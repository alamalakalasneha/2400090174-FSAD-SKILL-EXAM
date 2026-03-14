package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "delivery")
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "delivery_id")
    private int id;

    @Column(name = "delivery_name")
    private String name;

    @Column(name = "delivery_date")
    private LocalDate date;

    @Column(name = "delivery_status")
    private String status;

    @Column(name = "delivery_address")
    private String address;

    @Column(name = "receiver_name")
    private String receiverName;

    // Default constructor
    public Delivery() {}

    // Parameterized constructor
    public Delivery(String name, LocalDate date, String status, String address, String receiverName) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.address = address;
        this.receiverName = receiverName;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }

    @Override
    public String toString() {
        return "Delivery [id=" + id + ", name=" + name + ", date=" + date +
               ", status=" + status + ", address=" + address +
               ", receiverName=" + receiverName + "]";
    }
}
