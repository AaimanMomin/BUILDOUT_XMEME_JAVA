package com.crio.starter.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "memes")
public class MemeEntity {
  @Id
  private String id;
  private String name;
  private String url;
  private String caption;
  @CreatedDate
  private long createdAt;
}
