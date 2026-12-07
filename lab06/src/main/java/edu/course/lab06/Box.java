package edu.course.lab06;

public class Box<T>{
    private T item;
    public Box(T item){
        this.item = item;
    }

    public T get() {
        return this.item;
    }

    public void set(T value) {
        this.item = value;
    }
}
