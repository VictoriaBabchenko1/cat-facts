package org.example.catfacts;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class CatFactService {
    private final CatFactRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    public CatFactService(CatFactRepository repository) {
        this.repository = repository;
    }

    public List<String> fetchFacts(int limit) {
        String url = "https://catfact.ninja/facts?limit=" + limit;
        Map response = restTemplate.getForObject(url, Map.class);
        List<Map<String, String>> data = (List<Map<String, String>>) response.get("data");

        return data.stream()
                .map(m -> m.get("fact"))
                .toList();
    }

    public void saveFacts(List<String> facts) {
        facts.forEach(f -> repository.save(new CatFact(f)));
    }

    public List<CatFact> getAllFacts() {
        return repository.findAll();
    }
}
