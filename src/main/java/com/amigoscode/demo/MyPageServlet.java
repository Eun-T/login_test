package com.amigoscode.demo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/home/mypage")
public class MyPageServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || (String) session.getAttribute("id") == null) {
            //req.setAttribute("loginError","회원가입 필수");
            resp.sendRedirect(req.getContextPath()+"/home/login");
            return;
        }


        req.getRequestDispatcher("/home/mypage.jsp").forward(req,resp);
    }
}
