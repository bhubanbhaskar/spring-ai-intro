package com.bhuban.springaiintro.controllers;

import com.bhuban.springaiintro.model.Answer;
import com.bhuban.springaiintro.model.GetCapitalRequest;
import com.bhuban.springaiintro.model.GetCapitalResponse;
import com.bhuban.springaiintro.model.Question;
import com.bhuban.springaiintro.services.OpenAIServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class OpenAIController {

    private final OpenAIServices openAIServices;

    @PostMapping("/capitalWithInfo")
    public Answer getCapitalWithInfo(@RequestBody GetCapitalRequest getCapitalRequest){
        return openAIServices.getCapitalWithInfo(getCapitalRequest);
    }

    @PostMapping("/capital")
    public GetCapitalResponse getCapital(@RequestBody GetCapitalRequest getCapitalRequest){
        return openAIServices.getCapital(getCapitalRequest);
    }

    @PostMapping("/ask")
    public Answer ask(@RequestBody Question question) {
        return openAIServices.getAnswer(question);
    }
}
