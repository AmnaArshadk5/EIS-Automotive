package com.automotive.eis.service;

import com.automotive.eis.entity.Supplier;
import com.automotive.eis.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    
    @Autowired
    private SupplierRepository supplierRepository;

    // Create or update supplier
    @Transactional
    public Supplier createSupplier(Supplier supplier) {
        supplier.setCreatedAt(LocalDateTime.now());
        supplier.setUpdatedAt(LocalDateTime.now());
        if (supplier.getStatus() == null) {
            supplier.setStatus("active");
        }
        return supplierRepository.save(supplier);
    }

    // Get all suppliers
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    // Get supplier by ID
    public Optional<Supplier> getSupplierById(String supplierId) {
        return supplierRepository.findById(supplierId);
    }

    // Update supplier
    @Transactional
    public Supplier updateSupplier(String supplierId, Supplier updatedSupplier) {
        Optional<Supplier> existing = supplierRepository.findById(supplierId);
        if (existing.isPresent()) {
            Supplier supplier = existing.get();
            supplier.setName(updatedSupplier.getName());
            supplier.setContact(updatedSupplier.getContact());
            supplier.setLeadTimeDays(updatedSupplier.getLeadTimeDays());
            supplier.setCertifications(updatedSupplier.getCertifications());
            supplier.setUpdatedAt(LocalDateTime.now());
            return supplierRepository.save(supplier);
        }
        return null;
    }

    // Update supplier performance
    @Transactional
    public Supplier updateSupplierPerformance(String supplierId, Double onTimeDeliveryPercent, Double defectRate) {
        Optional<Supplier> existing = supplierRepository.findById(supplierId);
        if (existing.isPresent()) {
            Supplier supplier = existing.get();
            supplier.setOnTimeDeliveryPercent(onTimeDeliveryPercent);
            supplier.setDefectRate(defectRate);
            supplier.setUpdatedAt(LocalDateTime.now());
            return supplierRepository.save(supplier);
        }
        return null;
    }
}

