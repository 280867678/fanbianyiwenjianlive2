package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.internal.base.C3400a;
import com.google.android.gms.internal.base.C3402c;

/* renamed from: com.google.android.gms.common.internal.ao */
/* loaded from: classes.dex */
public final class C3173ao extends C3400a implements AbstractC3258u {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3173ao(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    @Override // com.google.android.gms.common.internal.AbstractC3258u
    /* renamed from: a */
    public final AbstractC3352d mo21277a(AbstractC3352d dVar, int i, int i2) throws RemoteException {
        Parcel a = m20838a();
        C3402c.m20834a(a, dVar);
        a.writeInt(i);
        a.writeInt(i2);
        Parcel a2 = m20837a(1, a);
        AbstractC3352d a3 = AbstractC3352d.AbstractBinderC3353a.m20935a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3258u
    /* renamed from: a */
    public final AbstractC3352d mo21276a(AbstractC3352d dVar, SignInButtonConfig signInButtonConfig) throws RemoteException {
        Parcel a = m20838a();
        C3402c.m20834a(a, dVar);
        C3402c.m20832a(a, signInButtonConfig);
        Parcel a2 = m20837a(2, a);
        AbstractC3352d a3 = AbstractC3352d.AbstractBinderC3353a.m20935a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }
}
