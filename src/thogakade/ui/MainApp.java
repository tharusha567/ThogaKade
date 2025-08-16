
package thogakade.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import thogakade.dao.CustomerDAO;
import thogakade.dao.ItemDAO;
import thogakade.model.Customer;
import thogakade.model.Item;

import java.sql.SQLException;
import java.time.LocalDate;

public class MainApp extends BorderPane {
    private final TabPane tabPane = new TabPane();

    // Customer tab controls
    private final TextField tfCid = new TextField();
    private final ComboBox<String> cbTitle = new ComboBox<>();
    private final TextField tfName = new TextField();
    private final DatePicker dpDob = new DatePicker();
    private final TextField tfSalary = new TextField();
    private final TextField tfAddress = new TextField();
    private final TextField tfCity = new TextField();
    private final TextField tfProvince = new TextField();
    private final TextField tfPostal = new TextField();
    private final TableView<Customer> tvCustomers = new TableView<>();
    private final ObservableList<Customer> customers = FXCollections.observableArrayList();

    // Item tab controls
    private final TextField tfCode = new TextField();
    private final TextField tfDesc = new TextField();
    private final TextField tfPack = new TextField();
    private final TextField tfPrice = new TextField();
    private final TextField tfQty = new TextField();
    private final TableView<Item> tvItems = new TableView<>();
    private final ObservableList<Item> items = FXCollections.observableArrayList();

    private final CustomerDAO customerDAO = new CustomerDAO();
    private final ItemDAO itemDAO = new ItemDAO();

    public MainApp() {
        setPadding(new Insets(10));
        setCenter(tabPane);
        tabPane.getTabs().addAll(buildCustomerTab(), buildItemTab());
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        refreshCustomers();
        refreshItems();
    }

    private Tab buildCustomerTab() {
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.setPadding(new Insets(10));

        cbTitle.getItems().addAll("Mr.", "Mrs.", "Ms.", "Dr.");
        dpDob.setPromptText("YYYY-MM-DD");

        int r = 0;
        form.add(new Label("Customer ID:"), 0, r); form.add(tfCid, 1, r++);
        form.add(new Label("Title:"), 0, r); form.add(cbTitle, 1, r++);
        form.add(new Label("Name:"), 0, r); form.add(tfName, 1, r++);
        form.add(new Label("DOB:"), 0, r); form.add(dpDob, 1, r++);
        form.add(new Label("Salary:"), 0, r); form.add(tfSalary, 1, r++);
        form.add(new Label("Address:"), 0, r); form.add(tfAddress, 1, r++);
        form.add(new Label("City:"), 0, r); form.add(tfCity, 1, r++);
        form.add(new Label("Province:"), 0, r); form.add(tfProvince, 1, r++);
        form.add(new Label("Postal Code:"), 0, r); form.add(tfPostal, 1, r++);

        HBox buttons = new HBox(10);
        Button btnAdd = new Button("Add");
        Button btnUpdate = new Button("Update");
        Button btnDelete = new Button("Delete");
        Button btnClear = new Button("Clear");
        buttons.getChildren().addAll(btnAdd, btnUpdate, btnDelete, btnClear);

        // Table
        TableColumn<Customer, String> c1 = new TableColumn<>("ID");
        c1.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));
        TableColumn<Customer, String> c2 = new TableColumn<>("Title");
        c2.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitle()));
        TableColumn<Customer, String> c3 = new TableColumn<>("Name");
        c3.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));
        TableColumn<Customer, String> c4 = new TableColumn<>("DOB");
        c4.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getDob())));
        TableColumn<Customer, String> c5 = new TableColumn<>("Salary");
        c5.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getSalary())));
        TableColumn<Customer, String> c6 = new TableColumn<>("City");
        c6.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCity()));
        TableColumn<Customer, String> c7 = new TableColumn<>("Province");
        c7.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getProvince()));

        tvCustomers.getColumns().addAll(c1,c2,c3,c4,c5,c6,c7);
        tvCustomers.setItems(customers);
        tvCustomers.setPrefHeight(250);

        // Events
        btnAdd.setOnAction(e -> addCustomer());
        btnUpdate.setOnAction(e -> updateCustomer());
        btnDelete.setOnAction(e -> deleteCustomer());
        btnClear.setOnAction(e -> clearCustomerForm());
        tvCustomers.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> fillCustomerForm(sel));

        VBox layout = new VBox(10, form, buttons, tvCustomers);
        layout.setPadding(new Insets(10));
        return new Tab("Customer Management", layout);
    }

    private Tab buildItemTab() {
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.setPadding(new Insets(10));

        int r = 0;
        form.add(new Label("Item Code:"), 0, r); form.add(tfCode, 1, r++);
        form.add(new Label("Description:"), 0, r); form.add(tfDesc, 1, r++);
        form.add(new Label("Pack Size:"), 0, r); form.add(tfPack, 1, r++);
        form.add(new Label("Unit Price:"), 0, r); form.add(tfPrice, 1, r++);
        form.add(new Label("Qty On Hand:"), 0, r); form.add(tfQty, 1, r++);

        HBox buttons = new HBox(10);
        Button btnAdd = new Button("Add");
        Button btnUpdate = new Button("Update");
        Button btnDelete = new Button("Delete");
        Button btnClear = new Button("Clear");
        buttons.getChildren().addAll(btnAdd, btnUpdate, btnDelete, btnClear);

        TableColumn<Item, String> c1 = new TableColumn<>("Code");
        c1.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getItemCode()));
        TableColumn<Item, String> c2 = new TableColumn<>("Description");
        c2.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDescription()));
        TableColumn<Item, String> c3 = new TableColumn<>("Pack");
        c3.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPackSize()));
        TableColumn<Item, String> c4 = new TableColumn<>("Price");
        c4.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getUnitPrice())));
        TableColumn<Item, String> c5 = new TableColumn<>("Qty");
        c5.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getQtyOnHand())));

        tvItems.getColumns().addAll(c1,c2,c3,c4,c5);
        tvItems.setItems(items);
        tvItems.setPrefHeight(250);

        btnAdd.setOnAction(e -> addItem());
        btnUpdate.setOnAction(e -> updateItem());
        btnDelete.setOnAction(e -> deleteItem());
        btnClear.setOnAction(e -> clearItemForm());
        tvItems.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> fillItemForm(sel));

        VBox layout = new VBox(10, form, buttons, tvItems);
        layout.setPadding(new Insets(10));
        return new Tab("Item Management", layout);
    }

    // -------------------- Customer Helpers --------------------
    private void refreshCustomers() {
        customers.clear();
        try {
            customers.addAll(customerDAO.getAll());
        } catch (SQLException ex) {
            showError("Load Customers Failed: " + ex.getMessage());
        }
    }

    private void addCustomer() {
        if (tfCid.getText().isEmpty() || cbTitle.getValue() == null || tfName.getText().isEmpty() || dpDob.getValue() == null) {
            showWarn("Please fill ID, Title, Name, and DOB.");
            return;
        }
        try {
            Customer c = new Customer(
                    tfCid.getText().trim(),
                    cbTitle.getValue(),
                    tfName.getText().trim(),
                    dpDob.getValue(),
                    parseDouble(tfSalary.getText()),
                    tfAddress.getText().trim(),
                    tfCity.getText().trim(),
                    tfProvince.getText().trim(),
                    tfPostal.getText().trim()
            );
            if (customerDAO.add(c)) {
                showInfo("Customer added.");
                refreshCustomers();
                clearCustomerForm();
            } else {
                showWarn("Add failed.");
            }
        } catch (SQLException ex) {
            showError("Add failed: " + ex.getMessage());
        }
    }

    private void updateCustomer() {
        if (tfCid.getText().isEmpty()) {
            showWarn("Enter/select Customer ID.");
            return;
        }
        try {
            Customer c = new Customer(
                    tfCid.getText().trim(),
                    cbTitle.getValue(),
                    tfName.getText().trim(),
                    dpDob.getValue(),
                    parseDouble(tfSalary.getText()),
                    tfAddress.getText().trim(),
                    tfCity.getText().trim(),
                    tfProvince.getText().trim(),
                    tfPostal.getText().trim()
            );
            if (customerDAO.update(c)) {
                showInfo("Customer updated.");
                refreshCustomers();
            } else {
                showWarn("Update failed.");
            }
        } catch (SQLException ex) {
            showError("Update failed: " + ex.getMessage());
        }
    }

    private void deleteCustomer() {
        String id = tfCid.getText().trim();
        if (id.isEmpty()) {
            showWarn("Enter/select Customer ID.");
            return;
        }
        try {
            if (customerDAO.delete(id)) {
                showInfo("Customer deleted.");
                refreshCustomers();
                clearCustomerForm();
            } else {
                showWarn("Delete failed.");
            }
        } catch (SQLException ex) {
            showError("Delete failed: " + ex.getMessage());
        }
    }

    private void fillCustomerForm(Customer c) {
        if (c == null) return;
        tfCid.setText(c.getId());
        cbTitle.setValue(c.getTitle());
        tfName.setText(c.getName());
        dpDob.setValue(c.getDob());
        tfSalary.setText(String.valueOf(c.getSalary()));
        tfAddress.setText(c.getAddress());
        tfCity.setText(c.getCity());
        tfProvince.setText(c.getProvince());
        tfPostal.setText(c.getPostalCode());
    }

    private void clearCustomerForm() {
        tfCid.clear(); cbTitle.setValue(null); tfName.clear(); dpDob.setValue((LocalDate)null);
        tfSalary.clear(); tfAddress.clear(); tfCity.clear(); tfProvince.clear(); tfPostal.clear();
        tvCustomers.getSelectionModel().clearSelection();
    }

    // -------------------- Item Helpers --------------------
    private void refreshItems() {
        items.clear();
        try {
            items.addAll(itemDAO.getAll());
        } catch (SQLException ex) {
            showError("Load Items Failed: " + ex.getMessage());
        }
    }

    private void addItem() {
        if (tfCode.getText().isEmpty() || tfDesc.getText().isEmpty()) {
            showWarn("Please fill Item Code and Description.");
            return;
        }
        try {
            Item i = new Item(
                    tfCode.getText().trim(),
                    tfDesc.getText().trim(),
                    tfPack.getText().trim(),
                    parseDouble(tfPrice.getText()),
                    parseInt(tfQty.getText())
            );
            if (itemDAO.add(i)) {
                showInfo("Item added.");
                refreshItems();
                clearItemForm();
            } else {
                showWarn("Add failed.");
            }
        } catch (SQLException ex) {
            showError("Add failed: " + ex.getMessage());
        }
    }

    private void updateItem() {
        if (tfCode.getText().isEmpty()) {
            showWarn("Enter/select Item Code.");
            return;
        }
        try {
            Item i = new Item(
                    tfCode.getText().trim(),
                    tfDesc.getText().trim(),
                    tfPack.getText().trim(),
                    parseDouble(tfPrice.getText()),
                    parseInt(tfQty.getText())
            );
            if (itemDAO.update(i)) {
                showInfo("Item updated.");
                refreshItems();
            } else {
                showWarn("Update failed.");
            }
        } catch (SQLException ex) {
            showError("Update failed: " + ex.getMessage());
        }
    }

    private void deleteItem() {
        String code = tfCode.getText().trim();
        if (code.isEmpty()) {
            showWarn("Enter/select Item Code.");
            return;
        }
        try {
            if (itemDAO.delete(code)) {
                showInfo("Item deleted.");
                refreshItems();
                clearItemForm();
            } else {
                showWarn("Delete failed.");
            }
        } catch (SQLException ex) {
            showError("Delete failed: " + ex.getMessage());
        }
    }

    private void fillItemForm(Item i) {
        if (i == null) return;
        tfCode.setText(i.getItemCode());
        tfDesc.setText(i.getDescription());
        tfPack.setText(i.getPackSize());
        tfPrice.setText(String.valueOf(i.getUnitPrice()));
        tfQty.setText(String.valueOf(i.getQtyOnHand()));
    }

    private void clearItemForm() {
        tfCode.clear(); tfDesc.clear(); tfPack.clear(); tfPrice.clear(); tfQty.clear();
        tvItems.getSelectionModel().clearSelection();
    }

    // -------------------- Utils --------------------
    private void showInfo(String msg) { new Alert(Alert.AlertType.INFORMATION, msg).showAndWait(); }
    private void showWarn(String msg) { new Alert(Alert.AlertType.WARNING, msg).showAndWait(); }
    private void showError(String msg) { new Alert(Alert.AlertType.ERROR, msg).showAndWait(); }
    private double parseDouble(String s) { try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0.0; } }
    private int parseInt(String s) { try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; } }
}
