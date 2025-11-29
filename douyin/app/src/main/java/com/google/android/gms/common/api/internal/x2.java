package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.tasks.l;

/* loaded from: classes.dex */
public final class x2<ResultT> extends a2 {

    /* renamed from: b  reason: collision with root package name */
    private final w<a.b, ResultT> f5905b;

    /* renamed from: c  reason: collision with root package name */
    private final l<ResultT> f5906c;

    /* renamed from: d  reason: collision with root package name */
    private final u f5907d;

    public x2(int i, w<a.b, ResultT> wVar, l<ResultT> lVar, u uVar) {
        super(i);
        this.f5906c = lVar;
        this.f5905b = wVar;
        this.f5907d = uVar;
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(g.a<?> aVar) throws DeadObjectException {
        Status a2;
        try {
            this.f5905b.a(aVar.f(), this.f5906c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a2 = a1.a(e2);
            a(a2);
        } catch (RuntimeException e3) {
            a(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.a2
    @Nullable
    public final Feature[] b(g.a<?> aVar) {
        return this.f5905b.b();
    }

    @Override // com.google.android.gms.common.api.internal.a2
    public final boolean c(g.a<?> aVar) {
        return this.f5905b.a();
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(@NonNull Status status) {
        this.f5906c.b(this.f5907d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(@NonNull RuntimeException runtimeException) {
        this.f5906c.b(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(@NonNull b0 b0Var, boolean z) {
        b0Var.a(this.f5906c, z);
    }
}
