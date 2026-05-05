public class QuantityMeasurementApp {

    public static boolean compareFeet(double value1, double value2) {
        Feet f1 = new Feet(value1);
        Feet f2 = new Feet(value2);
        return f1.isEqual(f2);
    }

    public static boolean compareInch(double value1, double value2) {
        Inch i1 = new Inch(value1);
        Inch i2 = new Inch(value2);
        return i1.isEqual(i2);
    }
}
