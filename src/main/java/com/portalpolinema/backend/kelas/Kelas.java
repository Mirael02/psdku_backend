package com.portalpolinema.backend.kelas;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "kelas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Kelas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Kode kelas wajib diisi")
    @Column(nullable = false, unique = true, length = 20)
    private String kode;

    @NotBlank(message = "Nama kelas wajib diisi")
    @Column(nullable = false, length = 50)
    private String nama;

    @NotBlank(message = "Prodi wajib diisi")
    @Column(nullable = false, length = 100)
    private String prodi;

    @NotNull(message = "Semester wajib diisi")
    @Min(value = 1, message = "Semester minimal 1")
    @Column(nullable = false)
    private Integer semester;
}