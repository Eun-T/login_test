package com.amigoscode.demo;

import JDBC.JDBCUtil;
import dao.MemberDaoImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/home/update")
public class UpdateServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            resp.sendRedirect(req.getContextPath() + "/");
            return;
        }

        req.getRequestDispatcher("/home/update.jsp").forward(req,resp);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection conn = JDBCUtil.getConnection();
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        int password = Integer.parseInt(req.getParameter("password"));

        HttpSession session = req.getSession();
        String id = (String) session.getAttribute("id");

        System.out.println("수정 전 확인 id = " + id);
        System.out.println("name = " + name);
        System.out.println("email = " + email);

        MemberDaoImpl md = new MemberDaoImpl();
        try {
            int result = md.update(name, email, password, id);
            if (result > 0) {
                session.setAttribute("name", name);
                session.setAttribute("email", email);
                System.out.println(result + "," + name);
                conn.setAutoCommit(true);
            }
            resp.sendRedirect(req.getContextPath() + "/");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
