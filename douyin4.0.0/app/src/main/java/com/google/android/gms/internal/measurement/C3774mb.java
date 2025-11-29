package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mb */
/* loaded from: classes.dex */
public final class C3774mb extends C3430a implements AbstractC3771lz {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3774mb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3771lz
    /* renamed from: a */
    public final void mo19894a(Bundle bundle) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, bundle);
        m20812b(1, a);
    }
}
