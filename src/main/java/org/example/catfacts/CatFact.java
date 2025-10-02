package org.example.catfacts;
import jakarta.persistence.*;

@Entity
public class CatFact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length=1000)
    private String fact;

    public CatFact() {}

    public CatFact(String fact) {
        this.fact = fact;
    }

    public Long getId() { return id; }
    public String getFact() { return fact; }
    public void setFact(String fact) { this.fact = fact; }
}
