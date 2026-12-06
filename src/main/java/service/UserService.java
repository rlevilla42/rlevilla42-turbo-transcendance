package service;

import exception.EmailAlreadyExistException;
import exception.UserAlreadyExistsException;
import exception.UserNotFoundException;

import java.util.List;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
       this.userRepository = userRepository;
    }

    public void addUser(User user) {
        if (userRepository.findById(user.getId()).isPresent()) {
            throw new UserAlreadyExistsException("model.User " +user.getId() + " already exist. so addUser impossible");
        } else if (userRepository.isEmailAlreadyExist(user.getEmail())) {
            throw new EmailAlreadyExistException("Email already exist.");
        }
        this.userRepository.save(user);
    }

    public User getUserById(Long id) {
        return this.userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("model.User with id: " + id + " not exist"));
    }

    public List<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    public void deleteUser(Long id) {
        if (userRepository.findById(id).isEmpty()) {
            throw new UserNotFoundException("model.User " + id + "not find. so impossible to delete");
        }
        this.userRepository.deleteById(id);
    }
}
