package com.crio.xlido.commands;

import java.util.List;
import com.crio.xlido.entities.Question;
import com.crio.xlido.services.QuestionService;

public class AddQuestionCommand implements ICommand {

    private final QuestionService questionService;

    public AddQuestionCommand(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        try{
            String content = tokens.get(1);
            Long organizerId = Long.parseLong(tokens.get(2));
            Long eventId = Long.parseLong(tokens.get(3));
            Question question = questionService.addQuestion(content, organizerId, eventId);
            System.out.println("Question ID: " + question.getId());
        }catch(RuntimeException e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }
    
}
