package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* loaded from: classes.dex */
public final class zzk extends zza implements zzi {
    public zzk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.zzi
    /* renamed from: l */
    public final IObjectWrapper mo24707l() throws RemoteException {
        Parcel a = m24638a(1, m24637b());
        IObjectWrapper a2 = IObjectWrapper.Stub.m24694a(a.readStrongBinder());
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.common.internal.zzi
    /* renamed from: m */
    public final int mo24706m() throws RemoteException {
        Parcel a = m24638a(2, m24637b());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }
}
