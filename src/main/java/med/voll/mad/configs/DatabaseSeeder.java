package med.voll.mad.configs;

import med.voll.mad.Models.User.User;
import med.voll.mad.Repository.UserRepository;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner initDatabase(UserRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }

            Faker faker = new Faker(new Locale("pt-BR"));
            List<User> userList = new ArrayList<>();

            for (int i = 0; i < 1000; i++) {
                User user = new User();

                String nome = faker.name().fullName();
                user.setName(nome);

                String email = faker.internet().emailAddress(
                        nome.toLowerCase().replace(" ", ".")
                );
                user.setEmail(email);

                userList.add(user);
            }

            repository.saveAll(userList);
        };
    }
}
