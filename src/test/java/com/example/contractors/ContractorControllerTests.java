package com.example.contractors;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ContractorControllerTests {

	@Autowired
	MockMvc mvc;

	@Test
	void filtersByCategory() throws Exception {
		mvc.perform(get("/contractors").param("category", "plumbing"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)))
				.andExpect(jsonPath("$[*].name", containsInAnyOrder("Plomberie Tremblay", "Rive-Sud Plumbing")))
				.andExpect(jsonPath("$[*].category", containsInAnyOrder("plumbing", "plumbing")));
	}

	@Test
	void categoryMatchIsCaseInsensitive() throws Exception {
		mvc.perform(get("/contractors").param("category", "Plumbing"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)));
	}

	@Test
	void unknownCategoryReturnsEmptyList() throws Exception {
		mvc.perform(get("/contractors").param("category", "roofing"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(0)));
	}

	@Test
	void noCategoryReturnsAll() throws Exception {
		mvc.perform(get("/contractors"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(3)));
	}

}
