package com.example.studentapi.controller;

import com.example.studentapi.model.Student;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final Map<Integer, Student> students = new LinkedHashMap<>();

    // POST /api/students
    @PostMapping
    public ResponseEntity<?> addStudent(@Valid @RequestBody Student student) {
        if (students.containsKey(student.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Student with ID " + student.getId() + " already exists");
        }
        students.put(student.getId(), student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // GET /api/students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(new ArrayList<>(students.values()));
    }

    // GET /api/students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {
        Student s = students.get(id);
        if (s == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Student with ID " + id + " not found");
        }
        return ResponseEntity.ok(s);
    }

    // PUT /api/students/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id,
                                           @Valid @RequestBody Student updated) {
        if (!students.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Student with ID " + id + " not found");
        }
        updated.setId(id);              // keep the ID from the URL
        students.put(id, updated);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        if (students.remove(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Student with ID " + id + " not found");
        }
        return ResponseEntity.ok("Student with ID " + id + " deleted successfully");
    }
}