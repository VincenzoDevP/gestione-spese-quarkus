package org.acme.resource;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.model.Spesa;
import org.acme.service.SpesaService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.math.BigDecimal;
import java.util.List;

@Path("/expenses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Spese", description = "Gestione delle spese personali in memoria")
public class SpesaResource {

    @Inject
    SpesaService spesaService;

    @GET
    @Operation(summary = "Ottieni tutte le spese", description = "Restituisce l'elenco completo delle spese registrate")
    @APIResponse(responseCode = "200", description = "Lista delle spese",
            content = @Content(mediaType = "application/json",
            schema = @Schema(implementation = Spesa.class, type = org.eclipse.microprofile.openapi.annotations.enums.SchemaType.ARRAY)))
    public List<Spesa> getAllExpenses() {
        return spesaService.getAllSpese();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Ottieni una spesa", description = "Recupera i dettagli di una spesa specifica tramite il suo ID")
    @APIResponse(responseCode = "200", description = "Spesa trovata", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Spesa.class)))
    @APIResponse(responseCode = "404", description = "Spesa non trovata")
    public Response getExpenseById(
            @Parameter(description = "ID della spesa da recuperare", required = true) @PathParam("id") Long id) {
        
        return spesaService.getSpesaById(id)
                .map(spesa -> Response.ok(spesa).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    @Operation(summary = "Crea una nuova spesa", description = "Aggiunge una nuova spesa in memoria. Valida che importo, categoria e descrizione siano corretti.")
    @APIResponse(responseCode = "201", description = "Spesa creata con successo", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Spesa.class)))
    @APIResponse(responseCode = "400", description = "Dati della spesa non validi (es. importo negativo o descrizione vuota)", content = @Content(mediaType = "application/json", examples = @ExampleObject(value = "{\"error\": \"L'importo non può essere negativo\", \"status\": 400}")))
    public Response createExpense(
            @Valid @RequestBody(description = "Dati della spesa da creare", required = true, content = @Content(mediaType = "application/json", schema = @Schema(implementation = Spesa.class)))
            Spesa spesa) {
        Spesa createdSpesa = spesaService.addSpesa(spesa);
        return Response.status(Response.Status.CREATED).entity(createdSpesa).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Elimina una spesa", description = "Elimina una spesa specifica in base all'ID fornito")
    @APIResponse(responseCode = "204", description = "Spesa eliminata con successo")
    @APIResponse(responseCode = "404", description = "Spesa non trovata")
    public Response deleteExpense(
            @Parameter(description = "ID della spesa da eliminare", required = true) @PathParam("id") Long id) {
        boolean deleted = spesaService.deleteSpesa(id);
        if (deleted) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    @GET
    @Path("/total")
    @Operation(summary = "Calcola il totale delle spese", description = "Somma gli importi di tutte le spese registrate")
    @APIResponse(responseCode = "200", description = "Totale calcolato con successo", content = @Content(mediaType = "application/json"))
    public Response getTotalExpenses() {
        BigDecimal total = spesaService.getTotal();
        return Response.ok("{\"total\":" + total + "}").build();
    }
}
