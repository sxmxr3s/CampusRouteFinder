package teamAssignment;

import edu.princeton.cs.algs4.Edge;
import edu.princeton.cs.algs4.EdgeWeightedGraph;
import edu.princeton.cs.algs4.Graph;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.ST;

/**
 * This class creates a RouteMap and allows the addition of a location or path. 
 * It also returns the regular graph, EdgeWeighted graph, the location (by name
 * or ID), and the distance between two locations
 * 
 * @author samar + angel. 
 */
public class RouteMap {
	private Graph graph;
	private EdgeWeightedGraph edgeWeightedGraph;
	private Location[] locations;
	private ST<String, Integer> iDNames;
	
	/**
	 * Creates a RouteMap.
	 * 
	 * @param locations Array of locations.
	 */
	public RouteMap(Location[] locations, ST<String, Integer> idName) {
		this.graph = new Graph(locations.length);
		this.edgeWeightedGraph = new EdgeWeightedGraph(locations.length);
		this.locations = locations;
		this.iDNames = idName;
	}
	
	/**
	 * Adds location to array of locations and gives it an ID and name.
	 * 
	 * @param location Location being added.
	 */
	public void addLocation(Location location) {
		locations[location.getID()] = location;
		iDNames.put(location.getName(), location.getID());
	}
	
	/**
	 * Adds a new path between two locations and the distance between them to 
	 * the EdgeWeightedGraph and just the path to the regular graph.
	 * 
	 * @param firstID First location.
	 * @param secondID Second Location.
	 * @param distance Distance between them.
	 */
	public void addNewPath(int firstID, int secondID, double distance) {
		graph.addEdge(firstID, secondID);
		edgeWeightedGraph.addEdge(new Edge(firstID, secondID, distance));
	}
	
	/**
	 * Returns a building if it matches the user's searched name.
	 * 
	 * @param buildingName Name searched for.
	 * @return The location of the building.
	 */
	public Queue<Location> searchingName(String buildingName) {
	    Queue<Location> buildingList = new Queue<>();

	    for (int currentBuilding = 0; currentBuilding < locations.length; currentBuilding++) {
	        if (locations[currentBuilding] != null && 
	        		locations[currentBuilding].getName().toLowerCase().contains(buildingName.toLowerCase())) {
	            buildingList.enqueue(locations[currentBuilding]);
	        }
	    }

	    return buildingList;
	}
	
	/**
	 * Returns a list of buildings that are in the category the user searched for.
	 * 
	 * @param category Category searched for.
	 * @return List of locations in that category.
	 */
	public Queue<Location> searchCategory(String category) {
		Queue<Location> buildingList = new Queue<>();
		
		for (int currentBuilding = 0; currentBuilding < locations.length; currentBuilding++) {
			if (locations[currentBuilding] != null && 
					locations[currentBuilding].getCategory().equalsIgnoreCase(category)) {
				buildingList.enqueue(locations[currentBuilding]);
			}
		}
		
		return buildingList;
	}
	
	/**
	 * Returns a list of buildings that have the accommodation the user searched for.
	 * 
	 * @param accommodation Accommodation being searched for.
	 * @return List of locations with that accommodation.
	 */
	public Queue<Location> searchingAccommodation(String accommodation) {
		Queue<Location> buildingList = new Queue<>();

		for (int currentBuilding = 0; currentBuilding < locations.length; currentBuilding++) {
			if (locations[currentBuilding] != null) {
	            boolean foundAccommodation = false;

	            for (String currentAccommodation : locations[currentBuilding].getAccommodations()) {
	                if (currentAccommodation.equalsIgnoreCase(accommodation)) {
	                    foundAccommodation = true;
	                }
	            }

	            if (foundAccommodation) {
	                buildingList.enqueue(locations[currentBuilding]);
	            }
	        }
		}
		
		return buildingList;
	}
	
	
	/**
	 * Returns all locations by their IDs.
	 * 
	 * @param ID The ID.
	 * @return IDs.
	 */
	public Location getLocation(int ID) {
		return locations[ID];
	}
	
	/**
	 * Returns all locations by their names. Returns -1 for unknown names.
	 * 
	 * @param name The name.
	 * @return Names.
	 */
	public int getLocation(String name) {
		if (!iDNames.contains(name) ) {
			return -1;
		}
		
		return iDNames.get(name);
	}
	
	/**
	 * Returns distance between two locations.
	 * 
	 * @param firstID First location.
	 * @param secondID Second location.
	 * @return The distance between locations or negative one if there is no path.
	 * between them.
	 */
	public double getDistance(int firstID, int secondID) {
		for (Edge currentEdge : edgeWeightedGraph.adj(firstID)) {
			if (currentEdge.other(firstID) == secondID) {
				return currentEdge.weight();
			}
		}
		
		return -1;
	}
	
	/**
	 * No longer used as it was not implemented.
	 * 
	 * Returns the closest building to the currently closest to the user.
	 * 
	 * @param userXPostion User's X coordinate.
	 * @param userYPostion User's Y coordinate.
	 * @return Closest building to the user.
	 *         public Location findBuildingClosest(int userXPostion, int userYPostion) { 
	 *         		Location closestBuilding = null; double
	 *         		shortestDistance = Double.MAX_VALUE;
	 * 
	 *         		for (int currentBuilding = 0; currentBuilding < locations.length;
	 *         		currentBuilding++) { 
	 *         			if (locations[currentBuilding] != null) {
	 *         				double distance = Math.sqrt(
	 *         				Math.pow(locations[currentBuilding].getX() - userXPostion, 2) +
	 *          			Math.pow(locations[currentBuilding].getY() - userYPostion, 2));
	 * 
	 *         				if (distance < shortestDistance) { 
	 *         					shortestDistance = distance;
	 *         					closestBuilding = locations[currentBuilding]; 
	 *         				} 
	 *         			} 
	 *         		}
	 * 
	 *         		return closestBuilding;
	 *         }
	 */
	
	/**
	 * Returns graph.
	 * 
	 * @return Regular graph.
	 */
	public Graph getGraph() {
		return graph;
	}
	
	/**
	 * Returns EdgeWeighted graph.
	 * 
	 * @return EdgeWeighted graph.
	 */
	public EdgeWeightedGraph getWeightedGraph() {
		return edgeWeightedGraph;
	}
}
