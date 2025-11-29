package com.amazonaws.mobile.auth.core.signin;

import e.a.q.a.a.a;

/* loaded from: classes.dex */
public class AuthException extends Exception {
    public final a provider;

    public AuthException(a aVar, Exception exc) {
        super(exc);
        this.provider = aVar;
    }

    public a getProvider() {
        return this.provider;
    }

    public AuthException(Exception exc) {
        this(null, exc);
    }
}
