package org.acme.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name="Spesa", description="Rappresenta una singola spesa nell'applicazione")
public class Spesa {

    @Schema(description = "ID univoco della spesa", examples = {"1"})
    private Long id;

    @NotBlank(message = "La descrizione non può essere vuota")
    @Schema(description = "Descrizione della spesa", examples = {"Cena al ristorante"})
    private String descrizione;

    @NotNull(message = "L'importo non può essere nullo")
    @Min(value = 0, message = "L'importo non può essere negativo")
    @Schema(description = "Importo della spesa", examples = {"45.50"})
    private BigDecimal importo;

    @NotBlank(message = "La categoria non può essere vuota")
    @Schema(description = "Categoria della spesa", examples = {"Cibo"})
    private String categoria;

    public Spesa() {
    }

    public Spesa(Long id, String descrizione, BigDecimal importo, String categoria) {
        this.id = id;
        this.descrizione = descrizione;
        this.importo = importo;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public BigDecimal getImporto() {
        return importo;
    }

    public void setImporto(BigDecimal importo) {
        this.importo = importo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
