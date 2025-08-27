package com.varun.QuizService.services;

import com.varun.QuizService.daos.QuizDao;
import com.varun.QuizService.feign.QuizInterface;
import com.varun.QuizService.models.QuestionWrapper;
import com.varun.QuizService.models.Quiz;
import com.varun.QuizService.models.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizDao quizDao;

    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> addQuiz(String category,
                                          int numQ,
                                          String title) {

        //call generate URL of question service - use RestTemplate
        //Alternatively we can also use Feign instead of RestTemplate
        //we need to call GET http://localhost:8080/question/generate
        //this is where we use eureka and openfeign
        //we basically need this service to talk to QuestionService and vice versa

        try {
            List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numQ).getBody();

            Quiz quiz = new Quiz();

            quiz.setTitle(title);
            quiz.setQuestionIds(questions);

            quizDao.save(quiz);
            return new ResponseEntity<>("Successfully created quiz", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to create quiz", HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {

        try {
            Quiz quiz = quizDao.findById(id).get();
            List<QuestionWrapper> questionWrappers = quizInterface.getQuestionsFromId(
                    quiz.getQuestionIds()).getBody();
            return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);
        }


    }

    public ResponseEntity<String> calcResult(int id, List<Response> responses) {

        try {

            String result = quizInterface.getScore(responses).getBody();

            return new ResponseEntity<>(result,
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Unable to calculate score", HttpStatus.BAD_REQUEST);
        }
    }
}
