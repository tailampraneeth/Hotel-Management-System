package hotel;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.*;
import javafx.beans.value.ObservableValue;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.*;

import java.util.ArrayList;

// WEEK 9: JavaFX  Stage, Scene, Controls, Event Handling, Layouts
public class HotelApp extends Application {

    //  Data layer 
    private final HotelDataStore  store   = HotelDataStore.getInstance();
    private final BookingService  service = new BookingService(store);

    //  Observable lists (JavaFX binding) 
    private ObservableList<Room>     roomsData;
    private ObservableList<Customer> customersData;
    private ObservableList<Booking>  bookingsData;

    //  Tables 
    private TableView<Room>     roomsTable;
    private TableView<Customer> customersTable;
    private TableView<Booking>  bookingsTable;

    //  Dashboard labels 
    private Label lblTotalRooms, lblAvailRooms, lblOccupied, lblBookings;

    //  Log area 
    private TextArea logArea;

    // 
    @Override
    public void start(Stage stage) {

        roomsData     = FXCollections.observableArrayList(store.getAllRooms());
        customersData = FXCollections.observableArrayList(store.getAllCustomers());
        bookingsData  = FXCollections.observableArrayList(store.getAllBookings());

        // WEEK 9: BorderPane root layout
        BorderPane root = new BorderPane();
        root.setTop(buildHeader());
        root.setCenter(buildTabPane());
        root.setStyle("-fx-background-color: #f0f4f8;");

        // WEEK 9: Scene and Stage
        Scene scene = new Scene(root, 1100, 700);
        stage.setTitle("Hotel Management System  OOSD Lab (Weeks 19)");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.show();

        FileManager.logActivity("Application started.");
    }

    //  Header 
    private HBox buildHeader() {
        // WEEK 9: HBox layout
        HBox header = new HBox(20);
        header.setPadding(new Insets(14, 20, 14, 20));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: #1a237e;");

        Label title = new Label("  The Grand Budapest Hotel");
        title.setFont(Font.font("SansSerif", FontWeight.BOLD, 20));
        title.setTextFill(Color.WHITE);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        lblTotalRooms = statLabel("Total Rooms",     String.valueOf(store.getAllRooms().size()));
        lblAvailRooms = statLabel("Available",        String.valueOf(store.countAvailable()));
        lblOccupied   = statLabel("Occupied",         String.valueOf(store.countOccupied()));
        lblBookings   = statLabel("Total Bookings",   String.valueOf(store.getAllBookings().size()));

        header.getChildren().addAll(title, spacer, lblTotalRooms, lblAvailRooms, lblOccupied, lblBookings);
        return header;
    }

    private Label statLabel(String key, String val) {
        Label l = new Label(key + ": " + val);
        l.setFont(Font.font("SansSerif", 13));
        l.setTextFill(Color.LIGHTCYAN);
        l.setPadding(new Insets(0, 10, 0, 10));
        return l;
    }

    //  TabPane 
    private TabPane buildTabPane() {
        // WEEK 9: TabPane
        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        tabs.getTabs().addAll(
            buildDashboardTab(),
            buildRoomsTab(),
            buildCustomersTab(),
            buildBookingsTab(),
            buildLogTab()
        );
        return tabs;
    }

    //  TAB 1: Dashboard 
    private Tab buildDashboardTab() {
        Tab tab = new Tab("  Dashboard");

        // WEEK 9: GridPane layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(20);
        grid.setVgap(20);
        grid.setAlignment(Pos.TOP_CENTER);

        grid.add(dashCard("Total Rooms",      String.valueOf(store.getAllRooms().size()),  "#3949ab"), 0, 0);
        grid.add(dashCard("Available Rooms",  String.valueOf(store.countAvailable()),       "#2e7d32"), 1, 0);
        grid.add(dashCard("Occupied Rooms",   String.valueOf(store.countOccupied()),        "#c62828"), 2, 0);
        grid.add(dashCard("Total Customers",  String.valueOf(store.getAllCustomers().size()),"#6a1b9a"), 0, 1);
        grid.add(dashCard("Total Bookings",   String.valueOf(store.getAllBookings().size()), "#00695c"), 1, 1);

        // WEEK 7: Generic Pair display
        VBox pairBox = new VBox(8);
        pairBox.setPadding(new Insets(14));
        pairBox.setStyle("-fx-background-color:white;-fx-border-color:#90caf9;-fx-border-radius:6;-fx-background-radius:6;");
        Label pairTitle = new Label(" Room-Price Pairs (Generics  Week 7)");
        pairTitle.setFont(Font.font("SansSerif", FontWeight.BOLD, 13));
        pairBox.getChildren().add(pairTitle);

        for (RoomType rt : RoomType.values()) {
            // WEEK 7: Using Pair<T, U> and GenericUtils
            Pair<String, Double> p = new Pair<>(rt.getDisplayName(), rt.getPricePerNight());
            String info = GenericUtils.formatInfo(p.getFirst(), "" + p.getSecond());
            pairBox.getChildren().add(new Label("  " + info));
        }
        // WEEK 7: Bounded generic method example
        double sample = GenericUtils.computeTotal(3500.0, 3);
        pairBox.getChildren().add(new Label("  Deluxe  3 nights = " + sample + "  (Bounded Generic)"));

        grid.add(pairBox, 2, 1);

        // WEEK 2: Enum display
        VBox enumBox = new VBox(6);
        enumBox.setPadding(new Insets(14));
        enumBox.setStyle("-fx-background-color:white;-fx-border-color:#a5d6a7;-fx-border-radius:6;-fx-background-radius:6;");
        Label enumTitle = new Label(" Room Types & Rates (Enum  Week 2)");
        enumTitle.setFont(Font.font("SansSerif", FontWeight.BOLD, 13));
        enumBox.getChildren().add(enumTitle);
        for (RoomType rt : RoomType.values()) {
            // WEEK 2: enum methods
            enumBox.getChildren().add(new Label(
                String.format("  %s    %.0f/night  (3-night cost: %.0f)",
                    rt.getDisplayName(), rt.getPricePerNight(), rt.calculateCost(3))));
        }
        grid.add(enumBox, 0, 2, 3, 1);

        // WEEK 3: Background housekeeping thread demo button
        Button btnThread = styledBtn("  Run Housekeeping Thread (Week 3)", "#455a64");
        btnThread.setOnAction(e -> runHousekeepingDemo());
        grid.add(btnThread, 0, 3, 2, 1);

        // WEEK 6: Export room report
        Button btnExport = styledBtn("  Serialize Bookings & Export Report (Week 6)", "#00838f");
        btnExport.setOnAction(e -> {
            FileManager.saveBookings(store.getAllBookings());
            FileManager.exportRoomReport(store.getAllRooms());
            FileManager.logActivity("Data serialized. Room report exported.");
            showInfo("Saved", "Bookings serialized.\nRoom report written to room_report.txt.");
        });
        grid.add(btnExport, 2, 3);

        ScrollPane sp = new ScrollPane(grid);
        sp.setFitToWidth(true);
        tab.setContent(sp);
        return tab;
    }

    private VBox dashCard(String title, String value, String color) {
        VBox card = new VBox(6);
        card.setPrefSize(200, 90);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(12));
        card.setStyle("-fx-background-color:" + color + ";-fx-background-radius:8;");
        Label lbl = new Label(value);
        lbl.setFont(Font.font("SansSerif", FontWeight.BOLD, 28));
        lbl.setTextFill(Color.WHITE);
        Label sub = new Label(title);
        sub.setFont(Font.font("SansSerif", 12));
        sub.setTextFill(Color.WHITE);
        card.getChildren().addAll(lbl, sub);
        return card;
    }

    //  TAB 2: Room Management 
    private Tab buildRoomsTab() {
        Tab tab = new Tab("  Room Management");

        // WEEK 9: TableView
        roomsTable = new TableView<>();
        roomsTable.setItems(roomsData);
        roomsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        roomsTable.getColumns().addAll(
            col("Room #",       r -> new SimpleIntegerProperty(r.getRoomNumber()).asObject()),
            col("Type",         r -> new SimpleStringProperty(r.getRoomType().getDisplayName())),
            col("Description",  r -> new SimpleStringProperty(r.getRoomDescription())),
            col("Tariff (/night)", r -> new SimpleDoubleProperty(r.calculateTariff()).asObject()),
            col("Status",       r -> new SimpleStringProperty(r.getAvailabilityStatus())),
            col("Guest",        r -> new SimpleStringProperty(r.getGuestName()))
        );

        // WEEK 9: GridPane form for adding a room
        GridPane form = new GridPane();
        form.setHgap(10); form.setVgap(8);
        form.setPadding(new Insets(12, 12, 8, 12));

        TextField txtRoomNo = new TextField();  txtRoomNo.setPromptText("Room Number");
        ComboBox<String> cmbType = new ComboBox<>();  // WEEK 9: ComboBox
        cmbType.getItems().addAll("Standard (Non-AC)", "Standard (AC)", "Deluxe", "Deluxe+Breakfast", "Luxury");
        cmbType.setValue("Standard (Non-AC)");

        form.add(new Label("Room No:"), 0, 0); form.add(txtRoomNo, 1, 0);
        form.add(new Label("Room Type:"), 0, 1); form.add(cmbType, 1, 1);

        Button btnAdd   = styledBtn(" Add Room", "#2e7d32");
        Button btnSort  = styledBtn(" Sort by Price", "#1565c0");
        Button btnClear = styledBtn(" Clear", "#b71c1c");
        HBox btnRow = new HBox(10, btnAdd, btnSort, btnClear);
        btnRow.setPadding(new Insets(0, 0, 6, 12));

        // WEEK 9: Event handling
        btnAdd.setOnAction(e -> {
            String noStr = txtRoomNo.getText().trim();
            if (noStr.isEmpty()) { showError("Input Error", "Enter a room number."); return; }
            try {
                int num = Integer.parseInt(noStr);
                if (store.getRoomByNumber(num) != null) { showError("Duplicate", "Room " + num + " already exists."); return; }
                Room room = switch (cmbType.getValue()) {
                    case "Standard (AC)"     -> new StandardRoom(num, true);
                    case "Deluxe"            -> new DeluxeRoom(num, true, false);
                    case "Deluxe+Breakfast"  -> new DeluxeRoom(num, true, true);
                    case "Luxury"            -> new LuxuryRoom(num);
                    default                  -> new StandardRoom(num, false);
                };
                store.addRoom(room);
                refreshAll();
                txtRoomNo.clear();
                FileManager.logActivity("Added Room " + num + " [" + cmbType.getValue() + "]");
                showInfo("Added", "Room " + num + " added successfully.");
            } catch (NumberFormatException ex) { showError("Input Error", "Room number must be numeric."); }
        });

        btnSort.setOnAction(e -> {
            ArrayList<Room> sorted = store.getRoomsSortedByPrice(); // Week 8: Collections.sort()
            roomsData.setAll(sorted);
        });

        btnClear.setOnAction(e -> roomsData.setAll(store.getAllRooms()));

        VBox content = new VBox(6, form, btnRow, roomsTable);
        VBox.setVgrow(roomsTable, Priority.ALWAYS);
        content.setPadding(new Insets(6));
        tab.setContent(content);
        return tab;
    }

    //  TAB 3: Customer Management 
    private Tab buildCustomersTab() {
        Tab tab = new Tab("  Customers");

        customersTable = new TableView<>();
        customersTable.setItems(customersData);
        customersTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        customersTable.getColumns().addAll(
            col("Customer ID",  c -> new SimpleIntegerProperty(c.getCustomerId()).asObject()),
            col("Name",         c -> new SimpleStringProperty(c.getName())),
            col("Contact",      c -> new SimpleStringProperty(c.getContactNumber())),
            col("Status",       c -> new SimpleStringProperty(c.getStatus())),
            col("Days Stay",    c -> new SimpleIntegerProperty(c.getDaysStay()).asObject())
        );

        // WEEK 9: GridPane form
        GridPane form = new GridPane();
        form.setHgap(10); form.setVgap(8);
        form.setPadding(new Insets(12));

        TextField txtName    = new TextField(); txtName.setPromptText("Guest Name");
        TextField txtContact = new TextField(); txtContact.setPromptText("Contact Number");

        form.add(new Label("Name:"),    0, 0); form.add(txtName,    1, 0);
        form.add(new Label("Contact:"), 0, 1); form.add(txtContact, 1, 1);

        Button btnAdd = styledBtn(" Add Customer", "#2e7d32");
        btnAdd.setOnAction(e -> {
            String nm = txtName.getText().trim();
            String ct = txtContact.getText().trim();
            if (nm.isEmpty() || ct.isEmpty()) { showError("Input Error", "All fields are required."); return; }
            Customer c = store.addCustomer(nm, ct);
            refreshAll();
            txtName.clear(); txtContact.clear();
            FileManager.logActivity("Added Customer: " + nm + " (ID " + c.getCustomerId() + ")");
            showInfo("Added", "Customer '" + nm + "' registered.");
        });

        HBox btnRow = new HBox(10, btnAdd);
        btnRow.setPadding(new Insets(0, 0, 6, 12));

        // WEEK 1: Polymorphism demo via abstract class reference
        TextArea polyDemo = new TextArea();
        polyDemo.setEditable(false);
        polyDemo.setPrefHeight(90);
        polyDemo.setStyle("-fx-font-family: monospace; -fx-font-size: 11px;");
        polyDemo.setText(buildPolymorphismDemo());  // Week 1: runtime polymorphism

        Label polyLabel = new Label(" Runtime Polymorphism Demo (Week 1)  calculateTariff() via base class ref:");
        polyLabel.setFont(Font.font("SansSerif", FontWeight.BOLD, 12));

        VBox content = new VBox(6, form, btnRow, customersTable, polyLabel, polyDemo);
        VBox.setVgrow(customersTable, Priority.ALWAYS);
        content.setPadding(new Insets(6));
        tab.setContent(content);
        return tab;
    }

    // WEEK 1: Runtime polymorphism  abstract class reference
    private String buildPolymorphismDemo() {
        StringBuilder sb = new StringBuilder();
        Room[] rooms = {
            new StandardRoom(999),
            new DeluxeRoom(998, true, true),
            new LuxuryRoom(997)
        };
        for (Room r : rooms) {   // base-class reference, runtime dispatch
            sb.append(String.format("  Room (%-12s)  calculateTariff() = %.0f%n",
                    r.getClass().getSimpleName(), r.calculateTariff()));
        }
        return sb.toString();
    }

    //  TAB 4: Booking & Checkout 
    private Tab buildBookingsTab() {
        Tab tab = new Tab("  Bookings");

        bookingsTable = new TableView<>();
        bookingsTable.setItems(bookingsData);
        bookingsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        bookingsTable.getColumns().addAll(
            col("Booking #",    b -> new SimpleIntegerProperty(b.getBookingId()).asObject()),
            col("Guest",        b -> new SimpleStringProperty(b.getGuestName())),
            col("Room #",       b -> new SimpleIntegerProperty(b.getRoomNumber()).asObject()),
            col("Room Type",    b -> new SimpleStringProperty(b.getRoomDescription())),
            col("Nights",       b -> new SimpleIntegerProperty(b.getDaysStay()).asObject()),
            col("Total ()",    b -> new SimpleDoubleProperty(b.getTotalAmount()).asObject()),
            col("Date",         b -> new SimpleStringProperty(b.getBookingDate()))
        );

        //  Book Room Form 
        GridPane bookForm = new GridPane();
        bookForm.setHgap(10); bookForm.setVgap(8);
        bookForm.setPadding(new Insets(12));

        ComboBox<String> cmbCustomer = new ComboBox<>();
        ComboBox<String> cmbRoom     = new ComboBox<>();
        Spinner<Integer> spnNights   = new Spinner<>(1, 30, 1);
        spnNights.setEditable(true);
        spnNights.setPrefWidth(80);

        refreshBookingCombos(cmbCustomer, cmbRoom);

        bookForm.add(new Label("Customer:"),      0, 0); bookForm.add(cmbCustomer, 1, 0);
        bookForm.add(new Label("Available Room:"), 0, 1); bookForm.add(cmbRoom,    1, 1);
        bookForm.add(new Label("Nights:"),        0, 2); bookForm.add(spnNights,   1, 2);

        Button btnBook = styledBtn(" Book Room", "#1b5e20");
        btnBook.setOnAction(e -> {
            String custSel = cmbCustomer.getValue();
            String roomSel = cmbRoom.getValue();
            if (custSel == null || roomSel == null) { showError("Select", "Choose a customer and a room."); return; }
            int custId = Integer.parseInt(custSel.split(" ")[0]);
            int roomNo = Integer.parseInt(roomSel.split(" ")[0]);
            Customer c = store.getCustomerById(custId);
            Room     r = store.getRoomByNumber(roomNo);
            if (c == null || r == null) { showError("Not Found", "Customer or Room not found."); return; }
            if (c.isCheckedIn()) { showError("Already Booked", c.getName() + " is already checked in."); return; }

            // WEEK 3+4: Run booking through synchronized service on a thread
            Thread t = new Thread(() -> {
                Booking b = service.processBooking(c, r, spnNights.getValue());
                Platform.runLater(() -> {
                    if (b != null) {
                        refreshAll();
                        refreshBookingCombos(cmbCustomer, cmbRoom);
                        showInfo("Booked!", b.toString());
                    } else {
                        showError("Failed", "Room is already occupied.");
                    }
                });
            }, "BookingThread");
            t.setDaemon(true);
            t.start(); // WEEK 3: start()
        });

        //  Checkout Form 
        GridPane checkoutForm = new GridPane();
        checkoutForm.setHgap(10); checkoutForm.setVgap(8);
        checkoutForm.setPadding(new Insets(12));

        ComboBox<String> cmbOccupied = new ComboBox<>();
        refreshOccupiedCombo(cmbOccupied);

        checkoutForm.add(new Label("Occupied Room:"), 0, 0);
        checkoutForm.add(cmbOccupied, 1, 0);

        Button btnCheckout = styledBtn(" Checkout", "#b71c1c");
        btnCheckout.setOnAction(e -> {
            String sel = cmbOccupied.getValue();
            if (sel == null) { showError("Select", "Choose a room to checkout."); return; }
            int roomNo = Integer.parseInt(sel.split(" ")[0]);
            boolean ok = service.processCheckout(roomNo); // Week 4: synchronized
            if (ok) {
                refreshAll();
                refreshBookingCombos(cmbCustomer, cmbRoom);
                refreshOccupiedCombo(cmbOccupied);
                showInfo("Checked Out", "Room " + roomNo + " is now available.");
            } else showError("Error", "Checkout failed.");
        });

        Label lblBook = sectionLabel(" New Booking");
        Label lblOut  = sectionLabel(" Checkout");

        HBox row1 = new HBox(20, new VBox(4, lblBook, bookForm, new HBox(btnBook)),
                                 new VBox(4, lblOut,  checkoutForm, new HBox(btnCheckout)));
        row1.setPadding(new Insets(6));

        VBox content = new VBox(8, row1, sectionLabel(" All Bookings"), bookingsTable);
        VBox.setVgrow(bookingsTable, Priority.ALWAYS);
        content.setPadding(new Insets(6));
        tab.setContent(content);
        return tab;
    }

    //  TAB 5: Activity Log 
    private Tab buildLogTab() {
        Tab tab = new Tab("  Activity Log");

        logArea = new TextArea();
        logArea.setEditable(false);
        logArea.setStyle("-fx-font-family: monospace; -fx-font-size: 12px;");
        logArea.setText(FileManager.readLog()); // WEEK 5: FileReader

        Button btnRefresh = styledBtn(" Refresh Log", "#1565c0");
        btnRefresh.setOnAction(e -> logArea.setText(FileManager.readLog()));

        Button btnClear = styledBtn(" Clear Log File", "#b71c1c");
        btnClear.setOnAction(e -> {
            new java.io.File("hotel_log.txt").delete();
            logArea.clear();
        });

        // WEEK 8: display all bookings list using Iterator
        TextArea iterDemo = new TextArea();
        iterDemo.setEditable(false);
        iterDemo.setPrefHeight(90);
        iterDemo.setStyle("-fx-font-family: monospace; -fx-font-size: 11px;");

        Button btnIter = styledBtn(" Show Bookings via Iterator (Week 8)", "#4a148c");
        btnIter.setOnAction(e -> {
            StringBuilder sb = new StringBuilder("Bookings via Iterator:\n");
            java.util.Iterator<Booking> it = store.getAllBookings().iterator(); // Week 8
            while (it.hasNext()) sb.append("  ").append(it.next()).append("\n");
            if (!store.getAllBookings().iterator().hasNext()) sb.append("  (no bookings yet)");
            iterDemo.setText(sb.toString());
        });

        HBox btnRow = new HBox(10, btnRefresh, btnClear, btnIter);
        btnRow.setPadding(new Insets(6, 6, 4, 6));

        VBox content = new VBox(6, sectionLabel(" File Log (FileWriter/FileReader  Week 5)"),
                                    btnRow, logArea,
                                    sectionLabel(" Iterator Demo (Week 8)"), iterDemo);
        VBox.setVgrow(logArea, Priority.ALWAYS);
        content.setPadding(new Insets(6));
        tab.setContent(content);
        return tab;
    }

    //  Thread demo 
    private void runHousekeepingDemo() {
        // WEEK 3: Thread via Thread class + Runnable
        BookingService.HousekeepingThread ht1 =
            new BookingService.HousekeepingThread("Room 101", msg ->
                Platform.runLater(() -> FileManager.logActivity("[Housekeeping] " + msg)));
        Thread ht2 = BookingService.createServiceThread("Room Inspection", msg ->
            Platform.runLater(() -> FileManager.logActivity("[Service] " + msg)));

        ht1.setDaemon(true);
        ht2.setDaemon(true);
        ht1.start(); // WEEK 3
        ht2.start(); // WEEK 3

        try { ht1.join(3000); } // WEEK 3: join()
        catch (InterruptedException ignored) {}

        showInfo("Threads", "Housekeeping threads launched.\nCheck the Activity Log tab.");
    }

    //  Helpers 
    private void refreshAll() {
        roomsData.setAll(store.getAllRooms());
        customersData.setAll(store.getAllCustomers());
        bookingsData.setAll(store.getAllBookings());
        long avail = store.countAvailable();
        long occ   = store.countOccupied();
        lblAvailRooms.setText("Available: " + avail);
        lblOccupied.setText("Occupied: " + occ);
        lblBookings.setText("Total Bookings: " + store.getAllBookings().size());
        lblTotalRooms.setText("Total Rooms: " + store.getAllRooms().size());
    }

    private void refreshBookingCombos(ComboBox<String> cmbCust, ComboBox<String> cmbRoom) {
        cmbCust.getItems().clear();
        store.getAllCustomers().stream()
             .filter(c -> !c.isCheckedIn())
             .forEach(c -> cmbCust.getItems().add(c.getCustomerId() + "  " + c.getName()));
        cmbRoom.getItems().clear();
        store.getAvailableRooms()
             .forEach(r -> cmbRoom.getItems().add(r.getRoomNumber() + "  " + r.getRoomDescription() + " (" + r.calculateTariff() + ")"));
    }

    private void refreshOccupiedCombo(ComboBox<String> cmb) {
        cmb.getItems().clear();
        store.getAllRooms().stream()
             .filter(Room::isBooked)
             .forEach(r -> cmb.getItems().add(r.getRoomNumber() + "  " + r.getGuestName()));
    }

    // WEEK 9: Generic TableColumn helper using lambda cell value factory
    private <S, T> TableColumn<S, T> col(String title, javafx.util.Callback<S, ObservableValue<T>> factory) {
        TableColumn<S, T> col = new TableColumn<>(title);
        col.setCellValueFactory(data -> factory.call(data.getValue()));
        return col;
    }

    private Button styledBtn(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color:" + color + ";-fx-text-fill:white;-fx-font-size:12px;-fx-background-radius:4;");
        btn.setPadding(new Insets(7, 14, 7, 14));
        return btn;
    }

    private Label sectionLabel(String text) {
        Label l = new Label(text);
        l.setFont(Font.font("SansSerif", FontWeight.BOLD, 13));
        l.setPadding(new Insets(6, 0, 2, 6));
        return l;
    }

    private void showInfo(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setTitle(title);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void showError(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setTitle(title);
        a.setHeaderText(null);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
