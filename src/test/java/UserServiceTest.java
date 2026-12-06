import exception.EmailAlreadyExistException;
import exception.UserAlreadyExistsException;
import exception.UserNotFoundException;
import model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.InMemoryUserRepository;
import repository.UserRepository;
import service.UserService;

import java.util.List;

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
        //userService.addUser(new model.User("John", "jane@gmail.com"));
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
        assertThrows(EmailAlreadyExistException.class, () -> userService.addUser(new User("John", "Jane@gmail.com")));
        assertEquals(6, userRepository.findAll().size());
    }

    @Test
    void shouldNotModifyUsersWhenRegistrationFails() {
        userService.addUser(new User("Jane", "jane@gmail.com"));
        userService.addUser(new User("John", "john@gmail.com"));
        userService.addUser(new User("Alcaraz", "alcaraz@gmail.com"));
        userService.addUser(new User("Sinner", "Sinner@gmail.com"));
        userService.addUser(new User("Nadal", "Nadal@gmail.com"));
        userService.addUser(new User("Federer", "federer@gmail.com"));
        List<User> usersBefore = userRepository.findAll();
        assertThrows(EmailAlreadyExistException.class, () -> userService.addUser(new User("John", "Jane@gmail.com")));
        List<User> usersAfter = userRepository.findAll();
        usersBefore.forEach(user -> assertTrue(usersAfter.contains(user)));
        assertEquals(usersBefore.size(), usersAfter.size());
    }

    @Test
    void shouldThrowWhenUserAlreadyExists() {
        User user1 = new User("John", "John@gmail.com");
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
        assertEquals(3, userService.getAllUsers().size());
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
        //model.User user2 = new model.User("Jane", "joHN@gmail.com");
        userService.addUser(user1);

        assertEquals(1, userRepository.findAll().size());
        assertThrows(EmailAlreadyExistException.class, () -> userService.addUser(new User("John", "joHN@gmail.com")));
    }
}