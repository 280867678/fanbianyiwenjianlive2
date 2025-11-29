package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.internal.a0;

/* loaded from: classes.dex */
public final class h3 implements i.b, i.c {

    /* renamed from: c  reason: collision with root package name */
    public final a<?> f5827c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f5828d;
    private i3 e;

    public h3(a<?> aVar, boolean z) {
        this.f5827c = aVar;
        this.f5828d = z;
    }

    @Override // com.google.android.gms.common.api.i.b
    public final void a(@Nullable Bundle bundle) {
        a();
        this.e.a(bundle);
    }

    @Override // com.google.android.gms.common.api.i.b
    public final void g(int i) {
        a();
        this.e.g(i);
    }

    @Override // com.google.android.gms.common.api.i.c
    public final void a(@NonNull ConnectionResult connectionResult) {
        a();
        this.e.a(connectionResult, this.f5827c, this.f5828d);
    }

    public final void a(i3 i3Var) {
        this.e = i3Var;
    }

    private final void a() {
        a0.a(this.e, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
    }
}
