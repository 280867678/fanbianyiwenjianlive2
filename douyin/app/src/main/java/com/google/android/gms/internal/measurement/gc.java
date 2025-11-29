package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class gc extends a implements ec {
    /* JADX INFO: Access modifiers changed from: package-private */
    public gc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final void a(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, bundle);
        v.writeLong(j);
        b(1, v);
    }

    @Override // com.google.android.gms.internal.measurement.ec
    public final int zza() throws RemoteException {
        Parcel a2 = a(2, v());
        int readInt = a2.readInt();
        a2.recycle();
        return readInt;
    }
}
