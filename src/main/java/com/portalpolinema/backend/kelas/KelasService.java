package com.portalpolinema.backend.kelas;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class KelasService {

    private final KelasRepository repository;

    public List<Kelas> getAll(String prodi) {
        String p = (prodi == null) ? "" : prodi.trim();
        return repository.filterByProdi(p);
    }

    public Kelas getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Kelas dengan id " + id + " tidak ditemukan."));
    }

    public Kelas create(Kelas request) {
        rapikanInput(request);
        if (repository.existsByKodeIgnoreCase(request.getKode())) {
            throw new IllegalStateException("Kode kelas " + request.getKode() + " sudah terdaftar.");
        }
        request.setId(null);
        return repository.save(request);
    }

    public Kelas update(Integer id, Kelas request) {
        Kelas existing = getById(id);
        rapikanInput(request);
        if (repository.existsByKodeIgnoreCaseAndIdNot(request.getKode(), id)) {
            throw new IllegalStateException("Kode kelas " + request.getKode() + " sudah digunakan kelas lain.");
        }

        existing.setKode(request.getKode());
        existing.setNama(request.getNama());
        existing.setProdi(request.getProdi());
        existing.setSemester(request.getSemester());
        return repository.save(existing);
    }

    public void delete(Integer id) {
        Kelas existing = getById(id);
        repository.delete(existing);
    }

    private void rapikanInput(Kelas k) {
        k.setKode(k.getKode().trim());
        k.setNama(k.getNama().trim());
        k.setProdi(k.getProdi().trim());
    }
}