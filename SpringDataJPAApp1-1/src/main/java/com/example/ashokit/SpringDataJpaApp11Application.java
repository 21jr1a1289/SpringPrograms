package com.example.ashokit;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.ashokit.entity.User;
import com.example.ashokit.repository.UserRepository;


@SpringBootApplication
public class SpringDataJpaApp11Application {

    private final UserRepository userRepository;

    SpringDataJpaApp11Application(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(SpringDataJpaApp11Application.class, args);
		UserRepository repository=context.getBean(UserRepository.class);
		
		
		User u1=new User(101,"Deepu","Female",21,"Guntur");
		User u2=new User(102,"Ram","male",25,"Viz");
		
		User u3=new User(103,"rani","Female",25,"Hyd");
		User u4=new User(104,"Ramu","male",24,"Hyd");
		//repository.save(u1);
		
		repository.saveAll(Arrays.asList(u1,u2,u3,u4));
		
		/*Optional<User> findById=repository.findById(104);
		
		if(findById.isPresent()) {
			System.out.println(findById.get());
		}
		}*/
		
		/*Iterable<User> allById=repository.findAllById(Arrays.asList(101,102,103,104));
		allById.forEach(user->{
			System.out.println(user);
		});*/

		/*Iterable<User> findAll=repository.findAll();
		findAll.forEach (user-> {
			System.out.println(user);
		});*/
		
		/*long count=repository.count();
		System.out.println("Total records" +count);
		boolean existsbyid=repository.existsById(100);
		System.out.println("Record is available with the given id " +existsbyid);*/
		
		/*repository.deleteById(104);*/
		
		//repository.deleteAllById(Arrays.asList(102,103));
		
		
}
}
