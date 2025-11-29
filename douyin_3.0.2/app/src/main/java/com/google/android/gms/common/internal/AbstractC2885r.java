package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.p197b.BinderC3031b;
import com.google.android.gms.internal.p197b.C3032c;

/* renamed from: com.google.android.gms.common.internal.r */
/* loaded from: classes.dex */
public interface AbstractC2885r extends IInterface {
    /* renamed from: a */
    void mo18833a(int i, Bundle bundle) throws RemoteException;

    /* renamed from: a */
    void mo18832a(int i, IBinder iBinder, Bundle bundle) throws RemoteException;

    /* renamed from: a */
    void mo18831a(int i, IBinder iBinder, zzb zzbVar) throws RemoteException;

    /* renamed from: com.google.android.gms.common.internal.r$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2886a extends BinderC3031b implements AbstractC2885r {
        public AbstractBinderC2886a() {
            super("com.google.android.gms.common.internal.IGmsCallbacks");
        }

        @Override // com.google.android.gms.internal.p197b.BinderC3031b
        /* renamed from: a */
        protected final boolean mo18262a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    mo18832a(parcel.readInt(), parcel.readStrongBinder(), (Bundle) C3032c.m18259a(parcel, Bundle.CREATOR));
                    break;
                case 2:
                    mo18833a(parcel.readInt(), (Bundle) C3032c.m18259a(parcel, Bundle.CREATOR));
                    break;
                case 3:
                    mo18831a(parcel.readInt(), parcel.readStrongBinder(), (zzb) C3032c.m18259a(parcel, zzb.CREATOR));
                    break;
                default:
                    return false;
            }
            parcel2.writeNoException();
            return true;
        }
    }
}
