package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    UserRepository userRepository() {
        UserRepository userRepository = new InMemoryUserRepository();
        return userRepository;
    }

    @Bean
    UserService userService() {
        UserService userService = new UserService(userRepository());
        return userService;
    }
}
