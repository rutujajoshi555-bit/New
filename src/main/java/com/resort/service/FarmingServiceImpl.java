package com.resort.service;

import com.resort.model.FarmingService;
import com.resort.repository.FarmingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FarmingServiceImpl {

    @Autowired
    private FarmingRepository farmingRepository;

    public FarmingService saveService(FarmingService service) {
        return farmingRepository.save(service);
    }

    public List<FarmingService> getAllServices() {
        return farmingRepository.findAll();
    }

    public void deleteService(int id) {
        farmingRepository.deleteById(id);
    }
}
