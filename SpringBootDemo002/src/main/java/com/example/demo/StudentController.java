package com.example.demo;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    ArrayList<Student> students = new ArrayList<Student>();

    public StudentController() {
        students.add(new Student(1, "Ravi", 9876543210L, "Java"));
        students.add(new Student(2, "Anu", 9123456789L, "Python"));
        students.add(new Student(3, "Kiran", 9988776655L, "Spring Boot"));
    }

    @GetMapping("/allStudents")
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    @PostMapping("/addStudent")
    public String addStudent(@RequestBody Student student) {
        students.add(student);
        return "Student added successfully";
    }

    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                return "Student with ID " + id + " deleted successfully";
            }
        }
        return "Student with ID " + id + " not found";
    }

    @DeleteMapping("/student")
    public String deleteAllStudents() {
        if (students.isEmpty()) {
            return "No students to delete";
        }
        students.clear();
        return "All students deleted successfully";
    }

    @PutMapping("/student/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(updatedStudent.getName());
                s.setPhone(updatedStudent.getPhone());
                s.setCourse(updatedStudent.getCourse());
                return "Student with ID " + id + " updated successfully";
            }
        }
        return "Student with ID " + id + " not found";
    }
    
    @GetMapping("/students/course/{course}")
    public ArrayList<Student> getStudentsByCourse(@PathVariable String course) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getCourse().equalsIgnoreCase(course)) {
                result.add(s);
            }
        }
        return result;
    }

    @GetMapping("/student/name/{name}")
    public Student getStudentByName(@PathVariable String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    @GetMapping("/students/count")
    public int getStudentCount() {
        return students.size();
    }

    @GetMapping("/student/exists/{id}")
    public boolean isStudentExists(@PathVariable int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return true;
            }
        }
        return false;
    }

    @PutMapping("/student/{id}/course/{course}")
    public String updateStudentCourse(@PathVariable int id, @PathVariable String course) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setCourse(course);
                return "Course updated successfully for student ID " + id;
            }
        }
        return "Student with ID " + id + " not found";
    }

}

