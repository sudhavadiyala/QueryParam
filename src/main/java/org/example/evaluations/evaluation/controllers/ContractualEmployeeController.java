package org.example.evaluations.evaluation.controllers;

import java.util.Collections;
import java.util.List;

import org.example.evaluations.evaluation.models.Permission;
import org.example.evaluations.evaluation.services.IEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contractualEmployee")
public class ContractualEmployeeController {

    @Autowired
    private IEmployeeService employeeService;

    //Implement APIs here...
    @GetMapping("/isOnboarded/email/{email}")
    public ResponseEntity<Boolean> isOnBoarded(@PathVariable String email, @RequestParam(required = false, name= "empId" ) Long id) {
        Boolean res = employeeService.isOnboarded(id, email);
        if (res == null) {
            return ResponseEntity.badRequest().body(false);
        } else {
            return ResponseEntity.ok(res);
        }
    }

    @GetMapping("/permissions")
    public ResponseEntity<List<Permission>> getPermission(@RequestParam(required = false) List<String> roles) {
        
        if (roles == null) {
            return ResponseEntity.badRequest().body(Collections.emptyList()); // Or return ok with empty list if that's the intended behavior
        }
        
        List<Permission> list = employeeService.getPermissionsBasedOnRoles(roles);
        return ResponseEntity.ok(list);
    }

    @GetMapping
    public ResponseEntity<Boolean> get(@RequestParam(required = false) String email, @RequestParam(required = false) String password, @RequestParam(required = false) String name) {
        Boolean isId = employeeService.isIdentityProvided(email, password, name);
        return ResponseEntity.ok().body(isId);
    }


}