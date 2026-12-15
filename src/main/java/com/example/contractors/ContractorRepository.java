package com.example.contractors;

import java.util.List;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class ContractorRepository {

	private final JdbcClient jdbc;

	public ContractorRepository(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	public List<Contractor> findAll() {
		return jdbc.sql("SELECT id, name, category, city FROM contractor ORDER BY id")
				.query(Contractor.class)
				.list();
	}

	public List<Contractor> findByCategory(String category) {
		return jdbc.sql("SELECT id, name, category, city FROM contractor WHERE LOWER(category) = LOWER(:category) ORDER BY id")
				.param("category", category)
				.query(Contractor.class)
				.list();
	}

}
