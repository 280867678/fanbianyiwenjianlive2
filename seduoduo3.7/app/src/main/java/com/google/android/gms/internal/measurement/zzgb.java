package com.google.android.gms.internal.measurement;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgb extends WeakReference<Throwable> {

    /* renamed from: a */
    public final int f20501a;

    public zzgb(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        if (th != null) {
            this.f20501a = System.identityHashCode(th);
            return;
        }
        throw new NullPointerException("The referent cannot be null");
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzgb.class) {
            if (this == obj) {
                return true;
            }
            zzgb zzgbVar = (zzgb) obj;
            if (this.f20501a == zzgbVar.f20501a && get() == zzgbVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f20501a;
    }
}
