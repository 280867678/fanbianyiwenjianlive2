package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.zzk;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public final class zzo extends zza implements zzm {
    public zzo(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzm
    /* renamed from: a */
    public final boolean mo24779a(zzk zzkVar, IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel b = m24637b();
        zzc.m24632a(b, zzkVar);
        zzc.m24634a(b, iObjectWrapper);
        Parcel a = m24638a(5, b);
        boolean a2 = zzc.m24635a(a);
        a.recycle();
        return a2;
    }
}
