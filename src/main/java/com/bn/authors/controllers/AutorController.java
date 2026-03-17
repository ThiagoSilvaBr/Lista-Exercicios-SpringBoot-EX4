package com.bn.authors.controllers;

import com.bn.authors.models.AutorModel;
import com.bn.authors.services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @GetMapping
    public ResponseEntity<List<AutorModel>> findAll(){
        List<AutorModel> request = autorService.findall();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<AutorModel>> procurarPorID(@PathVariable Long id){
        Optional<AutorModel> request = autorService.procurarPorId(id);
        return ResponseEntity.ok().body(request);
    }

    @PostMapping
    public ResponseEntity<AutorModel> cadastrarAutor(@RequestBody AutorModel autorModel){
        AutorModel request = autorService.criarAutor(autorModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").
                buildAndExpand(request.getId()).toUri();

        return ResponseEntity.created(uri).body(request);
    }

    /*
    @PutMapping("/{id}")
    public ResponseEntity<AutorModel> atualizarAutor(@PathVariable Long id, @RequestBody AutorModel autorModel){
        AutorModel request = autorService.atualizarAutor(id, autorModel);
        return ResponseEntity.status(201).body(request);
    }
     */

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarAutor(@PathVariable Long id){
        autorService.deletarPorID(id);
        return ResponseEntity.noContent().build();
    }
}
