package mx.taller.cuentas_api.resource;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.List;
import mx.taller.cuentas_api.dto.BeneficiarioRequestDto;
import mx.taller.cuentas_api.exception.DatoInvalidoException;
import mx.taller.cuentas_api.model.Beneficiario;
import mx.taller.cuentas_api.service.BeneficiarioService;
import org.springframework.stereotype.Component;

@Component
@Path("/beneficiarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BeneficiarioResource {

    private final BeneficiarioService beneficiarioService;

    public BeneficiarioResource(BeneficiarioService beneficiarioService) {
        this.beneficiarioService = beneficiarioService;
    }

    @GET
    public List<Beneficiario> listar() {
        return beneficiarioService.listar();
    }

    @GET
    @Path("/{id}")
    public Response buscarPorId(@PathParam("id") Long id) {
        return Response.ok(beneficiarioService.buscarPorId(id)).build();
    }

    @POST
    public Response crear(BeneficiarioRequestDto req) {
        if (req == null) {
            throw new DatoInvalidoException("El cuerpo de la petición es obligatorio");
        }
        Beneficiario creado = beneficiarioService.crear(
                req.getAlias(), req.getNumeroCuentaDestino());
        return Response.created(URI.create("/beneficiarios/" + creado.getId()))
                .entity(creado)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Long id, BeneficiarioRequestDto req) {
        if (req == null) {
            throw new DatoInvalidoException("El cuerpo de la petición es obligatorio");
        }
        Beneficiario actualizado = beneficiarioService.actualizar(
                id, req.getAlias(), req.getNumeroCuentaDestino(), req.getActivo());
        return Response.ok(actualizado).build();
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        beneficiarioService.eliminar(id);
        return Response.noContent().build();
    }
}