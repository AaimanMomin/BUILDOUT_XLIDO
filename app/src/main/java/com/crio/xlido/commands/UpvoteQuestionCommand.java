package com.crio.xlido.commands;

import com.crio.xlido.services.QuestionService;
import java.util.List;

public class UpvoteQuestionCommand implements ICommand {

    private final QuestionService questionService;

    public UpvoteQuestionCommand(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public void invoke(List<String> tokens) {
        try {
            Long questionId = Long.parseLong(tokens.get(1));
            Long organizerId = Long.parseLong(tokens.get(2));
            String result = questionService.upvoteQuestion(questionId, organizerId);
            System.out.println(result);
        } catch (RuntimeException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
