package com.norman_ai.app.services.authenticate;

import com.norman_ai.app.clients.NormanHttpClient;
import com.norman_ai.app.objects.services.authenticate.register.RegisterAuthFactorRequest;
import com.norman_ai.app.objects.services.authenticate.register.RegisterEmailRequest;
import com.norman_ai.app.objects.services.authenticate.register.RegisterPasswordRequest;
import com.norman_ai.app.objects.services.authenticate.register.ResendEmailVerificationCodeRequest;

import java.io.IOException;
import java.util.Map;

public class Register {
    static void  getAuthenticationFactors(NormanHttpClient httpClient, String token, String accountId) throws IOException, InterruptedException {
        httpClient.get("authenticate/register/get/authentication/factors/" + accountId, token, null);
    }

    static Map<String, Object> generateApiKey(NormanHttpClient httpClient, String token, RegisterAuthFactorRequest registerKeyRequest) throws IOException, InterruptedException {
        return httpClient.post("authenticate/generate/key", token, registerKeyRequest.toJson());
    }

    static void registerPassword(NormanHttpClient httpClient, String token, RegisterPasswordRequest registerPasswordRequest) throws IOException, InterruptedException {
        httpClient.post("authenticate/register/password", token, registerPasswordRequest.toJson());
    }

    static void registerEmail(NormanHttpClient httpClient, String token, RegisterEmailRequest registerEmailRequest) throws IOException, InterruptedException {
        httpClient.post("authenticate/register/email", token, registerEmailRequest.toJson());
    }

    static void verifyEmail(NormanHttpClient httpClient, String token, String email, String code) throws IOException, InterruptedException {
        httpClient.post("authenticate/register/email/verify/" + email + "/" + code, token, null);
    }

    static void resendEmailOtp(NormanHttpClient httpClient, String token, ResendEmailVerificationCodeRequest resendEmailVerificationCodeRequest) throws IOException, InterruptedException {
        httpClient.post("authenticate/register/email/resend/otp", token, resendEmailVerificationCodeRequest.toJson());
    }
}
