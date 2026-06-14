package com.amigoscode.demo;

import dao.MemberDaoImpl;
import vo.Member;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/home/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.getRequestDispatcher("/home/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Member member = new Member();
        MemberDaoImpl md = new MemberDaoImpl();

        String id = req.getParameter("id");
        int password = Integer.parseInt(req.getParameter("password"));
        String name = req.getParameter("name");
        String email = req.getParameter("email");

        try {
            if (md.existsById(id) != null) {
                req.setAttribute("error", "중복된 아이디가 있습니다.");
                req.getRequestDispatcher("/home/register.jsp").forward(req,resp);
                return;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        member.setId(id);
        member.setPassword(password);
        member.setName(name);
        member.setEmail(email);

        try {
            int result = md.create(member);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        resp.sendRedirect(req.getContextPath() + "/");
    }
}
