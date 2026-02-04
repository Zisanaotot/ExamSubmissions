/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.SubmissionManagement.Business;

import com.mycompany.SubmissionManagement.Helper.SubmissionsXML;
import static java.lang.System.in;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;
import com.mycompany.SubmissionManagement.Helper.Content;
import com.mycompany.SubmissionManagement.Persistence.Admin_CRUD;

/**
 *
 * @author student
 */
public class View {
    public SubmissionsXML getSubmissions(String token){
        ArrayList<Content> submissions = null;
        
        if (token == null){
            submissions = Admin_CRUD.getAddedContent();
        }
        else{
            submissions = Admin_CRUD.getAllContent();
        }
        SubmissionsXML ss;
        ss = new SubmissionsXML();
        ss.setSubmission(new ArrayList(submissions));
        return ss;
    }
}
