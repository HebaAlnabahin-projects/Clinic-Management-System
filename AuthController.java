public class AuthController {
    public boolean login(String username, String password) {
        // Simple logic for checking credentials
        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("Login Successful!");
            return true;
        } else {
            System.out.println("Invalid Username or Password.");
            return false;
        }
    }

}
