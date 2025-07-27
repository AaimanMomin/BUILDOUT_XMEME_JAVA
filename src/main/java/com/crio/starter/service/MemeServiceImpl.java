package com.crio.starter.service;

import com.crio.starter.data.MemeEntity;
import com.crio.starter.dto.MemeRequestDto;
import com.crio.starter.dto.MemeResponseDto;
import com.crio.starter.exception.DuplicateMemeException;
import com.crio.starter.exception.MemeNotFoundException;
import com.crio.starter.repository.MemeRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemeServiceImpl implements MemeService {

  private final MemeRepository memeRepository;

  @PostConstruct
  public void init() {
    memeRepository.deleteAll();
  }

  @Override
  public String addMeme(MemeRequestDto memeRequestDto) {
    // TODO Auto-generated method stub
    Optional<MemeEntity> existing = memeRepository.findByNameAndUrlAndCaption(
        memeRequestDto.getName(), memeRequestDto.getUrl(), memeRequestDto.getCaption());
    if (existing.isPresent()) {
      throw new DuplicateMemeException("Duplicate Meme");
    }

    MemeEntity entity = new MemeEntity();
    entity.setName(memeRequestDto.getName());
    entity.setUrl(memeRequestDto.getUrl());
    entity.setCaption(memeRequestDto.getCaption());

    MemeEntity savedEntity = memeRepository.save(entity);
    return savedEntity.getId();
  }

  @Override
  public List<MemeResponseDto> getAllMemes() {
    // TODO Auto-generated method stub
    List<MemeResponseDto> memeResponseDtos = memeRepository
        .findTop100ByOrderByCreatedAtDesc().stream()
        .map(m -> new MemeResponseDto(m.getId(), 
        m.getName(), m.getUrl(), m.getCaption())).collect(Collectors.toList());
    return memeResponseDtos;
  }

  @Override
  public MemeResponseDto getMemeById(String id) {
    // TODO Auto-generated method stub
    MemeEntity meme = memeRepository.findById(id)
        .orElseThrow(() -> new MemeNotFoundException("Meme not found"));
    return new MemeResponseDto(meme.getId(), meme.getName(), meme.getUrl(), meme.getCaption());
  }
    
    
}
