package uce.edu.we.api.controller;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.we.api.repository.modelo.Estudiante;
import uce.edu.we.api.service.IEstudianteService;


@Path("/estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteController {

    @Inject
    private IEstudianteService estudianteService;

    @GET
    public Response obtenerTodosEstudiantes(){
        List<Estudiante> estudiantes = estudianteService.todosEstudiantes();
        return Response.ok(estudiantes).build();
    }
 
    @POST
    public Response crear(Estudiante estudiante){
        try {
            estudianteService.guardar(estudiante);
            return Response.status(Response.Status.CREATED)
                    .entity(estudiante)
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Error al crear estudiante: " + e.getMessage())
                    .build();
        }
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Integer id, Estudiante estudiante){
        try {
            estudiante.setId(id);
            estudianteService.actualizar(estudiante);
            return Response.ok(estudiante).build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Error al actualizar estudiante: " + e.getMessage())
                    .build();
        }
    }
}


