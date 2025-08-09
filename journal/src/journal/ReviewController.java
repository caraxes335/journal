package journal;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.sql.*;

public class ReviewController {

    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextArea reviewArea;

    @FXML private TableView<JournalReview> reviewTable;
    @FXML private TableColumn<JournalReview, String> titleCol;
    @FXML private TableColumn<JournalReview, String> authorCol;
    @FXML private TableColumn<JournalReview, String> reviewCol;

    private ObservableList<JournalReview> reviews = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        titleCol.setCellValueFactory(data -> data.getValue().titleProperty());
        authorCol.setCellValueFactory(data -> data.getValue().authorProperty());
        reviewCol.setCellValueFactory(data -> data.getValue().reviewProperty());

        reviewTable.setItems(reviews);

        reviewTable.setOnMouseClicked(this::populateForm);

        loadReviews();
    }

    private void loadReviews() {
        reviews.clear();

        String sql = "SELECT * FROM reviews";

        try (Connection conn = DBUtil.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                reviews.add(new JournalReview(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("review")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Database Error", "Failed to load reviews.");
        }
    }

    @FXML
    private void handleAdd() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String reviewText = reviewArea.getText().trim();

        if (title.isEmpty() || author.isEmpty() || reviewText.isEmpty()) {
            showAlert("Validation Error", "Please fill in all fields.");
            return;
        }

        String sql = "INSERT INTO reviews (title, author, review) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, reviewText);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                showAlert("Success", "Review added successfully.");
                clearForm();
                loadReviews();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Database Error", "Failed to add review.");
        }
    }

    @FXML
    private void handleUpdate() {
        JournalReview selected = reviewTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "No review selected.");
            return;
        }

        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String reviewText = reviewArea.getText().trim();

        if (title.isEmpty() || author.isEmpty() || reviewText.isEmpty()) {
            showAlert("Validation Error", "Please fill in all fields.");
            return;
        }

        String sql = "UPDATE reviews SET title = ?, author = ?, review = ? WHERE id = ?";

        try (Connection conn = DBUtil.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, reviewText);
            pstmt.setInt(4, selected.getId());

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                showAlert("Success", "Review updated successfully.");
                clearForm();
                loadReviews();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Database Error", "Failed to update review.");
        }
    }

    @FXML
    private void handleDelete() {
        JournalReview selected = reviewTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Selection Error", "No review selected.");
            return;
        }

        String sql = "DELETE FROM reviews WHERE id = ?";

        try (Connection conn = DBUtil.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, selected.getId());

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                showAlert("Success", "Review deleted successfully.");
                clearForm();
                loadReviews();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Database Error", "Failed to delete review.");
        }
    }

    @FXML
    private void clearForm() {
        titleField.clear();
        authorField.clear();
        reviewArea.clear();
        reviewTable.getSelectionModel().clearSelection();
    }

    private void populateForm(MouseEvent event) {
        JournalReview selected = reviewTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            titleField.setText(selected.getTitle());
            authorField.setText(selected.getAuthor());
            reviewArea.setText(selected.getReview());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
