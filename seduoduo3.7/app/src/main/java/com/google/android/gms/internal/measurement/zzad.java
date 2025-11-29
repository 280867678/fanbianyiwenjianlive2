package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzad extends zza implements zzab {
    public zzad(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzab
    /* renamed from: a */
    public final void mo24579a(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        zzb.m24574a(t, bundle);
        t.writeLong(j);
        m24627b(1, t);
    }

    @Override // com.google.android.gms.internal.measurement.zzab
    /* renamed from: b */
    public final int mo24578b() throws RemoteException {
        Parcel a = m24628a(2, m24626t());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }
}
