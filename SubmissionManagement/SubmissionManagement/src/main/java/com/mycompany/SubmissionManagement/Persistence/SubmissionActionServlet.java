/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.SubmissionManagement.Persistence;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;

@WebServlet("/SubmissionActionServlet")
public class SubmissionActionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String submissionIdStr = request.getParameter("submissionId");
        String listType = request.getParameter("listType");

        if (action != null && submissionIdStr != null) {
            int submissionId = Integer.parseInt(submissionIdStr);
            Admin_CRUD adminCRUD = new Admin_CRUD();
            HttpSession session = request.getSession();
            HashMap<Integer, String> statusMap = (HashMap<Integer, String>) session.getAttribute("statusMap");

            if (statusMap == null) {
                statusMap = new HashMap<>();
            }

            try {
                if ("approve".equals(action)) {
                    adminCRUD.approveSubmission(submissionId);
                    statusMap.put(submissionId, "Approved");
                } else if ("delete".equals(action)) {
                    adminCRUD.deleteSubmission(submissionId);
                    statusMap.put(submissionId, "Deleted");
                } else if ("deleteApproved".equals(action)) {
                    adminCRUD.deleteApprovedSubmission(submissionId);
                    statusMap.put(submissionId, "Deleted");
                }
            } catch (Exception e) {
                e.printStackTrace();
                statusMap.put(submissionId, "Error");
            }

            session.setAttribute("statusMap", statusMap);
            response.sendRedirect("AdminServlet?listType=" + listType);
        }
    }
}
