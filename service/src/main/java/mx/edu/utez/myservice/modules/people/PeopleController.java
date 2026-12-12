package mx.edu.utez.myservice.modules.people;

import mx.edu.utez.myservice.kernel.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/people")
@CrossOrigin(origins = "*")
public class PeopleController {

    private final PersonRepository personRepository;

    public PeopleController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping
    public ResponseEntity<ApiResponse> findAll() {
        ApiResponse body = new ApiResponse("Operación exitosa", personRepository.findAll(), HttpStatus.OK);
        return new ResponseEntity<>(body, body.httpStatus());
    }

    @PostMapping
    public ResponseEntity<ApiResponse> save(@RequestBody Person person) {
        if (person.getName() == null || person.getName().isBlank()) {
            ApiResponse body = new ApiResponse(null, "El nombre es obligatorio", true, HttpStatus.BAD_REQUEST);
            return new ResponseEntity<>(body, body.httpStatus());
        }
        person.setId(null);
        person.setName(person.getName().trim());
        ApiResponse body = new ApiResponse("Operación exitosa", personRepository.save(person), HttpStatus.CREATED);
        return new ResponseEntity<>(body, body.httpStatus());
    }
}
