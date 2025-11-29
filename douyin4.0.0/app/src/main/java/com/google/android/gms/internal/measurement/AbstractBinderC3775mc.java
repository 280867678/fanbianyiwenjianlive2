package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mc */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3775mc extends BinderC3464ba implements AbstractC3771lz {
    public AbstractBinderC3775mc() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC3464ba
    /* renamed from: a */
    protected final boolean mo19066a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        mo19894a((Bundle) C3432ab.m20809a(parcel, Bundle.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
