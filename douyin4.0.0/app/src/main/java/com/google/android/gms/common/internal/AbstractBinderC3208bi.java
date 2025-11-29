package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.p217b.BinderC3394b;

/* renamed from: com.google.android.gms.common.internal.bi */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3208bi extends BinderC3394b implements AbstractC3207bh {
    /* renamed from: a */
    public static AbstractC3207bh m21589a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        if (queryLocalInterface instanceof AbstractC3207bh) {
            return (AbstractC3207bh) queryLocalInterface;
        }
        return new C3209bj(iBinder);
    }
}
