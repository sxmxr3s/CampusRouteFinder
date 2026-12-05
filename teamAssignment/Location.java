package teamAssignment;

import edu.princeton.cs.algs4.Queue;

/**
 * This class contains the data of the location including: ID, name, and
 * X and Y positioning.
 * 
 * @author angel + samar
 */
public class Location {
	private String name;
	private String buildingCategory;
	private String buildingDescription;
	private Queue<String> buildingAccommodations = new Queue<String>();
	private int id = 0;
	private int x = 0;
	private int y = 0;
	
	/**
	 * Creates the location.
	 * 
	 * @param name The name of a building on the campus map.
	 * @param id The number that identifies (ID) a building on the campus map.
	 * @param x The horizontal coordinate on the campus map.
	 * @param y The vertical coordinate on the campus map.
	 * @param buildingCategory The category.
	 * @param buildingDescription The description of what the building is for.
	 * @param buildingAccommodations The facilities the building provides.
	 */
	public Location(String name, int id, int x, int y, String buildingCategory, 
			String buildingDescription, Queue<String> buildingAccommodations) {
	    this.name = name;
	    this.id = id;
	    this.x = x;
	    this.y = y;
	    this.buildingCategory = buildingCategory;
	    this.buildingDescription = buildingDescription;
	    this.buildingAccommodations = buildingAccommodations;
	}

	/**
	 * Returns the name of the location.
	 * 
	 * @return The name.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Returns the ID of the location.
	 * 
	 * @return The ID.
	 */
	public int getID() {
		return id;
	}

	/**
	 * Returns the X coordinate of the location.
	 * 
	 * @return the X.
	 */
	public int getX() {
		return x;
	}

	/**
	 * Returns the Y coordinate of the location.
	 * 
	 * @return the Y.
	 */
	public int getY() {
		return y;
	}
	
	/**
	 * Returns building category.
	 * 
	 * @return Category.
	 */
	public String getCategory() {
		return buildingCategory;
	}
	
	/**
	 * Returns building description.
	 * 
	 * @return Description.
	 */
	public String getDescription() {
		return buildingDescription;
	}
	
	/**
	 * Returns building accommodations.
	 * 
	 * @return Accommodations.
	 */
	public Queue<String> getAccommodations() {
		Queue<String> copy = new Queue<String>();
		
		for (String accomodation : buildingAccommodations) {
			copy.enqueue(accomodation);
		}
		
		return copy;
	}
}
