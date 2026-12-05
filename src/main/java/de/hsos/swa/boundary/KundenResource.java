package de.hsos.swa.boundary;

import de.hsos.swa.control.KundenService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@ApplicationScoped 
@Path("/kunden")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class KundenResource {

    private KundenService service;

    @Inject 
    public KundenResource(KundenService service) {
        this.service = service;
    }

    @GET 
    public Response getKunden() {
        return null;
    }

    @POST 
    public Response createKunde() {
        return null;
    }

    @GET @Path("/{id}")
    public Response getKunde(@PathParam("id") Long id) {
        return null;
    }

    @DELETE @Path("/{id}")
    public Response deleteKunde(@PathParam ("id") Long id) {
        return null;
    }

    @GET @Path("/{id}")
    public Response getAdresse(@PathParam("id") Long id) {
        return null;
    }

    @POST @Path("/{id}")
    public Response setAdresse(@PathParam("id") Long id) {
        return null;
    }

    //PATCH or PUT? change to one field of Kunde but also complete replacement of adresse
    @PATCH @Path("/{id}")
    public Response changeAdresse(@PathParam("id") Long id) {
        return null;
    }

    @DELETE @Path("/{id}")
    public Response deleteAdresse(@PathParam("id") Long id) {
        return null;
    }
}
