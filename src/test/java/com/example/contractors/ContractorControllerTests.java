package com.example.contractors;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ContractorController.class)
class ContractorControllerTests {

	@Autowired
	MockMvc mvc;

	@MockitoBean
	ContractorService service;

	@Test
	void returnsContractorsForValidCategory() throws Exception {
		when(service.search("plumbing")).thenReturn(List.of(
				new Contractor(1L, "Plomberie Tremblay", "plumbing", "Montreal"),
				new Contractor(3L, "Rive-Sud Plumbing", "plumbing", "Longueuil")));

		mvc.perform(get("/contractors").param("category", "plumbing"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)))
				.andExpect(jsonPath("$[0].name").value("Plomberie Tremblay"))
				.andExpect(jsonPath("$[1].name").value("Rive-Sud Plumbing"));
	}

	@Test
	void acceptsAccentedLettersSpacesAndHyphens() throws Exception {
		when(service.search("rénovation sous-sol")).thenReturn(List.of());

		mvc.perform(get("/contractors").param("category", "rénovation sous-sol"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(0)));
	}

	@Test
	void missingCategoryIsBadRequest() throws Exception {
		mvc.perform(get("/contractors"))
				.andExpect(status().isBadRequest());

		verify(service, never()).search(anyString());
	}

	@ParameterizedTest
	@ValueSource(strings = { "", "   ", "plumb1ng", "plumbing!", "plumbing'; DROP TABLE contractor;--" })
	void invalidCategoryIsBadRequest(String category) throws Exception {
		mvc.perform(get("/contractors").param("category", category))
				.andExpect(status().isBadRequest());

		verify(service, never()).search(anyString());
	}

	@Test
	void categoryLongerThan50CharactersIsBadRequest() throws Exception {
		mvc.perform(get("/contractors").param("category", "a".repeat(51)))
				.andExpect(status().isBadRequest());

		verify(service, never()).search(anyString());
	}

	@Test
	void categoryOf50CharactersIsAccepted() throws Exception {
		String category = "a".repeat(50);
		when(service.search(category)).thenReturn(List.of());

		mvc.perform(get("/contractors").param("category", category))
				.andExpect(status().isOk());
	}

}
