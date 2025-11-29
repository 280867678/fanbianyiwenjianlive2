package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dz */
/* loaded from: classes.dex */
public final class C3545dz extends C3430a implements AbstractC3491ca {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3545dz(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3491ca
    /* renamed from: a */
    public final Bundle mo20588a(Bundle bundle) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, bundle);
        Parcel a2 = m20813a(1, a);
        Bundle bundle2 = (Bundle) C3432ab.m20809a(a2, Bundle.CREATOR);
        a2.recycle();
        return bundle2;
    }
}
