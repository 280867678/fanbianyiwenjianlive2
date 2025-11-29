package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.C3156aa;

/* renamed from: com.google.android.gms.common.api.internal.dd */
/* loaded from: classes.dex */
final class C3039dd {

    /* renamed from: a */
    private final int f21142a;

    /* renamed from: b */
    private final ConnectionResult f21143b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3039dd(ConnectionResult connectionResult, int i) {
        C3156aa.m21635a(connectionResult);
        this.f21143b = connectionResult;
        this.f21142a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final int m22158a() {
        return this.f21142a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final ConnectionResult m22157b() {
        return this.f21143b;
    }
}
