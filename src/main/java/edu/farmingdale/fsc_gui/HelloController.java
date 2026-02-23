package edu.farmingdale.fsc_gui;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeTableView;

public class HelloController {
    @FXML
    private TreeTableView<Student> studentTreeTableView;

    @FXML
    private TreeTableColumn<Student, Number> idColumn;

    @FXML
    private TreeTableColumn<Student, String> firstNameColumn;

    @FXML
    private TreeTableColumn<Student, String> lastNameColumn;

    @FXML
    private TreeTableColumn<Student, String> departmentColumn;

    @FXML
    private TreeTableColumn<Student, String> majorColumn;

    @FXML
    private TreeTableColumn<Student, String> emailColumn;

    @FXML
    private TextField firstNameTextField;

    @FXML
    private TextField lastNameTextField;

    @FXML
    private TextField departmentTextField;

    @FXML
    private TextField majorTextField;

    @FXML
    private TextField emailTextField;

    @FXML
    private TextField imageUrlTextField;

    @FXML
    private Button clearButton;

    @FXML
    private Button addButton;

    @FXML
    private Button deleteButton;

    @FXML
    private Button editButton;

    private final TreeItem<Student> rootItem = new TreeItem<>();
    private int nextId = 1;

    @FXML
    private void initialize() {
        configureColumns();

        studentTreeTableView.setRoot(rootItem);
        studentTreeTableView.setShowRoot(false);

        clearButton.setOnAction(event -> clearFormAndSelection());
        addButton.setOnAction(event -> handleAdd());
        deleteButton.setOnAction(event -> handleDelete());
        editButton.setOnAction(event -> handleEdit());

        studentTreeTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldItem, newItem) -> {
            if (newItem == null || newItem == rootItem) {
                clearForm();
                return;
            }
            Student student = newItem.getValue();
            firstNameTextField.setText(student.getFirstName());
            lastNameTextField.setText(student.getLastName());
            departmentTextField.setText(student.getDepartment());
            majorTextField.setText(student.getMajor());
            emailTextField.setText(student.getEmail());
            imageUrlTextField.setText(student.getImageUrl());
        });

        deleteButton.disableProperty().bind(studentTreeTableView.getSelectionModel().selectedItemProperty().isNull());
        editButton.disableProperty().bind(studentTreeTableView.getSelectionModel().selectedItemProperty().isNull());
    }

    private void configureColumns() {
        idColumn.setCellValueFactory(param -> param.getValue().getValue().idProperty());
        firstNameColumn.setCellValueFactory(param -> param.getValue().getValue().firstNameProperty());
        lastNameColumn.setCellValueFactory(param -> param.getValue().getValue().lastNameProperty());
        departmentColumn.setCellValueFactory(param -> param.getValue().getValue().departmentProperty());
        majorColumn.setCellValueFactory(param -> param.getValue().getValue().majorProperty());
        emailColumn.setCellValueFactory(param -> param.getValue().getValue().emailProperty());
    }

    private void handleAdd() {
        Student student = new Student(
                nextId++,
                firstNameTextField.getText().trim(),
                lastNameTextField.getText().trim(),
                departmentTextField.getText().trim(),
                majorTextField.getText().trim(),
                emailTextField.getText().trim(),
                imageUrlTextField.getText().trim()
        );

        rootItem.getChildren().add(new TreeItem<>(student));
        clearFormAndSelection();
    }

    private void handleDelete() {
        TreeItem<Student> selected = studentTreeTableView.getSelectionModel().getSelectedItem();
        if (selected == null || selected == rootItem) {
            return;
        }
        rootItem.getChildren().remove(selected);
        clearFormAndSelection();
    }

    private void handleEdit() {
        TreeItem<Student> selected = studentTreeTableView.getSelectionModel().getSelectedItem();
        if (selected == null || selected == rootItem) {
            return;
        }

        Student student = selected.getValue();
        student.setFirstName(firstNameTextField.getText().trim());
        student.setLastName(lastNameTextField.getText().trim());
        student.setDepartment(departmentTextField.getText().trim());
        student.setMajor(majorTextField.getText().trim());
        student.setEmail(emailTextField.getText().trim());
        student.setImageUrl(imageUrlTextField.getText().trim());
    }

    private void clearFormAndSelection() {
        clearForm();
        studentTreeTableView.getSelectionModel().clearSelection();
    }

    private void clearForm() {
        firstNameTextField.clear();
        lastNameTextField.clear();
        departmentTextField.clear();
        majorTextField.clear();
        emailTextField.clear();
        imageUrlTextField.clear();
    }

    public static final class Student {
        private final IntegerProperty id;
        private final StringProperty firstName;
        private final StringProperty lastName;
        private final StringProperty department;
        private final StringProperty major;
        private final StringProperty email;
        private final StringProperty imageUrl;

        public Student(int id, String firstName, String lastName, String department, String major, String email, String imageUrl) {
            this.id = new SimpleIntegerProperty(id);
            this.firstName = new SimpleStringProperty(firstName);
            this.lastName = new SimpleStringProperty(lastName);
            this.department = new SimpleStringProperty(department);
            this.major = new SimpleStringProperty(major);
            this.email = new SimpleStringProperty(email);
            this.imageUrl = new SimpleStringProperty(imageUrl);
        }

        public IntegerProperty idProperty() {
            return id;
        }

        public StringProperty firstNameProperty() {
            return firstName;
        }

        public StringProperty lastNameProperty() {
            return lastName;
        }

        public StringProperty departmentProperty() {
            return department;
        }

        public StringProperty majorProperty() {
            return major;
        }

        public StringProperty emailProperty() {
            return email;
        }

        public StringProperty imageUrlProperty() {
            return imageUrl;
        }

        public String getFirstName() {
            return firstName.get();
        }

        public void setFirstName(String value) {
            firstName.set(value);
        }

        public String getLastName() {
            return lastName.get();
        }

        public void setLastName(String value) {
            lastName.set(value);
        }

        public String getDepartment() {
            return department.get();
        }

        public void setDepartment(String value) {
            department.set(value);
        }

        public String getMajor() {
            return major.get();
        }

        public void setMajor(String value) {
            major.set(value);
        }

        public String getEmail() {
            return email.get();
        }

        public void setEmail(String value) {
            email.set(value);
        }

        public String getImageUrl() {
            return imageUrl.get();
        }

        public void setImageUrl(String value) {
            imageUrl.set(value);
        }
    }
}
