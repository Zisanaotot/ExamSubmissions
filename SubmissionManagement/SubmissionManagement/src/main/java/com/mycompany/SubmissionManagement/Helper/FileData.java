/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.SubmissionManagement.Helper;

/**
 *
 * @author student
 */
public class FileData {
    private String fileName;
    private byte[] fileContent;

    // Constructor
    public FileData(String fileName, byte[] fileContent) {
        this.fileName = fileName;
        this.fileContent = fileContent;
    }

    // Getters
    public String getFileName() {
        return fileName;
    }

    public byte[] getFileContent() {
        return fileContent;
    }
}

