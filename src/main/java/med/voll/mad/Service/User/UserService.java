package med.voll.mad.Service.User;

import med.voll.mad.Models.User.User;
import med.voll.mad.Models.User.UserRequestDTO;
import med.voll.mad.Models.User.UserResponseDTO;
import med.voll.mad.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public UserResponseDTO createUser(UserRequestDTO data) {
        User newUser = new User(data);

        repository.save(newUser);

        return new UserResponseDTO(newUser);
    }

    public List<UserResponseDTO> getAllUsers() {
        return repository.findAll().stream()
                .map(UserResponseDTO::new)
                .toList();
    }

    public UserResponseDTO getUserById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Usuário não encontrado com id: " + id));

        return new UserResponseDTO(user);
    }
}
