package com.mycompany.SubmissionManagement.Helper;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.Objects;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author student
 */

@XmlRootElement(name = "content")
@XmlAccessorType(XmlAccessType.FIELD)
public class Content {
    private String courseName;
    private String instructor;
    private String term;
    private String fileName;
    private byte[] file;
    @XmlTransient  // Exclude the raw Timestamp from XML
    private Timestamp uploadDate;
    private int submissionId;
    
    @XmlElement(name = "uploadDate") // Add this annotation to format it for XML
    public String getFormattedUploadDate() {
        if (uploadDate != null) {
            return uploadDate.toLocalDateTime().toLocalDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        }
        return null;
    }
    
    public String getFileName(){
        return this.fileName;
    }
    
    public void setFileName(String name){
        this.fileName = name;
    }
    
    public String getTerm(){
        return this.term;
    }
    
    public void setTerm(String term){
        this.term = term;
    }
    
    public String getCourseName(){
        return this.courseName;
    }
    
    public void setCourseName(String courseName){
        this.courseName = courseName;
    }
    
    public String getInstructor(){
        return this.instructor;
    }
    
    public void setInstructor(String instructor){
        this.instructor = instructor;
    }
    
    public Timestamp getUploadDate(){
        return this.uploadDate; 
    }
    
    public byte[] getFile(){
        return this.file;
    }
    
    public void setFile(byte[] file){
        this.file = file;
    }
    
    public int getSubmissionId(){
        return this.submissionId;
    }
    
    public Content() {
        // Default constructor
    }
    
    public Content(int submissionId, String courseName, String instructor, String term, String fileName, byte[] file, Timestamp uploadDate){
        this.fileName = fileName;
        this.submissionId = submissionId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.term = term;
        this.file = file;
        this.uploadDate = uploadDate;
    }
}
