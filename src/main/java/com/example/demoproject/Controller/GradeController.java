package com.example.demoproject.Controller;


import com.example.demoproject.Model.Grade;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class GradeController {
    @RequestMapping("/Grade")
    public List<Grade>retrieveAllGrade(){
        return Arrays.asList(
                new Grade("IT1002","IT1170",75),
                new Grade("IT1002","IT1170",75)


        );
    }



}
