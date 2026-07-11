package com.gourav.servlet;
import com.gourav.model.User;
import com.gourav.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {
    private final UserService userService = new UserService();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");
        if(idParam == null){
            response.setContentType("application/json");
            response.setStatus(200);

            List<User> fetchedUsers = userService.getAllUser();

            if(fetchedUsers.isEmpty()){
                response.getWriter().write("[]");
                return;
            }

            StringBuilder finalString = new StringBuilder("[");

            for(User user : fetchedUsers){
                String json = String.format("""
                        {
                            "id" : %d,
                            "name": "%s",
                            "email": "%s",
                            "mobile": %d
                        }
                        """,  user.getId(), user.getName(), user.getEmail(), user.getMobile());
                if(!fetchedUsers.getLast().equals(user)) json += ",";
                finalString.append(json);
            }

            finalString.append("]");
            response.getWriter().write(finalString.toString());
        }else{
            Integer id = Integer.parseInt(idParam);
            User fetchedUser = userService.getUser(id);

            if(fetchedUser != null){
                String json = String.format("""
                        {
                            "id" : %d,
                            "name": "%s",
                            "email": "%s",
                            "mobile": %d
                        }
                        """,  id, fetchedUser.getName(), fetchedUser.getEmail(), fetchedUser.getMobile());

                response.setStatus(200);
                response.setContentType("application/json");
                response.getWriter().write(json);
            }else{
                response.setStatus(404);
                response.setContentType("application/json");
                response.getWriter().write(
                        """
                         {
                            "message" : "User not found"
                         }
                         """
                );
            }
        }
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam =  request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobileParam = request.getParameter("mobile");

        if(idParam == null || name == null || email == null || mobileParam == null){
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                      {
                        "message" : "Some user's field are null"
                      }
                      """
            );
        }else{
            Integer id = Integer.parseInt(idParam);
            Long mobile = Long.parseLong(mobileParam);

            if(userService.getUser(id) != null){
                response.setStatus(400);
                response.setContentType("application/json");
                response.getWriter().write(
                        """
                        {
                        "message" : "User with given id already exists"
                        }
                        """
                );
                return;
            }

            User user = new User(email, id, mobile, name);
            userService.addUser(user);

            response.setStatus(201);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                    {
                    "message" : "User has been added to the database"
                    }
                    """
            );
        }
    }

    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer idParam = Integer.parseInt(request.getParameter("id"));

        if(userService.getUser(idParam) != null){
            userService.deleteUser(idParam);
            response.setStatus(200);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                     {
                        "message" : "User deleted successfully"
                     }
                     """
            );
        }else{
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                     {
                        "message" : "User not found"
                     }
                     """
            );
        }
    }

    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if(idParam == null || name == null || email == null || mobile == null){
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                      {
                        "message" : "Some user's field are null"
                      }
                      """
            );
            return;
        }

        User user = userService.getUser(Integer.parseInt(idParam));
        if(user == null){
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                     {
                        "message" : "User not found"
                     }
                     """
            );
            return;
        }

        user.setName(name);
        user.setEmail(email);
        user.setMobile(Long.parseLong(mobile));
        userService.addUser(user);

        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write(
                """
                 {
                    "message" : "User updated successfully"
                 }
                 """
        );
    }

    @Override
    public void doPatch(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if(idParam == null){
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                     {
                        "message" : "User id is mandatory"
                     }
                     """
            );
        }

        User user = userService.getUser(Integer.parseInt(idParam));
        if(user == null){
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                     {
                        "message" : "User not found"
                     }
                     """
            );
        }else{
            if(name != null)  user.setName(name);
            if(email != null) user.setEmail(email);
            if(mobile != null) user.setMobile(Long.parseLong(mobile));

            userService.addUser(user);
            response.setStatus(200);
            response.setContentType("application/json");
            response.getWriter().write(
                    """
                     {
                        "message" : "User patched successfully"
                     }
                     """
            );
        }
    }
}
