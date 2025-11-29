package com.amazonaws.mobile.auth.core;

import com.amazonaws.mobile.auth.core.signin.AuthException;

/* loaded from: classes2.dex */
public class StartupAuthErrorDetails {

    /* renamed from: a */
    private final AuthException f6516a;

    /* renamed from: b */
    private final Exception f6517b;

    public StartupAuthErrorDetails(AuthException authException, Exception exc) {
        this.f6516a = authException;
        this.f6517b = exc;
    }

    /* renamed from: a */
    public boolean m65735a() {
        return this.f6516a != null;
    }

    /* renamed from: b */
    public AuthException m65734b() {
        return this.f6516a;
    }

    /* renamed from: c */
    public boolean m65733c() {
        return this.f6517b != null;
    }

    /* renamed from: d */
    public Exception m65732d() {
        return this.f6517b;
    }
}
