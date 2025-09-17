package Assignment3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

//MrYummy is the main GUI class for the restaurant ordering system
public class MrYummy extends JFrame {

 // UI components and variables for tracking order state
 private JLabel totalLabel = new JLabel("Total: €0.00"); // Shows the current total price
 private double totalAmount = 0.0; // Tracks total price of items added
 private JTextArea orderSummaryArea = new JTextArea(20, 20); // Displays items in current order
 private ArrayList<OrderItem> pendingOrders = new ArrayList<>(); // List of items added to order
 private Restaurant restaurant = new Restaurant(); // Backend restaurant logic handler
 private boolean isEatIn = false; // True if "Eat In", false if "Takeaway"

 // Constructor for the main window
 public MrYummy() {
     setTitle("Mr. Yummy"); // Window title
     setSize(1000, 600); // Window size
     setDefaultCloseOperation(EXIT_ON_CLOSE); // Exit app when window closes
     setLocationRelativeTo(null); // Center window on screen
     setLayout(new BorderLayout()); // Use BorderLayout for layout manager

     showStartMenu(); // First screen: Eat In / Takeaway option

     setVisible(true); // Make the window visible
 }

 // Displays the initial menu for choosing Eat In or Takeaway
 private void showStartMenu() {
     JPanel startPanel = new JPanel(new BorderLayout()); // Panel that contains everything

     // Logo at the top of the screen with a red background
     JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
     topPanel.setBackground(Color.RED); 
     topPanel.setOpaque(true);
     JLabel logoLabel = new JLabel(new ImageIcon(resizeImage("mryummy.png", 200, 100)));
     topPanel.add(logoLabel);
     startPanel.add(topPanel, BorderLayout.NORTH);

     // Panel that holds the Eat In / Takeaway buttons, with a background image
     JPanel buttonsPanel = new JPanel() {
         Image bg = new ImageIcon("fastfood.jpg").getImage(); // Background image

         @Override
         protected void paintComponent(Graphics g) {
             super.paintComponent(g);
             g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); // Draw image to fill panel
         }
     };

     buttonsPanel.setLayout(new GridBagLayout()); // Layout for centering buttons
     buttonsPanel.setOpaque(false); // Transparent background

     GridBagConstraints gbc = new GridBagConstraints();
     gbc.insets = new Insets(20, 20, 20, 20); // Padding between buttons

     // Create and style the "Eat In" and "Takeaway" buttons
     JButton eatInBtn = new JButton("Eat In");
     JButton takeawayBtn = new JButton("Takeaway");
     Dimension buttonSize = new Dimension(200, 50);
     eatInBtn.setPreferredSize(buttonSize);
     takeawayBtn.setPreferredSize(buttonSize);
     eatInBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
     takeawayBtn.setFont(new Font("SansSerif", Font.BOLD, 20));

     // Button click: switch to main menu and mark order type
     eatInBtn.addActionListener(e -> {
         isEatIn = true;
         getContentPane().removeAll();
         buildMainMenu();
         revalidate();
         repaint();
     });

     takeawayBtn.addActionListener(e -> {
         isEatIn = false;
         getContentPane().removeAll();
         buildMainMenu();
         revalidate();
         repaint();
     });

     // Add buttons to button panel
     gbc.gridy = 0;
     buttonsPanel.add(eatInBtn, gbc);
     gbc.gridy = 1;
     buttonsPanel.add(takeawayBtn, gbc);

     // Add button panel to center of start screen
     startPanel.add(buttonsPanel, BorderLayout.CENTER);

     // Add everything to the main frame
     getContentPane().add(startPanel, BorderLayout.CENTER);
 }

 // Returns the image filename for a given food item name
 private String getImageForItem(String itemName) {
     switch (itemName.toLowerCase()) {
         // Taco items
         case "chicken": return "taco1.png";
         case "happy": return "taco2.png";
         case "yummy": return "taco3.png";
         case "mixed merguez": return "taco4.png";
         case "tender": return "taco5.png";
         case "mixed chicken": return "taco6.png";

         // Burger items
         case "smash": return "smash burger.png";
         case "double smash": return "double smash.png";
         case "zinger": return "zinger.png";
         case "grilled chicken": return "grilledChicken.png";
         case "tower": return "tower.png";
         case "smokey": return "smokey.png";

         // Pasta items
         case "arrabbiata": return "arrabbiata.png";
         case "bolognese": return "bolognese.png";
         case "tortellini": return "tortellini.png";
         case "al gambari": return "al gambari.png";
         case "primavera": return "primavera.png";
         case "pollo funghi": return "polloFunghi.png";

         // Snacks
         case "chicken rizo": return "chicken rizo.png";
         case "chicken salad": return "chicken salad.png";
         case "jalapeno fries": return "jalapeno fries.png";
         case "cheese fries": return "cheese fries.png";
         case "beef bacon fries": return "beef bacon fries.png";
         case "chilli line fries": return "chilli line fries.png";

         // Drinks
         case "coca cola": return "cocacola.png";
         case "pepsi": return "pepsi.png";
         case "7 up": return "7up.png";
         case "sprite": return "sprite.png";
         case "oreo milkshake": return "oreomilkshake.png";
         case "strawberry milkshake": return "strawberrymilkshake.png";

         default: return null; // No image for unrecognized item
     }
 }

 // Builds the main ordering menu with tabs for each food category
 private void buildMainMenu() {
     setLayout(new BorderLayout());

     // Set up the order summary panel on the right
     orderSummaryArea.setEditable(false);
     orderSummaryArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
     orderSummaryArea.setBorder(BorderFactory.createTitledBorder("Order Summary"));
     orderSummaryArea.setBackground(new Color(245, 245, 245));

     // Tabs for each category: tacos, burgers, pasta, etc.
     JTabbedPane tabbedPane = new JTabbedPane();
     tabbedPane.addTab("Tacos", scrollablePanel(createTacosPanel(tabbedPane)));
     tabbedPane.addTab("Burgers", scrollablePanel(createBurgersPanel(tabbedPane)));
     tabbedPane.addTab("Pasta", scrollablePanel(createPastaPanel(tabbedPane)));
     tabbedPane.addTab("Snacks", scrollablePanel(createSnacksPanel(tabbedPane)));
     tabbedPane.addTab("Drinks", scrollablePanel(createDrinksPanel(tabbedPane)));

     // Logo at the top of the screen
     JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
     topPanel.setBackground(Color.WHITE);
     JLabel logoLabel = new JLabel(new ImageIcon(resizeImage("mryummy.png", 200, 100)));
     topPanel.add(logoLabel);

     // Add all sections to the main window layout
     getContentPane().add(topPanel, BorderLayout.NORTH);
     getContentPane().add(tabbedPane, BorderLayout.CENTER);
     getContentPane().add(createBottomPanel(), BorderLayout.SOUTH);
 }

 private JPanel createBottomPanel() {
	    // Create the main bottom panel with BorderLayout (left for total, right for button)
	    JPanel buttonPanel = new JPanel(new BorderLayout());
	    buttonPanel.setBackground(Color.WHITE); // Set background to white for a clean look

	    // Total Price Label 
	    totalLabel.setFont(new Font("SansSerif", Font.BOLD, 16));  // Set font for total price
	    totalLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10)); // Add padding around the label
	    buttonPanel.add(totalLabel, BorderLayout.WEST); // Place total label on the left

	    // Checkout Button 
	    JButton checkoutButton = new JButton("Checkout"); // Create the checkout button
	    checkoutButton.setPreferredSize(new Dimension(200, 50)); // Set fixed size for better UI appearance

	    // Add functionality: what happens when the "Checkout" button is clicked
	    checkoutButton.addActionListener(e -> {
	        // If there are no items, show a warning and exit
	        if (pendingOrders.isEmpty()) {
	            JOptionPane.showMessageDialog(null, "No items to checkout.", "Empty Order", JOptionPane.WARNING_MESSAGE);
	            return;
	        }
	        // Otherwise, show the checkout screen
	        showCheckoutScreen();
	    });

	    // Create a wrapper panel to hold the checkout button and align it to the right
	    JPanel checkoutWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
	    checkoutWrapper.setBackground(Color.WHITE); // Match the main panel's background
	    checkoutWrapper.add(checkoutButton); // Add the button to the wrapper
	    buttonPanel.add(checkoutWrapper, BorderLayout.EAST); // Add wrapper to the right side of the main panel

	    // Return the complete bottom panel
	    return buttonPanel;
	}


    private void showCheckoutScreen() {
        // Create the main panel for the checkout screen using BorderLayout
        JPanel checkoutPanel = new JPanel(new BorderLayout());
        checkoutPanel.setBackground(Color.RED);  // Set background to red for branding

        // Top section with logo 
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        topPanel.setBackground(Color.RED);
        JLabel logoLabel = new JLabel(new ImageIcon(resizeImage("mryummy.png", 200, 100)));  // Company logo
        topPanel.add(logoLabel);
        checkoutPanel.add(topPanel, BorderLayout.NORTH);  // Add logo panel to the top

        // List of ordered items
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.WHITE);

        // Title label for the order summary
        JLabel summaryTitle = new JLabel("Order Summary", SwingConstants.CENTER);
        summaryTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        summaryTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        summaryTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        centerPanel.add(summaryTitle);

        // For each item in the pending order list, display it in the summary
        for (OrderItem item : pendingOrders) {
            JPanel itemPanel = new JPanel();
            itemPanel.setLayout(new BoxLayout(itemPanel, BoxLayout.X_AXIS));
            itemPanel.setBackground(Color.WHITE);
            itemPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

            // Load item image if available
            String imagePath = getImageForItem(item.getOrderItem());
            JLabel imageLabel = new JLabel();
            if (imagePath != null) {
                Image img = resizeImage(imagePath, 80, 80);
                if (img != null) imageLabel.setIcon(new ImageIcon(img));
            }
            imageLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));  // Add spacing

            // Text info for the item (quantity, name, category, price)
            JTextArea itemText = new JTextArea(item.getQuantity() + " x " + item.getOrderItem()
                    + " (Category: " + item.getCategory() + ", Price: €" + String.format("%.2f", item.getPrice()) + ")");
            itemText.setFont(new Font("SansSerif", Font.PLAIN, 14));
            itemText.setEditable(false);  // Read-only
            itemText.setBackground(Color.WHITE);
            itemText.setLineWrap(true);  // Word wrap for long text
            itemText.setWrapStyleWord(true);

            // Add components to the panel
            itemPanel.add(imageLabel);
            itemPanel.add(itemText);
            centerPanel.add(itemPanel);
        }

        // Make the center scrollable in case there are many items
        JScrollPane scrollPane = new JScrollPane(centerPanel);
        checkoutPanel.add(scrollPane, BorderLayout.CENTER);

        // Bottom panel for total amount and buttons 
        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.setBackground(Color.RED);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Display the total price on the left
        JLabel totalCheckoutLabel = new JLabel("Total: €" + String.format("%.2f", totalAmount));
        totalCheckoutLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        totalCheckoutLabel.setForeground(Color.WHITE);
        buttonPanel.add(totalCheckoutLabel, BorderLayout.WEST);

        // Create a sub-panel to hold the Cancel and Order buttons
        JPanel buttons = new JPanel();
        buttons.setBackground(Color.RED);

        // Setup Cancel and Order buttons
        JButton cancelBtn = new JButton("Cancel");
        JButton orderBtn = new JButton("Order");

        Dimension btnSize = new Dimension(150, 50);
        cancelBtn.setPreferredSize(btnSize);
        orderBtn.setPreferredSize(btnSize);

        cancelBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        orderBtn.setFont(new Font("SansSerif", Font.BOLD, 16));

        // Cancel Button: Go back to main menu 
        cancelBtn.addActionListener(e -> {
            getContentPane().removeAll();  // Clear the current view
            buildMainMenu();               // Rebuild the main menu screen
            revalidate();
            repaint();
        });

        // Order Button: Finalize order and show confirmation 
        orderBtn.addActionListener(e -> {
            // If no items, warn the user
            if (pendingOrders.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No items to checkout.", "Empty Order", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Send each item to the restaurant
            for (OrderItem item : pendingOrders) {
                restaurant.placeOrder(item);
            }

            // Tell the restaurant that ordering is complete
            restaurant.setOrdersDone();

            // Generate a random order number
            int orderNumber = new Random().nextInt(1000) + 1000;

            // Create a confirmation message
            StringBuilder receipt = new StringBuilder();
            receipt.append("Order placed successfully!\n");
            receipt.append("Your Order Number is: #").append(orderNumber).append("\n");

            // If dine-in, assign a random table number
            int tableNumber = -1;
            if (isEatIn) {
                tableNumber = new Random().nextInt(20) + 1;
                receipt.append("Your table number is: ").append(tableNumber).append("\n");
            } else {
                receipt.append("Your takeaway order is being prepared!\n");
            }

            // Show the confirmation dialog
            JOptionPane.showMessageDialog(null, receipt.toString(), "Order Confirmation", JOptionPane.INFORMATION_MESSAGE);

            // Reset local state 
            pendingOrders.clear();                     // Clear the order list
            orderSummaryArea.setText("");              // Clear summary area
            totalAmount = 0.0;                         // Reset total
            totalLabel.setText("Total: €0.00");        // Update label

            // Simulate kitchen staff
            Chef chef = new Chef();
            Waiter waiter = new Waiter(restaurant, chef, orderNumber, isEatIn, tableNumber);
            chef.start();
            waiter.start();

            // Return to main menu
            getContentPane().removeAll();
            buildMainMenu();
            revalidate();
            repaint();
        });

        // Add buttons to the button container
        buttons.add(cancelBtn);
        buttons.add(orderBtn);
        buttonPanel.add(buttons, BorderLayout.EAST);

        // Add the button panel to the bottom of the checkout screen
        checkoutPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Final step: replace current content with the checkout panel
        getContentPane().removeAll();
        getContentPane().add(checkoutPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }



    private JPanel withSummaryPanel(JComponent content) {
        // Create a panel with BorderLayout to hold content and the summary
        JPanel panel = new JPanel(new BorderLayout());

        // Wrap the order summary area in a scroll pane
        JScrollPane summaryScrollPane = new JScrollPane(orderSummaryArea);
        summaryScrollPane.setPreferredSize(new Dimension(250, 0)); // Fixed width for the summary panel

        // Add main content to the center
        panel.add(content, BorderLayout.CENTER);

        // Add summary scroll pane to the right
        panel.add(summaryScrollPane, BorderLayout.EAST);

        return panel; // Return the final wrapped panel
    }


    private JScrollPane scrollablePanel(JPanel content) {
        // Create a scroll pane for the given panel
        JScrollPane scrollPane = new JScrollPane(content);

        // Enable vertical scrolling as needed; disable horizontal scrolling
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        return scrollPane; // Return the scrollable version of the panel
    }


    private JPanel createTacosPanel(JTabbedPane tabbedPane) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // Vertical layout for top and bottom rows

        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));
        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));

        // Arrays of image names, labels, and prices for tacos
        String[] topImages = {"taco1.png", "taco2.png", "taco3.png"};
        String[] topNames = {"Chicken", "Happy", "Yummy"};
        String[] prices = {"€9.00", "€9.50", "€9.50"};

        // Create each item in the top row
        for (int i = 0; i < topImages.length; i++) {
            topRow.add(createMenuItemPanel(topImages[i], topNames[i], prices[i], tabbedPane));
        }

        // Bottom row taco items
        String[] bottomImages = {"taco4.png", "taco5.png", "taco6.png"};
        String[] bottomNames = {"Mixed Merguez", "Tender", "Mixed Chicken"};
        String[] bottomPrices = {"€9.50", "€9.00", "€9.50"};

        for (int i = 0; i < bottomImages.length; i++) {
            bottomRow.add(createMenuItemPanel(bottomImages[i], bottomNames[i], bottomPrices[i], tabbedPane));
        }

        // Add both rows to the main panel
        panel.add(topRow);
        panel.add(bottomRow);

        // Set theme colors
        topRow.setBackground(Color.RED);
        bottomRow.setBackground(Color.RED);
        panel.setBackground(Color.RED);

        return panel;
    }

    private JPanel createBurgersPanel(JTabbedPane tabbedPane) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));
        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));

        // Top row burgers
        String[] topImages = {"smash burger.png", "double smash.png", "zinger.png"};
        String[] topNames = {"Smash", "Double Smash", "Zinger"};
        String[] topPrices = {"€9.00", "€10.00", "€10.00"};

        for (int i = 0; i < topImages.length; i++) {
            topRow.add(createMenuItemPanel(topImages[i], topNames[i], topPrices[i], tabbedPane));
        }

        // Bottom row burgers
        bottomRow.add(createMenuItemPanel("grilledChicken.png", "Grilled Chicken", "€10.50", tabbedPane));
        bottomRow.add(createMenuItemPanel("tower.png", "Tower", "€9.00", tabbedPane));
        bottomRow.add(createMenuItemPanel("smokey.png", "Smokey", "€10.50", tabbedPane));

        panel.add(topRow);
        panel.add(bottomRow);

        topRow.setBackground(Color.RED);
        bottomRow.setBackground(Color.RED);
        panel.setBackground(Color.RED);

        return panel;
    }


    private JPanel createPastaPanel(JTabbedPane tabbedPane) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));
        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));

        // Top row pasta
        String[] topImages = {"arrabbiata.png", "bolognese.png", "tortellini.png"};
        String[] topNames = {"Arrabbiata", "Bolognese", "Tortellini"};
        String[] topPrices = {"€8.50", "€9.00", "€9.00"};

        for (int i = 0; i < topImages.length; i++) {
            topRow.add(createMenuItemPanel(topImages[i], topNames[i], topPrices[i], tabbedPane));
        }

        // Bottom row pasta
        String[] bottomImages = {"al gambari.png", "primavera.png", "polloFunghi.png"};
        String[] bottomNames = {"Al Gambari", "Primavera", "Pollo Funghi"};
        String[] bottomPrices = {"€10.00", "€9.50", "€9.50"};

        for (int i = 0; i < bottomImages.length; i++) {
            bottomRow.add(createMenuItemPanel(bottomImages[i], bottomNames[i], bottomPrices[i], tabbedPane));
        }

        panel.add(topRow);
        panel.add(bottomRow);

        topRow.setBackground(Color.RED);
        bottomRow.setBackground(Color.RED);
        panel.setBackground(Color.RED);

        return panel;
    }

    private JPanel createSnacksPanel(JTabbedPane tabbedPane) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));
        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));

        // Top row snacks
        String[] topImages = {"chicken rizo.png", "chicken salad.png", "jalapeno fries.png"};
        String[] topNames = {"Chicken Rizo", "Chicken Salad", "Jalapeno Fries"};
        String[] topPrices = {"€8.00", "€8.00", "€7.50"};

        for (int i = 0; i < topImages.length; i++) {
            topRow.add(createMenuItemPanel(topImages[i], topNames[i], topPrices[i], tabbedPane));
        }

        // Bottom row snacks
        String[] bottomImages = {"cheese fries.png", "beef bacon fries.png", "chilli line fries.png"};
        String[] bottomNames = {"Cheese Fries", "Beef Bacon Fries", "Chilli Line Fries"};
        String[] bottomPrices = {"€7.00", "€8.00", "€8.00"};

        for (int i = 0; i < bottomImages.length; i++) {
            bottomRow.add(createMenuItemPanel(bottomImages[i], bottomNames[i], bottomPrices[i], tabbedPane));
        }

        panel.add(topRow);
        panel.add(bottomRow);

        topRow.setBackground(Color.RED);
        bottomRow.setBackground(Color.RED);
        panel.setBackground(Color.RED);

        return panel;
    }


    private JPanel createDrinksPanel(JTabbedPane tabbedPane) {
        // Create the main panel that will hold two rows of drink items
        JPanel panel = new JPanel();

        // Set vertical layout so rows are stacked on top of each other
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Create top and bottom rows with horizontal layout and spacing
        JPanel topRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));
        JPanel bottomRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 10));

        // Arrays for the top row drinks
        String[] topImages = {"cocacola.png", "pepsi.png", "7up.png"};        // Image filenames for each drink
        String[] topNames = {"Coca Cola", "Pepsi", "7 Up"};                   // Display names for each drink
        String[] topPrices = {"€1.50", "€1.50", "€1.50"};                      // Prices for each drink

        // Loop through each item in the top row and create a menu item panel
        for (int i = 0; i < topImages.length; i++) {
            // Add each drink to the top row by calling a helper method
            topRow.add(createMenuItemPanel(topImages[i], topNames[i], topPrices[i], tabbedPane));
        }

        // Arrays for the bottom row drinks (milkshakes and another soft drink)
        String[] bottomImages = {"sprite.png", "oreomilkshake.png", "strawberrymilkshake.png"};
        String[] bottomNames = {"Sprite", "Oreo Milkshake", "Strawberry Milkshake"};
        String[] bottomPrices = {"€1.50", "€4.00", "€4.00"};

        // Loop through each item in the bottom row and add to the UI
        for (int i = 0; i < bottomImages.length; i++) {
            bottomRow.add(createMenuItemPanel(bottomImages[i], bottomNames[i], bottomPrices[i], tabbedPane));
        }

        // Add both rows to the main panel
        panel.add(topRow);
        panel.add(bottomRow);

        // Set background colors to red for styling
        topRow.setBackground(Color.RED);
        bottomRow.setBackground(Color.RED);
        panel.setBackground(Color.RED);

        // Return the fully constructed drinks panel
        return panel;
    }

    private JPanel createMenuItemPanel(String imagePath, String itemName, String price, JTabbedPane tabbedPane) {
        // Load and resize the image, then create a JLabel to display it
        ImageIcon icon = new ImageIcon(resizeImage(imagePath, 250, 250));
        JLabel imageLabel = new JLabel(icon);

        // Create and style the item name label
        JLabel nameLabel = new JLabel(itemName);
        nameLabel.setFont(new Font("Serif", Font.BOLD, 18));
        nameLabel.setForeground(Color.BLACK);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);  // Center it horizontally

        // Create and style the item price label
        JLabel priceLabel = new JLabel(price);
        priceLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        priceLabel.setForeground(Color.BLACK);
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Spinner to select quantity (min: 1, max: 10)
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));

        // "Add" button to add the selected item to the order
        JButton addButton = new JButton("Add");
        addButton.setPreferredSize(new Dimension(120, 40));

        // Action listener: triggers when the "Add" button is clicked
        addButton.addActionListener(e -> {
            // Get quantity selected from the spinner
            int quantity = (int) spinner.getValue();

            // Parse the price from the label (remove the € sign)
            double parsedPrice = Double.parseDouble(price.replace("€", ""));

            // Get the current tab title (category) from the tabbedPane
            String category = tabbedPane.getTitleAt(tabbedPane.getSelectedIndex());

            // Create a new OrderItem instance to represent the added item
            OrderItem orderItem = new OrderItem(itemName, parsedPrice, category, quantity);

            // Add the item to the pendingOrders list (one entry per unit ordered)
            for (int i = 0; i < quantity; i++) {
                pendingOrders.add(new OrderItem(itemName, parsedPrice, category, 1));
            }

            // Update the total price
            totalAmount += parsedPrice * quantity;

            // Update the total label to reflect new total
            totalLabel.setText("Total: €" + String.format("%.2f", totalAmount));

            // Update the order summary text area
            orderSummaryArea.append(quantity + " x " + itemName + " (€" +
                String.format("%.2f", parsedPrice * quantity) + ")\n");

            // Show a confirmation dialog with order details
            String message = "Added to Order:\n" +
                "Item: " + orderItem.getOrderItem() + "\n" +
                "Category: " + orderItem.getCategory() + "\n" +
                "Quantity: " + orderItem.getQuantity() + "\n" +
                "Price: €" + String.format("%.2f", orderItem.getPrice());

            JOptionPane.showMessageDialog(null, message, "Item Added", JOptionPane.INFORMATION_MESSAGE);
        });

        // Create a panel to hold the button and quantity spinner
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.add(addButton);
        controlPanel.add(new JLabel("Quantity:"));
        controlPanel.add(spinner);

        // Create the full item panel with vertical layout
        JPanel itemPanel = new JPanel();
        itemPanel.setLayout(new BoxLayout(itemPanel, BoxLayout.Y_AXIS));

        // Align components to center horizontally
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        controlPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components to the item panel in order: name, image, price, controls
        itemPanel.add(nameLabel);
        itemPanel.add(imageLabel);
        itemPanel.add(priceLabel);
        itemPanel.add(controlPanel);

        // Return the complete menu item panel
        return itemPanel;
    }


    private Image resizeImage(String imagePath, int width, int height) {
        try {
            // Load the image from disk using the path
            Image image = ImageIO.read(new File(imagePath));

            // Resize it smoothly and return the new Image object
            return image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        } catch (IOException e) {
            // If there's a problem reading the image, print the error and return null
            e.printStackTrace();
            return null;
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MrYummy().setVisible(true));
    }
}