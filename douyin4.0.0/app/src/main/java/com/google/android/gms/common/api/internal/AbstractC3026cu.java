package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.tasks.C4190l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cu */
/* loaded from: classes.dex */
public abstract class AbstractC3026cu<T> extends AbstractC3006ca {

    /* renamed from: a */
    protected final C4190l<T> f21114a;

    public AbstractC3026cu(int i, C4190l<T> lVar) {
        super(i);
        this.f21114a = lVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public void mo22190a(@NonNull C2952ab abVar, boolean z) {
    }

    /* renamed from: d */
    protected abstract void mo22186d(C3058g.C3059a<?> aVar) throws RemoteException;

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public void mo22191a(@NonNull Status status) {
        this.f21114a.m18148b(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public void mo22189a(@NonNull RuntimeException runtimeException) {
        this.f21114a.m18148b(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22192a(C3058g.C3059a<?> aVar) throws DeadObjectException {
        Status b;
        Status b2;
        try {
            mo22186d(aVar);
        } catch (DeadObjectException e) {
            b = AbstractC2978ba.m22253b(e);
            mo22191a(b);
            throw e;
        } catch (RemoteException e2) {
            b2 = AbstractC2978ba.m22253b(e2);
            mo22191a(b2);
        } catch (RuntimeException e3) {
            mo22189a(e3);
        }
    }
}
