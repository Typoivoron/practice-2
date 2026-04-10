package part5.part5_2;

record Temperature(double value, Unit unit) {
    enum Unit { CELSIUS, FAHRENHEIT, KELVIN }

    Temperature {
        double kelvin = switch (unit) {
            case CELSIUS -> value + 273.15;
            case FAHRENHEIT -> (value - 32) * 5.0 / 9.0 + 273.15;
            case KELVIN -> value;
        };
        if (kelvin < 0) throw new IllegalArgumentException("Температура ниже абсолютного нуля");
    }

    public Temperature convertTo(Unit targetUnit) {
        double celsius = switch (unit) {
            case CELSIUS -> value;
            case FAHRENHEIT -> (value - 32) * 5.0 / 9.0;
            case KELVIN -> value - 273.15;
        };
        double result = switch (targetUnit) {
            case CELSIUS -> celsius;
            case FAHRENHEIT -> celsius * 9.0 / 5.0 + 32;
            case KELVIN -> celsius + 273.15;
        };
        return new Temperature(result, targetUnit);
    }

    @Override
    public String toString() {
        String symbol = switch (unit) {
            case CELSIUS -> "°C";
            case FAHRENHEIT -> "°F";
            case KELVIN -> "K";
        };
        return String.format("%.2f %s", value, symbol);
    }
}

enum MathOperation {
    ADD {
        @Override
        public double apply(double a, double b) { return a + b; }
    },
    SUBTRACT {
        @Override
        public double apply(double a, double b) { return a - b; }
    },
    MULTIPLY {
        @Override
        public double apply(double a, double b) { return a * b; }
    },
    DIVIDE {
        @Override
        public double apply(double a, double b) {
            if (b == 0) throw new ArithmeticException("Деление на ноль");
            return a / b;
        }
    };

    public abstract double apply(double a, double b);
}

public class RecordEnumDemo {
    public static void main(String[] args) {
        Temperature body = new Temperature(36.6, Temperature.Unit.CELSIUS);
        System.out.println(body);
        System.out.println(body.convertTo(Temperature.Unit.FAHRENHEIT));
        System.out.println(body.convertTo(Temperature.Unit.KELVIN));

        System.out.println();

        double a = 10, b = 3;
        for (MathOperation op : MathOperation.values()) {
            System.out.printf("%s(%g, %g) = %g%n", op.name(), a, b, op.apply(a, b));
        }
    }
}
