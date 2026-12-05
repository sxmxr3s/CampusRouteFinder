package teamAssignment;

import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.ST;

/**
 * This class contains the data currently held about the campus.
 * 
 * @author samar + angel
 */
public class CampusMapData {
    private Location[] locations;
    private RouteMap map;

    /**
     * Contains the campus data.
     */
    public CampusMapData() {
        ST<String, Integer> buildingNames = new ST<>();
        // Accommodations.
        Queue<String> aABAccommodations = new Queue<String>();
        Queue<String> bBAccommodations = new Queue<String>();
        Queue<String> lACAccommodations = new Queue<String>();
        Queue<String> lIBAccommodations = new Queue<String>();
        Queue<String> sTCAccommodations = new Queue<String>();
        Queue<String> sIAccommodations = new Queue<String>();
        Queue<String> tBAccommodations = new Queue<String>();
        // Building description.
        String description;
        
        // Locations and map.
        locations = new Location[7];
        map = new RouteMap(locations, buildingNames);

        // Creating building accommodations.
        aABAccommodations.enqueue("Study spaces");
        aABAccommodations.enqueue("Library");
        aABAccommodations.enqueue("Meeting Rooms");
        aABAccommodations.enqueue("Restrooms");
        
        bBAccommodations.enqueue("Computer Classrooms");
        bBAccommodations.enqueue("Advising Spaces");
        bBAccommodations.enqueue("Collaboration Rooms");
        bBAccommodations.enqueue("Faculty Offices");
        bBAccommodations.enqueue("Restrooms");
        
        lACAccommodations.enqueue("Event Spaces");
        lACAccommodations.enqueue("Fitness Facilities");
        lACAccommodations.enqueue("Gymnasiums");
        lACAccommodations.enqueue("Athletics Offices");
        lACAccommodations.enqueue("Restrooms");
        
        lIBAccommodations.enqueue("Printing And Scanning");
        lIBAccommodations.enqueue("Tutoring Services");
        lIBAccommodations.enqueue("Study Spaces");
        lIBAccommodations.enqueue("Media Resources");
        lIBAccommodations.enqueue("Restrooms");
        
        sTCAccommodations.enqueue("Bookstore");
        sTCAccommodations.enqueue("Food Court");
        sTCAccommodations.enqueue("Student Lounges");
        sTCAccommodations.enqueue("Meeting Rooms");
        sTCAccommodations.enqueue("Student Government Offices");
        sTCAccommodations.enqueue("Organizational Spaces");
        sTCAccommodations.enqueue("Restrooms");
        
        sIAccommodations.enqueue("Study Spaces");
        sIAccommodations.enqueue("Science Labs");
        sIAccommodations.enqueue("Tutoring Services");
        sIAccommodations.enqueue("Industry Classrooms");
        sIAccommodations.enqueue("Faculty Offices");
        sIAccommodations.enqueue("Restrooms");
        
        tBAccommodations.enqueue("Computer Labs");
        tBAccommodations.enqueue("Specialized Labs");
        tBAccommodations.enqueue("Faculty Offices");
        tBAccommodations.enqueue("Restrooms");
        
        // Creating locations.
        description = descriptionData("aaB");
        Location aAB = new Location("Academic & Administration", 0, 230, 350,
        		"Academic", description, aABAccommodations);
        
        description = descriptionData("bB");
        Location bB = new Location("Gail Miller Business School", 1, 383, 149, 
        		"Academic",
        		description, bBAccommodations);
        
        description = descriptionData("lAC");
        Location lAC = new Location("Lifetime Activities Center", 2, 153, 172, 
        		"Recreation", description, lACAccommodations);
        
        description = descriptionData("lIB");
        Location lIB = new Location("Markosian Library", 3, 230, 172, "Library", 
        		description, lIBAccommodations);
        
        description = descriptionData("sTC");
        Location sTC = new Location("Dr. Deneece G. Huftalin Student Center", 4, 
        		334, 271, "Student Services", description, sTCAccommodations);
        
        description = descriptionData("sI");
        Location sI = new Location("Science And Industry", 5, 130, 271, "Academic", 
        		description, sIAccommodations);
        
        description = descriptionData("tB");
        Location tB = new Location("Calvin L. Rampton Technology", 6, 429, 218, 
        		"Academic", description, tBAccommodations);

        // Add locations to map.
        map.addLocation(aAB);
        map.addLocation(bB);
        map.addLocation(lAC);
        map.addLocation(lIB);
        map.addLocation(sTC);
        map.addLocation(sI);
        map.addLocation(tB);

		// Add paths between buildings.
		// AT to SI.
		map.addNewPath(0, 5, 500);
		// SI to LAC.
		map.addNewPath(5, 2, 650);
		// LAC to LIB.
		map.addNewPath(2, 3, 350);
		// LIB to BB.
		map.addNewPath(3, 1, 850);
		// BB to TB.
		map.addNewPath(1, 6, 550);
		// TB to STC.
		map.addNewPath(6, 4, 600);
		// STC to AT.
		map.addNewPath(4, 0, 500);
		// LAC to STC.
		map.addNewPath(2, 4, 800);
		// LIB to STC.
		map.addNewPath(3, 4, 650);
	}
    
    /**
     * Returns the locations.
     * 
     * @return Locations.
     */
    public Location[] getLocations() {
        return locations;
    }

    /**
     * Returns the map.
     * 
     * @return Map.
     */
    public RouteMap getMap() {
        return map;
    }
    
    /**
     * Returns the description for the building.
     * 
     * @param desc Description.
     * @return Description for building.
     */
    private String descriptionData(String desc) {
    	switch (desc) {
    		case "aaB":
    			desc = "Offers administrative space and is home to social technical"
    					+ " classes.";
    		break;	
    		case "bB":
    			desc = "Offers business programs and is home to business technical"
    					+ " classes.";
    		break;
    		case "lAC":
    			desc = "Central hub for student and sports events.";
    		break;
    		case "lIB":
    			desc = "Main library and learning resource center on campus.";
    		break;
    		case "sTC":
    			desc = "Central hub for student life.";
    		break;
    		case "sI":
    			desc = "Offers science labs and is home to science technical classes.";
    		break;
    		case "tB":
    			desc = "Offers computer labs and is home to technical classes.";
    		break;
    		default: 
    			desc = "Description is not yet available.";
    	}
    	
    	return desc;
    }
}
