package com.javaInnovation.cucumber.cucumberClient.model;

import static com.javaInnovation.cucumber.cucumberClient.config.GsonConfig.GSON;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table("person")
public class PersonDao {
  @Id private Long id;
  private String name;
  private String address;

  public PersonDao(Person person) {
    this.id = person.getId();
    this.name = person.getName();
    this.address = person.getAddress();
  }

  @Override
  public String toString() {
    return GSON.toJson(this);
  }
}
