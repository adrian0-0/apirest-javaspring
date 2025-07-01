package br.com.erudio.service;

import br.com.erudio.execption.ResourceNotFoundException;
import br.com.erudio.model.Person;
import br.com.erudio.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class PersonServices {
    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(PersonServices.class.getName());

    @Autowired()
    PersonRepository repository;

    public List<Person> findAll() {
        logger.info("Finding all People!");
        return repository.findAll();
    }

    public Person findById(Long id) {
        logger.info("Fiding one Person!");
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found in this ID"));
    }

    public Person create(Person person) {
        logger.info("Creating One Person!");
        return repository.save(person);
    }

    public Person update(Person person) {
        logger.info("Updating One Person!");
        Person entity = repository.findById(person.getId()).orElseThrow(() -> new ResourceNotFoundException("No records found in this ID"));
        entity.setId(counter.incrementAndGet());
        entity.setFirstName(person.getFirstName());
        entity.setLastName(person.getLastName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());
        return repository.save(person);
    }

    public void delete (Long id) {
        logger.info("Deleting One Person!");
        Person entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found in this ID"));
        repository.delete(entity);
    }
}
