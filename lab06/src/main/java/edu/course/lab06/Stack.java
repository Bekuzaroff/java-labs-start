package edu.course.lab06;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class Stack<T> {
    private final ArrayList<T> innerArray = new ArrayList<>();
    private int size = 0;

    public void push(T value){
        innerArray.add(value);
        this.size++;
    }

    public T pop() throws NoSuchElementException {

        if (this.size == 0){
            throw new NoSuchElementException("your stack is empty");
        }

        T last_element = innerArray.getLast();

        innerArray.remove(this.size - 1);
        this.size--;


        return last_element;
    }

    public T peek() throws NoSuchElementException {
        if (this.size == 0){
            throw new NoSuchElementException("your stack is empty");
        }
        return innerArray.getLast();
    }

    public int size(){
        return this.size;
    }

    public boolean isEmpty(){
        return size <= 0;
    }
}
