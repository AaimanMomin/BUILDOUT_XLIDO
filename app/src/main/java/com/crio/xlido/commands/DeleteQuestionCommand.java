package com.crio.xlido.commands;

import java.util.List;
import com.crio.xlido.services.QuestionService;

public class DeleteQuestionCommand implements ICommand{
    private final QuestionService questionService;

    public DeleteQuestionCommand(QuestionService questionService) {
        this.questionService = questionService;
    }


    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        try{
            Long questionId = Long.parseLong(tokens.get(1));
            Long organizerId = Long.parseLong(tokens.get(2));
            String result = questionService.deleteQuestion(questionId, organizerId);
            System.out.println(result);
        }catch(RuntimeException e){
            System.out.println("ERROR: " + e.getMessage());
        }
        
    }
    
}
