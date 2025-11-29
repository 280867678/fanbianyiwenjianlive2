package com.amazonaws.mobile.client;

import com.amazonaws.mobile.auth.core.IdentityManager;

@Deprecated
/* loaded from: classes2.dex */
public class AWSStartupResult {

    /* renamed from: a */
    private IdentityManager f6745a;

    public AWSStartupResult(IdentityManager identityManager) {
        this.f6745a = identityManager;
    }

    /* renamed from: a */
    public boolean m65489a() {
        return this.f6745a.m65764f() != null;
    }
}
