package com.automotive.eis.service;

import com.automotive.eis.entity.Inventory;
import com.automotive.eis.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    // Get inventory by part ID
    public Optional<Inventory> getInventoryByPartId(String partId) {
        return inventoryRepository.findByPartId(partId);
    }

    // Add stock
    @Transactional
    public Inventory addStock(String partId, Integer quantity) {
        Optional<Inventory> existing = inventoryRepository.findByPartId(partId);
        if (existing.isPresent()) {
            Inventory inv = existing.get();
            inv.setOnHand(inv.getOnHand() + quantity);
            inv.setAvailable(inv.getOnHand() - inv.getReserved());
            return inventoryRepository.save(inv);
        } else {
            Inventory newInv = new Inventory(partId, quantity);
            return inventoryRepository.save(newInv);
        }
    }

    // Reduce stock
    @Transactional
    public Inventory reduceStock(String partId, Integer quantity) {
        Optional<Inventory> existing = inventoryRepository.findByPartId(partId);
        if (existing.isPresent()) {
            Inventory inv = existing.get();
            if (inv.getAvailable() >= quantity) {
                inv.setOnHand(inv.getOnHand() - quantity);
                inv.setAvailable(inv.getOnHand() - inv.getReserved());
                return inventoryRepository.save(inv);
            }
        }
        return null;
    }

    // Adjust inventory
    @Transactional
    public Inventory adjustInventory(String partId, Integer delta, String lotNumber) {
        Optional<Inventory> existing = inventoryRepository.findByPartId(partId);
        if (existing.isPresent()) {
            Inventory inv = existing.get();
            inv.setOnHand(inv.getOnHand() + delta);
            inv.setAvailable(inv.getOnHand() - inv.getReserved());
            if (lotNumber != null) {
                inv.setLotNumber(lotNumber);
            }
            return inventoryRepository.save(inv);
        } else if (delta > 0) {
            Inventory newInv = new Inventory(partId, delta);
            if (lotNumber != null) {
                newInv.setLotNumber(lotNumber);
            }
            return inventoryRepository.save(newInv);
        }
        return null;
    }
}
