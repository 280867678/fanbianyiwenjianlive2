package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class zzg extends zza implements zze {
    public zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.zze
    /* renamed from: c */
    public final boolean mo24639c(boolean z) throws RemoteException {
        Parcel t = m24643t();
        zzc.m24641a(t, true);
        Parcel a = m24644a(2, t);
        boolean a2 = zzc.m24642a(a);
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zze
    public final String getId() throws RemoteException {
        Parcel a = m24644a(1, m24643t());
        String readString = a.readString();
        a.recycle();
        return readString;
    }
}
