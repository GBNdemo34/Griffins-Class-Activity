public class Route {

    private String routeId;
    private String startPoint;
    private String endPoint;
    private double distance;

    public Route(String routeId, String startPoint, String endPoint, double distance) {
        this.routeId = routeId;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }

    public String getRouteDetails() {
        return startPoint + " to " + endPoint + " (" + distance + " km)";
    }
}