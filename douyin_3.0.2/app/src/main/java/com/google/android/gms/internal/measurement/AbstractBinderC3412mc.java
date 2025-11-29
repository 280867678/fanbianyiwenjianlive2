package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mc */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3412mc extends BinderC3101ba implements AbstractC3408lz {
    public AbstractBinderC3412mc() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC3101ba
    /* renamed from: a */
    protected final boolean mo16481a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        mo17309a((Bundle) C3069ab.m18224a(parcel, Bundle.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
