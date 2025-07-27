package com.crio.starter.controller;

import static org.mockito.ArgumentMatchers.any;

import com.crio.starter.dto.MemeRequestDto;
import com.crio.starter.dto.MemeResponseDto;
import com.crio.starter.service.MemeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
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
class MemeControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private MemeService memeService;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void testCreateMeme() throws Exception {
    MemeRequestDto request = new MemeRequestDto("Jhon", "https://img.jpg", "Test meme");
    Mockito.when(memeService.addMeme(any())).thenReturn("1");

    mockMvc.perform(MockMvcRequestBuilders.post("/memes")
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(request)))
        .andExpect(MockMvcResultMatchers.status().isCreated())
        .andExpect(MockMvcResultMatchers.jsonPath("$.id").value("1"));
  }

  @Test
  void testGetAllMemes() throws Exception {
    List<MemeResponseDto> memeList = List.of(
        new MemeResponseDto("1", "Jhon", "https://url.com", "Funny")
    );

    Mockito.when(memeService.getAllMemes()).thenReturn(memeList);

    mockMvc.perform(MockMvcRequestBuilders.get("/memes"))
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").value("Jhon"))
        .andExpect(MockMvcResultMatchers.jsonPath("$[0].caption").value("Funny"));
  }

  @Test
  void testGetMemeById() throws Exception {
    MemeResponseDto meme = new MemeResponseDto("1", "Jhon", "https://url.com", "Caption");

    Mockito.when(memeService.getMemeById("1")).thenReturn(meme);

    mockMvc.perform(MockMvcRequestBuilders.get("/memes/1"))
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Jhon"))
        .andExpect(MockMvcResultMatchers.jsonPath("$.url").value("https://url.com"));
  }
}
