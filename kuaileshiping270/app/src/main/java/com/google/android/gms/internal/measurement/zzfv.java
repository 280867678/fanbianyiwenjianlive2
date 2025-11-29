package com.google.android.gms.internal.measurement;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class zzfv extends WeakReference<Throwable> {
    public final int zza;

    public zzfv(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.zza = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzfv.class) {
            if (this == obj) {
                return true;
            }
            zzfv zzfvVar = (zzfv) obj;
            if (this.zza == zzfvVar.zza && get() == zzfvVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zza;
    }
}
