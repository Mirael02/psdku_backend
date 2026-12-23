package com.portalpolinema.backend.jadwal_kelas;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JadwalKelasRepository extends JpaRepository<JadwalKelas, Integer> {

    List<JadwalKelas> findByHariIgnoreCase(String hari);

    @Query("""
                SELECT j FROM JadwalKelas j
                WHERE (:prodi = '' OR LOWER(j.prodi) = LOWER(:prodi))
                  AND (:kelas = '' OR LOWER(j.kelas) = LOWER(:kelas))
                  AND (:hari = '' OR LOWER(j.hari) = LOWER(:hari))
                ORDER BY j.hari ASC, j.jamMulai ASC
            """)
    List<JadwalKelas> filterJadwal(
            @Param("prodi") String prodi,
            @Param("kelas") String kelas,
            @Param("hari") String hari);
}