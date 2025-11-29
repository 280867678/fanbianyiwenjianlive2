package com.amazonaws.mobileconnectors.cognitoidentityprovider.tokens;

public class CognitoUserToken {
    private final String token;

    public CognitoUserToken(String str) {
        this.token = str;
    }

    protected String getToken() {
        return this.token;
    }
}
