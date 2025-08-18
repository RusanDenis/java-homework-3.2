public class BmiService {
    public int calculate(double height, double weight) {

        double quadrant = height*height;
        double index = weight / quadrant;
        return (int) index;

    }
}
