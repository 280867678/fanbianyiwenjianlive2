package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import c.c.a.a.d.b.b;

/* loaded from: classes.dex */
public abstract class k1 extends b implements j1 {
    public static j1 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        if (queryLocalInterface instanceof j1) {
            return (j1) queryLocalInterface;
        }
        return new l1(iBinder);
    }
}
