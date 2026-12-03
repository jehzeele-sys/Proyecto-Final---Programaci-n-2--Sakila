package com.sakila.data;

import java.util.List;

public interface iDatapost<T> {
    boolean post(T objeto);
    T get(int id);
    List<T> get();
    List<T> get(boolean soloActivos);
    boolean put(T objeto);
    boolean delete(int id);
}
