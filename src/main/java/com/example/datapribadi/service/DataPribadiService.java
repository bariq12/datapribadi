package com.example.datapribadi.service;

import com.example.datapribadi.model.DataPribadi;
import com.example.datapribadi.repository.DataPribadiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DataPribadiService {

    private final DataPribadiRepository repository;

    public DataPribadiService(DataPribadiRepository repository) {
        this.repository = repository;
    }

    public List<DataPribadi> findAll() {
        return repository.findAll();
    }

    public DataPribadi findByNik(Long nik) {
        return repository.findById(nik).orElse(null);
    }

    public DataPribadi save(DataPribadi data) {
        return repository.save(data);
    }

    public void delete(Long nik) {
        repository.deleteById(nik);
    }
}
