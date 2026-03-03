package com.javaInnovation.cucumber.cucumberClient.repository;

import com.javaInnovation.cucumber.cucumberClient.model.PersonDao;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface PersonRepo extends ReactiveCrudRepository<PersonDao, Long> {
  Mono<PersonDao> findByName(String name);
}
