package com.amazonaws.mobile.auth.core.signin;

import com.amazonaws.mobile.auth.core.IdentityProvider;

public class AuthException extends Exception {
    protected final IdentityProvider provider;

    public AuthException(IdentityProvider identityProvider, Exception exception) {
        super(exception);
        this.provider = identityProvider;
    }

    public AuthException(Exception exception) {
        this(null, exception);
    }

    public IdentityProvider getProvider() {
        return this.provider;
    }
}
