# CompletableFuture Tutorial - Sample Code

This project contains comprehensive sample code demonstrating all concepts from the CompletableFuture tutorial.

## Project Structure

```
src/main/java/com/example/
├── CompletableFutureExamples.java  # Main class with all examples
├── model/
│   ├── User.java                   # User model class
│   └── Product.java                # Product model class
└── service/
    ├── UserService.java            # Simulates user API service
    ├── ProductService.java         # Simulates product API service
    └── CreditRatingService.java    # Simulates credit rating API service
```

## Running the Examples

To compile and run the examples:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.example.CompletableFutureExamples"
```

Or using Java directly:

```bash
mvn clean compile
java -cp target/classes com.example.CompletableFutureExamples
```

## Examples Covered

### 1. Creating CompletableFutures
- Trivial CompletableFuture example
- Running async tasks with `runAsync()`
- Running async tasks with `supplyAsync()`
- Using custom Executor

### 2. Transforming and Acting on CompletableFutures
- Using `thenApply()` to transform results
- Chaining multiple `thenApply()` calls
- Using `thenAccept()` to consume results
- Using `thenRun()` to run code after completion
- Using async callback methods (`thenApplyAsync()`)
- Using async callbacks with custom executor

### 3. Combining Two CompletableFutures
- Combining dependent futures with `thenCompose()`
- Combining independent futures with `thenCombine()`

### 4. Combining Multiple CompletableFutures
- Using `CompletableFuture.allOf()` to wait for all futures
- Using `CompletableFuture.anyOf()` to wait for any future

### 5. Exception Handling
- Handling exceptions with `exceptionally()`
- Handling exceptions with `handle()`
- Error propagation in callback chains

## Requirements

- Java 8 or higher
- Maven 3.x

## Notes

- All examples use simulated delays to demonstrate asynchronous behavior
- Service classes simulate remote API calls with Thread.sleep()
- The examples are designed to be educational and demonstrate best practices

