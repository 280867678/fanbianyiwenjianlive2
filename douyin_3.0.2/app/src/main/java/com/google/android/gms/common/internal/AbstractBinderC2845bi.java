package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.p197b.BinderC3031b;

/* renamed from: com.google.android.gms.common.internal.bi */
/* loaded from: classes.dex */
public abstract class AbstractBinderC2845bi extends BinderC3031b implements AbstractC2844bh {
    /* renamed from: a */
    public static AbstractC2844bh m19004a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        if (queryLocalInterface instanceof AbstractC2844bh) {
            return (AbstractC2844bh) queryLocalInterface;
        }
        return new C2846bj(iBinder);
    }
}
