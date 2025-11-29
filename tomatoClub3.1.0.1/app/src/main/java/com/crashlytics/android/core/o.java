package com.crashlytics.android.core;

import io.fabric.sdk.android.services.network.e;
import java.io.InputStream;

/* compiled from: CrashlyticsPinningInfoProvider.java */
/* loaded from: classes.dex */
class o implements e {
    private final g0 a;

    public o(g0 g0Var) {
        this.a = g0Var;
    }

    @Override // io.fabric.sdk.android.services.network.e
    public String a() {
        return this.a.a();
    }

    @Override // io.fabric.sdk.android.services.network.e
    public InputStream b() {
        return this.a.b();
    }

    @Override // io.fabric.sdk.android.services.network.e
    public String[] c() {
        return this.a.c();
    }

    @Override // io.fabric.sdk.android.services.network.e
    public long d() {
        return -1L;
    }
}
