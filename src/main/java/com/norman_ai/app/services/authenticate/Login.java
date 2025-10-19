package com.norman_ai.app.services.authenticate;

import com.norman_ai.app.clients.NormanHttpClient;
import com.norman_ai.app.objects.services.authenticate.LoginResponse;
import com.norman_ai.app.objects.services.authenticate.login.AccountIDPasswordLoginRequest;
import com.norman_ai.app.objects.services.authenticate.login.ApiKeyLoginRequest;
import com.norman_ai.app.objects.services.authenticate.login.EmailPasswordLoginRequest;
import com.norman_ai.app.objects.services.authenticate.login.NamePasswordLoginRequest;

import java.io.IOException;
import java.text.ParseException;
import java.util.Map;

public class Login {

    public static LoginResponse loginDefault(NormanHttpClient httpClient, String accountId)
            throws IOException, InterruptedException, ParseException {
        Map<String, Object> response = httpClient.post(
                "authenticate/login/default/" + accountId,
                null,
                null
        );
        return LoginResponse.fromJson(response);
    }

    public static LoginResponse loginWithKey(NormanHttpClient httpClient, ApiKeyLoginRequest request)
            throws IOException, InterruptedException, ParseException {
        Map<String, Object> json = request.toJson();
        Map<String, Object> response = httpClient.post(
                "authenticate/login/key",
                null,
                json
        );
        return LoginResponse.fromJson(response);
    }

    public static LoginResponse loginPasswordAccountId(NormanHttpClient httpClient, AccountIDPasswordLoginRequest request)
            throws IOException, InterruptedException, ParseException {
        Map<String, Object> json = request.toJson();
        Map<String, Object> response = httpClient.post(
                "authenticate/login/password/account_id",
                null,
                json
        );
        return LoginResponse.fromJson(response);
    }

    public static LoginResponse loginPasswordName(NormanHttpClient httpClient, NamePasswordLoginRequest request)
            throws IOException, InterruptedException, ParseException {
        Map<String, Object> json = request.toJson();
        Map<String, Object> response = httpClient.post(
                "authenticate/login/password/name",
                null,
                json
        );
        return LoginResponse.fromJson(response);
    }

    public static LoginResponse loginPasswordEmail(NormanHttpClient httpClient, EmailPasswordLoginRequest request)
            throws IOException, InterruptedException, ParseException {
        Map<String, Object> json = request.toJson();
        Map<String, Object> response = httpClient.post(
                "authenticate/login/password/email",
                null,
                json
        );
        return LoginResponse.fromJson(response);
    }

    public static void loginEmailOtp(NormanHttpClient httpClient, String email)
            throws IOException, InterruptedException {
        Map<String, Object> json = Map.of("email", email);
        httpClient.post("authenticate/login/email/otp", null, json);
    }

    public static LoginResponse verifyEmailOtp(NormanHttpClient httpClient, String email, String code)
            throws IOException, InterruptedException, ParseException {
        Map<String, Object> json = Map.of(
                "email", email,
                "code", code
        );
        Map<String, Object> response = httpClient.post(
                "authenticate/login/email/otp/verify",
                null,
                json
        );
        return LoginResponse.fromJson(response);
    }
}