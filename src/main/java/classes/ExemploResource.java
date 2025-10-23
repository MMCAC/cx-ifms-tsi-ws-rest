/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/GenericResource.java to edit this template
 */
package classes;

import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Path;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.push.Push;
import jakarta.ws.rs.core.MediaType;

/**
 * REST Web Service
 *
 * @author maico
 */
@Path("exemplo")
@RequestScoped
public class ExemploResource {

    @Context
    private UriInfo context;

    /**
     * Creates a new instance of ExemploResource
     */
    public ExemploResource() {
    }

    /**
     * Retrieves representation of an instance of classes.ExemploResource
     * @return an instance of java.lang.String
     */
    @GET
    @Produces(MediaType.APPLICATION_XML)
    public String retornNome() {
        return "<nome>Maicon</nome>";
    }

    /**
     * PUT method for updating or creating an instance of ExemploResource
     * @param nome
     * @param content representation for the resource
     * @return 
     */
    @Push
    @Consumes(MediaType.APPLICATION_XML)
    public String insereNome(String nome) {
        System.out.println(nome);
        return "<status>Nome Inserido com sucesso.</status>";
    }
}
