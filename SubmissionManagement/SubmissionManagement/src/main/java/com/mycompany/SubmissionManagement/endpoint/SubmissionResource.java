/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.SubmissionManagement.endpoint;

import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PUT;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.PathParam;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import com.mycompany.SubmissionManagement.Business.View;
import com.mycompany.SubmissionManagement.Helper.SubmissionsXML;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ws.rs.QueryParam;


/**
 * REST Web Service
 *
 * @author student
 */
@Path("view/{token: .*}")
public class SubmissionResource {

    @Context
    private UriInfo context;

    public SubmissionResource() {
    }

    @GET
    @Produces(MediaType.APPLICATION_XML + ";charset=utf-8")
    public String getXml(@QueryParam("token") String token) {

        if (token == null || token.trim().isEmpty()) {
            token = null; 
        }

        View view = new View();
        SubmissionsXML submissions = view.getSubmissions(token);

        if (submissions == null) {
            return "<error>No submissions found</error>";
        }

        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(SubmissionsXML.class);
            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            StringWriter sw = new StringWriter();
            jaxbMarshaller.marshal(submissions, sw);

            return sw.toString(); // Return the XML as a string
        } catch (JAXBException ex) {
            Logger.getLogger(SubmissionResource.class.getName()).log(Level.SEVERE, null, ex);
            return "<error>" + ex.toString() + "</error>"; // Return error in XML format
        }
    }

    @PUT
    @Consumes(MediaType.APPLICATION_XML)
    public void putXml(String content) {
        // Not used for now, but this is where you'd handle PUT requests
    }
}
