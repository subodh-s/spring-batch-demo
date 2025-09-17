package com.example.batchdemo.processor;

import com.example.batchdemo.model.Person;
import org.springframework.batch.item.ItemProcessor;

public class PersonItemProcessor implements ItemProcessor<Person, Person> {

    @Override
    public Person process(Person person) throws Exception {
        String fn = capitalize(person.getFirstName());
        String ln = capitalize(person.getLastName());
        Integer age = person.getAge() == null ? null : person.getAge() + 1;
        return new Person(fn, ln, age);
    }

    private String capitalize(String s) {
        if (s == null || s.isBlank()) return s;
        s = s.toLowerCase();
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}

