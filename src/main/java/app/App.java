package app;

import java.awt.EventQueue;
import view.LoginView;

public class App {

    public static void main(String[] args) {
        
        EventQueue.invokeLater(() -> {
            
            LoginView loginScreen = new LoginView();
            
        });
    }
}
