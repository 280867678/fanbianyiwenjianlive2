package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import c.c.a.a.d.b.a;
import c.c.a.a.d.b.c;

/* loaded from: classes.dex */
public final class i1 extends a implements r {
    /* JADX INFO: Access modifiers changed from: package-private */
    public i1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.common.internal.r
    public final void a(int i, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel zza = zza();
        zza.writeInt(i);
        zza.writeStrongBinder(iBinder);
        c.a(zza, bundle);
        b(1, zza);
    }

    @Override // com.google.android.gms.common.internal.r
    public final void a(int i, Bundle bundle) throws RemoteException {
        Parcel zza = zza();
        zza.writeInt(i);
        c.a(zza, bundle);
        b(2, zza);
    }

    @Override // com.google.android.gms.common.internal.r
    public final void a(int i, IBinder iBinder, zzb zzbVar) throws RemoteException {
        Parcel zza = zza();
        zza.writeInt(i);
        zza.writeStrongBinder(iBinder);
        c.a(zza, zzbVar);
        b(3, zza);
    }
}
