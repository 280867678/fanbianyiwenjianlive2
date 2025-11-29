package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import c.c.a.a.d.b.a;
import c.c.a.a.d.b.c;
import com.google.android.gms.dynamic.d;

/* loaded from: classes.dex */
public final class l extends a implements k {
    /* JADX INFO: Access modifiers changed from: package-private */
    public l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    @Override // com.google.android.gms.dynamite.k
    public final d a(d dVar, String str, int i, d dVar2) throws RemoteException {
        Parcel zza = zza();
        c.a(zza, dVar);
        zza.writeString(str);
        zza.writeInt(i);
        c.a(zza, dVar2);
        Parcel a2 = a(2, zza);
        d a3 = d.a.a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }

    @Override // com.google.android.gms.dynamite.k
    public final d b(d dVar, String str, int i, d dVar2) throws RemoteException {
        Parcel zza = zza();
        c.a(zza, dVar);
        zza.writeString(str);
        zza.writeInt(i);
        c.a(zza, dVar2);
        Parcel a2 = a(3, zza);
        d a3 = d.a.a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }
}
