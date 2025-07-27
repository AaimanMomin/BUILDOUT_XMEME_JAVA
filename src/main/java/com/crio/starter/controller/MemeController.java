package com.crio.starter.controller;

import com.crio.starter.dto.MemeIdDto;
import com.crio.starter.dto.MemeRequestDto;
import com.crio.starter.dto.MemeResponseDto;
import com.crio.starter.service.MemeService;
import java.util.List;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/memes")
@RequiredArgsConstructor
@Validated
public class MemeController {

  private final MemeService memeService;

  @PostMapping
  public ResponseEntity<MemeIdDto> addMeme(@Valid @RequestBody MemeRequestDto requestDto) {
    return new ResponseEntity<>(new MemeIdDto(memeService.addMeme(requestDto)), HttpStatus.CREATED);
  } 

  @GetMapping
  public ResponseEntity<List<MemeResponseDto>> getAllMemes() {
    return ResponseEntity.ok(memeService.getAllMemes());
  }
    
  @GetMapping("/{id}")
  public ResponseEntity<MemeResponseDto> getMemeById(@PathVariable String id) {
    return ResponseEntity.ok(memeService.getMemeById(id)); 
  }
}
