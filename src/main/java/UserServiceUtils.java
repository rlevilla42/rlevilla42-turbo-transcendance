public class UserServiceUtils {

    public UserServiceUtils() {
    }

    public static boolean isEmailAlreadyExist(User user, UserRepository userRepository) {
        return userRepository.findAll().stream().anyMatch(userIndex -> userIndex.getEmail().equals(user.getEmail()));
    }
}
