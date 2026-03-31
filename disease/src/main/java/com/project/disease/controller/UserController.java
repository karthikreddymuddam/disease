package com.project.disease.controller;

import com.project.disease.model.User;
import com.project.disease.repository.UserRepository;
import com.project.disease.service.AiSqlService;

import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AiSqlService aiSqlService;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {
        userRepository.save(user);
        return "User Registered Successfully";
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

        User existingUser = userRepository.findByEmail(user.getEmail());

        if(existingUser != null && existingUser.getPassword().equals(user.getPassword())){
            return "Login Successful";
        }

        return "Invalid Email or Password";
    }
    

    @PostMapping("/query")
    public String query(@RequestBody Map<String, String> body) 
    {
            String text = body.get("text");
            String email = body.get("email");
           
            String sql = aiSqlService.generateSql(text);
            


            return sql;
      
    }

    @GetMapping("/query")
public String queryGet(@RequestParam("text") String text) {
    // log.debug("Received GET query request: {}", text);
    
    String sql = aiSqlService.generateSql(text);
    
    return sql;
}
}

