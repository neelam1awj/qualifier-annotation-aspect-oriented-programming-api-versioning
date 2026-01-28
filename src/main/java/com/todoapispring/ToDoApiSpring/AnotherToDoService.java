package com.todoapispring.ToDoApiSpring;

import org.springframework.stereotype.Service;

@Service("anotherTodoService")
public class AnotherToDoService implements TodoService{
    @Override
    public String toDoSomething() {
        return "ANotherToDoService is doing something";
    }
}
