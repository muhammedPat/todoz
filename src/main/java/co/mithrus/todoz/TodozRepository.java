package co.mithrus.todoz;

import org.springframework.data.repository.CrudRepository;

public interface TodozRepository extends CrudRepository<Todo, Long> {

}
