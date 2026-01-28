package com.todoapispring.ToDoApiSpring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/todos")
//@RequestMapping is used to map web requests onto specific handler classes and/or handler methods.
public class TodoController {
    private static List<ToDo> todosList;



    private TodoService todoService1;
    private TodoService todoService2;

    public TodoController(@Qualifier("anotherTodoService") TodoService todoService, @Qualifier("fakeTodoService") TodoService todoService2) {
        this.todoService1 = todoService1;
        this.todoService2 = todoService2;
        todosList = new ArrayList<>();
        todosList.add(new ToDo(1,true,"Todo 1",101));
        todosList.add(new ToDo(2,false,"Todo 2",102));
    }

    //@RequestParam is used to extract query parameters, form parameters, and even files from the request and it is not mandatory(optional)-(required-false)if we don't pass it then the code will not break we get all todo's in response .filtering the respons eon the basis of isCompleted value
    @GetMapping
    public  ResponseEntity<List<ToDo>> getTodos(@RequestParam(required = false) Boolean isCompleted) {
        System.out.println("Incoming query param : "+isCompleted + " "+this.todoService2.toDoSomething());
        return ResponseEntity.ok(todosList);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ToDo> createTodo(@RequestBody ToDo newTodo) {
        todosList.add(newTodo);
        return ResponseEntity.status(HttpStatus.CREATED).body(newTodo);
    }

    @GetMapping("/{todoId}")
    //@PathVariable is used to extract the value from the URI
    public ResponseEntity<?> getTodoById(@PathVariable int todoId) {
        for(ToDo todo : todosList) {
            if(todo.getId() == todoId) {
                return ResponseEntity.ok(todo);
            }
        }

        ErrorResponse error=new ErrorResponse(HttpStatus.NOT_FOUND.value(),"Todo with id "+todoId+" not found");
        //Along with 404 status code try to send json error response todo not found
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);


    }
//    Homework tasks
//    Figure out how you can send a custom error json response with ResponseEntity for not found cases
//
//    Implement APIs & figure out the API contract also for the following
//
//    Delete Request for deleting a todo
//    Patch request to update a specific todo


    //API contract is the written agreement that defines the endpoint, HTTP method, request data, response data, and error behavior of an API.

    @DeleteMapping("/{todoId}")
    public ResponseEntity<?> deleteTodo(@PathVariable int todoId)
    {
        for(ToDo todo:todosList)
        {
            if(todo.getId()==todoId)
            {
                todosList.remove(todo);
                return ResponseEntity.ok(todo);
            }
        }
        ErrorResponse error=new ErrorResponse(HttpStatus.NOT_FOUND.value(),"Todo with id "+todoId+" not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


    /**
     * API to update an existing Todo using its ID
     * @param todoId
     * @param title
     * @param isCompleted
     * @param userId
     * @return
     */
    @PatchMapping("/{todoId}")
    ResponseEntity<?> updateTodoById(@PathVariable Long todoId, @RequestParam(required = false) String title, @RequestParam(required = false) Boolean isCompleted, Integer userId) {
        for (ToDo todo : todosList) {
            if (todo.getId() == todoId) {
                if (title != null) {
                    todo.setTitle(title);
                }
                if (isCompleted != null) {
                    todo.setCompleted(isCompleted);
                }
                if (userId != null) {
                    todo.setUserId(userId);
                }
                return ResponseEntity.ok(todo);
            }
        }
        ErrorResponse error=new ErrorResponse(HttpStatus.NOT_FOUND.value(),"Todo with id "+todoId+" not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


}
