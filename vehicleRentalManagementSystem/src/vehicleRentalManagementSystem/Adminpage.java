package vehicleRentalManagementSystem;

import java.awt.EventQueue;
import java.awt.Color;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.BevelBorder;
import javax.swing.table.DefaultTableModel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Adminpage extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable vehicleTable, customerTable, bookingTable; // Added bookingTable
    private JFormattedTextField modelField, priceField, seatingCapacityField;

    // Customer-related fields
    private JFormattedTextField fullNameField, contactField, emailField, addressField, usernameField;
    private JPasswordField passwordField; // Existing customer password field

    // Booking-related fields
    private JFormattedTextField bookingFullNameField, bookingContactField, bookingStartDateField, bookingEndDateField;
    private JComboBox<String> bookingCityComboBox, bookingTimeComboBox, bookingPaymentMethodComboBox, statusComboBox;

    private JComboBox<String> availabilityComboBox, vehicleTypeComboBox, transmissionComboBox; // Assuming this is still relevant for vehicles
    
    private JLabel lblName;

    private JLabel lblTotalVehicles;
    private JLabel lblTotalCustomers;
    private JLabel lblTotalBookings;
    private JLabel lblRentedVehicles;
    private JLabel lblAvailableVehicles;


    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Adminpage frame = new Adminpage();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    
    
    
    public Adminpage() {
    	
    	setTitle("Vehicle Rental Management System"); // window title
    	
        setBackground(new Color(0, 64, 128));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1200, 700);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(198, -26, 986, 700);
        contentPane.add(tabbedPane);
        

        // Dashboard Management Panel
        JPanel dashboardPanel = new JPanel();
        dashboardPanel.setBackground(new Color(44, 62, 80));
        dashboardPanel.setLayout(null);
        tabbedPane.addTab("Dashboard", null, dashboardPanel, null);

        // Admin name label
        lblName = new JLabel("ADMIN PAGE");
        lblName.setForeground(Color.WHITE);
        lblName.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblName.setBounds(10, 28, 961, 30);
        dashboardPanel.add(lblName);

        JLabel lblAdmin = new JLabel("Renta Ready");
        lblAdmin.setForeground(Color.WHITE);
        lblAdmin.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblAdmin.setBounds(10, 60, 100, 20);
        dashboardPanel.add(lblAdmin);

        JPanel separator = new JPanel();
        separator.setBounds(10, 90, 961, 5);
        dashboardPanel.add(separator);

        // --- TOTAL VEHICLES Panel ---
        JPanel panelVehicles = new JPanel();
        panelVehicles.setBounds(185, 124, 300, 150);
        panelVehicles.setLayout(null);
        dashboardPanel.add(panelVehicles);

        JLabel lblTotalVehiclesTitle = new JLabel("TOTAL VEHICLES:");
        lblTotalVehiclesTitle.setForeground(new Color(44, 62, 80));
        lblTotalVehiclesTitle.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblTotalVehiclesTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotalVehiclesTitle.setBounds(10, 48, 280, 30);
        panelVehicles.add(lblTotalVehiclesTitle);

        lblTotalVehicles = new JLabel("0");
        lblTotalVehicles.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotalVehicles.setForeground(new Color(44, 62, 80));
        lblTotalVehicles.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblTotalVehicles.setBounds(10, 90, 280, 30);
        panelVehicles.add(lblTotalVehicles);

        // --- TOTAL CUSTOMERS Panel ---
        JPanel panelCustomers = new JPanel();
        panelCustomers.setBounds(185, 285, 300, 150);
        panelCustomers.setLayout(null);
        dashboardPanel.add(panelCustomers);

        JLabel lblTotalCustomersTitle = new JLabel("TOTAL CUSTOMERS:");
        lblTotalCustomersTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotalCustomersTitle.setForeground(new Color(44, 62, 80));
        lblTotalCustomersTitle.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblTotalCustomersTitle.setBounds(10, 45, 280, 30);
        panelCustomers.add(lblTotalCustomersTitle);

        lblTotalCustomers = new JLabel("0");
        lblTotalCustomers.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotalCustomers.setForeground(new Color(44, 62, 80));
        lblTotalCustomers.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblTotalCustomers.setBounds(10, 85, 280, 30);
        panelCustomers.add(lblTotalCustomers);

        // --- TOTAL BOOKINGS Panel ---
        JPanel panelBookings = new JPanel();
        panelBookings.setBounds(348, 446, 300, 150);
        panelBookings.setLayout(null);
        dashboardPanel.add(panelBookings);

        JLabel lblTotalBookingsTitle = new JLabel("TOTAL BOOKINGS:");
        lblTotalBookingsTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotalBookingsTitle.setForeground(new Color(44, 62, 80));
        lblTotalBookingsTitle.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblTotalBookingsTitle.setBounds(10, 52, 280, 30);
        panelBookings.add(lblTotalBookingsTitle);

        lblTotalBookings = new JLabel("0");
        lblTotalBookings.setHorizontalAlignment(SwingConstants.CENTER);
        lblTotalBookings.setForeground(new Color(44, 62, 80));
        lblTotalBookings.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblTotalBookings.setBounds(10, 90, 280, 30);
        panelBookings.add(lblTotalBookings);

        // --- RENTED VEHICLES Panel ---
        JPanel panelRented = new JPanel();
        panelRented.setLayout(null);
        panelRented.setBounds(511, 124, 300, 150);
        dashboardPanel.add(panelRented);

        JLabel lblRentedTitle = new JLabel("RENTED VEHICLES:");
        lblRentedTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblRentedTitle.setForeground(new Color(231, 76, 60));
        lblRentedTitle.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblRentedTitle.setBounds(10, 48, 280, 30);
        panelRented.add(lblRentedTitle);

        lblRentedVehicles = new JLabel("0");
        lblRentedVehicles.setHorizontalAlignment(SwingConstants.CENTER);
        lblRentedVehicles.setForeground(new Color(44, 62, 80));
        lblRentedVehicles.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblRentedVehicles.setBounds(10, 90, 280, 30);
        panelRented.add(lblRentedVehicles);

        // --- AVAILABLE VEHICLES Panel ---
        JPanel panelAvailable = new JPanel();
        panelAvailable.setLayout(null);
        panelAvailable.setBounds(511, 285, 300, 150);
        dashboardPanel.add(panelAvailable);

        JLabel lblAvailableTitle = new JLabel("AVAILABLE VEHICLES");
        lblAvailableTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblAvailableTitle.setForeground(new Color(39, 176, 96));
        lblAvailableTitle.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblAvailableTitle.setBounds(10, 45, 280, 30);
        panelAvailable.add(lblAvailableTitle);

        lblAvailableVehicles = new JLabel("0");
        lblAvailableVehicles.setHorizontalAlignment(SwingConstants.CENTER);
        lblAvailableVehicles.setForeground(new Color(44, 62, 80));
        lblAvailableVehicles.setFont(new Font("Segoe UI Black", Font.BOLD, 20));
        lblAvailableVehicles.setBounds(10, 85, 280, 30);
        panelAvailable.add(lblAvailableVehicles);

        updateDashboardCounts();
    
        
        
        
        
     // Vehicle Management Panel
        JPanel vehiclePanel = new JPanel();
        vehiclePanel.setBackground(new Color(44, 62, 80));
        tabbedPane.addTab("Vehicle", null, vehiclePanel, null);
        vehiclePanel.setLayout(null);
        
        JPanel vehicleInputPanel = new JPanel();
        vehicleInputPanel.setBackground(new Color(44, 62, 80));
        vehicleInputPanel.setBounds(10, 11, 200, 611);
        vehiclePanel.add(vehicleInputPanel);
        vehicleInputPanel.setLayout(null);
        
     // Vehicle Labels and Fields
        JLabel modelLabel = new JLabel("Model");
        modelLabel.setBounds(10, 39, 180, 20);
        modelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        modelLabel.setForeground(Color.WHITE);
        modelLabel.setHorizontalAlignment(SwingConstants.LEFT);
        vehicleInputPanel.add(modelLabel);

        modelField = new JFormattedTextField();
        modelField.setBounds(10, 70, 180, 20);
        vehicleInputPanel.add(modelField);

        JLabel priceLabel = new JLabel("Price Per Day $");
        priceLabel.setBounds(10, 101, 180, 20);
        priceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        priceLabel.setForeground(Color.WHITE);
        priceLabel.setHorizontalAlignment(SwingConstants.LEFT);
        vehicleInputPanel.add(priceLabel);

        priceField = new JFormattedTextField();
        priceField.setBounds(10, 132, 180, 20);
        vehicleInputPanel.add(priceField);

        JLabel availabilityLabel = new JLabel("Availability");
        availabilityLabel.setBounds(10, 163, 180, 20);
        availabilityLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        availabilityLabel.setForeground(Color.WHITE);
        availabilityLabel.setHorizontalAlignment(SwingConstants.LEFT);
        vehicleInputPanel.add(availabilityLabel);

        String[] availabilityOptions = {"Available", "Rented"};
        availabilityComboBox = new JComboBox<>(availabilityOptions);
        availabilityComboBox.setFont(new Font("Segoe UI", Font.BOLD, 11));
        availabilityComboBox.setBounds(10, 194, 180, 20);
        vehicleInputPanel.add(availabilityComboBox);

        JLabel seatingCapacityLabel = new JLabel("Seating Capacity");
        seatingCapacityLabel.setBounds(10, 225, 180, 20);
        seatingCapacityLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        seatingCapacityLabel.setForeground(Color.WHITE);
        seatingCapacityLabel.setHorizontalAlignment(SwingConstants.LEFT);
        vehicleInputPanel.add(seatingCapacityLabel);

        seatingCapacityField = new JFormattedTextField();
        seatingCapacityField.setBounds(10, 256, 180, 20);
        vehicleInputPanel.add(seatingCapacityField);

        JLabel vehicleTypeLabel = new JLabel("Vehicle Type");
        vehicleTypeLabel.setBounds(10, 287, 180, 20);
        vehicleTypeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        vehicleTypeLabel.setForeground(Color.WHITE);
        vehicleTypeLabel.setHorizontalAlignment(SwingConstants.LEFT);
        vehicleInputPanel.add(vehicleTypeLabel);

        vehicleTypeComboBox = new JComboBox<>(); // Use the class-level variable
        vehicleTypeComboBox.setBounds(10, 318, 180, 20);
        vehicleTypeComboBox.addItem("Car");
        vehicleTypeComboBox.addItem("Motorcycle");
        vehicleInputPanel.add(vehicleTypeComboBox);

        JLabel transmissionLabel = new JLabel("Transmission");
        transmissionLabel.setBounds(10, 349, 180, 20);
        transmissionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        transmissionLabel.setForeground(Color.WHITE);
        transmissionLabel.setHorizontalAlignment(SwingConstants.LEFT);
        vehicleInputPanel.add(transmissionLabel);
        
        JButton editVehicle = new JButton("Edit");
        editVehicle.setForeground(new Color(174, 142, 39));
        editVehicle.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        editVehicle.setBounds(101, 554, 89, 23);
        editVehicle.addActionListener(e -> editVehicle());
        vehicleInputPanel.add(editVehicle);
        
        JButton addVehicle = new JButton("Add");
        addVehicle.setForeground(new Color(44, 62, 80));
        addVehicle.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        addVehicle.setBounds(10, 554, 89, 23);
        addVehicle.addActionListener(e -> addVehicle());
        vehicleInputPanel.add(addVehicle);
        
        JButton deleteVehicle = new JButton("Delete");
        deleteVehicle.setForeground(new Color(231, 76, 60));
        deleteVehicle.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        deleteVehicle.setBounds(55, 588, 89, 23);
        deleteVehicle.addActionListener(e -> deleteVehicle());
        vehicleInputPanel.add(deleteVehicle);
        
        transmissionComboBox = new JComboBox<>(new String[] {"Automatic", "Manual", "Automatic/Manual"});
        transmissionComboBox.setFont(new Font("Segoe UI", Font.BOLD, 11));
        transmissionComboBox.setBounds(10, 380, 180, 22);
        vehicleInputPanel.add(transmissionComboBox);
        
        JLabel lblVehicleInformation = new JLabel("VEHICLE INFORMATION");
        lblVehicleInformation.setHorizontalAlignment(SwingConstants.CENTER);
        lblVehicleInformation.setForeground(Color.WHITE);
        lblVehicleInformation.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        lblVehicleInformation.setBounds(0, 0, 200, 14);
        vehicleInputPanel.add(lblVehicleInformation);
        
        // Vehicle Table
        vehicleTable = new JTable();
        vehicleTable.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
        vehicleTable.setModel(new DefaultTableModel(
        	new Object[][] {
        	},
        	new String[] {
        		"Vehicle Id", "Model", "Price Per Day $", "Availability", "Seating Capacity", "Vehicle Type", "Transmission"
        	}
        ) {
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
            public boolean isCellEditable(int row, int column) {
                return false; // make all cells non-editable
            }
        });
        vehicleTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane vehicleScrollPane = new JScrollPane(vehicleTable);
        vehicleScrollPane.setBounds(220, 11, 750, 611);
        vehiclePanel.add(vehicleScrollPane);
        
        fetchVehicleData(); // Fetch initial vehicle data
        
        vehicleTable.addMouseListener(new java.awt.event.MouseAdapter() {
            private int lastSelectedRow = -1;

            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int clickedRow = vehicleTable.rowAtPoint(evt.getPoint());

                if (clickedRow == -1) return;

                if (clickedRow == lastSelectedRow) {
                    vehicleTable.clearSelection();
                    clearVehicleFields();
                    lastSelectedRow = -1;
                } else {
                    vehicleTable.setRowSelectionInterval(clickedRow, clickedRow);
                    lastSelectedRow = clickedRow;

                    modelField.setText(vehicleTable.getValueAt(clickedRow, 1).toString());
                    priceField.setText(vehicleTable.getValueAt(clickedRow, 2).toString());
                    availabilityComboBox.setSelectedItem(vehicleTable.getValueAt(clickedRow, 3).toString());
                    seatingCapacityField.setText(vehicleTable.getValueAt(clickedRow, 4).toString());
                    vehicleTypeComboBox.setSelectedItem(vehicleTable.getValueAt(clickedRow, 5).toString());
                    transmissionComboBox.setSelectedItem(vehicleTable.getValueAt(clickedRow, 6).toString());
                }
            }
        });

        
        // Customer Management Panel
        JPanel customerPanel = new JPanel();
        customerPanel.setBackground(new Color(44, 62, 80));
        tabbedPane.addTab("Customers", null, customerPanel, null);
        customerPanel.setLayout(null);

        JPanel customerInputPanel = new JPanel();
        customerInputPanel.setBackground(new Color(44, 62, 80));
        customerInputPanel.setBounds(10, 11, 200, 611);
        customerPanel.add(customerInputPanel);
        customerInputPanel.setLayout(null);

     // Customer Labels and Fields
        JLabel fullNameLabel = new JLabel("Full Name");
        fullNameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        fullNameLabel.setForeground(Color.WHITE);
        fullNameLabel.setHorizontalAlignment(SwingConstants.LEFT);
        fullNameLabel.setBounds(10, 39, 180, 20);
        customerInputPanel.add(fullNameLabel);

        fullNameField = new JFormattedTextField();
        fullNameField.setBounds(10, 70, 180, 20); // Position below the label
        customerInputPanel.add(fullNameField);

        JLabel contactLabel = new JLabel("GCash Number");
        contactLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        contactLabel.setForeground(Color.WHITE);
        contactLabel.setHorizontalAlignment(SwingConstants.LEFT);
        contactLabel.setBounds(10, 101, 180, 20);
        customerInputPanel.add(contactLabel);

        contactField = new JFormattedTextField();
        contactField.setBounds(10, 132, 180, 20); // Position below the label
        customerInputPanel.add(contactField);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        emailLabel.setForeground(Color.WHITE);
        emailLabel.setHorizontalAlignment(SwingConstants.LEFT);
        emailLabel.setBounds(10, 163, 180, 20);
        customerInputPanel.add(emailLabel);

        emailField = new JFormattedTextField();
        emailField.setBounds(10, 194, 180, 20); // Position below the label
        customerInputPanel.add(emailField);

        JLabel addressLabel = new JLabel("Address");
        addressLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        addressLabel.setForeground(Color.WHITE);
        addressLabel.setHorizontalAlignment(SwingConstants.LEFT);
        addressLabel.setBounds(10, 225, 180, 20);
        customerInputPanel.add(addressLabel);

        addressField = new JFormattedTextField();
        addressField.setBounds(10, 256, 180, 20); // Position below the label
        customerInputPanel.add(addressField);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setHorizontalAlignment(SwingConstants.LEFT);
        usernameLabel.setBounds(10, 287, 180, 20);
        customerInputPanel.add(usernameLabel);

        usernameField = new JFormattedTextField();
        usernameField.setBounds(10, 318, 180, 20); // Position below the label
        customerInputPanel.add(usernameField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setHorizontalAlignment(SwingConstants.LEFT);
        passwordLabel.setBounds(10, 349, 180, 20);
        customerInputPanel.add(passwordLabel);

        passwordField = new JPasswordField(); // Use JPasswordField for password input
        passwordField.setBounds(10, 380, 180, 20); // Position below the label
        customerInputPanel.add(passwordField);

        JButton editCustomer = new JButton("Edit");
        editCustomer.setForeground(new Color(174, 142, 39));
        editCustomer.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        editCustomer.setBounds(101, 554, 89, 23);
        editCustomer.addActionListener(e -> editCustomer());
        customerInputPanel.add(editCustomer);

        JButton addCustomer = new JButton("Add");
        addCustomer.setForeground(new Color(44, 62, 80));
        addCustomer.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        addCustomer.setBounds(10, 554, 89, 23);
        addCustomer.addActionListener(e -> addCustomer());
        customerInputPanel.add(addCustomer);

        JButton deleteCustomer = new JButton("Delete");
        deleteCustomer.setForeground(new Color(231, 76, 60));
        deleteCustomer.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        deleteCustomer.setBounds(55, 588, 89, 23);
        deleteCustomer.addActionListener(e -> deleteCustomer());
        customerInputPanel.add(deleteCustomer);
        
        JLabel lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\isabella\\Desktop\\logo2.png"));
        lblNewLabel_1.setBounds(21, 356, 157, 156);
        customerInputPanel.add(lblNewLabel_1);
        
        JLabel lblNewLabel_2 = new JLabel("");
        lblNewLabel_2.setBounds(21, 359, 157, 156);
        customerInputPanel.add(lblNewLabel_2);
        
        JLabel lblCustomerInformation = new JLabel("CUSTOMER INFORMATION");
        lblCustomerInformation.setHorizontalAlignment(SwingConstants.CENTER);
        lblCustomerInformation.setForeground(Color.WHITE);
        lblCustomerInformation.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        lblCustomerInformation.setBounds(0, 0, 200, 14);
        customerInputPanel.add(lblCustomerInformation);

        // Customer Table
        customerTable = new JTable();
        customerTable.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
        customerTable.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {"Customer Id", "Full Name", "Contact", "Email", "Address", "Username", "Password"}
        		) {
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
            public boolean isCellEditable(int row, int column) {
                return false; // make all cells non-editable
            }
        });
        customerTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane customerScrollPane = new JScrollPane(customerTable);
        customerScrollPane.setBounds(220, 11, 750, 611);
        customerPanel.add(customerScrollPane);
        fetchCustomerData(); // Fetch initial customer data

        customerTable.addMouseListener(new java.awt.event.MouseAdapter() {
            private int lastSelectedRow = -1;

            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int clickedRow = customerTable.rowAtPoint(evt.getPoint());

                if (clickedRow == -1) return;

                // If the same row is clicked again, clear selection and fields
                if (clickedRow == lastSelectedRow) {
                    customerTable.clearSelection();
                    clearCustomerFields();
                    lastSelectedRow = -1;
                } else {
                    customerTable.setRowSelectionInterval(clickedRow, clickedRow);
                    lastSelectedRow = clickedRow;

                    fullNameField.setText(customerTable.getValueAt(clickedRow, 1).toString());
                    contactField.setText(customerTable.getValueAt(clickedRow, 2).toString());
                    emailField.setText(customerTable.getValueAt(clickedRow, 3).toString());
                    addressField.setText(customerTable.getValueAt(clickedRow, 4).toString());
                    usernameField.setText(customerTable.getValueAt(clickedRow, 5).toString());
                    passwordField.setText(customerTable.getValueAt(clickedRow, 6).toString());
                }
            }
        });
        

        
        
     // Booking Management Panel
        JPanel bookingPanel = new JPanel();
        bookingPanel.setBackground(new Color(44, 62, 80));
        tabbedPane.addTab("Bookings", null, bookingPanel, null);
        bookingPanel.setLayout(null);

        JPanel bookingInputPanel = new JPanel();
        bookingInputPanel.setBackground(new Color(44, 62, 80));
        bookingInputPanel.setBounds(10, 11, 200, 611);
        bookingPanel.add(bookingInputPanel);
        bookingInputPanel.setLayout(null);

        // Booking Labels and Fields
        JLabel bookingFullNameLabel = new JLabel("Username");
        bookingFullNameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bookingFullNameLabel.setForeground(Color.WHITE);
        bookingFullNameLabel.setHorizontalAlignment(SwingConstants.LEFT);
        bookingFullNameLabel.setBounds(10, 39, 200, 20);
        bookingInputPanel.add(bookingFullNameLabel);

        bookingFullNameField = new JFormattedTextField(); // Use class-level variable
        bookingFullNameField.setBounds(10, 70, 180, 20); // Position below the label
        bookingInputPanel.add(bookingFullNameField);

        JLabel bookingContactLabel = new JLabel("Model");
        bookingContactLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bookingContactLabel.setForeground(Color.WHITE);
        bookingContactLabel.setHorizontalAlignment(SwingConstants.LEFT);
        bookingContactLabel.setBounds(10, 101, 180, 20);
        bookingInputPanel.add(bookingContactLabel);

        bookingContactField = new JFormattedTextField(); // Use class-level variable
        bookingContactField.setBounds(10, 132, 180, 20); // Position below the label
        bookingInputPanel.add(bookingContactField);

        JLabel bookingEmailLabel = new JLabel("City");
        bookingEmailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bookingEmailLabel.setForeground(Color.WHITE);
        bookingEmailLabel.setHorizontalAlignment(SwingConstants.LEFT);
        bookingEmailLabel.setBounds(10, 163, 180, 20);
        bookingInputPanel.add(bookingEmailLabel);

        JLabel bookingAddressLabel = new JLabel("Time");
        bookingAddressLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bookingAddressLabel.setForeground(Color.WHITE);
        bookingAddressLabel.setHorizontalAlignment(SwingConstants.LEFT);
        bookingAddressLabel.setBounds(10, 227, 180, 20);
        bookingInputPanel.add(bookingAddressLabel);

        JLabel bookingUsernameLabel = new JLabel("Start Date");
        bookingUsernameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bookingUsernameLabel.setForeground(Color.WHITE);
        bookingUsernameLabel.setHorizontalAlignment(SwingConstants.LEFT);
        bookingUsernameLabel.setBounds(10, 291, 180, 20);
        bookingInputPanel.add(bookingUsernameLabel);

        bookingStartDateField = new JFormattedTextField(); // Use class-level variable
        bookingStartDateField.setBounds(10, 322, 180, 20); // Position below the label
        bookingInputPanel.add(bookingStartDateField);

        JLabel bookingPasswordLabel = new JLabel("End Date");
        bookingPasswordLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bookingPasswordLabel.setForeground(Color.WHITE);
        bookingPasswordLabel.setHorizontalAlignment(SwingConstants.LEFT);
        bookingPasswordLabel.setBounds(10, 353, 180, 20);
        bookingInputPanel.add(bookingPasswordLabel);

        bookingEndDateField = new JFormattedTextField(); // Use class-level variable
        bookingEndDateField.setBounds(10, 384, 180, 20); // Position below the label
        bookingInputPanel.add(bookingEndDateField);

        JButton editBookingButton = new JButton("Edit");
        editBookingButton.setForeground(new Color(174, 142, 39));
        editBookingButton.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        editBookingButton.setBounds(101, 554, 89, 23);
        editBookingButton.addActionListener(e -> editBooking());
        bookingInputPanel.add(editBookingButton);

        JButton addBookingButton = new JButton("Add");
        addBookingButton.setForeground(new Color(44, 62, 80));
        addBookingButton.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        addBookingButton.setBounds(10, 554, 89, 23);
        addBookingButton.addActionListener(e -> addBooking());
        bookingInputPanel.add(addBookingButton);

        JButton deleteBookingButton = new JButton("Delete");
        deleteBookingButton.setForeground(new Color(231, 76, 60));
        deleteBookingButton.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        deleteBookingButton.setBounds(55, 588, 89, 23);
        deleteBookingButton.addActionListener(e -> deleteBooking());
        bookingInputPanel.add(deleteBookingButton);

        JLabel lblPaymentMethod = new JLabel("Payment Method");
        lblPaymentMethod.setHorizontalAlignment(SwingConstants.LEFT);
        lblPaymentMethod.setForeground(Color.WHITE);
        lblPaymentMethod.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        lblPaymentMethod.setBounds(10, 415, 180, 20);
        bookingInputPanel.add(lblPaymentMethod);
        
        bookingPaymentMethodComboBox = new JComboBox<>();
        bookingPaymentMethodComboBox.setFont(new Font("Segoe UI", Font.BOLD, 11));
        bookingPaymentMethodComboBox.setModel(new DefaultComboBoxModel<>(new String[] {"Cash on Pickup", "E-wallet"}));
        bookingPaymentMethodComboBox.setBounds(10, 446, 180, 22);
        bookingInputPanel.add(bookingPaymentMethodComboBox);

        statusComboBox = new JComboBox<>(new String[] {"Pending", "Paid"});
        statusComboBox.setFont(new Font("Segoe UI", Font.BOLD, 11));
        statusComboBox.setBounds(10, 510, 180, 22);
        bookingInputPanel.add(statusComboBox);
        
        JLabel bookingPasswordLabel_1_1 = new JLabel("Status");
        bookingPasswordLabel_1_1.setHorizontalAlignment(SwingConstants.LEFT);
        bookingPasswordLabel_1_1.setForeground(Color.WHITE);
        bookingPasswordLabel_1_1.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        bookingPasswordLabel_1_1.setBounds(10, 479, 180, 20);
        bookingInputPanel.add(bookingPasswordLabel_1_1);

        bookingCityComboBox = new JComboBox<>(new String[] {"Dasmarinas City", "Imus City"});
        bookingCityComboBox.setFont(new Font("Segoe UI", Font.BOLD, 11));
        bookingCityComboBox.setBounds(10, 194, 180, 22);
        bookingInputPanel.add(bookingCityComboBox);

        bookingTimeComboBox = new JComboBox<>(new String[] {"10 AM", "11 AM", "12 PM", "1 PM", "2 PM", "3 PM"});
        bookingTimeComboBox.setFont(new Font("Segoe UI", Font.BOLD, 11));
        bookingTimeComboBox.setBounds(10, 258, 180, 22);
        bookingInputPanel.add(bookingTimeComboBox);
        
        JLabel lblNewLabel = new JLabel("BOOKING INFORMATION");
        lblNewLabel.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setBounds(10, 0, 180, 14);
        bookingInputPanel.add(lblNewLabel);

        // Booking Table
        bookingTable = new JTable(); // Use class-level variable
        bookingTable.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
        bookingTable.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {"Booking Id", "Customer Fullname", "Model", "City", "Time", "Start Date", "End Date", "Payment Method", "Status"}
        		) {
            /**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
            public boolean isCellEditable(int row, int column) {
                return false; // make all cells non-editable
            }
        });
        bookingTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane bookingScrollPane = new JScrollPane(bookingTable);
        bookingScrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        bookingScrollPane.setBounds(220, 11, 750, 611);
        bookingPanel.add(bookingScrollPane);
        
        JPanel panel_1 = new JPanel();
        panel_1.setBounds(0, 0, 200, 661);
        contentPane.add(panel_1);
        panel_1.setBackground(new Color(44, 62, 80));
        panel_1.setLayout(null);
        
        JButton btnNewButton = new JButton("DASHBOARD");
        btnNewButton.setBackground(new Color(255, 255, 255));
        btnNewButton.setForeground(new Color(44, 62, 80));
        btnNewButton.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		tabbedPane.setSelectedIndex(0);
        	}
        });
        btnNewButton.setBounds(0, 220, 200, 50);
        panel_1.add(btnNewButton);
        
        JButton btnVehicle = new JButton("VEHICLE");
        btnVehicle.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        btnVehicle.setForeground(new Color(44, 62, 80));
        btnVehicle.setBackground(new Color(255, 255, 255));
        btnVehicle.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		tabbedPane.setSelectedIndex(1);
        	}
        });
        btnVehicle.setBounds(0, 281, 200, 50);
        panel_1.add(btnVehicle);
        
        JButton btnCustomers = new JButton("CUSTOMER");
        btnCustomers.setBackground(new Color(255, 255, 255));
        btnCustomers.setForeground(new Color(44, 62, 80));
        btnCustomers.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        btnCustomers.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		tabbedPane.setSelectedIndex(2);
        	}
        	
        });
        btnCustomers.setBounds(0, 342, 200, 50);
        panel_1.add(btnCustomers);
        
        JButton btnBooking = new JButton("BOOKING");
        btnBooking.setForeground(new Color(44, 62, 80));
        btnBooking.setFont(new Font("Segoe UI Black", Font.BOLD, 15));
        btnBooking.setBackground(new Color(255, 255, 255));
        btnBooking.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		tabbedPane.setSelectedIndex(3);
        	}
        });
        btnBooking.setBounds(0, 403, 200, 50);
        panel_1.add(btnBooking);
        
        ImageIcon logo = new ImageIcon("logo1.png");
        JLabel label = new JLabel(logo);
        label.setBounds(10, 11, 180, 172);
        panel_1.add(label);

        setVisible(true);

        
                
                // Vehicle Buttons
                JButton backVehicle = new JButton("Logout");
                backVehicle.setBounds(55, 627, 89, 23);
                panel_1.add(backVehicle);
                backVehicle.setForeground(new Color(255, 255, 255));
                backVehicle.setBackground(new Color(44, 62, 80));
                backVehicle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
                backVehicle.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        // Show Yes/No confirmation dialog
                        int result = JOptionPane.showConfirmDialog(
                            null, 
                            "Are you sure you want to logout?", // Message
                            "Exit Confirmation",             // Title
                            JOptionPane.YES_NO_OPTION        // Options
                        );

                        // Check the user's choice
                        if (result == JOptionPane.YES_OPTION) {
                            Adminlogin loginFrame = new Adminlogin(); // Replace with your login frame
                            loginFrame.setVisible(true);
                            dispose(); // Close current frame
                        }
                        // Do nothing if "No" is selected
                    }
                });
        fetchBookingData(); // Fetch initial booking data

        bookingTable.addMouseListener(new java.awt.event.MouseAdapter() {
            private int lastSelectedRow = -1;

            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int clickedRow = bookingTable.rowAtPoint(evt.getPoint());

                if (clickedRow == -1) return;

                if (clickedRow == lastSelectedRow) {
                    bookingTable.clearSelection();
                    clearBookingFields();
                    lastSelectedRow = -1;
                } else {
                    bookingTable.setRowSelectionInterval(clickedRow, clickedRow);
                    lastSelectedRow = clickedRow;

                    bookingFullNameField.setText(bookingTable.getValueAt(clickedRow, 1).toString());
                    bookingContactField.setText(bookingTable.getValueAt(clickedRow, 2).toString());
                    bookingCityComboBox.setSelectedItem(bookingTable.getValueAt(clickedRow, 3).toString());
                    bookingTimeComboBox.setSelectedItem(bookingTable.getValueAt(clickedRow, 4).toString());
                    bookingStartDateField.setText(bookingTable.getValueAt(clickedRow, 5).toString());
                    bookingEndDateField.setText(bookingTable.getValueAt(clickedRow, 6).toString());
                    bookingPaymentMethodComboBox.setSelectedItem(bookingTable.getValueAt(clickedRow, 7).toString());
                    statusComboBox.setSelectedItem(bookingTable.getValueAt(clickedRow, 8).toString());
                }
            }
        });

        
    }
    
    public void updateDashboardCounts() {
        new Thread(() -> {
            
            try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/world", "root", "jp09275348915")) {



                // Get counts
                java.util.function.Function<String, Integer> getCount = (query) -> {
                    try (PreparedStatement stmt = conn.prepareStatement(query);
                         ResultSet rs = stmt.executeQuery()) {
                        if (rs.next()) return rs.getInt(1);
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    return 0;
                };

                int totalVehicles = getCount.apply("SELECT COUNT(*) FROM vehicles");
                int totalCustomers = getCount.apply("SELECT COUNT(*) FROM customers");
                int totalBookings = getCount.apply("SELECT COUNT(*) FROM bookings");
                int rentedVehicles = getCount.apply("SELECT COUNT(*) FROM vehicles WHERE availability = 'rented'");
                int availableVehicles = getCount.apply("SELECT COUNT(*) FROM vehicles WHERE availability = 'available'");

                // Update GUI on Swing thread
                SwingUtilities.invokeLater(() -> {

                    lblTotalVehicles.setText(String.valueOf(totalVehicles));
                    lblTotalCustomers.setText(String.valueOf(totalCustomers));
                    lblTotalBookings.setText(String.valueOf(totalBookings));
                    lblRentedVehicles.setText(String.valueOf(rentedVehicles));
                    lblAvailableVehicles.setText(String.valueOf(availableVehicles));
                });

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }).start();
    }


    private void fetchVehicleData() {
        String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
        String user = "root"; // Update with your DB username
        String password = "jp09275348915"; // Update with your DB password

        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = connection.prepareStatement("SELECT * FROM vehicles");
             ResultSet rs = stmt.executeQuery()) {

            DefaultTableModel model = (DefaultTableModel) vehicleTable.getModel();
            model.setRowCount(0); // Clear existing data

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("vehicle_id"),
                    rs.getString("model"),
                    rs.getString("price"),
                    rs.getString("availability"), 
                    rs.getString("seating_capacity"),
                    rs.getString("vehicle_type"),
                    rs.getString("transmission")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addVehicle() {
        String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
        String user = "root"; // Update with your DB username
        String password = "jp09275348915"; // Update with your DB password

        // Validate fields
        if (modelField.getText().isEmpty() || priceField.getText().isEmpty() || 
            availabilityComboBox.getSelectedItem() == null || seatingCapacityField.getText().isEmpty() || 
            vehicleTypeComboBox.getSelectedItem() == null || transmissionComboBox.getSelectedItem() == null) {
            
            JOptionPane.showMessageDialog(null, "All fields must be filled out.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        

        // Check if a row is selected
        int selectedRow = vehicleTable.getSelectedRow(); // Assuming vehicleTable is your JTable

        // If a row is selected, show a message and prevent adding a new vehicle
        if (selectedRow != -1) {
            JOptionPane.showMessageDialog(null, "Cannot add a new vehicle while an existing vehicle is selected. Please deselect the row first.", "Action Not Allowed", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Show Yes/No confirmation dialog for adding a new vehicle
        int result = JOptionPane.showConfirmDialog(
            null, 
            "Are you sure you want to add this vehicle?", // Message
            "Add Confirmation",             // Title
            JOptionPane.YES_NO_OPTION       // Options
        );
        
        if (!priceField.getText().matches("\\d+") || !seatingCapacityField.getText().matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Price and Seating Capacity must be valid numbers.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (result == JOptionPane.YES_OPTION) {
            String sqlInsert = "INSERT INTO vehicles (model, price, availability, seating_capacity, vehicle_type, transmission) VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement stmt = connection.prepareStatement(sqlInsert)) {

                // Set parameters for the SQL statement
                stmt.setString(1, modelField.getText());
                stmt.setString(2, priceField.getText());
                stmt.setString(3, (String) availabilityComboBox.getSelectedItem());
                stmt.setString(4, seatingCapacityField.getText());
                stmt.setString(5, (String) vehicleTypeComboBox.getSelectedItem());
                stmt.setString(6, (String) transmissionComboBox.getSelectedItem());

                stmt.executeUpdate();

                // Show confirmation message
                JOptionPane.showMessageDialog(null, "Vehicle added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                // Refresh the vehicle data in the table
                fetchVehicleData(); // Ensure this method refreshes the table data correctly
                clearVehicleFields(); // Clear input fields
                updateDashboardCounts();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error adding vehicle: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        } else {
            // User chose not to add the vehicle
            JOptionPane.showMessageDialog(null, "Vehicle addition canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
        }
    }



    private void editVehicle() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a vehicle to edit.");
            return;
        }

        String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
        String user = "root"; // Update with your DB username
        String password = "jp09275348915"; // Update with your DB password

        String sql = "UPDATE vehicles SET model = ?, price = ?, availability = ?, seating_capacity = ?, vehicle_type = ?, transmission = ? WHERE vehicle_id = ?";

        // Show Yes/No confirmation dialog
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to edit this vehicle?",
            "Edit Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement stmt = connection.prepareStatement(sql)) {

                stmt.setString(1, modelField.getText());
                stmt.setString(2, priceField.getText());
                stmt.setString(3, (String) availabilityComboBox.getSelectedItem());
                stmt.setString(4, seatingCapacityField.getText());
                stmt.setString(5, (String) vehicleTypeComboBox.getSelectedItem());
                stmt.setString(6, (String) transmissionComboBox.getSelectedItem());
                
                stmt.setInt(7, (int) vehicleTable.getValueAt(selectedRow, 0)); // Get the ID from the selected row
                stmt.executeUpdate();

                // Show confirmation message
                JOptionPane.showMessageDialog(this, "Vehicle edited successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                fetchVehicleData(); // Refresh the table
                clearVehicleFields(); // Clear input fields
                updateDashboardCounts();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    private void deleteVehicle() {
        int[] selectedRows = vehicleTable.getSelectedRows(); // get all selected rows

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one vehicle to delete.");
            return;
        }

        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete the selected vehicle(s)?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            String url = "jdbc:mysql://localhost:3306/world";
            String user = "root";
            String password = "jp09275348915";
            String sql = "DELETE FROM vehicles WHERE vehicle_id = ?";

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement stmt = connection.prepareStatement(sql)) {

                for (int row : selectedRows) {
                    int modelRow = vehicleTable.convertRowIndexToModel(row); // get real index in model
                    int vehicleId = (int) vehicleTable.getModel().getValueAt(modelRow, 0); // column 0 = ID
                    stmt.setInt(1, vehicleId);
                    stmt.executeUpdate();
                }

                // Optional: Reset auto-increment (note: MySQL needs table to be empty or set manually)
                Statement resetStmt = connection.createStatement();
                resetStmt.execute("ALTER TABLE vehicles AUTO_INCREMENT = 1");

                JOptionPane.showMessageDialog(this, "Selected vehicle(s) deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                fetchVehicleData(); // Refresh table
                clearVehicleFields(); // Clear fields
                updateDashboardCounts(); // Update stats

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error deleting vehicles: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }



    private void clearVehicleFields() {
        modelField.setText("");
        priceField.setText("");
        seatingCapacityField.setText("");
        availabilityComboBox.setSelectedIndex(0);
        vehicleTypeComboBox.setSelectedIndex(0);
        transmissionComboBox.setSelectedIndex(0);
    }
    

    private void fetchCustomerData() {
        String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
        String user = "root"; // Update with your DB username
        String password = "jp09275348915"; // Update with your DB password

        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = connection.prepareStatement("SELECT * FROM customers");
             ResultSet rs = stmt.executeQuery()) {

            DefaultTableModel model = (DefaultTableModel) customerTable.getModel();
            model.setRowCount(0); // Clear existing data

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("customer_id"),
                    rs.getString("fullname"),
                    rs.getString("contact"),
                    rs.getString("email"),
                    rs.getString("address"),
                    rs.getString("username"),
                    rs.getString("password")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addCustomer() {
        // Validate fields
        if (fullNameField.getText().isEmpty() || contactField.getText().isEmpty() || 
            emailField.getText().isEmpty() || addressField.getText().isEmpty() || 
            usernameField.getText().isEmpty() || passwordField.getText().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "All fields must be filled out.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if a row is selected
        int selectedRow = customerTable.getSelectedRow(); // Assuming customerTable is your JTable

        // If a row is selected, show a message and prevent adding a new customer
        if (selectedRow != -1) {
            JOptionPane.showMessageDialog(this, "Cannot add a new customer while an existing customer is selected. Please deselect the row first.", "Action Not Allowed", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Show Yes/No confirmation dialog
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to add this customer?",
            "Add Confirmation",
            JOptionPane.YES_NO_OPTION
        );
        
        if (!contactField.getText().matches("\\d+")){
            JOptionPane.showMessageDialog(this, "GCash Number Input incorrect.");
            return;
        }

        if (result == JOptionPane.YES_OPTION) {
            String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
            String user = "root"; // Update with your DB username
            String password = "jp09275348915"; // Update with your DB password

            String sql = "INSERT INTO customers (fullname, contact, email, address, username, password) VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement stmt = connection.prepareStatement(sql)) {

                stmt.setString(1, fullNameField.getText());
                stmt.setString(2, contactField.getText());
                stmt.setString(3, emailField.getText());
                stmt.setString(4, addressField.getText());
                stmt.setString(5, usernameField.getText());
                stmt.setString(6, passwordField.getText());
                stmt.executeUpdate();

                // Show confirmation message
                JOptionPane.showMessageDialog(this, "Customer added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                fetchCustomerData(); // Refresh the table
                clearCustomerFields(); // Clear input fields
                updateDashboardCounts();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            // User chose not to add the customer
            JOptionPane.showMessageDialog(this, "Customer addition canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
        }
    }




    private void editCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a customer to edit.");
            return;
        }

        // Validate fields
        if (fullNameField.getText().isEmpty() || contactField.getText().isEmpty() || 
            emailField.getText().isEmpty() || addressField.getText().isEmpty() || 
            usernameField.getText().isEmpty() || passwordField.getText().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "All fields must be filled out.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Show Yes/No confirmation dialog
        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to edit this customer?",
            "Edit Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
            String user = "root"; // Update with your DB username
            String password = "jp09275348915"; // Update with your DB password

            String sql = "UPDATE customers SET fullname = ?, contact = ?, email = ?, address = ?, username = ?, password = ? WHERE customer_id = ?";

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement stmt = connection.prepareStatement(sql)) {

                stmt.setString(1, fullNameField.getText());
                stmt.setString(2, contactField.getText());
                stmt.setString(3, emailField.getText());
                stmt.setString(4, addressField.getText());
                stmt.setString(5, usernameField.getText());
                stmt.setString(6, passwordField.getText());
                stmt.setInt(7, (int) customerTable.getValueAt(selectedRow, 0)); // Get the ID from the selected row
                stmt.executeUpdate();

                // Show confirmation message
                JOptionPane.showMessageDialog(this, "Customer edited successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                fetchCustomerData(); // Refresh the table
                clearCustomerFields(); // Clear input fields
                updateDashboardCounts();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            // User chose not to edit the customer
            JOptionPane.showMessageDialog(this, "Customer edit canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
        }
    }


    private void deleteCustomer() {
        int[] selectedRows = customerTable.getSelectedRows(); // multiple selection

        if (selectedRows.length == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one customer to delete.");
            return;
        }

        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete the selected customer(s)?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            String url = "jdbc:mysql://localhost:3306/world";
            String user = "root";
            String password = "jp09275348915";
            String sql = "DELETE FROM customers WHERE customer_id = ?";

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement stmt = connection.prepareStatement(sql)) {

                for (int row : selectedRows) {
                    int modelRow = customerTable.convertRowIndexToModel(row);
                    int id = (int) customerTable.getModel().getValueAt(modelRow, 0); // Get ID from column 0
                    stmt.setInt(1, id);
                    stmt.executeUpdate();
                }

                // Optional: reset AUTO_INCREMENT
                Statement resetStmt = connection.createStatement();
                resetStmt.execute("ALTER TABLE customers AUTO_INCREMENT = 1");

                JOptionPane.showMessageDialog(this, "Selected customer(s) deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                fetchCustomerData();
                clearCustomerFields();
                updateDashboardCounts();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error deleting customer(s): " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Customer deletion canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
        }
    }


	    private void clearCustomerFields() {
	        fullNameField.setText("");
	        contactField.setText("");
	        emailField.setText("");
	        addressField.setText("");
	        usernameField.setText("");
	        passwordField.setText("");
	    }
        
        
        
        private void fetchBookingData() {
            String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
            String user = "root"; // Update with your DB username
            String password = "jp09275348915"; // Update with your DB password

            try (Connection connection = DriverManager.getConnection(url, user, password);
                 PreparedStatement stmt = connection.prepareStatement("SELECT * FROM bookings");
                 ResultSet rs = stmt.executeQuery()) {

                DefaultTableModel model = (DefaultTableModel) bookingTable.getModel();
                model.setRowCount(0); // Clear existing data

                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("booking_id"),
                        rs.getString("customer_fullname"),
                        rs.getString("model"),
                        rs.getString("city"),
                        rs.getString("time"),
                        rs.getDate("start_date"),
                        rs.getDate("end_date"),
                        rs.getString("payment_method"),
                        rs.getString("status")
                    });
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error fetching booking data: " + e.getMessage());
                e.printStackTrace();
            }
        }

        private void addBooking() {
            // Validate fields
            if (bookingFullNameField.getText().isEmpty() || bookingContactField.getText().isEmpty() ||
                bookingCityComboBox.getSelectedItem() == null || bookingTimeComboBox.getSelectedItem() == null ||
                bookingStartDateField.getText().isEmpty() || bookingEndDateField.getText().isEmpty() ||
                bookingPaymentMethodComboBox.getSelectedItem() == null) {
                
                JOptionPane.showMessageDialog(this, "All fields must be filled out.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check if a row is selected
            int selectedRow = bookingTable.getSelectedRow(); // Assuming bookingTable is your JTable

            // If a row is selected, show a message and prevent adding a new booking
            if (selectedRow != -1) {
                JOptionPane.showMessageDialog(this, "Cannot add a new booking while an existing booking is selected. Please deselect the row first.", "Action Not Allowed", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Show Yes/No confirmation dialog
            int result = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to add this booking?",
                "Add Confirmation",
                JOptionPane.YES_NO_OPTION
            );
            String datePattern = "\\d{4}-\\d{2}-\\d{2}";

            if (bookingStartDateField.getText().isEmpty() || bookingEndDateField.getText().isEmpty()|| 
                !bookingStartDateField.getText().matches(datePattern) || 
                !bookingEndDateField.getText().matches(datePattern)) {
                
            	JOptionPane.showMessageDialog(this, "Date format is not valid. (yyyy-mm-dd)", "Validation Error", JOptionPane.ERROR_MESSAGE);
            	return;
            }

            if (result == JOptionPane.YES_OPTION) {
                String sql = "INSERT INTO bookings (customer_fullname, model, city, time, start_date, end_date, payment_method, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
                String user = "root"; // Update with your DB username
                String password = "jp09275348915"; // Update with your DB password

                try (Connection connection = DriverManager.getConnection(url, user, password);
                     PreparedStatement stmt = connection.prepareStatement(sql)) {

                    stmt.setString(1, bookingFullNameField.getText());
                    stmt.setString(2, bookingContactField.getText()); // Assuming this is the model
                    stmt.setString(3, bookingCityComboBox.getSelectedItem().toString());
                    stmt.setString(4, bookingTimeComboBox.getSelectedItem().toString());
                    stmt.setDate(5, java.sql.Date.valueOf(bookingStartDateField.getText()));
                    stmt.setDate(6, java.sql.Date.valueOf(bookingEndDateField.getText()));
                    stmt.setString(7, bookingPaymentMethodComboBox.getSelectedItem().toString());
                    stmt.setString(8, "Pending"); // Default status

                    stmt.executeUpdate();

                    // Show confirmation message
                    JOptionPane.showMessageDialog(this, "Booking added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    fetchBookingData(); // Refresh the table
                    clearBookingFields(); // Clear input fields
                    updateDashboardCounts();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(this, "Error adding booking: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                // User chose not to add the booking
                JOptionPane.showMessageDialog(this, "Booking addition canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
            }
        }




        private void editBooking() {
            int selectedRow = bookingTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a booking to edit.");
                return;
            }

            // Validate fields
            if (bookingFullNameField.getText().isEmpty() || bookingContactField.getText().isEmpty() ||
                bookingCityComboBox.getSelectedItem() == null || bookingTimeComboBox.getSelectedItem() == null ||
                bookingStartDateField.getText().isEmpty() || bookingEndDateField.getText().isEmpty() ||
                bookingPaymentMethodComboBox.getSelectedItem() == null || statusComboBox.getSelectedItem() == null) {
                
                JOptionPane.showMessageDialog(this, "All fields must be filled out.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Show Yes/No confirmation dialog
            int result = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to edit this booking?",
                "Edit Confirmation",
                JOptionPane.YES_NO_OPTION
            );

            if (result == JOptionPane.YES_OPTION) {
                String sql = "UPDATE bookings SET customer_fullname = ?, model = ?, city = ?, time = ?, start_date = ?, end_date = ?, payment_method = ?, status = ? WHERE booking_id = ?";
                String url = "jdbc:mysql://localhost:3306/world"; // Update with your DB URL
                String user = "root"; // Update with your DB username
                String password = "jp09275348915"; // Update with your DB password

                try (Connection connection = DriverManager.getConnection(url, user, password);
                     PreparedStatement stmt = connection.prepareStatement(sql)) {

                    stmt.setString(1, bookingFullNameField.getText());
                    stmt.setString(2, bookingContactField.getText()); // Assuming this is the model
                    stmt.setString(3, bookingCityComboBox.getSelectedItem().toString());
                    stmt.setString(4, bookingTimeComboBox.getSelectedItem().toString());
                    stmt.setDate(5, java.sql.Date.valueOf(bookingStartDateField.getText()));
                    stmt.setDate(6, java.sql.Date.valueOf(bookingEndDateField.getText()));
                    stmt.setString(7, bookingPaymentMethodComboBox.getSelectedItem().toString());
                    stmt.setString(8, statusComboBox.getSelectedItem().toString()); // Using statusComboBox
                    stmt.setInt(9, (int) bookingTable.getValueAt(selectedRow, 0)); // Get the ID from the selected row

                    stmt.executeUpdate();

                    // Show confirmation message
                    JOptionPane.showMessageDialog(this, "Booking edited successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    fetchBookingData(); // Refresh the table
                    clearBookingFields(); // Clear input fields
                    updateDashboardCounts();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(this, "Error editing booking: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                // User chose not to edit the booking
                JOptionPane.showMessageDialog(this, "Booking edit canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
            }
        }



        private void deleteBooking() {
            int[] selectedRows = bookingTable.getSelectedRows(); // multiple selection

            if (selectedRows.length == 0) {
                JOptionPane.showMessageDialog(this, "Please select at least one booking to delete.");
                return;
            }

            int result = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete the selected booking(s)?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION
            );

            if (result == JOptionPane.YES_OPTION) {
                String url = "jdbc:mysql://localhost:3306/world";
                String user = "root";
                String password = "jp09275348915";
                String sql = "DELETE FROM bookings WHERE booking_id = ?";

                try (Connection connection = DriverManager.getConnection(url, user, password);
                     PreparedStatement stmt = connection.prepareStatement(sql)) {

                    for (int row : selectedRows) {
                        int modelRow = bookingTable.convertRowIndexToModel(row);
                        int id = (int) bookingTable.getModel().getValueAt(modelRow, 0);
                        stmt.setInt(1, id);
                        stmt.executeUpdate();
                    }

                    // Optional: reset AUTO_INCREMENT
                    Statement resetStmt = connection.createStatement();
                    resetStmt.execute("ALTER TABLE bookings AUTO_INCREMENT = 1");

                    JOptionPane.showMessageDialog(this, "Selected booking(s) deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    fetchBookingData();
                    clearBookingFields();
                    updateDashboardCounts();
                } catch (SQLException e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error deleting booking(s): " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Booking deletion canceled.", "Canceled", JOptionPane.INFORMATION_MESSAGE);
            }
        }

        private void clearBookingFields() {
            bookingFullNameField.setText("");
            bookingContactField.setText("");
            bookingCityComboBox.setSelectedIndex(0);
            bookingTimeComboBox.setSelectedIndex(0);
            bookingStartDateField.setText("");
            bookingEndDateField.setText("");
            bookingPaymentMethodComboBox.setSelectedIndex(0);
            statusComboBox.setSelectedIndex(0);
        }
}
   
