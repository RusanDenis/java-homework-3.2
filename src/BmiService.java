public class BmiService {
    public double calculate(double height, double weight) {

        double quadrant = height*height;
        double index = weight / quadrant;
        return (int) index;

    }
}
