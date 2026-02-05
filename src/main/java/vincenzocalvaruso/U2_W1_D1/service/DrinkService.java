package vincenzocalvaruso.U2_W1_D1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vincenzocalvaruso.U2_W1_D1.Drink;
import vincenzocalvaruso.U2_W1_D1.repository.DrinkRepository;

import java.util.List;

@Service
public class DrinkService {
    @Autowired
    private DrinkRepository drinkRepository;

    public List<Drink> cercaPerNome(String nome) {
        return drinkRepository.findByNome(nome);
    }
}