package br.edu.ifpb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import br.edu.ifpb.entity.Aluno;
import br.edu.ifpb.service.AlunoService;

@Controller
@RequestMapping("/aluno") 
public class AlunoController {

	@Autowired
	protected AlunoService alunoService;
	
	@PostMapping("/save")
	@ResponseBody
	public String saveAluno(@ModelAttribute Aluno aluno) {
		alunoService.save(aluno);
		
		return "Salvo com sucesso";
	}
	
	@GetMapping("/teste")
	@ResponseBody
	public String teste() {
		
		return "Teste com sucesso";
	}
}
