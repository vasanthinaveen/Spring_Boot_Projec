package com.example.Vendor_Demo.controller;

import com.example.Vendor_Demo.model.CloudVendor;
import com.example.Vendor_Demo.service.CloudVendorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/CloudVendor")
public class CloudVendorController {
    CloudVendorService cloudVendorService;

    public CloudVendorController(CloudVendorService cloudVendorService) {
        this.cloudVendorService = cloudVendorService;
    }

    @GetMapping("{vendorId}")
    public CloudVendor getCloudVendorDetails(@PathVariable("vendorId") String vendorId)
    {
    return cloudVendorService.getCloudVendor(vendorId);
            //new CloudVendor("c1","cloudname1","c1-address","c1-phonenumber");
    }
    @GetMapping
    public List<CloudVendor> getAllCloudVendorDetails()
    {
        return cloudVendorService.getAllCloudVendors();
        //new CloudVendor("c1","cloudname1","c1-address","c1-phonenumber");
    }
    @PostMapping
    public String createCloudVendor(@RequestBody CloudVendor cloudVendor)
    {
      cloudVendorService.createCloudVendor(cloudVendor);
       String s="Cloud vendor created Successfully";
       return s;
    }
    @PutMapping
    public String updateCloudVendor(@RequestBody CloudVendor cloudVendor)
    {
        cloudVendorService.updateCloudVendor(cloudVendor);
        String s1="Cloud vendor Updated Successfully";
        return s1;
    }
    @DeleteMapping("{vendorId}")
    public String deleteCloudVendor( String vendorId)
    {
        cloudVendorService.deleteCloudVendor(vendorId);
        String s3="Cloud vendor Deleted Successfully";
        return s3;
    }
}
