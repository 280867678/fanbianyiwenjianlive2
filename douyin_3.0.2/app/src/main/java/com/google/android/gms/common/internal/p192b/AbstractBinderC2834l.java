package com.google.android.gms.common.internal.p192b;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.BinderC3038b;

/* renamed from: com.google.android.gms.common.internal.b.l */
/* loaded from: classes.dex */
public abstract class AbstractBinderC2834l extends BinderC3038b implements AbstractC2833k {
    public AbstractBinderC2834l() {
        super("com.google.android.gms.common.internal.service.ICommonCallbacks");
    }

    @Override // com.google.android.gms.internal.base.BinderC3038b
    /* renamed from: a */
    protected boolean mo15628a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        mo19023a(parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
