package com.ari.edu.controller;

import java.io.IOException;

import com.ari.edu.Dao.AlienDao;
import com.ari.edu.model.Alien;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/ServletCRUD")
public class ServletCRUD extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AlienDao dao;

    public void init() {
        dao = new AlienDao();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";  // default

        try {
            switch (action) {
                case "new":   // open new.jsp form
                    request.getRequestDispatcher("new.jsp").forward(request, response);
                    break;
                case "insert":
                    insertAlien(request, response);
                    break;
                case "delete":
                    deleteAlien(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                case "update":
                    updateAlien(request, response);
                    break;
                case "list":
                default:
                    listAliens(request, response);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response); // reuse
    }

    private void listAliens(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        request.setAttribute("listAliens", dao.getAliens());
        request.getRequestDispatcher("Index.jsp").forward(request, response);
    }

    private void insertAlien(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String aname = request.getParameter("aname");
        String tech = request.getParameter("tech");
        Alien a = new Alien(aname, tech);
        dao.createAlien(a);
        response.sendRedirect("ServletCRUD?action=list");
    }

    private void deleteAlien(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int aid = Integer.parseInt(request.getParameter("aid"));
        dao.deleteAlien(aid);
        response.sendRedirect("ServletCRUD?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int aid = Integer.parseInt(request.getParameter("aid"));
        Alien a = dao.getAlien(aid);
        request.setAttribute("alien", a);
        request.getRequestDispatcher("UpdateForm.jsp").forward(request, response);
    }

    private void updateAlien(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int aid = Integer.parseInt(request.getParameter("aid"));
        String aname = request.getParameter("aname");
        String tech = request.getParameter("tech");
        Alien a = new Alien(aid, aname, tech);
        dao.updateAlien(a);
        response.sendRedirect("ServletCRUD?action=list");
    }

}
