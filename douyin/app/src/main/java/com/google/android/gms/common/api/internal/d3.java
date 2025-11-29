package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a0;

/* loaded from: classes.dex */
final class d3 {

    /* renamed from: a  reason: collision with root package name */
    private final int f5800a;

    /* renamed from: b  reason: collision with root package name */
    private final ConnectionResult f5801b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d3(ConnectionResult connectionResult, int i) {
        a0.a(connectionResult);
        this.f5801b = connectionResult;
        this.f5800a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ConnectionResult a() {
        return this.f5801b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.f5800a;
    }
}
