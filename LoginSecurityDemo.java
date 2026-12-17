class LoginUser {
    public static int maxAttempts;

    public String username;
    public int loginAttempts;
    public boolean isLocked;
    private String password;

    static {
        maxAttempts = 3;
        System.out.println("Security policy loaded. Maximum login attempts: " + maxAttempts);
    }

    public LoginUser(String username, String password) {
        this.username = username;
        this.password = password;
        this.loginAttempts = 0;
        this.isLocked = false;
    }

    public static boolean canAttemptLogin(LoginUser user) {
        return !user.isLocked && user.loginAttempts < maxAttempts;
    }

    public void login(String enteredPassword) {
        if (!canAttemptLogin(this)) {
            isLocked = true;
            System.out.println(username + "'s account is locked.");
            return;
        }

        if (password.equals(enteredPassword)) {
            loginAttempts = 0;
            System.out.println(username + " logged in successfully.");
        } else {
            loginAttempts++;
            System.out.println("Incorrect password for " + username
                    + ". Attempts: " + loginAttempts);

            if (loginAttempts >= maxAttempts) {
                isLocked = true;
                System.out.println(username + "'s account is now locked.");
            }
        }
    }
}

public class LoginSecurityDemo {
    public static void main(String[] args) {
        LoginUser user1 = new LoginUser("Asha", "pass123");
        LoginUser user2 = new LoginUser("Ravi", "secure456");
        LoginUser user3 = new LoginUser("Mina", "hello789");

        user1.login("pass123");

        user2.login("wrong1");
        user2.login("wrong2");
        user2.login("wrong3");
        user2.login("secure456");

        user3.login("wrong");
        user3.login("hello789");

        System.out.println("Can Asha attempt login? "
                + LoginUser.canAttemptLogin(user1));
        System.out.println("Can Ravi attempt login? "
                + LoginUser.canAttemptLogin(user2));
        System.out.println("Can Mina attempt login? "
                + LoginUser.canAttemptLogin(user3));
    }
}