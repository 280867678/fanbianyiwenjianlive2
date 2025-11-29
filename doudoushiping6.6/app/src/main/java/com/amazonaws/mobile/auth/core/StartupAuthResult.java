package com.amazonaws.mobile.auth.core;

/* loaded from: classes2.dex */
public class StartupAuthResult {

    /* renamed from: a */
    private final IdentityManager f6518a;

    /* renamed from: b */
    private final StartupAuthErrorDetails f6519b;

    public StartupAuthResult(IdentityManager identityManager, StartupAuthErrorDetails startupAuthErrorDetails) {
        this.f6518a = identityManager;
        this.f6519b = startupAuthErrorDetails;
    }

    /* renamed from: a */
    public boolean m65731a() {
        return this.f6518a.m65758k();
    }

    /* renamed from: b */
    public boolean m65730b() {
        return m65729c() && !m65731a();
    }

    /* renamed from: c */
    public boolean m65729c() {
        return this.f6518a.m65764f() != null;
    }

    /* renamed from: d */
    public IdentityManager m65728d() {
        return this.f6518a;
    }

    /* renamed from: e */
    public StartupAuthErrorDetails m65727e() {
        return this.f6519b;
    }
}
