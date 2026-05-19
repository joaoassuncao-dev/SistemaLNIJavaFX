package com.sistema.sistemalni.backend.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "tipos")
public class TipoEntity {

    @Id
    private String id;
    @Field("Tipo")
    private int Tipo;
    @Field("Descrição")
    private String Descricao;
    @Field("Titulo do Grafico")
    private String Titulo;

}
