package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.AbstractC2879p;
import com.google.android.gms.internal.base.C3037a;
import com.google.android.gms.internal.base.C3039c;

/* renamed from: com.google.android.gms.signin.internal.g */
/* loaded from: classes.dex */
public final class C3795g extends C3037a implements AbstractC3794f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3795g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.signin.internal.AbstractC3794f
    /* renamed from: a */
    public final void mo15627a(int i) throws RemoteException {
        Parcel a = m18253a();
        a.writeInt(i);
        m18251b(7, a);
    }

    @Override // com.google.android.gms.signin.internal.AbstractC3794f
    /* renamed from: a */
    public final void mo15626a(AbstractC2879p pVar, int i, boolean z) throws RemoteException {
        Parcel a = m18253a();
        C3039c.m18249a(a, pVar);
        a.writeInt(i);
        C3039c.m18246a(a, z);
        m18251b(9, a);
    }

    @Override // com.google.android.gms.signin.internal.AbstractC3794f
    /* renamed from: a */
    public final void mo15625a(zah zahVar, AbstractC3792d dVar) throws RemoteException {
        Parcel a = m18253a();
        C3039c.m18247a(a, zahVar);
        C3039c.m18249a(a, dVar);
        m18251b(12, a);
    }
}
