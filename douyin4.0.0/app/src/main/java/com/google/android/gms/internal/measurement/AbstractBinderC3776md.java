package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.md */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3776md extends BinderC3464ba implements AbstractC3777me {
    public AbstractBinderC3776md() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC3464ba
    /* renamed from: a */
    protected final boolean mo19066a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                mo19832a(parcel.readString(), parcel.readString(), (Bundle) C3432ab.m20809a(parcel, Bundle.CREATOR), parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 2:
                int o_ = mo19831o_();
                parcel2.writeNoException();
                parcel2.writeInt(o_);
                return true;
            default:
                return false;
        }
    }
}
