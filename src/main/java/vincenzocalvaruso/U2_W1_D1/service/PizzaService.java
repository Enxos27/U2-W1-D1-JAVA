package vincenzocalvaruso.U2_W1_D1.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vincenzocalvaruso.U2_W1_D1.Pizza;
import vincenzocalvaruso.U2_W1_D1.repository.PizzaRepository;

import java.util.List;

@Service
@Slf4j
public class PizzaService {

    @Autowired
    private PizzaRepository pizzaRepo;


    public List<Pizza> salvaPizze(List<Pizza> pizze) {
        return pizzaRepo.saveAll(pizze);
    }

    // --- QUERY (Esercizio #2) ---

    public List<Pizza> cercaPerNome(String nome) {
        log.info("Ricerca pizze con nome: {}", nome);
        return pizzaRepo.findByNome(nome);
    }

    public List<Pizza> cercaPizzeLight(int calorieMax) {
        return pizzaRepo.findByCalorieLowerThan(calorieMax);
    }

    public long contaPizzePerNome(String n) {
        return pizzaRepo.countByNomeContaining(n);
    }
}