package vincenzocalvaruso.U2_W1_D1.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vincenzocalvaruso.U2_W1_D1.Tavolo;
import vincenzocalvaruso.U2_W1_D1.repository.TavoloRepository;

@Service
@Slf4j
public class TavoloService {

    @Autowired
    private TavoloRepository tavoloRepo;

    public Tavolo salvaTavolo(Tavolo t) {
        log.info("Salvataggio nuovo tavolo...");
        return tavoloRepo.save(t);
    }
}