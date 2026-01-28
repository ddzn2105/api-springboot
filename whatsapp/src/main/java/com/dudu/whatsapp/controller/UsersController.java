package com.dudu.whatsapp.controller;

import com.dudu.whatsapp.model.User;
import com.dudu.whatsapp.service.impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
public class UsersController {
    @Autowired
    UserServiceImpl userService;

    @GetMapping
    public ResponseEntity<Iterable<User>> buscarTodos(){
        return ResponseEntity.ok(userService.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(userService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<User> inserir(@RequestBody User user){
        userService.inserir(user);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> atualizar(@PathVariable Long id, @RequestBody User user){
        userService.atualizar(id, user);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<User> deletar(@PathVariable Long id){
        userService.deletar(id);
        return ResponseEntity.ok().build();
    }

}
