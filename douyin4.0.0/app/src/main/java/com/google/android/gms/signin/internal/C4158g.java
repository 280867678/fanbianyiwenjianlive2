package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.AbstractC3242p;
import com.google.android.gms.internal.base.C3400a;
import com.google.android.gms.internal.base.C3402c;

/* renamed from: com.google.android.gms.signin.internal.g */
/* loaded from: classes.dex */
public final class C4158g extends C3400a implements AbstractC4157f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C4158g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.signin.internal.AbstractC4157f
    /* renamed from: a */
    public final void mo18212a(int i) throws RemoteException {
        Parcel a = m20838a();
        a.writeInt(i);
        m20836b(7, a);
    }

    @Override // com.google.android.gms.signin.internal.AbstractC4157f
    /* renamed from: a */
    public final void mo18211a(AbstractC3242p pVar, int i, boolean z) throws RemoteException {
        Parcel a = m20838a();
        C3402c.m20834a(a, pVar);
        a.writeInt(i);
        C3402c.m20831a(a, z);
        m20836b(9, a);
    }

    @Override // com.google.android.gms.signin.internal.AbstractC4157f
    /* renamed from: a */
    public final void mo18210a(zah zahVar, AbstractC4155d dVar) throws RemoteException {
        Parcel a = m20838a();
        C3402c.m20832a(a, zahVar);
        C3402c.m20834a(a, dVar);
        m20836b(12, a);
    }
}
