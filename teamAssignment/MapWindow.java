package teamAssignment;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import edu.princeton.cs.algs4.Edge;
import edu.princeton.cs.algs4.EdgeWeightedGraph;
import edu.princeton.cs.algs4.Queue;

/**
 * This class displays the window containing the CampusMapPanel and the
 * content pane with the route or building information and action bar.
 * 
 * @author samar + angel
 */
public class MapWindow extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private CampusMapData campusData;
	private CampusMapPanel visualPanel;
	private RouteFinder routeFinder;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MapWindow frame = new MapWindow();
					frame.setVisible(true);
				} 
				catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MapWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 800);
		
		// Content pane.
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 0, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(2, 1, 0, 0));
		
		// Accessing campus data and map.
		campusData = new CampusMapData();
		routeFinder = new RouteFinder(campusData.getMap());

		// Visual panel display campus map and route.
		visualPanel = new CampusMapPanel(campusData.getLocations());
		visualPanel.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));

		// Control panel displaying actions.
		JPanel controlPanel = new JPanel();
		controlPanel.setBackground(new Color(0, 0, 0));
		controlPanel.setBorder(new LineBorder(new Color(0, 0, 0), 2, true));
		controlPanel.setLayout(new GridLayout(1, 2, 0, 0));
		
		// Adding to content pane.
		contentPane.add(visualPanel);
		contentPane.add(controlPanel);
				
		// JComboBox's holding information.
		JComboBox<String> startBuilding = new JComboBox<String>();
		startBuilding.setFont(new Font("Tahoma", Font.BOLD, 10));
		JComboBox<String> destinationBuilding = new JComboBox<String>();
		destinationBuilding.setFont(new Font("Tahoma", Font.BOLD, 10));
		JComboBox<String> buildingCategory = new JComboBox<String>();
		buildingCategory.setFont(new Font("Tahoma", Font.BOLD, 10));
		JComboBox<String> buildingAccommodation = new JComboBox<String>();
		buildingAccommodation.setFont(new Font("Tahoma", Font.BOLD, 10));
		
		// Button/Drop down sizing.
		sizeAndDimensions(startBuilding);
		sizeAndDimensions(destinationBuilding);
		sizeAndDimensions(buildingCategory);
		sizeAndDimensions(buildingAccommodation);

		// Information section displaying location and route information.
		JTextArea routeInformation = new JTextArea();
		routeInformation.setForeground(new Color(255, 255, 255));
		routeInformation.setFont(new Font("Lucida Sans", Font.BOLD, 17));
		routeInformation.setBackground(new Color(125, 0, 0));
		routeInformation.setEditable(false);
		routeInformation.setLineWrap(true);
		routeInformation.setWrapStyleWord(true);
		JScrollPane informationPane = new JScrollPane();
		informationPane.setBackground(new Color(0, 0, 0));
		informationPane.setViewportView(routeInformation);

		// Action section displaying actions.
		JToolBar actionBar = new JToolBar();
		actionBar.setBackground(new Color(172, 125, 151));
		actionBar.setOrientation(JToolBar.VERTICAL);
		actionBar.setBorder(new LineBorder(new Color(0, 0, 0), 1, true));
		actionBar.setFloatable(false);
		
		// Adding information and action sections to control panel.
		controlPanel.add(informationPane);
		controlPanel.add(actionBar);
		
		// Looping to add the locations.
		for (int currentBuilding = 0; currentBuilding < campusData.getLocations().length; 
				currentBuilding++) {
		    if (campusData.getLocations()[currentBuilding] != null) {
		        String buildingName = campusData.getLocations()[currentBuilding].getName();

		        startBuilding.addItem(buildingName);
		        destinationBuilding.addItem(buildingName);
		    }
		}

		actionBarSeparator(actionBar, 1);
		
		// Panel for starting location drop down.
		JPanel startPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		startPanel.setFont(new Font("Tahoma", Font.BOLD, 15));
		startPanel.setForeground(new Color(255, 255, 255));
		startPanel.setBackground(new Color(172, 125, 151));
		JLabel label_4 = new JLabel("Starting:");
		label_4.setFont(new Font("Tahoma", Font.BOLD, 10));
		startPanel.add(label_4);
		startPanel.add(startBuilding);
		actionBar.add(startPanel);
		actionBarSeparator(actionBar, 2);
		
		// Panel for destination drop down.
		JPanel destinationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		destinationPanel.setForeground(new Color(255, 255, 255));
		destinationPanel.setFont(new Font("Tahoma", Font.BOLD, 15));
		destinationPanel.setBackground(new Color(172, 125, 151));
		JLabel label_3 = new JLabel("Destination:");
		label_3.setFont(new Font("Tahoma", Font.BOLD, 10));
		destinationPanel.add(label_3);
		destinationPanel.add(destinationBuilding);
		actionBar.add(destinationPanel);
		actionBarSeparator(actionBar, 2);
		
		// Finding route buttons.
		JButton shortestDistance = new JButton("Find Route With Shortest Distance");
		shortestDistance.setBackground(new Color(192, 192, 192));
		shortestDistance.setFont(new Font("Tahoma", Font.BOLD, 10));
		actionBar.add(shortestDistance);
		actionBarSeparator(actionBar, 2);
		JButton fewestStops = new JButton("Find Route With Fewest Stops");
		fewestStops.setBackground(new Color(192, 192, 192));
		fewestStops.setFont(new Font("Tahoma", Font.BOLD, 10));
		actionBar.add(fewestStops);
		actionBarSeparator(actionBar, 2);
		
		// Building info button.
		JButton buildingInfo = new JButton("Building Information");
		buildingInfo.setBackground(new Color(192, 192, 192));
		buildingInfo.setFont(new Font("Tahoma", Font.BOLD, 10));
		actionBar.add(buildingInfo);
		actionBarSeparator(actionBar, 3);
		
		// Category search loop.
		buttonSearches(buildingCategory, buildingAccommodation, 1);
		
		// Panel for category drop down and its search button.
		JPanel categoryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		categoryPanel.setForeground(new Color(255, 255, 255));
		categoryPanel.setFont(new Font("Tahoma", Font.BOLD, 15));
		categoryPanel.setBackground(new Color(172, 125, 151));
		JLabel label_2 = new JLabel("Category:");
		label_2.setFont(new Font("Tahoma", Font.BOLD, 10));
		categoryPanel.add(label_2);
		categoryPanel.add(buildingCategory);
		actionBar.add(categoryPanel);
		actionBarSeparator(actionBar, 2);
		JButton searchCategory = new JButton("Search Category");
		searchCategory.setBackground(new Color(192, 192, 192));
		searchCategory.setFont(new Font("Tahoma", Font.BOLD, 10));
		actionBar.add(searchCategory);
		actionBarSeparator(actionBar, 3);
		
		// Accommodation search loop.
		buttonSearches(buildingCategory, buildingAccommodation, 2);

		// Panel for accommodations drop down and its search button.
		JPanel accommodationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		accommodationPanel.setBackground(new Color(172, 125, 151));
		accommodationPanel.setFont(new Font("Tahoma", Font.BOLD, 15));
		accommodationPanel.setForeground(new Color(255, 255, 255));
		JLabel label_1 = new JLabel("Accommodation:");
		label_1.setFont(new Font("Tahoma", Font.BOLD, 10));
		accommodationPanel.add(label_1);
		accommodationPanel.add(buildingAccommodation);
		actionBar.add(accommodationPanel);
		actionBarSeparator(actionBar, 2);
		JButton searchAccommodation = new JButton("Search Accommodations");
		searchAccommodation.setBackground(new Color(192, 192, 192));
		searchAccommodation.setFont(new Font("Tahoma", Font.BOLD, 10));
		actionBar.add(searchAccommodation);
		actionBarSeparator(actionBar, 3);
		
		// Panel for building search text box and its button.
		JPanel nameSearchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		nameSearchPanel.setForeground(new Color(255, 255, 255));
		nameSearchPanel.setFont(new Font("Tahoma", Font.BOLD, 15));
		nameSearchPanel.setBackground(new Color(172, 125, 151));
		actionBar.add(nameSearchPanel);
		JTextField buildingName = new JTextField();
		buildingName.setFont(new Font("Tahoma", Font.BOLD, 10));
		buildingName.setPreferredSize(new Dimension(250, 30));
		buildingName.setMaximumSize(new Dimension(250, 30));
		JLabel label = new JLabel("Search:");
		label.setFont(new Font("Tahoma", Font.BOLD, 10));
		nameSearchPanel.add(label);
		nameSearchPanel.add(buildingName);
		actionBarSeparator(actionBar, 2);
		JButton searchName = new JButton("Search Building");
		searchName.setBackground(new Color(192, 192, 192));
		searchName.setFont(new Font("Tahoma", Font.BOLD, 10));
		actionBar.add(searchName);
		actionBarSeparator(actionBar, 1);
		
		// Buttons for shortest distance.
		shortestDistance.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent e) {
				handleButtonAction(1, startBuilding, destinationBuilding, routeInformation, 0,
				        buildingCategory, buildingAccommodation, buildingName);
			}
		});
		
		// Buttons for fewest stops.
		fewestStops.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent e) {
				handleButtonAction(1, startBuilding, destinationBuilding, routeInformation, 1,
				        buildingCategory, buildingAccommodation, buildingName);
			}
		});
		
		// Button for location information.
		buildingInfo.addActionListener(new java.awt.event.ActionListener() {
		    public void actionPerformed(java.awt.event.ActionEvent e) {
		    	handleButtonAction(2, startBuilding, destinationBuilding, routeInformation, 0,
		    	        buildingCategory, buildingAccommodation, buildingName);
		    }
		});
		
		// Button for category search.
		searchCategory.addActionListener(new java.awt.event.ActionListener() {
		    public void actionPerformed(java.awt.event.ActionEvent e) {
		    	handleButtonAction(3, startBuilding, destinationBuilding, routeInformation, 0,
		    			buildingCategory, buildingAccommodation, buildingName);
		    }
		});
		
		// Button for accommodation search.
		searchAccommodation.addActionListener(new java.awt.event.ActionListener() {
		    public void actionPerformed(java.awt.event.ActionEvent e) {
		    	handleButtonAction(4, startBuilding, destinationBuilding, routeInformation, 0,
		    	        buildingCategory, buildingAccommodation, buildingName);
		    }
		});
		
		// Button for searching by name.
		searchName.addActionListener(new java.awt.event.ActionListener() {
		    public void actionPerformed(java.awt.event.ActionEvent e) {
		    	handleButtonAction(5, startBuilding, destinationBuilding, routeInformation, 0,
		    	        buildingCategory, buildingAccommodation, buildingName);
		    }
		});
	}

	/**
	 * Fills in categories or accommodations for certain location.
	 * 
	 * @param buildingCategory Building category button.
	 * @param buildingAccommodation Building accommodations button.
	 * @param searchType Search done depending on button clicked.
	 */
	private void buttonSearches(JComboBox<String> buildingCategory, 
			JComboBox<String> buildingAccommodation, int searchType) {
		switch (searchType) {
		// Category.
		case 1:
			for (int currentBuilding = 0; currentBuilding < campusData.getLocations().length; 
					currentBuilding++) {
				if (campusData.getLocations()[currentBuilding] != null) {
					String currentCategory = campusData.getLocations()[currentBuilding].getCategory();
					boolean categoryExists = false;

					for (int currentItem = 0; currentItem < buildingCategory.getItemCount(); 
							currentItem++) {
						if (buildingCategory.getItemAt(currentItem).equalsIgnoreCase
								(currentCategory)) {
							categoryExists = true;
						}
					}

					if (!categoryExists) {
						buildingCategory.addItem(currentCategory);
					}
				}
			}
		break;
		// Accommodations.
		case 2:
			for (int currentBuilding = 0; currentBuilding < campusData.getLocations().length; 
					currentBuilding++) {
				if (campusData.getLocations()[currentBuilding] != null) {
					for (String currentAccommodation : 
						campusData.getLocations()[currentBuilding].getAccommodations()) {
						boolean accommodationExists = false;

						for (int currentItem = 0; currentItem < buildingAccommodation.getItemCount(); 
								currentItem++) {
							if (buildingAccommodation.getItemAt(currentItem).equalsIgnoreCase
									(currentAccommodation)) {
								accommodationExists = true;
							}
						}

						if (!accommodationExists) {
							buildingAccommodation.addItem(currentAccommodation);
						}
					}
				}
			}
		break;
		}
	}

	/**
	 * Applies commonly used separators.
	 * 
	 * @param actionBar JToolBar that holds actions.
	 * @param spacingChoice Spacing choice.
	 */
	private void actionBarSeparator(JToolBar actionBar, int spacingChoice) {
		switch (spacingChoice) {
		// Action panel margin.
		case 1:
			actionBar.addSeparator(new Dimension(0, 4));
		break;
		// Same sections margin.
		case 2:
			actionBar.addSeparator(new Dimension(0, 2));
		break;
		// Different sections margin.
		case 3:
			actionBar.addSeparator(new Dimension(0, 3));
		break;
		}
	}

	/**
	 * Applies commonly used sizes and dimensions for buttons and display.
	 * 
	 * @param button Button or drop down.
	 */
	private void sizeAndDimensions(JComboBox<String> button) {
		button.setPreferredSize(new Dimension(250, 30));
		button.setMaximumSize(new Dimension(250, 30));
	}
	
	/**
	 * Handles all button actions for building searches and route chosen.
	 */
	private void handleButtonAction(int action, JComboBox<String> startBuilding, 
	        JComboBox<String> destinationBuilding, JTextArea routeInformation, int routeChoice,
	        JComboBox<String> buildingCategory, JComboBox<String> buildingAccommodation,
	        JTextField buildingName) {
		switch (action) {
		// Route buttons.
		case 1: {
			String startName = startBuilding.getSelectedItem().toString();
			String destinationName = destinationBuilding.getSelectedItem().toString();
			int startID = campusData.getMap().getLocation(startName);
			int destinationID = campusData.getMap().getLocation(destinationName);
			
			Route route;
			StringBuilder routeDetails = new StringBuilder();

			if (routeChoice == 0) {
				routeDetails.append("--- Route With Shortest Distance ---\n\n");
				route = routeFinder.findShortest(startID, destinationID);
			} 
			else {
				routeDetails.append("--- Route With Fewest Stops ---\n\n");
				route = routeFinder.leastStops(startID, destinationID);
			}
			
			visualPanel.setRoute(route);

			if (route != null) {
				routeDetails.append(" Starting At: " + route.getStart().getName() + "\n");
				routeDetails.append(" Destination: " + route.getDestination().getName() + "\n\n");
				routeDetails.append(" Buildings Along Route:\n");
				
				for (Location currentBuilding : route.getLocationList()) {
					routeDetails.append("     " + currentBuilding.getName() + "\n");
				}
				
				routeDetails.append("\n Total Distance: " + route.getTotalDistance() + " feet");
				routeDetails.append("\n Estimated Walking Time: " + String.format("%.1f", 
						route.estimatedTime()) + " minutes");
				routeDetails.append("\n Number of Stops: " + route.getNumStops());

				routeInformation.setText(routeDetails.toString());
			} 
			else {

				routeInformation.setText(" No route found between these buildings.");
			}
		}
		break;
		// Building information button.
		case 2: {
			String destinationName = destinationBuilding.getSelectedItem().toString();
	        int buildingID = campusData.getMap().getLocation(destinationName);
	        Location building = campusData.getMap().getLocation(buildingID);
	        StringBuilder buildingDetails = new StringBuilder();
	        
	        buildingDetails.append("--- Destination Building Information ---\n");
	        buildingDetails.append(" Building: " + building.getName() + "\n\n");
	        buildingDetails.append(" Category: " + building.getCategory() + "\n\n");
	        buildingDetails.append(" Description: " + building.getDescription() + "\n\n");
	        buildingDetails.append(" Accommodations:\n");

	        for (String currentAccommodation : building.getAccommodations()) {
	            buildingDetails.append(" " + currentAccommodation + "\n");
	        }

	        routeInformation.setText(buildingDetails.toString());
		}
		break;
		// Category button.
		case 3: {
			String category = buildingCategory.getSelectedItem().toString();
			StringBuilder categoryResults = new StringBuilder();
			
			categoryResults.append("Buildings in " + category + ":\n\n");

	        for (Location currentBuilding : campusData.getMap().searchCategory(category)) {
	        	categoryResults.append(" " + currentBuilding.getName() + "\n");
	        }

	        routeInformation.setText(categoryResults.toString());
		}
	    break;
	    // Accommodation button.
		case 4: {
			String accommodation = buildingAccommodation.getSelectedItem().toString();
			StringBuilder accommodationResults = new StringBuilder();
			
	        accommodationResults.append(" Buildings with " + accommodation + ":\n\n");

	        for (Location currentBuilding : campusData.getMap().searchingAccommodation
	        		(accommodation)) {
	        	accommodationResults.append(" " + currentBuilding.getName() + "\n");
	        }

	        routeInformation.setText(accommodationResults.toString());
		}
	    break;
		// Search button.
		case 5: {
			String name = buildingName.getText().trim();

			if (name.isEmpty()) {
				routeInformation.setText(" Please enter a building name.");
				break;
			}

			Queue<Location> buildingList = campusData.getMap().searchingName(name);
			String searchedName = " ";

			if (!buildingList.isEmpty()) {
				for (Location currentBuilding : buildingList) {
					searchedName += currentBuilding.getName() + "\n";
				}

				routeInformation.setText(searchedName);
			}
			else {
				routeInformation.setText(" No buildings found with that name.");
			}
		}
		break;
		}
	}

	/**
	 * This class creates a CampusMapPanel that displays buildings, the route chosen, 
	 * and the paths.
	 */
	private class CampusMapPanel extends JPanel {
		private Location[] locations;
		private Route currentRoute;
		
		// Initializes the locations and the background.
		/**
		 * Creates the panel that draws the campus map.
		 * 
		 * @param locations Buildings to draw.
		 */
		public CampusMapPanel(Location[] locations) {
			this.locations = locations;
			setBackground(new Color(245, 240, 230));
		}

		// Sets route.
		/**
		 * Stores the chosen route and redraws the map.
		 * 
		 * @param route Route to highlight, or null to show none.
		 */
		public void setRoute(Route route) {
			currentRoute = route;
			repaint();
		}

		
		/**
		 * Draws the paths, the chosen route, and the building labels.
		 * 
		 * @param g Graphics context used for drawing.
		 */
		@Override
		protected void paintComponent(java.awt.Graphics g) {
			super.paintComponent(g);
			
			java.awt.Graphics2D drawing = (java.awt.Graphics2D) g;
			EdgeWeightedGraph graph = campusData.getMap().getWeightedGraph();

			drawing.setColor(Color.LIGHT_GRAY);
			drawing.setStroke(new java.awt.BasicStroke(4));
			
			// Drawing paths to locations.
			for (Edge currentEdge : graph.edges()) {
				int firstID = currentEdge.either();
				int secondID = currentEdge.other(firstID);
				int firstX = locations[firstID].getX();
				int firstY = locations[firstID].getY();
				int secondX = locations[secondID].getX();
				int secondY = locations[secondID].getY();

				drawing.drawLine(firstX, firstY, secondX, secondY);
			}

			// Drawing chosen route.
			if (currentRoute != null) {
				drawing.setColor(new Color(200, 80, 60));
				drawing.setStroke(new java.awt.BasicStroke(7));
				
				Location previousBuilding = null;

				for (Location currentBuilding : currentRoute.getLocationList()) {
					if (previousBuilding != null) {
						drawing.drawLine(previousBuilding.getX(), previousBuilding.getY(), 
								currentBuilding.getX(), currentBuilding.getY());
					}

					previousBuilding = currentBuilding;
				}
				
				drawing.setStroke(new java.awt.BasicStroke(1));
			}

			// Draws labels.
			for (int currentBuilding = 0; currentBuilding < locations.length; currentBuilding++) {
				if (locations[currentBuilding] != null) {
					int x = locations[currentBuilding].getX();
					int y = locations[currentBuilding].getY();

					drawing.setColor(new Color(20, 60, 40));
					drawing.fillOval(x - 10, y - 10, 20, 20);
					drawing.setColor(Color.BLACK);

					int labelX = x + 15;
					int labelY = y + 5;
					int buildingID = locations[currentBuilding].getID();

					// Flips labels to the left.
					if (buildingID == 2) {
						labelX = x - 140;
						labelY = y - 15;
					} 
					else if (buildingID == 5) {
						labelX = x - 115;
						labelY = y + 25;
					}

					drawing.setFont(new java.awt.Font("Tahoma", java.awt.Font.BOLD, 17));
					drawing.drawString(locations[currentBuilding].getName(), labelX, labelY);
				}
			}
		}
	}
}
