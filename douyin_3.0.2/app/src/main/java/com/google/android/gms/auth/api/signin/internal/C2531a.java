package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;

/* renamed from: com.google.android.gms.auth.api.signin.internal.a */
/* loaded from: classes.dex */
public class C2531a {
    @VisibleForTesting

    /* renamed from: a */
    private static int f18737a = 31;

    /* renamed from: b */
    private int f18738b = 1;

    @KeepForSdk
    /* renamed from: a */
    public C2531a m19935a(Object obj) {
        this.f18738b = (f18737a * this.f18738b) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    /* renamed from: a */
    public final C2531a m19934a(boolean z) {
        this.f18738b = (f18737a * this.f18738b) + (z ? 1 : 0);
        return this;
    }

    @KeepForSdk
    /* renamed from: a */
    public int m19936a() {
        return this.f18738b;
    }
}
