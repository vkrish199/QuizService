package com.varun.QuizService.controllers;

import com.varun.QuizService.dtos.QuizDto;
import com.varun.QuizService.models.QuestionWrapper;
import com.varun.QuizService.models.Response;
import com.varun.QuizService.services.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> addQuiz(@RequestBody QuizDto quizDto) {
        return quizService.addQuiz(quizDto.getCategory(),
                quizDto.getNumQ(),
                quizDto.getTitle());
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable int id) {

        return quizService.getQuizQuestions(id);

    }

    @PostMapping("submit/{id}")
    public ResponseEntity<String> submitQuiz(@PathVariable int id,
                                              @RequestBody List<Response> responses) {
        return quizService.calcResult(id, responses);
    }

}
