package com.lavalliere.daniel.quarkus;

import com.lavalliere.daniel.quarkus.util.GreetingUtil;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain // Command line version of app
public class QuarkusApp implements QuarkusApplication {

    GreetingUtil greetingUtil;

    public QuarkusApp(GreetingUtil greetingUtil) {
        super();
        this.greetingUtil = greetingUtil;
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println(greetingUtil.getGreeting());
        greetingUtil.fizzbuzz();
        return 0;
    }
}
