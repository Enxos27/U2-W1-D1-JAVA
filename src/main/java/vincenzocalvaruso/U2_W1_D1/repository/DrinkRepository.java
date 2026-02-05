package vincenzocalvaruso.U2_W1_D1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vincenzocalvaruso.U2_W1_D1.Drink;

import java.util.List;


public interface DrinkRepository extends JpaRepository<Drink, Long> {
    List<Drink> findByNome(String nome);
}