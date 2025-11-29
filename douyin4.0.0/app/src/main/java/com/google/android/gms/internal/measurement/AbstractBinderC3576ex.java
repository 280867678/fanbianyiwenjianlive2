package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ex */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3576ex extends BinderC3464ba implements AbstractC3491ca {
    /* renamed from: a */
    public static AbstractC3491ca m20517a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        if (queryLocalInterface instanceof AbstractC3491ca) {
            return (AbstractC3491ca) queryLocalInterface;
        }
        return new C3545dz(iBinder);
    }
}
