package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mg */
/* loaded from: classes.dex */
public final class C3416mg extends C3067a implements AbstractC3414me {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3416mg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3414me
    /* renamed from: a */
    public final void mo17247a(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18223a(a, bundle);
        a.writeLong(j);
        m18227b(1, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3414me
    /* renamed from: p_ */
    public final int mo17246p_() throws RemoteException {
        Parcel a = m18228a(2, m18229a());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }
}
