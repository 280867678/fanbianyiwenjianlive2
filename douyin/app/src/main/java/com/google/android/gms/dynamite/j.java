package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import c.c.a.a.d.b.a;
import c.c.a.a.d.b.c;
import com.google.android.gms.dynamic.d;

/* loaded from: classes.dex */
public final class j extends a implements i {
    /* JADX INFO: Access modifiers changed from: package-private */
    public j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // com.google.android.gms.dynamite.i
    public final d a(d dVar, String str, int i) throws RemoteException {
        Parcel zza = zza();
        c.a(zza, dVar);
        zza.writeString(str);
        zza.writeInt(i);
        Parcel a2 = a(2, zza);
        d a3 = d.a.a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }

    @Override // com.google.android.gms.dynamite.i
    public final int b(d dVar, String str, boolean z) throws RemoteException {
        Parcel zza = zza();
        c.a(zza, dVar);
        zza.writeString(str);
        c.a(zza, z);
        Parcel a2 = a(3, zza);
        int readInt = a2.readInt();
        a2.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.i
    public final int u() throws RemoteException {
        Parcel a2 = a(6, zza());
        int readInt = a2.readInt();
        a2.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.i
    public final int a(d dVar, String str, boolean z) throws RemoteException {
        Parcel zza = zza();
        c.a(zza, dVar);
        zza.writeString(str);
        c.a(zza, z);
        Parcel a2 = a(5, zza);
        int readInt = a2.readInt();
        a2.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.dynamite.i
    public final d b(d dVar, String str, int i) throws RemoteException {
        Parcel zza = zza();
        c.a(zza, dVar);
        zza.writeString(str);
        zza.writeInt(i);
        Parcel a2 = a(4, zza);
        d a3 = d.a.a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }
}
