package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "shipment")
public class Shipment 
{
    @Id
    private Long shipmentId;   // MUST be provided manually

    @Column(nullable = false)
    private String name;

    @Temporal(TemporalType.DATE)
    private Date shipmentDate;

    private String status;

    private String origin;
    private String destination;

    // Getters & Setters

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(Date shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
}