package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import c.c.a.a.d.b.a;
import c.c.a.a.d.b.c;
import com.google.android.gms.common.zzk;
import com.google.android.gms.dynamic.d;

/* loaded from: classes.dex */
public final class l1 extends a implements j1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public l1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.j1
    public final boolean a(zzk zzkVar, d dVar) throws RemoteException {
        Parcel zza = zza();
        c.a(zza, zzkVar);
        c.a(zza, dVar);
        Parcel a2 = a(5, zza);
        boolean a3 = c.a(a2);
        a2.recycle();
        return a3;
    }
}
