package com.utvt.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "docentes")
public class Docente {

    @Id
    private String id;

    private String nombre;

    private String materia;
}