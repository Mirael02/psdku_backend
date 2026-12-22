package com.portalpolinema.backend.kelas;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface KelasRepository extends JpaRepository<Kelas, Integer> {

    boolean existsByKodeIgnoreCase(String kode);

    boolean existsByKodeIgnoreCaseAndIdNot(String kode, Integer id);

    @Query("""
        SELECT k FROM Kelas k
        WHERE (:prodi = '' OR LOWER(k.prodi) = LOWER(:prodi))
        ORDER BY k.prodi ASC, k.semester ASC, k.nama ASC
    """)
    List<Kelas> filterByProdi(@Param("prodi") String prodi);
}