package com.google.android.gms.internal.measurement;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class i2 extends WeakReference<Throwable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f6237a;

    public i2(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        if (th != null) {
            this.f6237a = System.identityHashCode(th);
            return;
        }
        throw new NullPointerException("The referent cannot be null");
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == i2.class) {
            if (this == obj) {
                return true;
            }
            i2 i2Var = (i2) obj;
            if (this.f6237a == i2Var.f6237a && get() == i2Var.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6237a;
    }
}
