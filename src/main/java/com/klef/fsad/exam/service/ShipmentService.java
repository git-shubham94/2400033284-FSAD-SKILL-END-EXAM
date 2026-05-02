package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService 
{
    @Autowired
    private ShipmentRepository repo;

    public Shipment addShipment(Shipment shipment) 
    {
        return repo.save(shipment);
    }

    public Shipment updateShipment(Long id, Shipment shipment) 
    {
        Shipment s = repo.findById(id).get(); // no exception handling

        s.setName(shipment.getName());
        s.setShipmentDate(shipment.getShipmentDate());
        s.setStatus(shipment.getStatus());
        s.setOrigin(shipment.getOrigin());
        s.setDestination(shipment.getDestination());

        return repo.save(s);
    }
}