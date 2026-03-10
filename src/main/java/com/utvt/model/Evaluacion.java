package com.utvt.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "evaluaciones")
public class Evaluacion {

    @Id
    private String id;

    private String estudianteId;

    private String docenteId;

    private List<Integer> respuestas;

    private String comentario;

    private double puntajeFinal;

}