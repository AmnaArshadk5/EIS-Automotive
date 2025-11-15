package com.automotive.eis.service;

import com.automotive.eis.entity.GRN;
import com.automotive.eis.entity.PurchaseOrder;
import com.automotive.eis.repository.GRNRepository;
import com.automotive.eis.repository.PurchaseOrderRepository;
import com.automotive.eis.repository.InventoryRepository;
import com.automotive.eis.entity.Inventory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class GRNService {
    
    @Autowired
    private GRNRepository grnRepository;
    
    @Autowired
    private PurchaseOrderRepository poRepository;
    
    @Autowired
    private InventoryRepository inventoryRepository;

    // Create GRN and match with PO
    @Transactional
    public GRN createGRN(String grnId, String poId, Integer receivedQty, Integer inspectedQty) {
        Optional<PurchaseOrder> po = poRepository.findById(poId);
        if (po.isPresent()) {
            GRN grn = new GRN(grnId, poId, receivedQty);
            grn.setInspectedQty(inspectedQty);
            GRN savedGRN = grnRepository.save(grn);
            
            // Update inventory
            PurchaseOrder purchaseOrder = po.get();
            Optional<Inventory> inv = inventoryRepository.findByPartId(purchaseOrder.getPartId());
            if (inv.isPresent()) {
                Inventory inventory = inv.get();
                inventory.setOnHand(inventory.getOnHand() + inspectedQty);
                inventory.setAvailable(inventory.getOnHand() - inventory.getReserved());
                inventoryRepository.save(inventory);
            } else {
                Inventory newInv = new Inventory(purchaseOrder.getPartId(), inspectedQty);
                inventoryRepository.save(newInv);
            }
            
            return savedGRN;
        }
        return null;
    }

    // Get GRN by ID
    public Optional<GRN> getGRNById(String grnId) {
        return grnRepository.findById(grnId);
    }
}

