package com.crio.starter.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.dto.MemeRequestDto;
import com.crio.starter.dto.MemeResponseDto;
import com.crio.starter.exception.DuplicateMemeException;
import com.crio.starter.exception.MemeNotFoundException;
import com.crio.starter.repository.MemeRepository;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class MemeServiceTest {

  @Mock
  private MemeRepository memeRepository;

  @InjectMocks
  private MemeServiceImpl memeService;

  private MemeRequestDto requestDto;
  private MemeEntity memeEntity;

  @BeforeEach
  void setup() {
    requestDto = new MemeRequestDto("Jhon", "https://img.jpg", "Funny Caption");

    memeEntity = new MemeEntity();
    memeEntity.setId("1");
    memeEntity.setName("Jhon");
    memeEntity.setUrl("https://img.jpg");
    memeEntity.setCaption("Funny Caption");
  }

  @BeforeEach
  public void cleanup() {
    memeRepository.deleteAll();
  }

  @Test
  void testAddMeme_success() {
    when(memeRepository.findByNameAndUrlAndCaption(any(), any(), any()))
        .thenReturn(Optional.empty());

    when(memeRepository.save(any())).thenReturn(memeEntity);

    String result = memeService.addMeme(requestDto);

    assertEquals("1", result);
  }

  @Test
  void testAddMeme_duplicate_shouldThrowConflict() {
    when(memeRepository.findByNameAndUrlAndCaption(any(), any(), any()))
        .thenReturn(Optional.of(memeEntity));

    DuplicateMemeException exception = assertThrows(DuplicateMemeException.class, () ->
        memeService.addMeme(requestDto));

    assertEquals("Duplicate Meme", exception.getMessage());
  }

  @Test
  void testGetAllMemes_shouldReturnList() {
    when(memeRepository.findTop100ByOrderByCreatedAtDesc())
        .thenReturn(Arrays.asList(memeEntity));

    List<MemeResponseDto> result = memeService.getAllMemes();

    assertEquals(1, result.size());
    assertEquals("Jhon", result.get(0).getName());
  }

  @Test
  void testGetMemeById_shouldReturnMeme() {
    when(memeRepository.findById("1")).thenReturn(Optional.of(memeEntity));

    MemeResponseDto result = memeService.getMemeById("1");

    assertEquals("1", result.getId());
    assertEquals("Funny Caption", result.getCaption());
  }

  @Test
  void testGetMemeById_notFound_shouldThrowIllegalArgumentException() {
    when(memeRepository.findById("1")).thenReturn(Optional.empty());

    MemeNotFoundException exception = assertThrows(MemeNotFoundException.class, () ->
        memeService.getMemeById("1"));

    assertEquals("Meme not found", exception.getMessage());  
  }
}
