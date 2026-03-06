package com.bluewind.exports.service;

import com.bluewind.exports.entity.Enquiry;
import com.bluewind.exports.repository.EnquiryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EnquiryService {

    @Autowired
    private EnquiryRepository enquiryRepository;

    public void save(Enquiry enquiry) {
        enquiryRepository.save(enquiry);
    }
}
