package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mg */
/* loaded from: classes.dex */
public final class C3779mg extends C3430a implements AbstractC3777me {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3779mg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3777me
    /* renamed from: a */
    public final void mo19832a(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20808a(a, bundle);
        a.writeLong(j);
        m20812b(1, a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3777me
    /* renamed from: o_ */
    public final int mo19831o_() throws RemoteException {
        Parcel a = m20813a(2, m20814a());
        int readInt = a.readInt();
        a.recycle();
        return readInt;
    }
}
