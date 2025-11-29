package com.google.android.gms.common.internal.p212b;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.C3400a;
import com.google.android.gms.internal.base.C3402c;

/* renamed from: com.google.android.gms.common.internal.b.n */
/* loaded from: classes.dex */
public final class C3199n extends C3400a implements AbstractC3198m {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3199n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.ICommonService");
    }

    @Override // com.google.android.gms.common.internal.p212b.AbstractC3198m
    /* renamed from: a */
    public final void mo21607a(AbstractC3196k kVar) throws RemoteException {
        Parcel a = m20838a();
        C3402c.m20834a(a, kVar);
        m20835c(1, a);
    }
}
