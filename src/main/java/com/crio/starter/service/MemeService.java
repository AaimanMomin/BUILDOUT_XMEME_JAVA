package com.crio.starter.service;

import com.crio.starter.dto.MemeRequestDto;
import com.crio.starter.dto.MemeResponseDto;
import java.util.List;

public interface MemeService {

  String addMeme(MemeRequestDto memeRequestDto);

  List<MemeResponseDto> getAllMemes();
  
  MemeResponseDto getMemeById(String id);
    
}
