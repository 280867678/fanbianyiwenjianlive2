package com.google.android.gms.internal.p196a;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.a.f */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3028f extends BinderC3024b implements AbstractC3027e {
    /* renamed from: a */
    public static AbstractC3027e m18270a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return queryLocalInterface instanceof AbstractC3027e ? (AbstractC3027e) queryLocalInterface : new C3029g(iBinder);
    }
}
