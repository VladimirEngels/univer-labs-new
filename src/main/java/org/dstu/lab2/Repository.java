package org.dstu.lab2;

import java.util.List;
import java.util.function.Predicate;

public interface Repository<T> {

    void add(T item);
    void remove(T item);
    List<T> findAll();
    List<T> findByCondition(Predicate<T> condition);
}
