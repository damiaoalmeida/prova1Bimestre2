package br.edu.ifpb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.entity.Aluno;
import br.edu.ifpb.repository.AlunoRepository;

@Service
public class AlunoService {

	@Autowired
	protected AlunoRepository alunoRepository;
	
	public Aluno save(Aluno a) {
		return alunoRepository.save(a);
	}
	
	public List<Aluno> list(){
		return alunoRepository.findAll();
	}
	
	public Aluno findById(Long id) {
		return alunoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
	}
	
	public void deleteById(Long Id) {
		if(!alunoRepository.existsById(Id)) {
			throw new RuntimeException("Aluno não encontrado");
		}
		alunoRepository.deleteById(Id);
	}
}
