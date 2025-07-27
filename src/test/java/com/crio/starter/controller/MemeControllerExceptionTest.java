package com.crio.starter.controller;

import static org.mockito.ArgumentMatchers.any;

import com.crio.starter.dto.MemeRequestDto;
import com.crio.starter.exception.DuplicateMemeException;
import com.crio.starter.exception.MemeNotFoundException;
import com.crio.starter.service.MemeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@AutoConfigureMockMvc
@SpringBootTest
class MemeControllerExceptionTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private MemeService memeService;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void shouldReturn409OnDuplicateMeme() throws Exception {
    MemeRequestDto request = new MemeRequestDto("Jhon", "url", "caption");

    Mockito.when(memeService.addMeme(any()))
        .thenThrow(new DuplicateMemeException("Duplicate"));

    mockMvc.perform(MockMvcRequestBuilders.post("/memes")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(MockMvcResultMatchers.status().isConflict())
        .andExpect(MockMvcResultMatchers.content().string("Duplicate meme"));
  }

  @Test
  void shouldReturn404OnMemeNotFound() throws Exception {
    Mockito.when(memeService.getMemeById("123"))
        .thenThrow(new MemeNotFoundException("Not found"));

    mockMvc.perform(MockMvcRequestBuilders.get("/memes/123"))
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andExpect(MockMvcResultMatchers.content().string("Meme not found"));
  }
}
