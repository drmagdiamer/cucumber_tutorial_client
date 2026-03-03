package com.javaInnovation.cucumber.cucumberClient.model;

import static com.javaInnovation.cucumber.cucumberClient.config.GsonConfig.GSON;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Person {
  private Long id;
  private String name;
  private String address;

  public Person(PersonDao personDao) {
    this.id = personDao.getId();
    this.name = personDao.getName();
    this.address = personDao.getAddress();
  }

  @Override
  public String toString() {
    return GSON.toJson(this);
  }
}
