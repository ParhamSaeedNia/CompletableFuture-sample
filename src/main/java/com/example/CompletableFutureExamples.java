package com.example;

import com.example.model.User;
import com.example.service.CreditRatingService;
import com.example.service.ProductService;
import com.example.service.UserService;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * Comprehensive CompletableFuture Tutorial Examples
 * 
 * This class demonstrates all the concepts covered in the CompletableFuture tutorial:
 * - Creating CompletableFutures
 * - Transforming and acting on CompletableFutures
 * - Combining CompletableFutures
 * - Exception handling
 */
public class CompletableFutureExamples {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        System.out.println("=== CompletableFuture Tutorial Examples ===\n");

        // 1. Creating CompletableFutures
        demonstrateCreatingCompletableFutures();
        
        // 2. Transforming and acting on CompletableFutures
        demonstrateTransformingCompletableFutures();
        
        // 3. Combining CompletableFutures
        demonstrateCombiningCompletableFutures();
        
        // 4. Combining multiple CompletableFutures
        demonstrateCombiningMultipleCompletableFutures();
        
        // 5. Exception handling
        demonstrateExceptionHandling();
    }

    /**
     * Section 1: Creating CompletableFutures
     */
    private static void demonstrateCreatingCompletableFutures() throws ExecutionException, InterruptedException {
        System.out.println("--- Section 1: Creating CompletableFutures ---\n");

        // Example 1: The trivial example
        System.out.println("1.1 Trivial CompletableFuture example:");
        CompletableFuture<String> completableFuture = new CompletableFuture<>();
        
        // Manually complete the future
        completableFuture.complete("Future's Result");
        String result = completableFuture.get();
        System.out.println("Result: " + result + "\n");

        // Example 2: Running asynchronous computation using runAsync()
        System.out.println("1.2 Running async task with runAsync():");
        CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            System.out.println("I'll run in a separate thread than the main thread.");
        });
        future.get();
        System.out.println();

        // Example 3: Run a task asynchronously and return the result using supplyAsync()
        System.out.println("1.3 Running async task with supplyAsync():");
        CompletableFuture<String> supplyFuture = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Result of the asynchronous computation";
        });
        String supplyResult = supplyFuture.get();
        System.out.println("Result: " + supplyResult + "\n");

        // Example 4: Using custom Executor
        System.out.println("1.4 Using custom Executor:");
        Executor executor = Executors.newFixedThreadPool(10);
        CompletableFuture<String> customExecutorFuture = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Result from custom executor";
        }, executor);
        String customResult = customExecutorFuture.get();
        System.out.println("Result: " + customResult + "\n");
    }

    /**
     * Section 2: Transforming and acting on CompletableFutures
     */
    private static void demonstrateTransformingCompletableFutures() throws ExecutionException, InterruptedException {
        System.out.println("--- Section 2: Transforming and Acting on CompletableFutures ---\n");

        // Example 1: Using thenApply()
        System.out.println("2.1 Using thenApply() to transform result:");
        CompletableFuture<String> whatsYourNameFuture = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Rajeev";
        });

        CompletableFuture<String> greetingFuture = whatsYourNameFuture.thenApply(name -> {
            return "Hello " + name;
        });

        System.out.println(greetingFuture.get()); // Hello Rajeev
        System.out.println();

        // Example 2: Chaining multiple thenApply() calls
        System.out.println("2.2 Chaining multiple thenApply() calls:");
        CompletableFuture<String> welcomeText = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Rajeev";
        }).thenApply(name -> {
            return "Hello " + name;
        }).thenApply(greeting -> {
            return greeting + ", Welcome to the CalliCoder Blog";
        });

        System.out.println(welcomeText.get());
        System.out.println();

        // Example 3: Using thenAccept()
        System.out.println("2.3 Using thenAccept() to consume result:");
        String productId = "PROD-123";
        CompletableFuture.supplyAsync(() -> {
            return ProductService.getProductDetail(productId);
        }).thenAccept(product -> {
            System.out.println("Got product detail from remote service: " + product.getName());
        }).get();
        System.out.println();

        // Example 4: Using thenRun()
        System.out.println("2.4 Using thenRun() to run code after completion:");
        CompletableFuture.supplyAsync(() -> {
            // Run some computation
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Some computation result";
        }).thenRun(() -> {
            System.out.println("Computation Finished.");
        }).get();
        System.out.println();

        // Example 5: Using async callback methods
        System.out.println("2.5 Using async callback methods (thenApplyAsync):");
        CompletableFuture<String> asyncFuture = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Some Result";
        }).thenApplyAsync(result -> {
            // Executed in a different thread from ForkJoinPool.commonPool()
            return "Processed Result";
        });
        System.out.println("Result: " + asyncFuture.get() + "\n");

        // Example 6: Using async callback with custom executor
        System.out.println("2.6 Using async callback with custom executor:");
        Executor customExecutor = Executors.newFixedThreadPool(2);
        CompletableFuture<String> customAsyncFuture = CompletableFuture.supplyAsync(() -> {
            return "Some result";
        }).thenApplyAsync(result -> {
            // Executed in a thread obtained from the executor
            return "Processed Result";
        }, customExecutor);
        System.out.println("Result: " + customAsyncFuture.get() + "\n");
    }

    /**
     * Section 3: Combining two CompletableFutures together
     */
    private static void demonstrateCombiningCompletableFutures() throws ExecutionException, InterruptedException {
        System.out.println("--- Section 3: Combining Two CompletableFutures ---\n");

        // Example 1: Combine two dependent futures using thenCompose()
        System.out.println("3.1 Combining dependent futures with thenCompose():");
        String userId = "USER-123";
        CompletableFuture<Double> creditRatingFuture = getUserDetail(userId)
                .thenCompose(user -> getCreditRating(user));
        System.out.println("Credit Rating: " + creditRatingFuture.get() + "\n");

        // Example 2: Combine two independent futures using thenCombine()
        System.out.println("3.2 Combining independent futures with thenCombine():");
        System.out.println("Retrieving weight.");
        CompletableFuture<Double> weightInKgFuture = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return 65.0;
        });

        System.out.println("Retrieving height.");
        CompletableFuture<Double> heightInCmFuture = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return 177.8;
        });

        System.out.println("Calculating BMI.");
        CompletableFuture<Double> combinedFuture = weightInKgFuture
                .thenCombine(heightInCmFuture, (weightInKg, heightInCm) -> {
                    Double heightInMeter = heightInCm / 100;
                    return weightInKg / (heightInMeter * heightInMeter);
                });

        System.out.println("Your BMI is - " + combinedFuture.get() + "\n");
    }

    /**
     * Section 4: Combining multiple CompletableFutures together
     */
    private static void demonstrateCombiningMultipleCompletableFutures() throws ExecutionException, InterruptedException {
        System.out.println("--- Section 4: Combining Multiple CompletableFutures ---\n");

        // Example 1: Using CompletableFuture.allOf()
        System.out.println("4.1 Using CompletableFuture.allOf():");
        List<String> webPageLinks = Arrays.asList(
                "https://www.example.com/page1",
                "https://www.example.com/page2",
                "https://www.example.com/page3"
        );

        // Download contents of all the web pages asynchronously
        List<CompletableFuture<String>> pageContentFutures = webPageLinks.stream()
                .map(CompletableFutureExamples::downloadWebPage)
                .collect(Collectors.toList());

        // Create a combined Future using allOf()
        CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                pageContentFutures.toArray(new CompletableFuture[pageContentFutures.size()])
        );

        // When all the Futures are completed, call `future.join()` to get their results
        CompletableFuture<List<String>> allPageContentsFuture = allFutures.thenApply(v -> {
            return pageContentFutures.stream()
                    .map(CompletableFuture::join)
                    .collect(Collectors.toList());
        });

        // Count the number of web pages having the "CompletableFuture" keyword
        CompletableFuture<Long> countFuture = allPageContentsFuture.thenApply(pageContents -> {
            return pageContents.stream()
                    .filter(pageContent -> pageContent.contains("CompletableFuture"))
                    .count();
        });

        System.out.println("Number of Web Pages having CompletableFuture keyword - " + 
                countFuture.get() + "\n");

        // Example 2: Using CompletableFuture.anyOf()
        System.out.println("4.2 Using CompletableFuture.anyOf():");
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(2);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Result of Future 1";
        });

        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Result of Future 2";
        });

        CompletableFuture<String> future3 = CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return "Result of Future 3";
        });

        CompletableFuture<Object> anyOfFuture = CompletableFuture.anyOf(future1, future2, future3);
        System.out.println(anyOfFuture.get()); // Result of Future 2 (completes first)
        System.out.println();
    }

    /**
     * Section 5: Exception Handling
     */
    private static void demonstrateExceptionHandling() throws ExecutionException, InterruptedException {
        System.out.println("--- Section 5: Exception Handling ---\n");

        // Example 1: Handle exceptions using exceptionally()
        System.out.println("5.1 Handling exceptions with exceptionally():");
        Integer age = -1;
        CompletableFuture<String> maturityFuture = CompletableFuture.supplyAsync(() -> {
            if (age < 0) {
                throw new IllegalArgumentException("Age can not be negative");
            }
            if (age > 18) {
                return "Adult";
            } else {
                return "Child";
            }
        }).exceptionally(ex -> {
            System.out.println("Oops! We have an exception - " + ex.getMessage());
            return "Unknown!";
        });

        System.out.println("Maturity : " + maturityFuture.get() + "\n");

        // Example 2: Handle exceptions using the generic handle() method
        System.out.println("5.2 Handling exceptions with handle():");
        Integer age2 = -1;
        CompletableFuture<String> maturityFuture2 = CompletableFuture.supplyAsync(() -> {
            if (age2 < 0) {
                throw new IllegalArgumentException("Age can not be negative");
            }
            if (age2 > 18) {
                return "Adult";
            } else {
                return "Child";
            }
        }).handle((res, ex) -> {
            if (ex != null) {
                System.out.println("Oops! We have an exception - " + ex.getMessage());
                return "Unknown!";
            }
            return res;
        });

        System.out.println("Maturity : " + maturityFuture2.get() + "\n");

        // Example 3: Error propagation in callback chain
        System.out.println("5.3 Error propagation in callback chain:");
        CompletableFuture<Void> errorChain = CompletableFuture.supplyAsync(() -> {
            // Code which might throw an exception
            throw new RuntimeException("Error in supplyAsync");
        }).thenApply(result -> {
            return "processed result";
        }).thenApply(result -> {
            return "result after further processing";
        }).thenAccept(result -> {
            // do something with the final result
            System.out.println("Final result: " + result);
        }).exceptionally(ex -> {
            System.out.println("Exception caught: " + ex.getMessage());
            return null;
        });

        try {
            errorChain.get();
        } catch (Exception e) {
            System.out.println("Exception handled in main: " + e.getCause().getMessage() + "\n");
        }
    }

    // Helper methods for examples

    /**
     * Simulates fetching user details from a remote API
     */
    private static CompletableFuture<User> getUserDetail(String userId) {
        return CompletableFuture.supplyAsync(() -> {
            return UserService.getUserDetails(userId);
        });
    }

    /**
     * Simulates fetching credit rating from a remote API
     */
    private static CompletableFuture<Double> getCreditRating(User user) {
        return CompletableFuture.supplyAsync(() -> {
            return CreditRatingService.getCreditRating(user);
        });
    }

    /**
     * Simulates downloading a web page
     */
    private static CompletableFuture<String> downloadWebPage(String pageLink) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            // Simulate web page content
            return "Web page content from " + pageLink + " - This page contains CompletableFuture keyword";
        });
    }
}

