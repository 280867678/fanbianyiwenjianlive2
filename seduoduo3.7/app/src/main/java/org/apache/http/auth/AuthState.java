package org.apache.http.auth;

import java.util.Queue;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class AuthState {

    /* renamed from: a */
    public AuthProtocolState f42596a = AuthProtocolState.UNCHALLENGED;

    /* renamed from: b */
    public AuthScheme f42597b;

    /* renamed from: c */
    public AuthScope f42598c;

    /* renamed from: d */
    public Credentials f42599d;

    /* renamed from: e */
    public Queue<AuthOption> f42600e;

    /* renamed from: a */
    public void m2090a(AuthProtocolState authProtocolState) {
        if (authProtocolState == null) {
            authProtocolState = AuthProtocolState.UNCHALLENGED;
        }
        this.f42596a = authProtocolState;
    }

    /* renamed from: b */
    public AuthScheme m2088b() {
        return this.f42597b;
    }

    /* renamed from: c */
    public Credentials m2087c() {
        return this.f42599d;
    }

    /* renamed from: d */
    public AuthProtocolState m2086d() {
        return this.f42596a;
    }

    /* renamed from: e */
    public boolean m2085e() {
        AuthScheme authScheme = this.f42597b;
        return authScheme != null && authScheme.mo1532c();
    }

    /* renamed from: f */
    public void m2084f() {
        this.f42596a = AuthProtocolState.UNCHALLENGED;
        this.f42600e = null;
        this.f42597b = null;
        this.f42598c = null;
        this.f42599d = null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("state:");
        sb.append(this.f42596a);
        sb.append(";");
        if (this.f42597b != null) {
            sb.append("auth scheme:");
            sb.append(this.f42597b.mo1530e());
            sb.append(";");
        }
        if (this.f42599d != null) {
            sb.append("credentials present");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m2089a(AuthScheme authScheme, Credentials credentials) {
        Args.m475a(authScheme, "Auth scheme");
        Args.m475a(credentials, "Credentials");
        this.f42597b = authScheme;
        this.f42599d = credentials;
        this.f42600e = null;
    }

    /* renamed from: a */
    public Queue<AuthOption> m2092a() {
        return this.f42600e;
    }

    /* renamed from: a */
    public void m2091a(Queue<AuthOption> queue) {
        Args.m474a(queue, "Queue of auth options");
        this.f42600e = queue;
        this.f42597b = null;
        this.f42599d = null;
    }
}
