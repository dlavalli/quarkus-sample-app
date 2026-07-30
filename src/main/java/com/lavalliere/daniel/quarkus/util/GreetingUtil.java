package com.lavalliere.daniel.quarkus.util;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class GreetingUtil {

    // NOTE: No scope specified
    // CDI recommends that you keep them default scoped
    @ConfigProperty(name = "greeting.name", defaultValue = "Students")
    String greetingName;

    @ConfigProperty(name = "fizzbuzz.three", defaultValue = "Fizz")
    String threeMultipleText;

    @ConfigProperty(name = "fizzbuzz.five", defaultValue = "Buzz")
    String fiveMultipleText;

    @ConfigProperty(name = "fizzbuzz.both", defaultValue = "FizzBuzz")
    String bothMultipleText;

    @ConfigProperty(name = "fizzbuzz.max", defaultValue = "100")
    int maxNumber;

    public String getGreeting() {
        return "Hello " + greetingName;
    }

    public void fizzbuzz() {
        for (int i = 0; i <= maxNumber; i++) {
            String result=String.valueOf(i);
            if (i % 3 == 0 && i % 5 == 0) {
                result = bothMultipleText;
            } else if (i % 3 == 0) {
                result = threeMultipleText;
            } else if (i % 5 == 0) {
                result = fiveMultipleText;
            }
            System.out.println(result);
        }
    }
}
