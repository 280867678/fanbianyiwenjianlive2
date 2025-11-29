package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

/* renamed from: com.google.android.gms.auth.api.signin.internal.a */
/* loaded from: classes.dex */
public class C2894a {
    @VisibleForTesting

    /* renamed from: a */
    private static int f20763a = 31;

    /* renamed from: b */
    private int f20764b = 1;

    @KeepForSdk
    /* renamed from: a */
    public C2894a m22520a(Object obj) {
        this.f20764b = (f20763a * this.f20764b) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    /* renamed from: a */
    public final C2894a m22519a(boolean z) {
        this.f20764b = (f20763a * this.f20764b) + (z ? 1 : 0);
        return this;
    }

    @KeepForSdk
    /* renamed from: a */
    public int m22521a() {
        return this.f20764b;
    }
}
