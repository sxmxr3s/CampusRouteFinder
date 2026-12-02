package teamAssignment;

import edu.princeton.cs.algs4.DijkstraUndirectedSP;
import edu.princeton.cs.algs4.Edge;
import edu.princeton.cs.algs4.EdgeWeightedGraph;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.Stack;

/**
 * This class contains the methods findShortest() which finds the route with the shortest
 * distance and leastStops() which finds the route with the least number of stops.
 * 
 * @author samar + angel
 */
public class RouteFinder {
	private RouteMap map;
	
	/**
	 * Map used for RouteFinder.
	 * 
	 * @param map Map.
	 */
	public RouteFinder(RouteMap map) {
		this.map = map;
	}
	
	/**
	 * Finds the path with the shortest distance and returns it as a route for
	 * the EdgeWeightedGraph.
	 * 
	 * @param start Starting location.
	 * @param destination Ending destination.
	 * @return Shortest route.
	 */
	public Route findShortest(int start, int destination) {
		EdgeWeightedGraph edgeWeightedGraph = map.getWeightedGraph();
		DijkstraUndirectedSP dUndirectedSP = new DijkstraUndirectedSP(edgeWeightedGraph, start);
		
		// If there is a path to the destination.
		if (!dUndirectedSP.hasPathTo(destination)) {
			return null;
		}
		
		Queue<Location> locationList = new Queue<Location>();
		int currentID = start;
		double totalDistance = dUndirectedSP.distTo(destination);
		
		locationList.enqueue(map.getLocation(start));
		
		// Adding stops to the route.
		for (Edge edge : dUndirectedSP.pathTo(destination)) {
			int nextID = edge.other(currentID);

			locationList.enqueue(map.getLocation(nextID));
			currentID = nextID;
		}
		
		return new Route(locationList, totalDistance);	
	}
	
	/**
	 * Finds the path with the least number of stops and returns it as a route 
	 * for the EdgeWeightedGraph.
	 * 
	 * @param start Starting location.
	 * @param destination Ending destination.
	 * @return Route with least number of stops.
	 */
	public Route leastStops(int start, int destination) {
		EdgeWeightedGraph graph = map.getWeightedGraph();
		
		// Algorithm to complete BreadthFirstPath but return it as an EdgeWeightedGraph.
		int[] previousBuilding = new int[graph.V()];
		Queue<Integer> searchQueue = new Queue<Integer>();
		boolean[] visitedBuildings = new boolean[graph.V()];

		visitedBuildings[start] = true;
		searchQueue.enqueue(start);
		
		// BreadthFirstPath traversal.
		while (!searchQueue.isEmpty()) {
			int currentID = searchQueue.dequeue();

			for (Edge edge : graph.adj(currentID)) {
				int nextID = edge.other(currentID);

				if (!visitedBuildings[nextID]) {
					visitedBuildings[nextID] = true;
					previousBuilding[nextID] = currentID;
					searchQueue.enqueue(nextID);
				}
			}
		}
			
		// If destination does not exist.
		if (!visitedBuildings[destination]) {
		    return null;
		}

		Stack<Integer> path = new Stack<Integer>();
		int currentID = destination;

		// Reversing traversal.
		while (currentID != start) {
		    path.push(currentID);
		    currentID = previousBuilding[currentID];
		}

		path.push(start);
		
		// Creating list of stops.
		Queue<Location> locationList = new Queue<Location>();

	    while (!path.isEmpty()) {
	        locationList.enqueue(map.getLocation(path.pop()));
	    }

	    double totalDistance = 0;

	    // Calculating distance of path.
	    Location previousLocation = null;

	    for (Location currentLocation : locationList) {
	        if (previousLocation != null) {
	            totalDistance += map.getDistance(
	                    previousLocation.getID(), currentLocation.getID());
	        }

	        previousLocation = currentLocation;
	    }

	    return new Route(locationList, totalDistance);
	}
}
