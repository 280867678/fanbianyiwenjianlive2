package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ex */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3213ex extends BinderC3101ba implements AbstractC3128ca {
    /* renamed from: a */
    public static AbstractC3128ca m17932a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        if (queryLocalInterface instanceof AbstractC3128ca) {
            return (AbstractC3128ca) queryLocalInterface;
        }
        return new C3182dz(iBinder);
    }
}
