package org.example.lab5_student.Controller;

import org.example.lab5_student.ApiResponce.ApiResponce;
import org.example.lab5_student.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Student> getStudents() {
        return students;
    }

    @PostMapping("/add")
    public ApiResponce addStudent(@RequestBody Student student){

        students.add(student);
        return new ApiResponce("Student added Successfully");
    }

    @PutMapping("/update/{id}")
    public ApiResponce updateStudent(@PathVariable String id , @RequestBody Student student){

        for (int i=0;i<students.size();i++){
            if (students.get(i).getID().equals(id)){
                student.setID(id);
                students.set(i , student);
                return new ApiResponce("Student updated successfully");
            }
        }
        return new ApiResponce("Student not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponce deleteStudent(@PathVariable String id){
        for (int i=0;i<students.size();i++){
            if (students.get(i).getID().equals(id)){
                students.remove(i);
                return new ApiResponce("Student deleted Successfully");
            }
        }
        return new ApiResponce("Student not found");
    }

    @GetMapping("/classify/{choice}")
    public ArrayList<Student> classification(@PathVariable int choice){

        ArrayList<Student> result = new ArrayList<>();

        switch (choice){
            case 1:
                for (int i=0;i<students.size();i++){
                    if (students.get(i).getGPA() >= 4.75) {
                        result.add(students.get(i));
                    }
                }
                break;
            case 2:
                for (int i=0;i<students.size();i++){
                    if (students.get(i).getGPA() < 4.75 && students.get(i).getGPA() >=4.25){
                        result.add(students.get(i));
                    }
                }
                break;
        }
        return result;
    }

    @GetMapping("/above-average")
    public ArrayList<Student> aboveAverage(){
        ArrayList<Student> result = new ArrayList<>();
        double sum=0;
        for (Student value : students) {
            sum += value.getGPA();
        }
        double average = sum/ students.size();
        for (Student student : students) {
            if (student.getGPA() > average) {
                result.add(student);
            }
        }
        return result;
    }


}
