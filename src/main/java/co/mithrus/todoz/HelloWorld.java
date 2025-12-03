package co.mithrus.todoz;

import org.springframework.shell.command.annotation.Command;
import org.springframework.shell.command.annotation.Option;
import org.springframework.stereotype.Component;

@Command
@Component
public class HelloWorld {

    private final TodozService todozService;

    public HelloWorld(TodozService todozService) {
        this.todozService = todozService;
    }

    @Command(command = "hello")
	public String hello(@Option(required = false) String name){
        if (name != null)
            return "Hello " + name + " !!";
        else
		    return "Hello World !!";
	}

    @Command(command = "hello")
    public String addTodo(@Option(required = false) String title){
        if (title != null)
            return "Hello " + title + " !!";
        else
            return "Hello World !!";
    }

}
