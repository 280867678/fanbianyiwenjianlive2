package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.C2793aa;

/* renamed from: com.google.android.gms.common.api.internal.dd */
/* loaded from: classes.dex */
final class C2676dd {

    /* renamed from: a */
    private final int f19116a;

    /* renamed from: b */
    private final ConnectionResult f19117b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2676dd(ConnectionResult connectionResult, int i) {
        C2793aa.m19050a(connectionResult);
        this.f19117b = connectionResult;
        this.f19116a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final int m19573a() {
        return this.f19116a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final ConnectionResult m19572b() {
        return this.f19117b;
    }
}
