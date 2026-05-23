package com.example.lab7.dao;

import java.util.List;

public interface IGenericDao<T> {
    boolean add(T item);
    boolean modify(T item);
    boolean remove(T item);
    T getById(int id);
    List<T> getAll();
}
