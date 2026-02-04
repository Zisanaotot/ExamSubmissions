/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.SubmissionManagement.Persistence;

import com.mycompany.SubmissionManagement.Helper.Content;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;

/**
 *
 * @author student
 */
@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String listType = request.getParameter("listType");
        Admin_CRUD adminCRUD = new Admin_CRUD();
        ArrayList<Content> contentList = new ArrayList<>();

        if ("exam".equals(listType)) {
            contentList = adminCRUD.getAddedContent(); // Fetch approved content
        } else if ("submissions".equals(listType)) {
            contentList = adminCRUD.getSubmittedContent(); // Fetch pending submissions
        }

        request.setAttribute("contentList", contentList);
        request.setAttribute("listType", listType);
        request.getRequestDispatcher("AdminDashboard.jsp").forward(request, response);
    }
}
