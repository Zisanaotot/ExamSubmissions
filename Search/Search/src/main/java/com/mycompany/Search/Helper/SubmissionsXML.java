/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.Search.Helper;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;
import com.mycompany.Search.Helper.Content;


/**
 *
 * @author student
 */
@XmlRootElement(name = "submissions")
@XmlAccessorType(XmlAccessType.FIELD)
public class SubmissionsXML {
    @XmlElement(name = "submission")
    private ArrayList<Content> submissions = new ArrayList<>(); // Initialize here

    public List<Content> getSubmissions() {
        return submissions;
    }

    public void setSubmissions(ArrayList<Content> ss) {
        this.submissions = ss;
    }

}
