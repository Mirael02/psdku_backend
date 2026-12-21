package com.portalpolinema.backend.jadwal_kelas;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class JadwalKelasService {

    private final JadwalKelasRepository repository;

    public List<JadwalKelas> getAll(String prodi, String kelas, String hari) {
        String p = (prodi == null) ? "" : prodi.trim();
        String k = (kelas == null) ? "" : kelas.trim();
        String h = (hari == null) ? "" : hari.trim();
        return repository.filterJadwal(p, k, h);
    }

    public JadwalKelas getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Jadwal dengan id " + id + " tidak ditemukan."));
    }

    public JadwalKelas create(JadwalKelas request) {
        rapikanInput(request);
        validasiWaktuDanBentrok(request, null);
        request.setId(null);
        return repository.save(request);
    }

    public JadwalKelas update(Integer id, JadwalKelas request) {
        JadwalKelas existing = getById(id);
        rapikanInput(request);
        validasiWaktuDanBentrok(request, id);

        existing.setProdi(request.getProdi());
        existing.setKelas(request.getKelas());
        existing.setHari(request.getHari());
        existing.setJamMulai(request.getJamMulai());
        existing.setJamSelesai(request.getJamSelesai());
        existing.setMataKuliah(request.getMataKuliah());
        existing.setDosen(request.getDosen());
        existing.setRuang(request.getRuang());

        return repository.save(existing);
    }

    public void delete(Integer id) {
        JadwalKelas existing = getById(id);
        repository.delete(existing);
    }

    private void rapikanInput(JadwalKelas j) {
        j.setProdi(j.getProdi().trim());
        j.setKelas(j.getKelas().trim());
        j.setHari(j.getHari().trim());
        j.setMataKuliah(j.getMataKuliah().trim());
        j.setDosen(j.getDosen().trim());
        j.setRuang(j.getRuang().trim());
    }

    private void validasiWaktuDanBentrok(JadwalKelas baru, Integer excludeId) {
        if (!baru.getJamSelesai().isAfter(baru.getJamMulai())) {
            throw new IllegalArgumentException("Jam selesai harus lebih besar dari jam mulai.");
        }

        List<JadwalKelas> jadwalHariSama = repository.findByHariIgnoreCase(baru.getHari());

        for (JadwalKelas lama : jadwalHariSama) {
            if (excludeId != null && lama.getId().equals(excludeId)) {
                continue;
            }

            boolean waktuBeririsan = baru.getJamMulai().isBefore(lama.getJamSelesai()) &&
                    baru.getJamSelesai().isAfter(lama.getJamMulai());

            if (!waktuBeririsan) {
                continue;
            }

            String rentang = lama.getHari() + " " + lama.getJamMulai() + " - " + lama.getJamSelesai();

            if (lama.getRuang().equalsIgnoreCase(baru.getRuang())) {
                throw new IllegalStateException(
                        "Jadwal bentrok! Ruang " + baru.getRuang() + " sudah dipakai pada " + rentang + ".");
            }
            if (lama.getDosen().equalsIgnoreCase(baru.getDosen())) {
                throw new IllegalStateException(
                        "Jadwal bentrok! Dosen " + baru.getDosen() + " sudah mengajar pada " + rentang + ".");
            }
            if (lama.getKelas().equalsIgnoreCase(baru.getKelas())) {
                throw new IllegalStateException(
                        "Jadwal bentrok! Kelas " + baru.getKelas() + " sudah memiliki jadwal pada " + rentang + ".");
            }
        }
    }
}