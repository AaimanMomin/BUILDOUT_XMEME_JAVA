package com.crio.starter.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MemeResponseDto {
  private String id;
  private String name;
  private String url;
  private String caption;
}
