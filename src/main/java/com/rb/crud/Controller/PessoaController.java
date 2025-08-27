package com.rb.crud.Controller;

import com.rb.crud.Model.PessoaModel;
import com.rb.crud.Repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/add")
@RestController
public class PessoaController {

    @Autowired
    private PessoaRepository pessoaRepository;

    @GetMapping
    public List<PessoaModel> findAll(){
        return pessoaRepository.findAll();
    }

    @PostMapping
    public PessoaModel save(@RequestBody PessoaModel pessoaModel){
        return pessoaRepository.save(pessoaModel);
    }
}
