
package com.workintech.zoo.controller;

import com.workintech.zoo.entity.Kangaroo;
import com.workintech.zoo.exceptions.ZooException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/kangaroos")
public class KangarooController {

    private Map<Integer, Kangaroo> kangaroos;

    @PostConstruct
    public void init() {
        kangaroos = new HashMap<>();

        kangaroos.put(1, new Kangaroo(
                1, "Rocky", 1.8, 85.0, "Male", false
        ));

        kangaroos.put(2, new Kangaroo(
                2, "Jack", 1.9, 90.0, "Male", true
        ));
    }

    @GetMapping
    public List<Kangaroo> getAll() {
        return List.copyOf(kangaroos.values());
    }

    @GetMapping("/{id}")
    public Kangaroo getById(@PathVariable int id) {
        Kangaroo kangaroo = kangaroos.get(id);

        if (kangaroo == null) {
            throw new ZooException("Kangaroo not found: " + id,
                    HttpStatus.NOT_FOUND);
        }

        return kangaroo;
    }

    @PostMapping
    public Kangaroo add(@RequestBody Kangaroo kangaroo) {

        if (kangaroo.getId() <= 0 ||
                kangaroo.getName() == null ||
                kangaroo.getName().isBlank() ||
                kangaroo.getHeight() <= 0 ||
                kangaroo.getWeight() <= 0 ||
                kangaroo.getGender() == null ||
                kangaroo.getGender().isBlank()) {

            throw new ZooException("Invalid kangaroo data", HttpStatus.BAD_REQUEST);
        }

        kangaroos.put(kangaroo.getId(), kangaroo);
        return kangaroo;
    }

    @PutMapping("/{id}")
    public Kangaroo update(
            @PathVariable int id,
            @RequestBody Kangaroo newKangaroo) {

        if (!kangaroos.containsKey(id)) {
            throw new ZooException("Kangaroo not found: " + id,
                    HttpStatus.NOT_FOUND);
        }

        newKangaroo.setId(id);
        kangaroos.put(id, newKangaroo);

        return newKangaroo;
    }

    @DeleteMapping("/{id}")
    public Kangaroo delete(@PathVariable int id) {
        Kangaroo deleted = kangaroos.remove(id);

        if (deleted == null) {
            throw new ZooException("Kangaroo not found: " + id,
                    HttpStatus.NOT_FOUND);
        }

        return deleted;
    }
}
