//StudentServlet.java

package com.chipi.technologies;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class StudentServlet extends HttpServlet {

    private static final List<Student> students =
            new ArrayList<>();

    @Override
    public void init() {

        students.add(
                new Student(
                        101,
                        "Amit Kumar",
                        "amitkumar@gmail.com",
                        "Bangalore"));

        students.add(
                new Student(
                        102,
                        "Rahul",
                        "rahul@gmail.com",
                        "Delhi"));

        students.add(
                new Student(
                        103,
                        "Priya",
                        "priya@gmail.com",
                        "Mumbai"));

        System.out.println("StudentServlet Initialized");
    }

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/plain");

        PrintWriter out = resp.getWriter();

        String id =
                req.getParameter("id");

        if(id == null) {

            out.println("===== ALL STUDENTS =====");

            for(Student student : students) {

                out.println(student);
            }
        }
        else {

            int studentId =
                    Integer.parseInt(id);

            for(Student student : students) {

                if(student.getId() == studentId) {

                    out.println(student);
                    return;
                }
            }

            out.println("Student Not Found");
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        req.getParameter("id"));

        String name =
                req.getParameter("name");

        String email =
                req.getParameter("email");

        String city =
                req.getParameter("city");

        Student student =
                new Student(
                        id,
                        name,
                        email,
                        city);

        students.add(student);

        resp.getWriter()
                .println("Student Added Successfully");
    }

    @Override
    protected void doPut(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        req.getParameter("id"));

        for(Student student : students) {

            if(student.getId() == id) {

                student.setName(
                        req.getParameter("name"));

                student.setEmail(
                        req.getParameter("email"));

                student.setCity(
                        req.getParameter("city"));

                resp.getWriter()
                        .println("Student Replaced Successfully");

                return;
            }
        }

        resp.getWriter()
                .println("Student Not Found");
    }

    @Override
    protected void doPatch(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        req.getParameter("id"));

        String city =
                req.getParameter("city");

        for(Student student : students) {

            if(student.getId() == id) {

                student.setCity(city);

                resp.getWriter()
                        .println("Student City Updated");

                return;
            }
        }

        resp.getWriter()
                .println("Student Not Found");
    }

    @Override
    protected void doDelete(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        req.getParameter("id"));

        students.removeIf(
                student ->
                        student.getId() == id);

        resp.getWriter()
                .println("Student Deleted Successfully");
    }
}