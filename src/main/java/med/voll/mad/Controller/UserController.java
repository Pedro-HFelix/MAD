package med.voll.mad.Controller;

import med.voll.mad.Models.User.User;
import med.voll.mad.Models.User.UserRequestDTO;
import med.voll.mad.Models.User.UserResponseDTO;
import med.voll.mad.Service.User.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@RequestBody UserRequestDTO data) {
        UserResponseDTO newUser = service.createUser(data);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(newUser.id())
                .toUri();

        return ResponseEntity.created(uri).body(newUser);
    }

    @GetMapping
public ResponseEntity<List<UserResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findById(@PathVariable Long id) {
        UserResponseDTO user = service.getUserById(id);
        return ResponseEntity.ok(user);
    }
}
