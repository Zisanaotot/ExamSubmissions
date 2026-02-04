/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.SubmissionManagement.Business;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.mycompany.SubmissionManagement.Persistence.Admin_CRUD;
import com.mycompany.SubmissionManagement.Helper.FileData;

import java.io.IOException;

@WebServlet("/DownloadServlet")
public class DownloadServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the submission ID from the request
        String submissionIdStr = request.getParameter("id");

        if (submissionIdStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing submission ID");
            return;
        }

        int submissionId;
        try {
            submissionId = Integer.parseInt(submissionIdStr);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid submission ID");
            return;
        }

        // Use Admin_CRUD to fetch file information
        Admin_CRUD adminCRUD = new Admin_CRUD();
        FileData fileData = adminCRUD.getFileDataBySubmissionId(submissionId);

        if (fileData == null || fileData.getFileContent() == null || fileData.getFileContent().length == 0) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found or empty content");
            return;
        }

        // Set the response headers for downloading
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileData.getFileName() + "\"");

        // Send the file content to the client
        try (ServletOutputStream outputStream = response.getOutputStream()) {
            byte[] fileContent = fileData.getFileContent();
            outputStream.write(fileContent);
            outputStream.flush();
        } catch (IOException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error while sending the file");
        }
    }
}
