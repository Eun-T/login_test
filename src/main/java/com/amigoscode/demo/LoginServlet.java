package com.amigoscode.demo;

import dao.MemberDaoImpl;
import vo.Member;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/home/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.getRequestDispatcher("/home/login.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        int password = Integer.parseInt(req.getParameter("password"));

        HttpSession session = req.getSession();

        MemberDaoImpl md = new MemberDaoImpl();
        try {
            Member member = md.select(id, password);
            if (member == null) {
                req.setAttribute("loginError","잘못된 아이디입니다");
                req.getRequestDispatcher("/home/login.jsp").forward(req, resp);
                return;
            }

            session.setAttribute("id",member.getId());
            session.setAttribute("name",member.getName());
            session.setAttribute("email",member.getEmail());
            resp.sendRedirect(req.getContextPath() + "/");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
