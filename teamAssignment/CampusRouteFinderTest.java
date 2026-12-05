package teamAssignment;

import java.util.ArrayList;
import edu.princeton.cs.algs4.Queue;

/**
 * Tests route finding, building searches, and walking time estimates.
 * 
 * @author angel + samar
 */

public class CampusRouteFinderTest {
    public static void main(String[] args) {
        testShortest();
        testLeastStops();
        testSearches();
        testRouteTime();
    }

    private static void testShortest() {
        CampusMapData data = new CampusMapData();
        RouteFinder finder = new RouteFinder(data.getMap());

        Route route = finder.findShortest(0, 2);
        check("shortest 0 to 2 ids", "[0, 5, 2]", ids(route.getLocationList()));
        check("shortest 0 to 2 distance", 1150.0, route.getTotalDistance());

        route = finder.findShortest(2, 6);
        check("shortest 2 to 6 ids", "[2, 4, 6]", ids(route.getLocationList()));
        check("shortest 2 to 6 distance", 1400.0, route.getTotalDistance());

        // Edge case: start and destination are the same building.
        route = finder.findShortest(3, 3);
        check("shortest same building stops", 0, route.getNumStops());
        System.out.println();
    }

    private static void testLeastStops() {
        CampusMapData data = new CampusMapData();
        RouteFinder finder = new RouteFinder(data.getMap());

        Route route = finder.leastStops(0, 2);
        check("fewest 0 to 2 stops", 2, route.getNumStops());

        route = finder.leastStops(3, 6);
        check("fewest 3 to 6 stops", 2, route.getNumStops());
        check("fewest 3 to 6 ids", "[3, 4, 6]", ids(route.getLocationList()));
        check("fewest 3 to 6 distance", 1250.0, route.getTotalDistance());

        // Edge case: no path exists on a map with no paths added.
        RouteMap emptyMap = new RouteMap(new Location[2], null);
        check("fewest no path", null, new RouteFinder(emptyMap).leastStops(0, 1));
        System.out.println();
    }

    private static void testSearches() {
        RouteMap map = new CampusMapData().getMap();

        check("name search library", "[3]", ids(map.searchingName("library")));
        check("category Academic", "[0, 1, 5, 6]", ids(map.searchCategory("Academic")));
        check("accommodation Library", "[0]", ids(map.searchingAccommodation("Library")));
        check("closest building", 3, map.findBuildingClosest(231, 173).getID());
        check("unknown name", -1, map.getLocation("zzz"));
        map.getLocation(0).getAccommodations().dequeue();
        check("accommodations unchanged", 4, map.getLocation(0).getAccommodations().size());

        // Edge case: nothing matches.
        check("name search no match", "[]", ids(map.searchingName("zzz")));
        System.out.println();
    }

    private static void testRouteTime() {
        Queue<Location> empty = new Queue<Location>();
        
        check("time for 600 feet", 2.0, new Route(empty, 600).estimatedTime());
        check("time for 0 feet", 0.0, new Route(empty, 0).estimatedTime());
        System.out.println();
    }

    private static String ids(Queue<Location> locations) {
        ArrayList<Integer> result = new ArrayList<Integer>();
        
        for (Location location : locations) {
            result.add(location.getID());
        }

        return result.toString() + "\n";
    }

    private static void check(String name, Object expected, Object actual) {
        boolean passed = (expected == null) ? actual == null : expected.equals(actual);
        
        System.out.println((passed ? "PASS " : "FAIL ") + name
                + " expected=" + expected + " actual=" + actual);
        System.out.println();
    }
}
public class CampusRouteFinderTest {

    public static void main(String[] args) {
        testShortest();
        testLeastStops();
        testSearches();
        testRouteTime();
    }

    private static void testShortest() {
        CampusMapData data = new CampusMapData();
        RouteFinder finder = new RouteFinder(data.getMap());

        Route route = finder.findShortest(0, 2);
        check("shortest 0 to 2 ids", "[0, 5, 2]", ids(route.getLocationList()));
        check("shortest 0 to 2 distance", 1150.0, route.getTotalDistance());

        route = finder.findShortest(2, 6);
        check("shortest 2 to 6 ids", "[2, 4, 6]", ids(route.getLocationList()));
        check("shortest 2 to 6 distance", 1400.0, route.getTotalDistance());

        // Edge case: start and destination are the same building.
        route = finder.findShortest(3, 3);
        check("shortest same building stops", 0, route.getNumStops());
    }

    private static void testLeastStops() {
        CampusMapData data = new CampusMapData();
        RouteFinder finder = new RouteFinder(data.getMap());

        Route route = finder.leastStops(0, 2);
        check("fewest 0 to 2 stops", 2, route.getNumStops());

        route = finder.leastStops(3, 6);
        check("fewest 3 to 6 stops", 2, route.getNumStops());
        check("fewest 3 to 6 ids", "[3, 4, 6]", ids(route.getLocationList()));
        check("fewest 3 to 6 distance", 1250.0, route.getTotalDistance());

        // Edge case: no path exists on a map with no paths added.
        RouteMap emptyMap = new RouteMap(new Location[2], null);
        check("fewest no path", null, new RouteFinder(emptyMap).leastStops(0, 1));
    }

    private static void testSearches() {
        RouteMap map = new CampusMapData().getMap();

        check("name search library", "[3]", ids(map.searchingName("library")));
        check("category Academic", "[0, 1, 5, 6]", ids(map.searchCategory("Academic")));
        check("accommodation Library", "[0]", ids(map.searchingAccommodation("Library")));
        check("closest building", 3, map.findBuildingClosest(231, 173).getID());
        check("unknown name", -1, map.getLocation("zzz"));
        map.getLocation(0).getAccommodations().dequeue();
        check("accommodations unchanged", 4, map.getLocation(0).getAccommodations().size());

        // Edge case: nothing matches.
        check("name search no match", "[]", ids(map.searchingName("zzz")));
    }

    private static void testRouteTime() {
        Queue<Location> empty = new Queue<Location>();
        check("time for 600 feet", 2.0, new Route(empty, 600).estimatedTime());
        check("time for 0 feet", 0.0, new Route(empty, 0).estimatedTime());
    }

    private static String ids(Queue<Location> locations) {
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (Location location : locations) {
            result.add(location.getID());
        }
        return result.toString();
    }

    private static void check(String name, Object expected, Object actual) {
        boolean passed = (expected == null) ? actual == null : expected.equals(actual);
        System.out.println((passed ? "PASS " : "FAIL ") + name
                + " expected=" + expected + " actual=" + actual);
    }
}
