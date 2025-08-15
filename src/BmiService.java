public class BmiService {
    public double calculate(double a, double b) {

        double quadrant = a*a;
        double index = b / quadrant;
        return index;

    }
}
