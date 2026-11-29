import java.util.List;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
       this.userRepository = userRepository;
    }

    public void addUser(User user) {
        if (userRepository.findById(user.getId()).isPresent()) {
            throw new UserAlreadyExistsException("User " +user.getId() + " already exist. so addUser imposible");
        } else if (isEmailAlreadyExist(user, userRepository)) {
            throw new EmailAlreadyExistException("Email already exist.");
        }
        this.userRepository.save(user);
    }

    public User getUserById(Long id) {
        return this.userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User with id: " + id + " not exist"));
    }

    public List<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    public void deleteUser(Long id) {
        if (userRepository.findById(id).isEmpty()) {
            throw new UserNotFoundException("User " + id + "not find. so impossible to delete");
        }
        this.userRepository.deleteById(id);
    }

    public static boolean isEmailAlreadyExist(User user, UserRepository userRepository) {
        return userRepository.findAll().stream().anyMatch(userIndex -> userIndex.getEmail()
                .equalsIgnoreCase(user.getEmail()));
    }
}
