package com.google.android.gms.common.internal.p212b;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.BinderC3401b;

/* renamed from: com.google.android.gms.common.internal.b.l */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3197l extends BinderC3401b implements AbstractC3196k {
    public AbstractBinderC3197l() {
        super("com.google.android.gms.common.internal.service.ICommonCallbacks");
    }

    @Override // com.google.android.gms.internal.base.BinderC3401b
    /* renamed from: a */
    protected boolean mo18213a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        mo21608a(parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
