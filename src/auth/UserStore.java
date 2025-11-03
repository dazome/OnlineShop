package auth;
import model.User;

public class UserStore {
	  private static final int MAX_USERS = 100;
	    private User[] users = new User[MAX_USERS];
	    private int count = 0;

	    public void addUser(User user) {
	        if (count < MAX_USERS) {
	            users[count++] = user;
	        } else {
	            System.out.println("User storage full.");
	        }
	    }

	    public User findUser(String username) {
	        for (int i = 0; i < count; i++) {
	            if (users[i].getUsername().equals(username)) {
	                return users[i];
	            }
	        }
	        return null;
	    }

	    public User[] getAllUsers() {
	        return users;
	    }
}
