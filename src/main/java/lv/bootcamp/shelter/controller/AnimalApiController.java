package lv.bootcamp.shelter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lv.bootcamp.shelter.dto.AnimalCreateRequest;
import lv.bootcamp.shelter.dto.AnimalResponse;
import lv.bootcamp.shelter.service.AnimalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for shelter animal endpoints.
 * Returns JSON — does not render HTML pages.
 */
@Tag(name = "animals", description = "manage the animals list")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/animals")
public class    AnimalApiController {

    private final AnimalService animalService;

    @Operation(summary = "find all animals", description = "returns a list of all animals")
    @ApiResponse(responseCode = "200", description = "animals founded")
    @GetMapping
    public List<AnimalResponse> findAll() {
        return animalService.findAll();
    }
    @Operation(summary = "find animal by id", description = "returns an animal by its id")
    @ApiResponse(responseCode = "200", description = "animal founded")
    @ApiResponse(responseCode = "404", description = "animal not found")
    @GetMapping("/{id}")
    public ResponseEntity<AnimalResponse> findById(@Parameter(description = "animal id") @PathVariable Long id) {
        return animalService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Lists adopted animals.
     */
    @Operation(summary = "find all adopted animals", description = "returns a list of all adopted animals")
    @ApiResponse(responseCode = "200", description = "animals founded")
    @GetMapping("/adopted")
    public List<AnimalResponse> findAdopted() {
        return animalService.findAdopted();
    }

    /**
     * Creates a new animal.
     */
    @Operation(summary = "create an animal", description = "creates an animal from request")
    @ApiResponse(responseCode = "201", description = "animal created")
    @ApiResponse(responseCode = "400", description = "invalid data")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AnimalResponse create(@RequestBody @Valid AnimalCreateRequest request) {
        return animalService.create(request);
    }

    /**
     * Adopts an animal
     */
    @Operation(summary = "mark animal as adopted", description = "change adoption status of animal to adopted")
    @ApiResponse(responseCode = "200", description = "animal status updated")
    @PostMapping("/{id}/adopt")
    public ResponseEntity<AnimalResponse> adopt(@Parameter(description = "animal id") @PathVariable Long id) {
        return animalService.adopt(id)
                .map(ResponseEntity::ok)

                .orElse(ResponseEntity.notFound().build());
    }
    @Operation(summary = "handle adoption", description = "handle adoption for already adopted animals")
    @ApiResponse(responseCode = "409", description = "animal is already adopted")
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<String> handleAlreadyAdopted(IllegalStateException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }
}
