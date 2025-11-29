package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2695g;
import com.google.android.gms.tasks.C3827l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cu */
/* loaded from: classes.dex */
public abstract class AbstractC2663cu<T> extends AbstractC2643ca {

    /* renamed from: a */
    protected final C3827l<T> f19088a;

    public AbstractC2663cu(int i, C3827l<T> lVar) {
        super(i);
        this.f19088a = lVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public void mo19605a(@NonNull C2589ab abVar, boolean z) {
    }

    /* renamed from: d */
    protected abstract void mo19601d(C2695g.C2696a<?> aVar) throws RemoteException;

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public void mo19606a(@NonNull Status status) {
        this.f19088a.m15563b(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public void mo19604a(@NonNull RuntimeException runtimeException) {
        this.f19088a.m15563b(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19607a(C2695g.C2696a<?> aVar) throws DeadObjectException {
        Status b;
        Status b2;
        try {
            mo19601d(aVar);
        } catch (DeadObjectException e) {
            b = AbstractC2615ba.m19668b(e);
            mo19606a(b);
            throw e;
        } catch (RemoteException e2) {
            b2 = AbstractC2615ba.m19668b(e2);
            mo19606a(b2);
        } catch (RuntimeException e3) {
            mo19604a(e3);
        }
    }
}
