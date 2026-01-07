package com.bhuban.springaiintro.services.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.Prompt;


import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
class OpenServiceImplTest {

    @Mock
    private ChatModel chatModel;

    @InjectMocks
    private OpenServiceImpl openService;

    @Test
    void shouldReturnAnswerFromChatModel() {
        String question = "What is Spring AI?";
        String expectedAnswer = "Spring AI is a framework for AI integration.";

        AssistantMessage assistantMessage = new AssistantMessage(expectedAnswer);
        Generation generation = new Generation(assistantMessage);
        ChatResponse chatResponse = new ChatResponse(List.of(generation));

        doReturn(chatResponse)
                .when(chatModel)
                .call(org.mockito.ArgumentMatchers.<Prompt>any());
        String result = openService.getAnswer(question);
        assertEquals(expectedAnswer, result);

    }
}