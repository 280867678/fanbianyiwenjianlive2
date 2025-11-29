package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.mb */
/* loaded from: classes.dex */
public final class C3411mb extends C3067a implements AbstractC3408lz {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3411mb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3408lz
    /* renamed from: a */
    public final void mo17309a(Bundle bundle) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, bundle);
        m18227b(1, a);
    }
}
