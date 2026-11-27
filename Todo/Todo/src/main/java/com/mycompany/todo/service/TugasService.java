package com.mycompany.todo.service;

import com.mycompany.todo.dao.TugasDao;
import org.springframework.transaction.annotation.Transactional;

public class TugasService {

    private TugasDao tugasDao = new TugasDao();

    public void setTugasDao(TugasDao tugasDao) {
        this.tugasDao = tugasDao;
    }
    public void ubahNama(int id, String namaBaru) {
    if (namaBaru == null || namaBaru.trim().isEmpty()) {
        throw new IllegalArgumentException("Nama tugas tidak boleh kosong");
    }
    tugasDao.ubahNama(id, namaBaru.trim());
}

    @Transactional
    public boolean hapusTugas(int id) {
        return tugasDao.hapus(id);
    }
}