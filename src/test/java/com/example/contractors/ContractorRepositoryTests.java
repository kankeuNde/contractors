package com.example.contractors;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ContractorRepositoryTests {

	@Autowired
	ContractorRepository repository;

	@Test
	void findByCategoryReturnsMatchingContractorsInIdOrder() {
		List<Contractor> result = repository.findByCategory("plumbing");

		assertThat(result).extracting(Contractor::name)
				.containsExactly("Plomberie Tremblay", "Rive-Sud Plumbing");
		assertThat(result).extracting(Contractor::category)
				.containsOnly("plumbing");
	}

	@Test
	void findByCategoryIsCaseInsensitive() {
		assertThat(repository.findByCategory("PLUMBING")).hasSize(2);
	}

	@Test
	void findByCategoryReturnsEmptyListForUnknownCategory() {
		assertThat(repository.findByCategory("roofing")).isEmpty();
	}

}
