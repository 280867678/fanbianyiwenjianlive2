package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.tasks.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class u2<T> extends a2 {

    /* renamed from: b  reason: collision with root package name */
    protected final l<T> f5889b;

    public u2(int i, l<T> lVar) {
        super(i);
        this.f5889b = lVar;
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public void a(@NonNull Status status) {
        this.f5889b.b(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public void a(@NonNull b0 b0Var, boolean z) {
    }

    protected abstract void d(g.a<?> aVar) throws RemoteException;

    @Override // com.google.android.gms.common.api.internal.a1
    public void a(@NonNull RuntimeException runtimeException) {
        this.f5889b.b(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(g.a<?> aVar) throws DeadObjectException {
        Status a2;
        Status a3;
        try {
            d(aVar);
        } catch (DeadObjectException e) {
            a2 = a1.a(e);
            a(a2);
            throw e;
        } catch (RemoteException e2) {
            a3 = a1.a(e2);
            a(a3);
        } catch (RuntimeException e3) {
            a(e3);
        }
    }
}
