import org.junit.Test;
import static org.junit.Assert.*;

public class BMICalculatorTest {

    BMICalculator bmi = new BMICalculator();

    
    @Test
    public void testCalculateBMI() {
        assertEquals(22.9, bmi.calculateBMI(68.0, 200.0), 0.0);
    }

    
    @Test(expected = IllegalArgumentException.class)
    public void testWeightBelowMinimum() {
        bmi.calculateBMI(19.9, 170.0);
    }

    
    @Test
    public void testWeightMinimum() {
        assertEquals(20.0 / (1.7 * 1.7),
                bmi.calculateBMI(20.0, 170.0), 0.1);
    }

    
    @Test(expected = IllegalArgumentException.class)
    public void testWeightAboveMaximum() {
        bmi.calculateBMI(300.1, 170.0);
    }

    
    @Test
    public void testWeightMaximum() {
        assertEquals(300.0 / (1.7 * 1.7),
                bmi.calculateBMI(300.0, 170.0), 0.1);
    }

    
    @Test(expected = IllegalArgumentException.class)
    public void testHeightBelowMinimum() {
        bmi.calculateBMI(70.0, 99.9);
    }

    
    @Test
    public void testHeightMinimum() {
        assertEquals(70.0 / 1.0,
                bmi.calculateBMI(70.0, 100.0), 0.0);
    }

    
    @Test(expected = IllegalArgumentException.class)
    public void testHeightAboveMaximum() {
        bmi.calculateBMI(70.0, 250.1);
    }

    
    @Test
    public void testHeightMaximum() {
        assertEquals(70.0 / 6.25,
                bmi.calculateBMI(70.0, 250.0), 0.0);
    }

    
    @Test
    public void testUnderweight() {
        assertEquals("UNDERWEIGHT", bmi.interpretBMI(18.4));
    }

    
    @Test
    public void testNormal() {
        assertEquals("NORMAL", bmi.interpretBMI(18.5));
        assertEquals("NORMAL", bmi.interpretBMI(22.9));
    }

    
    @Test
    public void testOverweight() {
        assertEquals("OVERWEIGHT", bmi.interpretBMI(23.0));
        assertEquals("OVERWEIGHT", bmi.interpretBMI(24.9));
    }

    
    @Test
    public void testObese() {
        assertEquals("OBESE", bmi.interpretBMI(25.0));
    }
}