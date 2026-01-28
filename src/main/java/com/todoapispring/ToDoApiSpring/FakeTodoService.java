package com.todoapispring.ToDoApiSpring;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service("fakeTodoService")
//@Primary
public class FakeTodoService implements TodoService{

    @TimeMonitor
    public String toDoSomething() {
        for(long  i=0;i<1000000000;i++) {

        }
        return "Something";
    }
    //timemonitor can have multiple advices
    //ie. before, after, around
}
