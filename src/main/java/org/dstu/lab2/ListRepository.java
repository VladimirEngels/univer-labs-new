package org.dstu.lab2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ListRepository<T> implements Repository<T>  {

    private final ArrayList<T> list = new ArrayList<>();

    @Override
    public void add(T item) {
        list.add(item);
    }

    @Override
    public void remove(T item) {
        list.remove(item);
    }

    @Override
    public List<T> findAll() {
        return list;
    }

    @Override
    public List<T> findByCondition(Predicate<T> condition) {
        return list.stream()
                .filter(condition)
                .toList();
    }
}
