import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculateurTest {

    @Test
    public void veriferaddition() {
     Calculateur ca = new Calculateur();
       int sum = ca.add(5, 5);
        Assertions.assertEquals(10,sum, "les valeurs sont différentes" );

    }
    @Test
    public void verifersoustraction() {
        Calculateur ca = new Calculateur();
        int sub = ca.sab(8,5);
        Assertions.assertEquals(3,sub );
    }


}