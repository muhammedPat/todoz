package co.mithrus.todoz;

import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.StreamSupport;
import java.util.stream.Collectors;

@Service
public class TodozService {

    private final TodozRepository repository;

    public TodozService(TodozRepository repository) {
        this.repository = repository;
    }


    public Todo addTodo(Todo todo) {
        Todo newTodo = repository.save(todo);
        return newTodo;
    }
    
    public Collection<Todo> getAllTodos() {
        Iterable<Todo> all = repository.findAll();
        return StreamSupport.stream(all.spliterator(), false)
                .collect(Collectors.toList());
    }

}
