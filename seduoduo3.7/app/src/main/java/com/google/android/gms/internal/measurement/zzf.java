package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzf extends zza implements zzd {
    public zzf(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.zzd
    /* renamed from: a */
    public final Bundle mo23843a(Bundle bundle) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, bundle);
        Parcel a = m24628a(1, t);
        Bundle bundle2 = (Bundle) zzb.m24575a(a, Bundle.CREATOR);
        a.recycle();
        return bundle2;
    }
}
