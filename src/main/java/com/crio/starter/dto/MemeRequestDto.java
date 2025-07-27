package com.crio.starter.dto;

import javax.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemeRequestDto {

  @NotBlank(message = "Name cannot be blank")
  private String name;

  @NotBlank(message = "URL cannot be blank")
  private String url;

  @NotBlank(message = "Caption cannot be blank")
  private String caption;
    
}
