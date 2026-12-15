package com.example.contractors;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ContractorService {

	private final ContractorRepository repository;

	public ContractorService(ContractorRepository repository) {
		this.repository = repository;
	}

	public List<Contractor> search(String category) {
		return repository.findByCategory(category == null ? null : category.trim());
	}

}
