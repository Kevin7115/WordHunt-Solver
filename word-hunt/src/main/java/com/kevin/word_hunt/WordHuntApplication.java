package com.kevin.word_hunt;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@SpringBootApplication
@RestController
public class WordHuntApplication {

	public static void main(String[] args) {
		SpringApplication.run(WordHuntApplication.class, args);
		System.out.println("Hello");
	}

	@GetMapping
	public String getMethodName() {
		return "This is a cool test of Spring Boot Api";
	}

	@GetMapping("/test")
	public String test(@RequestParam("name") String userName) {
		return "This is a cool test of Spring Boot Api for " + userName;
	}

	@GetMapping("/solve")
	public List<String> solveBoard(@RequestParam("board") String letters) {
		PrefixTree prefix_lib = new PrefixTree("");
		prefix_lib = prefix_lib.load("data/prefix_dictionary.json");
		Dictionary dict = new Dictionary("data/words_dictionary.json");
		Board board = new Board(letters, 4);

		Solver solver = new Solver(board, dict, prefix_lib);
		List<String> solution = solver.fullDfs();
		solution = (new Sorter()).mergeSort(solution);

		for(String word : solution){
			System.out.println(word + " " + word.length());
		}

		System.out.println(solution.size());
		return solution;
	}

}
