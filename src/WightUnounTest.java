import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;


class WeightUnitTest {


    @Test
    void testConvert() {
        assertEquals(1000., WeightUnit.TN.convert(WeightUnit.KG), 0.001);
        assertEquals(0.001, WeightUnit.KG.convert(WeightUnit.TN), 0.00001);
    }


    @Test
    void testGetGrammAmount() {
        assertEquals(453.592, WeightUnit.LBS.getGramAmount(), 0.0001);
    }


    @Test
    void testConvertAmount() {
        assertEquals(15_000., WeightUnit.convertAmount(15, WeightUnit.TN, WeightUnit.KG), 0.001);
    }
}

