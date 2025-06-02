package com.crio.xlido.commands;

import com.crio.xlido.services.QuestionService;
import java.util.List;

public class ReplyQuestionCommand implements ICommand {

    private final QuestionService questionService;

    public ReplyQuestionCommand(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public void invoke(List<String> tokens) {
        try {
            String replyContent = tokens.get(1);
            Long questionId = Long.parseLong(tokens.get(2));
            Long organizerId = Long.parseLong(tokens.get(3));

            String result = questionService.replyToQuestion(questionId, organizerId, replyContent);
            System.out.println(result);
        } catch (RuntimeException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
