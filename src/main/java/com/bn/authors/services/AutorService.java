package com.bn.authors.services;

import com.bn.authors.models.AutorModel;
import com.bn.authors.repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    public List<AutorModel> findall(){
        return autorRepository.findAll();
    }

    public Optional<AutorModel> procurarPorId(Long id){
        return autorRepository.findById(id);
    }

    public AutorModel criarAutor(AutorModel autorModel){
        return autorRepository.save(autorModel);
    }

    /*
    public AutorModel atualizarAutor(Long id, AutorModel autorModel){
        AutorModel autor = autorRepository.findById(id).get();
        autor.setNome(autorModel.getNome());

        return autorRepository.save(autor);
    }
     */


    public void deletarPorID(Long id){
        autorRepository.deleteById(id);
    }
}
