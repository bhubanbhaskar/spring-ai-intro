package com.bhuban.springaiintro.services;

import com.bhuban.springaiintro.model.Answer;
import com.bhuban.springaiintro.model.GetCapitalRequest;
import com.bhuban.springaiintro.model.GetCapitalResponse;
import com.bhuban.springaiintro.model.Question;

/*

 */
public interface OpenAIServices {
    String getAnswer(String Question);
    Answer getAnswer(Question Question);
    GetCapitalResponse getCapital(GetCapitalRequest getCapitalRequest);

    Answer getCapitalWithInfo(GetCapitalRequest getCapitalRequest);
}
