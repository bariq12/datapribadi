package com.example.datapribadi.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "data_pribadi")
public class DataPribadi {

    @Id
    @Column(nullable = false)
    private Long nik;

    @Column(nullable = false)
    private String namaLengkap;
    
    @Column(name = "jenis_kelamin")
    private String jenisKelamin;

    private LocalDate tanggalLahir;

    @Column(columnDefinition = "TEXT")
    private String alamat;

    private String negara;

    // Getter & Setter
    public Long getNik() {
        return nik;
    }

    public void setNik(Long nik) {
        this.nik = nik;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public LocalDate getTanggalLahir() {
        return tanggalLahir;
    }

    public void setTanggalLahir(LocalDate tanggalLahir) {
        this.tanggalLahir = tanggalLahir;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNegara() {
        return negara;
    }

    public void setNegara(String negara) {
        this.negara = negara;
    }
}
