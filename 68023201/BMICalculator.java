import java.math.BigDecimal;
import java.math.RoundingMode;

public class BMICalculator {

    
    public double calculateBMI(double weight, double height) {

        
        if (weight < 20.0 || weight > 300.0) {
            throw new IllegalArgumentException(
                "Weight must be between 20.0 and 300.0 kg"
            );
        }

        
        if (height < 100.0 || height > 250.0) {
            throw new IllegalArgumentException(
                "Height must be between 100.0 and 250.0 cm"
            );
        }

        
        double heightMeter = height / 100.0;

        
        double bmi = weight / (heightMeter * heightMeter);

        
        return BigDecimal.valueOf(bmi)
                .setScale(1, RoundingMode.HALF_UP)
                .doubleValue();
    }

    
    public String interpretBMI(double bmi) {

        if (bmi < 18.5) {
            return "UNDERWEIGHT";
        } else if (bmi <= 22.9) {
            return "NORMAL";
        } else if (bmi <= 24.9) {
            return "OVERWEIGHT";
        } else {
            return "OBESE";
        }
    }
}