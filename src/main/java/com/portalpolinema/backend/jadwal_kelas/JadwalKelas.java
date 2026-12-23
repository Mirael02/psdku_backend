package com.portalpolinema.backend.jadwal_kelas;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "jadwal_kuliah")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JadwalKelas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Prodi wajib diisi")
    @Column(nullable = false, length = 100)
    private String prodi;

    @NotBlank(message = "Kelas wajib diisi")
    @Column(nullable = false, length = 30)
    private String kelas;

    @NotBlank(message = "Hari wajib diisi")
    @Column(nullable = false, length = 20)
    private String hari;

    @NotNull(message = "Jam mulai wajib diisi")
    @Column(name = "jam_mulai", nullable = false)
    private LocalTime jamMulai;

    @NotNull(message = "Jam selesai wajib diisi")
    @Column(name = "jam_selesai", nullable = false)
    private LocalTime jamSelesai;

    @NotBlank(message = "Mata kuliah wajib diisi")
    @Column(name = "mata_kuliah", nullable = false, length = 150)
    private String mataKuliah;

    @NotBlank(message = "Dosen wajib diisi")
    @Column(nullable = false, length = 150)
    private String dosen;

    @NotBlank(message = "Ruang wajib diisi")
    @Column(nullable = false, length = 50)
    private String ruang;
}