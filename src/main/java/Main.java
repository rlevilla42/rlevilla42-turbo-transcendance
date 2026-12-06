import config.AppConfig;
import model.User;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import service.UserService;

public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        UserService userService = context.getBean(UserService.class);

//        model.User user1 = new model.User("John", "John@gmail.com");
//        model.User user2 = new model.User("Jane", "Jane@gmail.com");
//        model.User user3 = new model.User("Alice", "Alice@gmail.com");
        userService.addUser(new User("John", "John@gmail.com"));
        userService.addUser(new User("Jane", "Jane@gmail.com"));
        userService.addUser(new User("Alice", "Alice@gmail.com"));

        userService.getAllUsers()
                .forEach(user ->
                        System.out.println("Voici le user " + user.getId() + " qui s'appelle " + user.getUsername()));
        userService.deleteUser(userService.getAllUsers()
                .stream()
                .filter(user -> user.getUsername()
                        .equals("John"))
                .findFirst().get().getId());
        userService.getAllUsers()
                .forEach(user ->
                        System.out.println("Apres delete ! Voici le user " + user.getId() + " qui s'appelle " + user.getUsername()));
        context.close();
    }
}
