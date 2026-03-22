package org.example;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public class CustomStringBuilder {
    private final StringBuilder stringBuilder = new StringBuilder();
    private final Deque<Memento> stack = new ArrayDeque<>();

    public CustomStringBuilder append(String value){
        saveSnapshot();
        stringBuilder.append(value);
        return this;
    }

    public CustomStringBuilder delete(int start, int end){
        saveSnapshot();
        stringBuilder.delete(start, end);
        return this;
    }

    public boolean undo(){
        if (stack.isEmpty()){
            return false;
        }
        Memento memento = stack.pop();
        restore(memento);
        return true;
    }

    @Override
    public String toString() {
        return stringBuilder.toString();
    }

    private void restore(Memento memento){
        stringBuilder.setLength(0);
        stringBuilder.append(memento.value);
    }

    private void saveSnapshot(){
        stack.push(new Memento(stringBuilder.toString()));
    }

    private record Memento(String value){
        Memento{
            Objects.requireNonNull(value);
        }
    }
}