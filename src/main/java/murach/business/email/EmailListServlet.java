package murach.business.email;

import java.io.IOException;
import java.time.Year;                       // lấy năm hiện tại
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import murach.business.User;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) action = "join";

        String url = "/index.jsp";          // mặc định quay lại trang đầu

        if ("add".equals(action)) {
            // Lấy dữ liệu form
            String firstName = request.getParameter("firstName");
            String lastName  = request.getParameter("lastName");
            String email     = request.getParameter("email");

            // Gói vào User và đính vào request
            User user = new User(firstName, lastName, email);
            request.setAttribute("user", user);

            // >>> CHỈ set năm khi bấm Join Now (action=add)
            int currentYear = Year.now().getValue();
            request.setAttribute("currentYear", currentYear);

            url = "/thanks.jsp";            // sang trang cảm ơn
        }
        // nếu action=join thì giữ url=/index.jsp và KHÔNG set currentYear

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        // GET mở trang đầu, không set currentYear
        getServletContext().getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
