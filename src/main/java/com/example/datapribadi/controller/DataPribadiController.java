package com.example.datapribadi.controller;

import com.example.datapribadi.model.DataPribadi;
import com.example.datapribadi.service.DataPribadiService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/datapribadi")
@CrossOrigin
public class DataPribadiController {

    private final DataPribadiService service;

    public DataPribadiController(DataPribadiService service) {
        this.service = service;
    }

    @PostMapping
    public DataPribadi create(@RequestBody DataPribadi data) {
        System.out.println("CREATE JK = " + data.getJenisKelamin());
        return service.save(data);
    }

    @PutMapping("/{nik}")
    public DataPribadi update(@PathVariable Long nik, @RequestBody DataPribadi data) {
        data.setNik(nik);
        System.out.println("UPDATE JK = " + data.getJenisKelamin());
        return service.save(data);
    }

    @GetMapping
    public List<DataPribadi> getAll() {
        return service.findAll();
    }

    @GetMapping("/{nik}")
    public DataPribadi getByNik(@PathVariable Long nik) {
        return service.findByNik(nik);
    }

    @DeleteMapping("/{nik}")
    public void delete(@PathVariable Long nik) {
        service.delete(nik);
    }
}
