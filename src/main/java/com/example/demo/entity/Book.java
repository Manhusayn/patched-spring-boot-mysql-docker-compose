package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Book {
	@Id
	@NotNull(message = "bookId is required")
	private Integer bookId;

	@Column(nullable = false)
	@NotBlank(message = "bookName is required")
	private String bookName;

	@Column(nullable = false)
	@NotBlank(message = "author is required")
	private String author;
}
