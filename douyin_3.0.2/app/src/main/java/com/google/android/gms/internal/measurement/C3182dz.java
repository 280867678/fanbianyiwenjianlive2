package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dz */
/* loaded from: classes.dex */
public final class C3182dz extends C3067a implements AbstractC3128ca {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3182dz(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3128ca
    /* renamed from: a */
    public final Bundle mo18003a(Bundle bundle) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, bundle);
        Parcel a2 = m18228a(1, a);
        Bundle bundle2 = (Bundle) C3069ab.m18224a(a2, Bundle.CREATOR);
        a2.recycle();
        return bundle2;
    }
}
