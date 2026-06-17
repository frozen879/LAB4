package com.example;

public interface Map {
    Object put(String key, Object data);
    Object get(String key);
    boolean containsKey(String key);
    Object remove(String key);
    void print();
    int size();
}