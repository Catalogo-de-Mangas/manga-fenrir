package com.fenrir.manga_fenrir.dto;

import java.time.LocalDate;

import com.fenrir.manga_fenrir.enums.EstadoManga;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MangaDTO {

    private String titulo;
    private String descripcion;
    private LocalDate fechaPublicacion;
    private EstadoManga estado;
    private boolean favorito;
}
