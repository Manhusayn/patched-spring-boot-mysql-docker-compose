package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class SbBookRestAppApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void createsAndFetchesBook() throws Exception {
		mockMvc.perform(post("/add")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{
						  "bookId": 1,
						  "bookName": "Clean Code",
						  "author": "Robert C. Martin"
						}
						"""))
				.andExpect(status().isCreated())
				.andExpect(content().string("Book is stored in Database"));

		mockMvc.perform(get("/fetch"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].bookId").value(1))
				.andExpect(jsonPath("$[0].bookName").value("Clean Code"))
				.andExpect(jsonPath("$[0].author").value("Robert C. Martin"));
	}

	@Test
	void rejectsInvalidBookPayload() throws Exception {
		mockMvc.perform(post("/add")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{
						  "bookName": "",
						  "author": ""
						}
						"""))
				.andExpect(status().isBadRequest());
	}
}
