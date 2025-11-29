package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z3 extends a implements a2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public z3(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.a2
    public final Bundle b(Bundle bundle) throws RemoteException {
        Parcel v = v();
        b0.a(v, bundle);
        Parcel a2 = a(1, v);
        Bundle bundle2 = (Bundle) b0.a(a2, Bundle.CREATOR);
        a2.recycle();
        return bundle2;
    }
}
