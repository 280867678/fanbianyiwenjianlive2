package org.apache.http.auth;

import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class AuthOption {

    /* renamed from: a */
    public final AuthScheme f42577a;

    /* renamed from: b */
    public final Credentials f42578b;

    public AuthOption(AuthScheme authScheme, Credentials credentials) {
        Args.m475a(authScheme, "Auth scheme");
        Args.m475a(credentials, "User credentials");
        this.f42577a = authScheme;
        this.f42578b = credentials;
    }

    /* renamed from: a */
    public AuthScheme m2101a() {
        return this.f42577a;
    }

    /* renamed from: b */
    public Credentials m2100b() {
        return this.f42578b;
    }

    public String toString() {
        return this.f42577a.toString();
    }
}
