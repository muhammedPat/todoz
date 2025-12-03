package co.mithrus.todoz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.shell.command.annotation.CommandScan;

@CommandScan
@SpringBootApplication
public class TodozApplication {

	static void main(String[] args) {
		SpringApplication.run(TodozApplication.class, args);
	}

}
