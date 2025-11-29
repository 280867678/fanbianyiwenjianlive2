package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public interface IGmsCallbacks extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class zza extends zzb implements IGmsCallbacks {
        public zza() {
            super("com.google.android.gms.common.internal.IGmsCallbacks");
        }

        @Override // com.google.android.gms.internal.common.zzb
        /* renamed from: a */
        public final boolean mo24636a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                mo24867a(parcel.readInt(), parcel.readStrongBinder(), (Bundle) zzc.m24633a(parcel, Bundle.CREATOR));
            } else if (i == 2) {
                mo24868a(parcel.readInt(), (Bundle) zzc.m24633a(parcel, Bundle.CREATOR));
            } else if (i != 3) {
                return false;
            } else {
                mo24866a(parcel.readInt(), parcel.readStrongBinder(), (zzb) zzc.m24633a(parcel, zzb.CREATOR));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo24868a(int i, Bundle bundle) throws RemoteException;

    /* renamed from: a */
    void mo24867a(int i, IBinder iBinder, Bundle bundle) throws RemoteException;

    /* renamed from: a */
    void mo24866a(int i, IBinder iBinder, zzb zzbVar) throws RemoteException;
}
