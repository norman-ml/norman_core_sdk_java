package com.norman_ai.app;

import com.norman_ai.app.clients.NormanHttpClient;
import com.norman_ai.app.services.authenticate.Signup;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.text.ParseException;

public class AppTest {
    @Test
    public void expectTrue() throws IOException, ParseException, InterruptedException {
        NormanHttpClient client = new NormanHttpClient();

        Signup.signupDefault(client);
    }
}
