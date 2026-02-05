package vincenzocalvaruso.U2_W1_D1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vincenzocalvaruso.U2_W1_D1.Pizza;

import java.util.List;

public interface PizzaRepository extends JpaRepository<Pizza, Long> {
    // QUERY 1 (Derived): Trova pizze per nome (esatto)
    List<Pizza> findByNome(String nome);

    // QUERY 2 (Custom): Trova pizze con calorie inferiori a un certo valore
    @Query("SELECT p FROM Pizza p WHERE p.calorie < :soglia")
    List<Pizza> findByCalorieLowerThan(@Param("soglia") int soglia);

    // EXTRA (Derived): Conta quante pizze contengono la parola "Salami" nel nome
    long countByNomeContaining(String parola);
}