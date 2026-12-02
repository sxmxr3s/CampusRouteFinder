package teamAssignment;

import edu.princeton.cs.algs4.Queue;

/**
 * This class contains the data of a Route such as queue of locations, number of stops,
 * and total distance.
 * 
 * @author angel + samar
 */
public class Route {
	private Queue<Location> locationList;
	private double totalDistance = 0;
	
	/**
	 * Creates a Route with a queue of locations, number of stops, and total distance.
	 * 
	 * @param locationList Queue of locations on campus.
	 * @param totalDistance The distance from starting position to destination in feet.
	 */
	public Route(Queue<Location> locationList, double totalDistance) {
		this.locationList = locationList;
		this.totalDistance = totalDistance;
	}
	
	/**
	 * Calculates estimated walking time via average walking speed.
	 * 
	 * @return Estimated time to destination in minutes.
	 */
	public double estimatedTime() {
		int averageWalkingSpeed = 5;
		
		return totalDistance / (averageWalkingSpeed * 60);
	}

	/**
	 * Returns the queue of locations on the route.
	 * 
	 * @return The locationList.
	 */
	public Queue<Location> getLocationList() {
		return locationList;
	}

	/**
	 * Returns the number of stops between the starting and ending points on the 
	 * route.
	 * 
	 * @return The numStops.
	 */
	public int getNumStops() {
		return locationList.size() - 1;
	}

	/**
	 * Returns the total distance between the starting and ending points on
	 * the route.
	 * 
	 * @return The totalDistance.
	 */
	public double getTotalDistance() {
		return totalDistance;
	}
	
	/**
	 * Returns the starting position on the route.
	 * 
	 * @return The first entry in locationList.
	 */
	public Location getStart() {
		for (Location currentLocation : locationList) {
			return currentLocation;
		}
		
		return null;
	}

	/**
	 * Returns the destination on the route.
	 * 
	 * @return The last entry in locationList.
	 */
	public Location getDestination() {
		Location lastLocation = null;

		for (Location currentLocation : locationList) {
			lastLocation = currentLocation;
		}

		return lastLocation;
	}
}
