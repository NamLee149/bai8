package murach.email;

import java.io.*;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.http.*;
import murach.business.User;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        String url = "/index.jsp";
        
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        if (action.equals("join")) {
            url = "/index.jsp";
        } 
        else if (action.equals("add")) {
            String email = request.getParameter("email");
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");


            // Tạo đối tượng User
            User user = new User(email, firstName, lastName);

            
            if (firstName == null || lastName == null || email == null ||
                firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
                
                url = "/index.jsp";
            } 
            else {

                url = "/thanks.jsp";

                // Lấy hoặc tạo danh sách user trong session
                HttpSession session = request.getSession();
                @SuppressWarnings("unchecked")
                ArrayList<User> userList = (ArrayList<User>) 
                session.getAttribute("userList");
                if (userList == null) {
                    userList = new ArrayList<>();
                }
                userList.add(user);
                session.setAttribute("userList", userList);

                // Lưu user hiện tại và ngày giờ hiện tại
                request.setAttribute("user", user);
                request.setAttribute("now", new java.util.Date());
            }

        }
        
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }
    
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }    
}