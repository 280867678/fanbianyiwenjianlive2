package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import c.c.a.a.d.b.a;
import com.google.android.gms.dynamic.d;

/* loaded from: classes.dex */
public final class h1 extends a implements f1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public h1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.f1
    public final int c() throws RemoteException {
        Parcel a2 = a(2, zza());
        int readInt = a2.readInt();
        a2.recycle();
        return readInt;
    }

    @Override // com.google.android.gms.common.internal.f1
    public final d zzb() throws RemoteException {
        Parcel a2 = a(1, zza());
        d a3 = d.a.a(a2.readStrongBinder());
        a2.recycle();
        return a3;
    }
}
