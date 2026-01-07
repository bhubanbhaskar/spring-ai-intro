package com.bhuban.springaiintro.services.impl;

import com.bhuban.springaiintro.model.Answer;
import com.bhuban.springaiintro.model.GetCapitalRequest;
import com.bhuban.springaiintro.model.GetCapitalResponse;
import com.bhuban.springaiintro.model.Question;
import com.bhuban.springaiintro.services.OpenAIServices;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class OpenServiceImpl implements OpenAIServices {

    private final ChatModel chatModel;

    @Value("classpath:templates/get-capital-prompt.st")
   private Resource getCapitalPrompt;

    @Value("classpath:templates/get-capital-with-info.st")
    private Resource getCapitalPromptWithInfo;

    private final ObjectMapper objectMapper;

    @Override
    public GetCapitalResponse getCapital(GetCapitalRequest getCapitalRequest) {
        BeanOutputConverter<GetCapitalResponse> converter = new BeanOutputConverter<>(GetCapitalResponse.class);
        String format = converter.getFormat();
        System.out.println("format \n" + format);
        PromptTemplate promptTemplate = new PromptTemplate(getCapitalPrompt);
        Prompt prompt = promptTemplate.create(Map.of
                ("stateOrCountry", getCapitalRequest.stateOrCountry(),
                        "format", format));
        ChatResponse chatResponse = chatModel.call(prompt);
        System.out.println(chatResponse
                .getResult().getOutput().getText());
        return converter.convert(Objects.requireNonNull(chatResponse
                .getResult().getOutput().getText()));
    }

    @Override
    public Answer getCapitalWithInfo(GetCapitalRequest getCapitalRequest) {
        PromptTemplate promptTemplate = new PromptTemplate(getCapitalPromptWithInfo);
        Prompt prompt = promptTemplate.create(Map.of("stateOrCountry", getCapitalRequest.stateOrCountry()));
        ChatResponse chatResponse = chatModel.call(prompt);
        return new Answer(chatResponse.getResult().getOutput().getText());
    }

    @Override
    public Answer getAnswer(Question question) {
        return new Answer(generateAnswer(question.question()));
    }



    @Override
    public String getAnswer(String question) {
        return generateAnswer(question);
    }

    private String generateAnswer(String question) {
        if (question == null || question.isBlank()) {
            throw new IllegalArgumentException("Question must not be empty");
        }

        PromptTemplate promptTemplate = new PromptTemplate(question);
        Prompt prompt = promptTemplate.create();
        ChatResponse response = chatModel.call(prompt);
        return response.getResult().getOutput().getText();
    }
}
