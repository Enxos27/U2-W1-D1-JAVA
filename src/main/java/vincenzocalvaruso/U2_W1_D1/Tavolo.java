package vincenzocalvaruso.U2_W1_D1;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Tavolo {
    private int id;
    private int numeroCopertiMax;
    private StatoTavolo statoTavolo;
}
