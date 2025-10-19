package com.norman_ai.app.objects.services.authenticate;

import com.norman_ai.app.objects.shared.Account;

import java.text.ParseException;
import java.util.Map;

public class LoginResponse {
    public String accessToken;
    public String idToken;
    public Account account;

    public static LoginResponse fromJson(Map<String, Object> map) throws ParseException {
        LoginResponse response = new LoginResponse();
        response.accessToken = (String) map.get("access_token");
        response.idToken = (String) map.get("id_token");
        response.account = Account.fromJson((Map<String, Object>) map.get("account"));
        return response;
    }

    @Override
    public String toString() {
        return "LoginResponse{" +
                "accessToken=<REDACTED>, idToken=<REDACTED>, account=" +
                account +
                '}';
    }
}