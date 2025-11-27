package com.example.Model;

import java.util.List;

public interface DataView<T> {
    public List<T> get();
    public void create(T data);
    public void update(T data, int id);
    public void delete(int id);
}
