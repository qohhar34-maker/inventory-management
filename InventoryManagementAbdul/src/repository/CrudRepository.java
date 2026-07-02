package repository;

import java.util.List;

public interface CrudRepository<T> {

    void insert(T data);

    void update(T data);

    void delete(int id);

    T getById(int id);

    List<T> getAll();
}