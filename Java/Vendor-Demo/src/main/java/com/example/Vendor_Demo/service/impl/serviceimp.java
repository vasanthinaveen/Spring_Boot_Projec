package com.example.Vendor_Demo.service.impl;

import com.example.Vendor_Demo.model.CloudVendor;
import com.example.Vendor_Demo.repository.CloudVendoRepo;
import com.example.Vendor_Demo.service.CloudVendorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class serviceimp implements CloudVendorService {
    public serviceimp(CloudVendoRepo cloudVendoRepo) {
        this.cloudVendoRepo = cloudVendoRepo;
    }

    CloudVendoRepo cloudVendoRepo;

    @Override
    public String createCloudVendor(CloudVendor cloudVendor) {
        cloudVendoRepo.save(cloudVendor);
        return "Success";
    }

    @Override
    public String updateCloudVendor(CloudVendor cloudVendor) {
        cloudVendoRepo.save(cloudVendor);
        return "Success";
    }

    @Override
    public String deleteCloudVendor(String vendorId) {
        cloudVendoRepo.deleteById(vendorId);
        return "successfully deleted";
    }

    @Override
    public CloudVendor getCloudVendor(String vendorId) {
        return cloudVendoRepo.findById(vendorId).get();
    }

    @Override
    public List<CloudVendor> getAllCloudVendors() {
        return cloudVendoRepo.findAll();
    }
}
