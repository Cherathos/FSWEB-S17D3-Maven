
package com.workintech.zoo.controller;

import com.workintech.zoo.entity.Koala;
import com.workintech.zoo.exceptions.ZooException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/koalas")
public class KoalaController {

    private Map<Integer, Koala> koalas;

    @PostConstruct
    public void init() {
        koalas = new HashMap<>();

        koalas.put(1, new Koala(
                1, "Koko", 12.5, 18, "Male"
        ));

        koalas.put(2, new Koala(
                2, "Luna", 10.0, 20, "Female"
        ));
    }

    @GetMapping
    public List<Koala> getAll() {
        return List.copyOf(koalas.values());
    }

    @GetMapping("/{id}")
    public Koala getById(@PathVariable int id) {
        Koala koala = koalas.get(id);

        if (koala == null) {
            throw new ZooException(
                    "Koala not found: " + id,
                    HttpStatus.NOT_FOUND
            );
        }

        return koala;
    }

    @PostMapping
    public Koala add(@RequestBody Koala koala) {
        koalas.put(koala.getId(), koala);
        return koala;
    }

    @PutMapping("/{id}")
    public Koala update(
            @PathVariable int id,
            @RequestBody Koala newKoala) {

        if (!koalas.containsKey(id)) {
            throw new ZooException(
                    "Koala not found: " + id,
                    HttpStatus.NOT_FOUND
            );
        }

        newKoala.setId(id);
        koalas.put(id, newKoala);

        return newKoala;
    }

    @DeleteMapping("/{id}")
    public Koala delete(@PathVariable int id) {
        Koala deleted = koalas.remove(id);

        if (deleted == null) {
            throw new ZooException(
                    "Koala not found: " + id,
                    HttpStatus.NOT_FOUND
            );
        }

        return deleted;
    }
}
