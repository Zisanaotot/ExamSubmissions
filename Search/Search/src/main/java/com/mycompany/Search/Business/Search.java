/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.Search.Business;

import com.mycompany.Search.Helper.SubmissionsXML;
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
import com.mycompany.Search.Helper.Content;
import com.mycompany.Search.Persistence.Admin_CRUD;

/**
 *
 * @author student
 */
public class Search {
    public SubmissionsXML getSubmissions(String courseName, String token){
        ArrayList<Content> submissions = null;
        if (token == null){
            submissions = Admin_CRUD.getAddedContent();
        }
        else if (token != null){
            submissions = Admin_CRUD.getAllContent();
        }
        SubmissionsXML ss, ssFiltered;
        ssFiltered = new SubmissionsXML();
        ss = new SubmissionsXML();
        ss.setSubmissions(new ArrayList(submissions));
        for (Content content : ss.getSubmissions()){
            if (content.getCourseName().equals(courseName)){
                ssFiltered.getSubmissions().add(content);
            }
        }
        
        return ssFiltered;
    }
}
