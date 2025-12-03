package com.example.midterm.Api;


import com.example.midterm.Dto.DepartmentDto;
import com.example.midterm.Service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/department")
public class DepartmentApi {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/all")
    public ResponseEntity<?> getAll(){

        return new ResponseEntity<>(departmentService.getAll(), HttpStatus.OK);
    }
    @GetMapping("/find/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id")Long id){
        return new ResponseEntity<>(departmentService.getById(id),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addDepartment(@RequestBody DepartmentDto departmentDto){
        departmentService.addDepartment(departmentDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateDepartment(@PathVariable(name = "id")Long id,
                                              @RequestBody DepartmentDto departmentDto){
        departmentService.updateDepartment(id,departmentDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
