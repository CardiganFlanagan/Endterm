package com.example.midterm.Api;


import com.example.midterm.Dto.SkillDto;
import com.example.midterm.Service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/skill")
public class SkillApi {
    @Autowired
    private SkillService skillService;

    @GetMapping("/all")
    public ResponseEntity<?> getAll(){


        return new ResponseEntity<>(skillService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id")Long id){
        return new ResponseEntity<>(skillService.getById(id),HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addSkill(@RequestBody SkillDto skillDto){
        skillService.addSkill(skillDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSkill(@PathVariable(name = "id")Long id,
                                        @RequestBody SkillDto skillDto){
        skillService.updateSkill(id,skillDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
