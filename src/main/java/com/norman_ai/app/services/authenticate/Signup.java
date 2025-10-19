package com.norman_ai.app.services.authenticate;

import com.norman_ai.app.clients.NormanHttpClient;
import com.norman_ai.app.objects.services.authenticate.LoginResponse;
import com.norman_ai.app.objects.shared.Account;

import java.io.IOException;
import java.text.ParseException;
import java.util.Map;

public class Signup {
    public static LoginResponse signupDefault(NormanHttpClient httpClient) throws IOException, InterruptedException, ParseException {
        Map<String, Object> res = httpClient.put("authenticate/signup/default", null, null);
        return LoginResponse.fromJson(res);
    }

    public static Account signupWithPassword(NormanHttpClient httpClient, Map<String, Object> signupRequest)
            throws IOException, InterruptedException, ParseException {
        Map<String, Object> res = httpClient.put(
                "authenticate/signup/password",
                null,
                signupRequest
        );
        return Account.fromJson(res);
    }

    public static Account signupWithEmail(NormanHttpClient httpClient, Map<String, Object> signupRequest)
            throws IOException, InterruptedException, ParseException {
        Map<String, Object> res = httpClient.put(
                "authenticate/signup/email",
                null,
                signupRequest
        );
        return Account.fromJson(res);
    }
}
