package journal;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label loginMessage;

    @FXML
    private void handleLogin(ActionEvent event) {
        String user = usernameField.getText().trim();
        String pass = passwordField.getText().trim();

        if (DBUtil.validateLogin(user, pass)) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("review.fxml"));
                Parent root = loader.load();

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Journal Reviews");
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
                loginMessage.setText("Failed to load review page.");
            }
        } else {
            loginMessage.setText("Invalid credentials.");
        }
    }
}
