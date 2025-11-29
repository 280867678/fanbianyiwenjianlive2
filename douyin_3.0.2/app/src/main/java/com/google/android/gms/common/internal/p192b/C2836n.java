package com.google.android.gms.common.internal.p192b;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.C3037a;
import com.google.android.gms.internal.base.C3039c;

/* renamed from: com.google.android.gms.common.internal.b.n */
/* loaded from: classes.dex */
public final class C2836n extends C3037a implements AbstractC2835m {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C2836n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.ICommonService");
    }

    @Override // com.google.android.gms.common.internal.p192b.AbstractC2835m
    /* renamed from: a */
    public final void mo19022a(AbstractC2833k kVar) throws RemoteException {
        Parcel a = m18253a();
        C3039c.m18249a(a, kVar);
        m18250c(1, a);
    }
}
