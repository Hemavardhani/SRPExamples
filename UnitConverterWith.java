import java.util.Scanner;

// Base class (SRP: defines a conversion contract)
abstract class UnitConverter {
    public abstract double convert(double value);
}

// Length converters
class MetersToKilometersConverter extends UnitConverter {
    @Override
    public double convert(double meters) {
        return meters / 1000;
    }
}

class KilometersToMetersConverter extends UnitConverter {
    @Override
    public double convert(double km) {
        return km * 1000;
    }
}

// Temperature converters
class CelsiusToFahrenheitConverter extends UnitConverter {
    @Override
    public double convert(double celsius) {
        return (celsius * 9/5) + 32;
    }
}

class FahrenheitToCelsiusConverter extends UnitConverter {
    @Override
    public double convert(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
}


public class UnitConverterWith {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose conversion type:");
        System.out.println("1. Meters → Kilometers");
        System.out.println("2. Kilometers → Meters");
        System.out.println("3. Celsius → Fahrenheit");
        System.out.println("4. Fahrenheit → Celsius");

        int choice = scanner.nextInt();
        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        UnitConverter converter = null;

        switch (choice) {
            case 1: converter = new MetersToKilometersConverter(); break;
            case 2: converter = new KilometersToMetersConverter(); break;
            case 3: converter = new CelsiusToFahrenheitConverter(); break;
            case 4: converter = new FahrenheitToCelsiusConverter(); break;
            default: System.out.println("Invalid choice!"); System.exit(0);
        }

        double result = converter.convert(value);
        System.out.println("Converted value = " + result);

        scanner.close();
    }
}

