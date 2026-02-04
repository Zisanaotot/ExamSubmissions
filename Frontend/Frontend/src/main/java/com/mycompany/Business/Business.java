/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.Business;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Invocation;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import org.apache.commons.io.IOUtils;
import com.mycompany.Helper.Content;
import com.mycompany.Helper.SubmissionsXML;

/**
 *
 * @author student
 */
public class Business {

    public static boolean isAuthenticated(String username, String passwrod) {
        return true;
    }

    public static SubmissionsXML getSearchServices(String courseName, String token) throws IOException {
                
        Client searchclient = ClientBuilder.newClient();
        WebTarget searchwebTarget
                = searchclient.target("http://localhost:8080/Search/webresources/search")
                        .queryParam("token", token);
        System.out.println("Final Request URL: " + searchwebTarget.getUri());
        InputStream is
                = searchwebTarget.path(courseName).request(MediaType.APPLICATION_XML).get(InputStream.class);
        String xml = IOUtils.toString(is, "utf-8");
        SubmissionsXML submissions = submissionxmltoObjects(xml);

        return submissions;

    }
    
    public static SubmissionsXML getListServices(String token) throws IOException {
        Client searchclient = ClientBuilder.newClient();
        WebTarget searchwebTarget
                = searchclient.target("http://localhost:8080/SubmissionManagement/webresources/view")
                .queryParam("token", token);
        InputStream is
                = searchwebTarget.path(token).request(MediaType.APPLICATION_XML).get(InputStream.class);
        String xml = IOUtils.toString(is, "utf-8");
        SubmissionsXML submissions = submissionxmltoObjects(xml);

        return submissions;

    }

    private static SubmissionsXML submissionxmltoObjects(String xml) {
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(SubmissionsXML.class);

            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();

            SubmissionsXML submissions = (SubmissionsXML) jaxbUnmarshaller.unmarshal(new StringReader(xml));
            return submissions;

        } catch (JAXBException e) {
            e.printStackTrace();
        }
        return null;
    }

}
