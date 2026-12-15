package com.example.contractors;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contractors")
public class ContractorController {

	private final ContractorService service;

	public ContractorController(ContractorService service) {
		this.service = service;
	}

	@GetMapping
	public List<Contractor> search(
			@RequestParam @NotBlank @Size(max = 50) @Pattern(regexp = "^[\\p{L} -]+$") String category) {
		return service.search(category);
	}

}
