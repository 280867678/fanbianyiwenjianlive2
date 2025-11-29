package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.api.internal.l;

/* loaded from: classes.dex */
public final class y2 extends u2<Boolean> {

    /* renamed from: c  reason: collision with root package name */
    private final l.a<?> f5912c;

    public y2(l.a<?> aVar, com.google.android.gms.tasks.l<Boolean> lVar) {
        super(4, lVar);
        this.f5912c = aVar;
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
        w1 w1Var = aVar.i().get(this.f5912c);
        if (w1Var == null) {
            return null;
        }
        return w1Var.f5900a.c();
    }

    @Override // com.google.android.gms.common.api.internal.a2
    public final boolean c(g.a<?> aVar) {
        w1 w1Var = aVar.i().get(this.f5912c);
        return w1Var != null && w1Var.f5900a.d();
    }

    @Override // com.google.android.gms.common.api.internal.u2
    public final void d(g.a<?> aVar) throws RemoteException {
        w1 remove = aVar.i().remove(this.f5912c);
        if (remove != null) {
            remove.f5901b.a(aVar.f(), this.f5889b);
            remove.f5900a.a();
            return;
        }
        this.f5889b.b((com.google.android.gms.tasks.l<T>) false);
    }

    @Override // com.google.android.gms.common.api.internal.u2, com.google.android.gms.common.api.internal.a1
    public final /* bridge */ /* synthetic */ void a(@NonNull Status status) {
        super.a(status);
    }
}
