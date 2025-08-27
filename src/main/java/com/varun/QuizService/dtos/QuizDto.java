package com.varun.QuizService.dtos;

import lombok.Data;

@Data
public class QuizDto {
    String category;
    int numQ;
    String title;
}
