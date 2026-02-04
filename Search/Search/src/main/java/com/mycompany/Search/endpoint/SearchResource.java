/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.Search.endpoint;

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
import com.mycompany.Search.Business.Search;
import com.mycompany.Search.Helper.SubmissionsXML;
import com.mycompany.Search.Helper.*;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ws.rs.QueryParam;


/**
 * REST Web Service
 *
 * @author student
 */
@Path("search/{courseName}")
public class SearchResource {

    @Context
    private UriInfo context;

    public SearchResource() {
    }

    @GET
    @Produces(MediaType.APPLICATION_XML + ";charset=utf-8")
    public String getXml(@PathParam("courseName") String courseName, @QueryParam("token") String token) {
        Search search = new Search();
        System.out.println("LALALA\n" + courseName + "\n" + token);
        SubmissionsXML submissions = search.getSubmissions(courseName, token); // Ensure this returns SubmissionsXML
        

        if (submissions == null) {
            return "<error>No submissions found</error>"; // Provide a meaningful error message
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
            Logger.getLogger(SearchResource.class.getName()).log(Level.SEVERE, null, ex);
            return "<error>" + ex.toString() + "</error>"; // Return error in XML format
        }

}

    @PUT
    @Consumes(MediaType.APPLICATION_XML)
    public void putXml(String content) {
        // Not used for now, but this is where you'd handle PUT requests
    }
}
