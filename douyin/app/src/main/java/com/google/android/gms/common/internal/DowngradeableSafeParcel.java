package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    private static final Object p0 = new Object();
    private static ClassLoader q0;
    private static Integer r0;
    private boolean o0 = false;

    @KeepForSdk
    protected static Integer Y() {
        synchronized (p0) {
        }
        return null;
    }

    private static ClassLoader Z() {
        synchronized (p0) {
        }
        return null;
    }

    @KeepForSdk
    protected static boolean e(String str) {
        Z();
        return true;
    }

    @KeepForSdk
    protected boolean X() {
        return this.o0;
    }

    @KeepForSdk
    public void c(boolean z) {
        this.o0 = z;
    }

    @KeepForSdk
    protected abstract boolean j(int i);
}
