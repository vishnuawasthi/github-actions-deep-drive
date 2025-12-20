package com.app.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.AuthorDetail;

import lombok.extern.log4j.Log4j2;

@Log4j2
@RestController
public class GreetingController {

	@GetMapping("/greet-me/{name}")
	public ResponseEntity<String> greetMe(@PathVariable String name) {
		String body = "Good Morning %s".formatted(name);
		ResponseEntity<String> httpResponse = new ResponseEntity<String>(body, HttpStatus.OK);
		return httpResponse;
	}

	@GetMapping("/authors")
	public ResponseEntity<List<AuthorDetail>> authors() {
		log.info("Received GET request to authors()");
		List<AuthorDetail> authors = new ArrayList<>();
		AuthorDetail author = new AuthorDetail(100L, "Vishnu", "Awasthi", "vishnuawasthi121@gmail.com");
		authors.add(author);

		ResponseEntity<List<AuthorDetail>> httpResponse = new ResponseEntity<List<AuthorDetail>>(authors,
				HttpStatus.OK);
		return httpResponse;
	}
}
