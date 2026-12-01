package com.game;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet(value="/hello", loadOnStartup=1)
public class HelloServlet extends HttpServlet {
    @Override public void init() { log("HELLO init"); }
    @Override public void service(ServletRequest req, ServletResponse res)
            throws ServletException, IOException {
        log("HELLO service " + ((HttpServletRequest)req).getRequestURI());
        super.service(req,res);
    }
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res)
            throws IOException {
        req.setCharacterEncoding("UTF-8");
        res.setContentType("text/plain;charset=UTF-8");
        String name=req.getParameter("name");
        if(name==null || name.trim().isEmpty())name="同学";
        res.getWriter().println("你好，"+name+"！");
        res.getWriter().println("服务器时间："+LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        res.getWriter().println("JavaEE8 / javax.servlet / Tomcat9");
    }
    @Override public void destroy() { log("HELLO destroy"); }
}
