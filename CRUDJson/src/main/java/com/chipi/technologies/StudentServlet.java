package com.chipi.technologies;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class StudentServlet extends HttpServlet {

    private static final List<Student> students =
            new ArrayList<>();

    private final ObjectMapper objectMapper =
            new ObjectMapper();

    @Override
    public void init() {

        students.add(new Student(
                101,
                "Sumit Kumar",
                "sumitkumar@gmail.com",
                "Bangalore"));

        students.add(new Student(
                102,
                "Rahul",
                "rahul@gmail.com",
                "Delhi"));

        students.add(new Student(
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

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String id = req.getParameter("id");

        if (id == null) {

            objectMapper.writeValue(
                    resp.getOutputStream(),
                    students);

            return;
        }

        int studentId =
                Integer.parseInt(id);

        for (Student student : students) {

            if (student.getId() == studentId) {

                objectMapper.writeValue(
                        resp.getOutputStream(),
                        student);

                return;
            }
        }

        resp.setStatus(
                HttpServletResponse.SC_NOT_FOUND);

        objectMapper.writeValue(
                resp.getOutputStream(),
                new ApiResponse(
                        false,
                        "Student Not Found"));
    }

    @Override
    protected void doPost(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        Student student =
                objectMapper.readValue(
                        req.getInputStream(),
                        Student.class);

        students.add(student);

        resp.setContentType("application/json");
        resp.setStatus(HttpServletResponse.SC_CREATED);

        objectMapper.writeValue(
                resp.getOutputStream(),
                new ApiResponse(
                        true,
                        "Student Added Successfully"));
    }

    @Override
    protected void doPut(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        Student updatedStudent =
                objectMapper.readValue(
                        req.getInputStream(),
                        Student.class);

        for (Student student : students) {

            if (student.getId() ==
                    updatedStudent.getId()) {

                student.setName(
                        updatedStudent.getName());

                student.setEmail(
                        updatedStudent.getEmail());

                student.setCity(
                        updatedStudent.getCity());
                resp.setStatus(HttpServletResponse.SC_NO_CONTENT);

                objectMapper.writeValue(
                        resp.getOutputStream(),
                        new ApiResponse(
                                true,
                                "Student Replaced Successfully"));

                return;
            }
        }

        resp.setStatus(
                HttpServletResponse.SC_NOT_FOUND);

        objectMapper.writeValue(
                resp.getOutputStream(),
                new ApiResponse(
                        false,
                        "Student Not Found"));
    }

    @Override
    protected void doPatch(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        Student patchStudent =
                objectMapper.readValue(
                        req.getInputStream(),
                        Student.class);

        for (Student student : students) {

            if (student.getId() ==
                    patchStudent.getId()) {

                if (patchStudent.getName() != null)
                    student.setName(
                            patchStudent.getName());

                if (patchStudent.getEmail() != null)
                    student.setEmail(
                            patchStudent.getEmail());

                if (patchStudent.getCity() != null)
                    student.setCity(
                            patchStudent.getCity());

                resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
                objectMapper.writeValue(
                        resp.getOutputStream(),
                        new ApiResponse(
                                true,
                                "Student Updated Successfully"));

                return;
            }
        }

        resp.setStatus(
                HttpServletResponse.SC_NOT_FOUND);

        objectMapper.writeValue(
                resp.getOutputStream(),
                new ApiResponse(
                        false,
                        "Student Not Found"));
    }

    @Override
    protected void doDelete(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        req.getParameter("id"));

        boolean removed =
                students.removeIf(
                        student ->
                                student.getId() == id);

        resp.setContentType("application/json");

        if (removed) {

            resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
            objectMapper.writeValue(
                    resp.getOutputStream(),
                    new ApiResponse(
                            true,
                            "Student Deleted Successfully"));
        }
        else {

            resp.setStatus(
                    HttpServletResponse.SC_NOT_FOUND);

            objectMapper.writeValue(
                    resp.getOutputStream(),
                    new ApiResponse(
                            false,
                            "Student Not Found"));
        }
    }
}