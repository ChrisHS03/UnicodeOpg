package org.example.jpaonetoonee24a.config;

import org.example.jpaonetoonee24a.model.Employee;
import org.example.jpaonetoonee24a.model.Gender;
import org.example.jpaonetoonee24a.model.Unicode;
import org.example.jpaonetoonee24a.model.User;
import org.example.jpaonetoonee24a.repository.EmployeeRepository;
import org.example.jpaonetoonee24a.repository.UnicodeRepository;
import org.example.jpaonetoonee24a.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class InitData implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private UnicodeRepository unicodeRepository;

    @Override
    public void run(String... args) throws Exception {

        User us1 = new User();
        us1.setEmail("erik@aol.com");
        us1.setPassword("afdasdf");
        userRepository.save(us1);

        Employee emp1 = new Employee();
        emp1.setBorn(LocalDateTime.of(1990, 5, 10, 16, 10, 12));
        emp1.setGender(Gender.FEMALE);
        emp1.setName("jens");
        emp1.setUser(us1);
        employeeRepository.save(emp1);

        Set<Character> set = new HashSet<>();
        char c = 0;

//        while (set.add(c)){
//            c++;
//        }
        for (int i = 0; i < 100; i++){
            set.add(c);
            c++;
        }
        List<Unicode> unicodes = new ArrayList<>();
        for (Character character : set){
            Unicode unicode = new Unicode();
            unicode.setCharacterChar(character);
            unicode.setUnicode((int)character);
            unicodes.add(unicode);
        }


        unicodeRepository.saveAll(unicodes);

    }
}
