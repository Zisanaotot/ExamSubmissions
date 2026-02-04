/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.SubmissionManagement.Helper;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;
import com.mycompany.SubmissionManagement.Helper.Content;


/**
 *
 * @author student
 */
@XmlRootElement(name = "submissions")
@XmlAccessorType(XmlAccessType.FIELD)
public class SubmissionsXML {
    @XmlElement(name = "submission")
    private ArrayList<Content> submissions;

    public List<Content> getSubmissions() {
        return submissions;
    }

    public void setSubmission(ArrayList<Content> ss) {
        submissions = ss;
    }
}
