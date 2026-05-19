package com.sistema.sistemalni.backend.model.entity;

import javafx.beans.property.SimpleStringProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DadosEntity {

    @Field("Eixo Horizontal (X)")
    private SimpleStringProperty eixoHorizontal;
    @Field("Eixo Vertical (Y)")
    private SimpleStringProperty eixoVertical;
    @Field("Tipo Variável")
    private SimpleStringProperty tipoVariavel;
    @Field("Grafico")
    private SimpleStringProperty tipoGrafico;
    @Field("Classe")
    private SimpleStringProperty classeGrafico;

    public DadosEntity(String eixoHorizontal,
                       String eixoVertical,
                       String tipoVariavel,
                       String tipoGrafico,
                       String classeGrafico
    ) {
        this.eixoHorizontal = new SimpleStringProperty(eixoHorizontal);
        this.eixoVertical = new SimpleStringProperty(eixoVertical);
        this.tipoVariavel = new SimpleStringProperty(tipoVariavel);
        this.tipoGrafico = new SimpleStringProperty(tipoGrafico);
        this.classeGrafico = new SimpleStringProperty(classeGrafico);
    }

    public SimpleStringProperty eixoHorizontalProperty() {
        return eixoHorizontal;
    }

    public SimpleStringProperty eixoVerticalProperty() {
        return eixoVertical;
    }

    public SimpleStringProperty tipoVariavelProperty() {
        return tipoVariavel;
    }

    public SimpleStringProperty tipoGraficoProperty() {
        return tipoGrafico;
    }

    public SimpleStringProperty classeGraficoProperty() {
        return classeGrafico;
    }
}
