package com.example.contractors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContractorServiceTests {

	private ContractorRepository repository;

	private ContractorService service;

	@BeforeEach
	void setUp() {
		repository = mock(ContractorRepository.class);
		service = new ContractorService(repository);
	}

	@Test
	void searchReturnsContractorsFromRepository() {
		List<Contractor> plumbers = List.of(
				new Contractor(1L, "Plomberie Tremblay", "plumbing", "Montreal"),
				new Contractor(3L, "Rive-Sud Plumbing", "plumbing", "Longueuil"));
		when(repository.findByCategory("plumbing")).thenReturn(plumbers);

		assertThat(service.search("plumbing")).isEqualTo(plumbers);
	}

	@Test
	void searchPassesCategoryToRepositoryUnchanged() {
		when(repository.findByCategory("Plumbing")).thenReturn(List.of());

		service.search("Plumbing");

		verify(repository).findByCategory("Plumbing");
		verifyNoMoreInteractions(repository);
	}

	@Test
	void searchTrimsCategoryBeforeQueryingRepository() {
		List<Contractor> plumbers = List.of(
				new Contractor(1L, "Plomberie Tremblay", "plumbing", "Montreal"),
				new Contractor(3L, "Rive-Sud Plumbing", "plumbing", "Longueuil"));
		when(repository.findByCategory("plumbing")).thenReturn(plumbers);

		assertThat(service.search("  plumbing  ")).isEqualTo(plumbers);
		verify(repository).findByCategory("plumbing");
	}

	@Test
	void searchReturnsEmptyListWhenRepositoryFindsNothing() {
		when(repository.findByCategory("roofing")).thenReturn(List.of());

		assertThat(service.search("roofing")).isEmpty();
	}

}
