package com.amazonaws.mobile.auth.core.signin;

import p067e.p068a.p077q.p078a.p079a.IdentityProvider;

/* loaded from: classes.dex */
public class AuthException extends Exception {
    public final IdentityProvider provider;

    public AuthException(IdentityProvider aVar, Exception exc) {
        super(exc);
        this.provider = aVar;
    }

    public IdentityProvider getProvider() {
        return this.provider;
    }

    public AuthException(Exception exc) {
        this(null, exc);
    }
}
