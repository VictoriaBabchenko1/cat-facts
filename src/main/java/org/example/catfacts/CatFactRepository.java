package org.example.catfacts;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatFactRepository extends JpaRepository<CatFact, Long> {}
