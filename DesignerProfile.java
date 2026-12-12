package com.cherish.mycrochetdesignplanner;


import javax.swing.*;
// Imports all classes from the javax.swing package.
// Swing provides the graphical user interface (GUI) components used in this program,
// including JFrame, JPanel, JButton, JLabel, CardLayout, and SwingUtilities.

import java.awt.*;
// Imports all classes from the java.awt package.
// AWT (Abstract Window Toolkit) provides layout managers and graphical components
// such as BorderLayout, GridLayout, and Dimension.


// Declares a public class named DesignerProfile.
// "public" means the class can be accessed from other classes.
// "extends JFrame" means DesignerProfile inherits from JFrame.
// JFrame is the main application window in a Java Swing application.
public class DesignerProfile extends JFrame {

    // Declares a CardLayout variable named cardLayout.
    // CardLayout is a layout manager that allows multiple panels to occupy
    // the same space, displaying only one panel at a time.
    // This will allow the user to switch between different pages.
    private CardLayout cardLayout;

    // Declares a JPanel variable named mainPanel.
    // This panel will hold all the different pages of the application.
    // Each page will be added to this panel and managed by CardLayout.
    private JPanel mainPanel;


    // Constructor for the DesignerProfile class.
    // A constructor runs automatically when an object of this class is created.
    // It initializes the application window and builds its GUI.
    public DesignerProfile() {

        // Sets the title displayed at the top of the application window.
        setTitle("Stitch Studio - Crochet Planner");

        // Sets the dimensions of the application window.
        // 1100 represents the width in pixels.
        // 700 represents the height in pixels.
        setSize(1100, 700);

        // Determines what happens when the user closes the application window.
        // EXIT_ON_CLOSE tells Java to terminate the application when the window closes.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Positions the application window in the center of the screen.
        // null means there is no other component being used as the positioning reference.
        setLocationRelativeTo(null);


        // Main layout
        // Sets the layout manager for the JFrame.
        // BorderLayout divides the window into five possible regions:
        // NORTH, SOUTH, EAST, WEST, and CENTER.
        // Components can be placed in these regions.
        setLayout(new BorderLayout());


        // Sidebar
        // Creates a new JPanel that will serve as the navigation sidebar.
        // A JPanel is a container that holds and organizes other GUI components.
        JPanel sidebar = new JPanel();

        // Sets the preferred dimensions of the sidebar.
        // 220 pixels represents its preferred width.
        // 700 pixels represents its preferred height.
        sidebar.setPreferredSize(new Dimension(220, 700));

        // Sets the layout manager for the sidebar.
        // GridLayout(8, 1, 5, 5) means:
        // 8 rows,
        // 1 column,
        // 5 pixels of horizontal spacing between components,
        // 5 pixels of vertical spacing between components.
        // This creates a vertical arrangement for the eight navigation buttons.
        sidebar.setLayout(new GridLayout(8, 1, 5, 5));


        // Main workspace
        // Creates a new CardLayout object.
        // This layout will manage the different application pages.
        cardLayout = new CardLayout();

        // Creates the main workspace panel and assigns CardLayout to it.
        // This means all pages added to mainPanel will occupy the same area.
        // CardLayout allows the application to display one page at a time.
        mainPanel = new JPanel(cardLayout);


        // Navigation buttons
        // Creates a String array named pages.
        // An array stores multiple values of the same data type.
        // In this case, it stores the names of the eight application pages.
        String[] pages = {

                // First page of the application.
                "Dashboard",

                // Second page of the application.
                "Projects",

                // Third page of the application.
                "Pattern Editor",

                // Fourth page of the application.
                "Tasks",

                // Fifth page of the application.
                "Yarn Inventory",

                // Sixth page of the application.
                "Stitch Library",

                // Seventh page of the application.
                "Inspiration",

                // Eighth page of the application.
                "Calendar"

        };


        // Displays each button associated with its corresponding page.
        // This is an enhanced for loop (also called a for-each loop).
        // It goes through every String stored in the pages array.
        // During each repetition, the current page name is stored in "page".
        for (String page : pages) {

            // Creates a new JButton for the current page.
            // The text displayed on the button is the value stored in "page".
            // For example, when page = "Dashboard", the button displays Dashboard.
            JButton button = new JButton(page);

            // Adds the newly created button to the sidebar panel.
            // The sidebar's GridLayout automatically positions the button
            // in the next available grid cell.
            sidebar.add(button);


            // Add page to workspace
            // Creates a new JPanel for the current page.
            // BorderLayout is assigned to this panel so that components
            // can be positioned within its five regions.
            JPanel panel = new JPanel(new BorderLayout());

            // Adds a JLabel to the current page panel.
            // new JLabel(page, SwingConstants.CENTER) creates a text label.
            // The label displays the current page name.
            // SwingConstants.CENTER horizontally centers the label's text.
            // BorderLayout.CENTER places the label in the center of the panel.
            panel.add(
                    new JLabel(page, SwingConstants.CENTER),
                    BorderLayout.CENTER
            );

            // Adds the newly created page panel to the main workspace.
            // The second argument, "page", gives this panel a unique name.
            // CardLayout uses this name to identify which panel to display.
            // For example, the Dashboard panel is stored under the name "Dashboard".
            mainPanel.add(panel, page);


            // Adds an ActionListener to the navigation button.
            // An ActionListener detects when the user interacts with a button,
            // such as clicking it with the mouse.
            //
            // "e" represents the ActionEvent generated by the button click.
            // The arrow (->) is Java's lambda expression syntax.
            // It allows us to define the action without creating a separate
            // ActionListener class or writing a longer anonymous class.
            button.addActionListener(e ->

                    // Tells CardLayout to display the page associated with
                    // the button that was clicked.
                    //
                    // mainPanel is the container holding all the pages.
                    // page is the name associated with the current button.
                    //
                    // For example, clicking "Projects" displays the Projects panel.
                    cardLayout.show(mainPanel, page)

            );

        } // End of the for-each loop.
        // After all eight pages have been processed, the loop finishes.


        // Adds the sidebar panel to the JFrame.
        // BorderLayout.WEST positions the sidebar on the left side of the window.
        add(sidebar, BorderLayout.WEST);

        // Adds the main workspace panel to the JFrame.
        // BorderLayout.CENTER places it in the center of the window.
        // This allows the workspace to occupy the remaining available space.
        add(mainPanel, BorderLayout.CENTER);


        // Start at Dashboard
        // Tells CardLayout which page should be displayed first.
        // "Dashboard" matches the name assigned to the Dashboard panel earlier.
        // This ensures the application opens on the Dashboard page
        // instead of displaying a different page first.
        cardLayout.show(mainPanel, "Dashboard");

    } // End of the DesignerProfile constructor.


    // Main method: the starting point of a Java application.
    // "public" means it can be accessed by the Java runtime.
    // "static" means it belongs to the class rather than an object.
    // "void" means it does not return a value.
    // String[] args allows command-line arguments to be passed into the program.
    public static void main(String[] args) {

        // SwingUtilities.invokeLater() schedules the GUI creation
        // to run on the Event Dispatch Thread (EDT).
        //
        // The EDT is the thread responsible for handling Swing GUI operations,
        // including creating components, updating the interface,
        // and responding to user interactions.
        //
        // Using invokeLater helps ensure that Swing components are created
        // and displayed on the correct thread.
        SwingUtilities.invokeLater(() -> {

            // Creates a new DesignerProfile object.
            // This automatically calls the DesignerProfile constructor,
            // which builds the window, sidebar, buttons, and workspace.
            //
            // setVisible(true) makes the application window appear on the screen.
            new DesignerProfile().setVisible(true);

        });

    } // End of the main method.

} // End of the DesignerProfile class.
