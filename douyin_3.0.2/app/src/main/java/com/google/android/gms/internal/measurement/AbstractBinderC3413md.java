package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.md */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3413md extends BinderC3101ba implements AbstractC3414me {
    public AbstractBinderC3413md() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC3101ba
    /* renamed from: a */
    protected final boolean mo16481a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                mo17247a(parcel.readString(), parcel.readString(), (Bundle) C3069ab.m18224a(parcel, Bundle.CREATOR), parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 2:
                int p_ = mo17246p_();
                parcel2.writeNoException();
                parcel2.writeInt(p_);
                return true;
            default:
                return false;
        }
    }
}
