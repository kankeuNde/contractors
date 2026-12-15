package com.example.contractors;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contractors")
public class ContractorController {

	private final ContractorRepository repository;

	public ContractorController(ContractorRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public List<Contractor> list(@RequestParam(required = false) String category) {
		if (category == null || category.isBlank()) {
			return repository.findAll();
		}
		return repository.findByCategory(category.trim());
	}

}
