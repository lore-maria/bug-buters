package br.ifpb.edu.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.ifpb.edu.entity.Empregado;
import br.ifpb.edu.repository.EmpregadoRepository;

import java.util.List;

@Service
public class EmpregadoService {

    @Autowired
    private EmpregadoRepository repository;

    public void save(Empregado empregado) {
        repository.save(empregado);
    }

    public List<Empregado> listAll() {
        return repository.findAll();
    }

    public Empregado getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}
