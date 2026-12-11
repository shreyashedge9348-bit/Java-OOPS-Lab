import Sun.Stars;
import Sun.Planet;

public class Satellite {
    public static void main(String[] args) {
        Stars stars = new Stars();
        Planet planets = new Planet();

        stars.displayStars();
        stars.nearestStar();
        planets.displayPlanets();
        planets.earthInfo();
    }
}
