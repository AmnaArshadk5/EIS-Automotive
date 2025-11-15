package com.automotive.eis.service;

import com.automotive.eis.entity.PurchaseOrder;
import com.automotive.eis.repository.PurchaseOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderService {
    
    @Autowired
    private PurchaseOrderRepository poRepository;

    // Create purchase order
    @Transactional
    public PurchaseOrder createPurchaseOrder(PurchaseOrder po) {
        return poRepository.save(po);
    }

    // Get purchase order by ID
    public Optional<PurchaseOrder> getPurchaseOrderById(String poId) {
        return poRepository.findById(poId);
    }

    // Get all purchase orders
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return poRepository.findAll();
    }

    // Update PO status
    @Transactional
    public PurchaseOrder updatePOStatus(String poId, String status) {
        Optional<PurchaseOrder> existing = poRepository.findById(poId);
        if (existing.isPresent()) {
            PurchaseOrder po = existing.get();
            po.setStatus(status);
            return poRepository.save(po);
        }
        return null;
    }
}

