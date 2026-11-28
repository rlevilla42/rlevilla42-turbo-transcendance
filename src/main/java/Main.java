import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        UserRepository userRepository = new InMemoryUserRepository();
        UserService userService = new UserService(userRepository);

        User user1 = new User("Joe", "Joe@gmail.com");
        User user2 = new User("Jane", "Jane@gmail.com");
        User user3 = new User("John", "John@gmail.com");

        userService.addUser(user1);
        userService.addUser(user2);
        userService.addUser(user3);

        System.out.println(userService.getAllUsers());

        try {
            User user2IfExist = userService.getUserById(2L);
            userService.deleteUser(user2IfExist.getId());
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            userService.getUserById(2L);
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            userService.addUser(user1);
        } catch (UserAlreadyExistsException e) {
            System.out.println(e.getMessage());
        }
    }
}
