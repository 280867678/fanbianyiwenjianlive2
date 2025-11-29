package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

/* loaded from: classes.dex */
public class a {
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    private static int f5732b = 31;

    /* renamed from: a  reason: collision with root package name */
    private int f5733a = 1;

    @KeepForSdk
    public a a(Object obj) {
        this.f5733a = (f5732b * this.f5733a) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public final a a(boolean z) {
        this.f5733a = (f5732b * this.f5733a) + (z ? 1 : 0);
        return this;
    }

    @KeepForSdk
    public int a() {
        return this.f5733a;
    }
}
