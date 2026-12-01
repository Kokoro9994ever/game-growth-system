package com.game;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/health")
public class HealthServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req,HttpServletResponse res)
            throws IOException {
        res.setContentType("application/json;charset=UTF-8");
        try(Connection c=Db.open(); PreparedStatement s=c.prepareStatement("SELECT 1");
                ResultSet rs=s.executeQuery()) {
            if(!rs.next())throw new SQLException("Empty health response");
            res.getWriter().print("{\"status\":\"UP\",\"database\":\"UP\"}");
        }catch(SQLException e) {
            res.setStatus(503);
            res.getWriter().print("{\"status\":\"DOWN\",\"database\":\"DOWN\"}");
            log("Health database failure",e);
        }
    }
}
