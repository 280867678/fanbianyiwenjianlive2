package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.tasks.l;

/* loaded from: classes.dex */
public final class w2 extends u2<Void> {

    /* renamed from: c  reason: collision with root package name */
    private final p<a.b, ?> f5902c;

    /* renamed from: d  reason: collision with root package name */
    private final y<a.b, ?> f5903d;

    public w2(w1 w1Var, l<Void> lVar) {
        super(3, lVar);
        this.f5902c = w1Var.f5900a;
        this.f5903d = w1Var.f5901b;
    }

    @Override // com.google.android.gms.common.api.internal.u2, com.google.android.gms.common.api.internal.a1
    public final /* bridge */ /* synthetic */ void a(@NonNull b0 b0Var, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.u2, com.google.android.gms.common.api.internal.a1
    public final /* bridge */ /* synthetic */ void a(@NonNull RuntimeException runtimeException) {
        super.a(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.a2
    @Nullable
    public final Feature[] b(g.a<?> aVar) {
        return this.f5902c.c();
    }

    @Override // com.google.android.gms.common.api.internal.a2
    public final boolean c(g.a<?> aVar) {
        return this.f5902c.d();
    }

    @Override // com.google.android.gms.common.api.internal.u2
    public final void d(g.a<?> aVar) throws RemoteException {
        this.f5902c.a(aVar.f(), this.f5889b);
        if (this.f5902c.b() != null) {
            aVar.i().put(this.f5902c.b(), new w1(this.f5902c, this.f5903d));
        }
    }

    @Override // com.google.android.gms.common.api.internal.u2, com.google.android.gms.common.api.internal.a1
    public final /* bridge */ /* synthetic */ void a(@NonNull Status status) {
        super.a(status);
    }
}
