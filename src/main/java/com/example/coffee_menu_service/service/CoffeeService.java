package com.example.coffee_menu_service.service;

import com.example.coffee_menu_service.model.Coffee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class CoffeeService {
    private final List<Coffee> coffees = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong();

    public CoffeeService(){
        coffees.add(new Coffee(nextId.incrementAndGet(),"Espresso",55));
        coffees.add(new Coffee(nextId.incrementAndGet(),"Latte",65));
    }

    public List<Coffee> findAll(){
        return coffees;
    }
    
    public Optional<Coffee> findById(Long id) {
        return coffees.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }

    public Optional<Coffee> findByName(String name) {
        return coffees.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<Coffee> search(String name){
        return coffees.stream()
                .filter(c -> c.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public Coffee create(Coffee coffee){
        coffee.setId(nextId.incrementAndGet());
        coffees.add(coffee);
        return coffee;
    }

   public Optional<Coffee> update(Long id, Coffee newCoffee) {
        Optional<Coffee> coffee = findById(id);
        if (coffee.isPresent()) {
            Coffee c = coffee.get();
            c.setName(newCoffee.getName());
            c.setPrice(newCoffee.getPrice());
            return Optional.of(c);
        }
        return Optional.empty();
    }

    public boolean delete(Long id) {
        return coffees.removeIf(c -> c.getId() == id);
    }
}
