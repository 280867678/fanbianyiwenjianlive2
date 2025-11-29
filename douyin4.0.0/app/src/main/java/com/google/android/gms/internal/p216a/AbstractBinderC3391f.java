package com.google.android.gms.internal.p216a;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: com.google.android.gms.internal.a.f */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3391f extends BinderC3387b implements AbstractC3390e {
    /* renamed from: a */
    public static AbstractC3390e m20855a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return queryLocalInterface instanceof AbstractC3390e ? (AbstractC3390e) queryLocalInterface : new C3392g(iBinder);
    }
}
