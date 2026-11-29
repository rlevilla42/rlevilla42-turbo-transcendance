import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    UserService userService;
    UserRepository userRepository;

    @BeforeEach
    void prepareTest() {
        userRepository = new InMemoryUserRepository();
        userService = new UserService(userRepository);
    }

    @Test
    void shouldAddUser() {
        userService.addUser(new User("Jane", "jane@gmail.com"));
        //userService.addUser(new User("John", "jane@gmail.com"));
        assertEquals(userRepository.findAll().size(), 1);
    }

    @Test
    void shouldThrowEmailExceptionWhenAddUser() {
        userService.addUser(new User("Jane", "jane@gmail.com"));
        userService.addUser(new User("John", "john@gmail.com"));
        userService.addUser(new User("Alcaraz", "alcaraz@gmail.com"));
        userService.addUser(new User("Sinner", "Sinner@gmail.com"));
        userService.addUser(new User("Nadal", "Nadal@gmail.com"));
        userService.addUser(new User("Federer", "federer@gmail.com"));
        assertThrows(EmailAlreadyExistException.class, () -> userService.addUser(new User("John", "jane@gmail.com")));
    }

    @Test
    void shouldThrowWhenUserAlreadyExists() {
        User user1 = new User("Jane", "jane@gmail.com");
        userService.addUser(user1);
        assertThrows(UserAlreadyExistsException.class, () -> userService.addUser(user1));
    }

    @Test
    void shouldFindUserById() {
        User user1 = new User("Jane", "jane@gmail.com");
        User user2 = new User("John", "john@gmail.com");
        User user3 = new User("Alice", "alice@gmail.com");
        userService.addUser(user1);
        userService.addUser(user2);
        userService.addUser(user3);
        User foundUser = userService.getUserById(user1.getId());
        assertEquals(user1.getId(), foundUser.getId());
        assertEquals(user1.getUsername(), foundUser.getUsername());
        assertEquals(user1.getEmail(), foundUser.getEmail());
    }

    @Test
    void shouldThrowWhenUserNotFound() {
        User user1 = new User("Jane", "jane@gmail.com");
        assertThrows(UserNotFoundException.class, () -> userService.getUserById(user1.getId()));
    }

    @Test
    void shouldReturnAllUsers() {
        User user1 = new User("Jane", "jane@gmail.com");
        User user2 = new User("John", "john@gmail.com");
        User user3 = new User("Alice", "alice@gmail.com");
        userService.addUser(user1);
        userService.addUser(user2);
        userService.addUser(user3);
        assertEquals(userService.getAllUsers().size(), 3);
    }

    @Test
    void shouldDeleteUser() {
        User user1 = new User("Jane", "jane@gmail.com");
        userService.addUser(user1);
        userService.deleteUser(user1.getId());
        assertThrows(UserNotFoundException.class, () -> userService.getUserById(user1.getId()));
    }

    @Test
    void shouldThrowWhenDeletingUnknownUser() {
        User user1 = new User("Jane", "jane@gmail.com");
        userService.addUser(user1);
        User user2 = new User("John", "john@gmail.com");
        assertThrows(UserNotFoundException.class, () -> userService.deleteUser(user2.getId()));
    }

    @Test
    void shouldRejectEmailIgnoringCase() {
        User user1 = new User("John", "John@gmail.com");
        User user2 = new User("Jane", "Jane@gmail.com");
        userService.addUser(user1);
        userService.addUser(user2);

        assertEquals(userRepository.findAll().size(), 2);
        assertNotEquals(userService.isEmailAlreadyExist(user1, userRepository), false);
        assertNotEquals(userService.isEmailAlreadyExist(user2, userRepository), false);
    }
}