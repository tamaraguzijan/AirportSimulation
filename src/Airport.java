import exceptions.IllegalArguments;
import java.util.HashSet;
import java.util.Objects;


public class Airport {
    public Airport(String name, String code, double coordinateX, double coordinateY) throws IllegalArguments{
        validateAirport(name, code, coordinateX, coordinateY);
        this.name = name;
        this.code = code;
        codes.add(code);
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
    }

    public String getName() {
        return name;
    }
    public String getCode() {
        return code;
    }

    public double getX() {
        return coordinateX;
    }

    public double getY() {
        return coordinateY;
    }

    @Override
    public boolean equals(Object other) {
        if (other==null) return false;
        if (this==other) return true;
        if (!(other instanceof Airport)) return false;
        Airport airport=(Airport) other;
        return Double.compare(coordinateX, airport.coordinateX) == 0 && Double.compare(coordinateY, airport.coordinateY) == 0 && (name.equals(airport.name)) && (code.equals(airport.code));
    }

    static public void clearCodes() {
        codes.clear();
    }

    static public void validateAirport(String name, String code, double X, double Y) throws IllegalArguments{
        if (codes.contains(code)) throw new IllegalArguments("Airport has to be unique");
        if (!code.matches("[A-Z]{3}")) throw new IllegalArguments("Airport code has to be 3 capital letters");
        if (X<-180||X>180) throw new IllegalArguments("X has to be in [-180,180]");
        if (Y<-90||Y>90) throw new IllegalArguments("Y has to be in [-90,90]");
    }
    static private HashMap<String> codes=new HashSet<>();
    private String name;
    private String code;
    double coordinateX;
    double coordinateY;
}
