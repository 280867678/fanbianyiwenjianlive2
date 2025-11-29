package com.amazonaws.mobile.auth.core;

public interface IdentityHandler {
    void handleError(Exception exception);

    void onIdentityId(String str);
}
