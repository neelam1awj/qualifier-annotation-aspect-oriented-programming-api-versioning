@SpringBootApplication : is the main class for the starting of our project

@RestController : Combination of ---->@Controller + @ResponseBody

: Collect request and whatever you return from   the controller that is going to return in the response body of http response object(https request-response life cycle)
every value that is returned by function is serialized accordingly and get returned in responsebody.(json)


@GetMapping("/todos) : iif a get request comes to this  route    then it will execute that function annotated with @GetMapping

@RequestBody : whatever is incoming requestBody in http request	that body serialize the request and  is accessible by function that is informed to function by @ResponseBody

@ResponseStatus(HttpStatus.CREATED) : function return the response as 201 after successful resourse creation


ResponseEntity<Todo> : help you to manage the response that you are sending the client manually .

@PathVariable is used to extract the value from the URI

@RequestMapping("/api/v1/todos")-->(api versioning) is used to map web requests onto specific handler classes and/or handler methods.


Homework tasks
Figure out how you can send a custom error json response with ResponseEntity for not found cases

Implement APIs & figure out the API contract also for the following

Delete Request for deleting a todo
Patch request to update a specific todo


-->API contract is the written agreement that defines the endpoint, HTTP method, request data, response data, and error behavior of an API.


1️⃣ DELETE TODO – API CONTRACT (What you must define)
✔ What URL should be called?
DELETE /api/v1/todos/{todoId}

✔ What input is required?

todoId (path variable, integer)

✔ What happens if todo exists?

Status: 200 OK

Response body: deleted todo (JSON)

✔ What happens if todo does NOT exist?

Status: 404 NOT FOUND

Response body: error JSON

📌 This entire behavior description = API contract


2️⃣ PATCH TODO – API CONTRACT (What you must define)
✔ What URL should be called?
PATCH /api/v1/todos/{todoId}

✔ What input is required?

todoId (path variable)

JSON body with fields to update

Example:

{
"title": "Updated Todo",
"completed": true
}

✔ What happens on success?

Status: 200 OK

Updated todo as JSON

✔ What happens if todo not found?

Status: 404 NOT FOUND

Error JSON response

📌 This definition is the API contract

@Component : to define a bean in spring container
@Service : to define a service layer bean in spring container
@Qualifier : when there are multiple beans of same type and you want to inject a specific bean then you can use @Qualifier to specify which bean to inject by its name
@Primary : when there are multiple beans of same type and you want to inject a specific bean as default bean then you can use @Primary to specify which bean to inject by its name

@Autowired : to inject a bean into another bean automatically by spring container
            field injection we can not make the field as final because spring container will inject the bean after the object creation so final field can not be assigned after object creation
            field injection make testing difficult because you can not create the object without spring container
            circular dependency issue

            constructor injection we can make the field as final because spring container will inject the bean during the object creation so final field can be assigned during object creation


Field injection is discouraged in Spring for several reasons:


1. Testing Difficulty: Field injection makes unit testing harder because you cannot directly instantiate the class without relying on the Spring container. Constructor injection allows you to pass dependencies explicitly during testing.


2. Immutability: With field injection, you cannot make the injected fields final, which prevents immutability. Constructor injection allows fields to be final, ensuring they are not modified after initialization.


3. Hidden Dependencies: Field injection hides the dependencies of a class, making it harder to understand what the class depends on. Constructor injection makes dependencies explicit.


4. Circular Dependency Issues: Field injection can lead to circular dependency problems that are harder to debug. Constructor injection helps identify such issues at compile time.


5. Violation of Dependency Inversion Principle: Field injection tightly couples the class to the Spring framework, making it less portable. Constructor injection adheres to the principle by allowing the class to be independent of the DI framework.


6. Lifecycle Issues: Field injection relies on the Spring container to inject dependencies after the object is created, which can lead to issues if the object is used before the injection is complete. Constructor injection ensures dependencies are available at the time of object creation.
       
Aspect Oriented Programming(AOP) : is a programming paradigm that aims to increase modularity by allowing the separation of cross-cutting concerns. It does so by adding additional behavior to existing code (an advice) without modifying the code itself, instead separately specifying which code is modified via a "pointcut" specification.
example : logging, security, transaction management etc
cross cutting concern : is a functionality that cuts across multiple layers or modules of an application and affects multiple parts of the application.
aspectj : is a seamless aspect-oriented extension to the Java programming language, which allows developers to modularize cross-cutting concerns in their applications.
aspectjrt : is the AspectJ runtime library that provides the necessary classes and interfaces to support AspectJ features at runtime.
aspectjweaver : is a library that enables load-time weaving of aspects into Java classes, allowing aspects to be applied to classes as they are loaded into the Java Virtual Machine (JVM).


public @interface TimeMonitor {



} to define a custom annotation in java

@Aspect : to define a class as an aspect in spring aop


Advice : is the action taken by an aspect at a particular join point in aspect oriented programming (AOP). It defines what additional behavior should be executed at the specified join points. before, after, around etc are types of advice.
   around advice : is a type of advice in aspect oriented programming (AOP) that allows you to execute custom behavior both before and after the execution of a join point, such as a method invocation. It provides the most control over the execution flow, allowing you to modify input parameters, handle exceptions, and alter the return value if needed.
   similar to db triggers where you can have before insert trigger and after insert trigger in around advice you can have before method execution and after method execution logic in a single advice method.
joinPoint : is a specific point in the execution of a program, such as the execution of a method or the handling of an exception, where an aspect can be applied in aspect oriented programming (AOP).
Pointcut : is a set of one or more join points where an advice can be applied in aspect oriented programming (AOP). It defines the specific points in the program execution where additional behavior (advice) should be inserted.