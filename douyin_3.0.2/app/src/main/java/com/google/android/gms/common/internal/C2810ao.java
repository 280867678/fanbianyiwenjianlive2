package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.internal.base.C3037a;
import com.google.android.gms.internal.base.C3039c;

/* renamed from: com.google.android.gms.common.internal.ao */
/* loaded from: classes.dex */
public final class C2810ao extends C3037a implements AbstractC2895u {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C2810ao(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    @Override // com.google.android.gms.common.internal.AbstractC2895u
    /* renamed from: a */
    public final AbstractC2989d mo18692a(AbstractC2989d dVar, int i, int i2) throws RemoteException {
        Parcel a = m18253a();
        C3039c.m18249a(a, dVar);
        a.writeInt(i);
        a.writeInt(i2);
        Parcel a2 = m18252a(1, a);
        AbstractC2989d a3 = AbstractC2989d.AbstractBinderC2990a.m18350a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2895u
    /* renamed from: a */
    public final AbstractC2989d mo18691a(AbstractC2989d dVar, SignInButtonConfig signInButtonConfig) throws RemoteException {
        Parcel a = m18253a();
        C3039c.m18249a(a, dVar);
        C3039c.m18247a(a, signInButtonConfig);
        Parcel a2 = m18252a(2, a);
        AbstractC2989d a3 = AbstractC2989d.AbstractBinderC2990a.m18350a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }
}
