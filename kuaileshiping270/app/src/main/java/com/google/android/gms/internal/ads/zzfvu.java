package com.google.android.gms.internal.ads;

import java.util.Set;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzfvu extends zzfvr {
    public zzfvu() {
        super(null);
    }

    public /* synthetic */ zzfvu(zzfvt zzfvtVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzfvr
    public final int zza(zzfvv<?> zzfvvVar) {
        int i;
        int i2;
        synchronized (zzfvvVar) {
            i = zzfvvVar.remaining;
            i2 = i - 1;
            zzfvvVar.remaining = i2;
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzfvr
    public final void zzb(zzfvv<?> zzfvvVar, @CheckForNull Set<Throwable> set, Set<Throwable> set2) {
        Set set3;
        synchronized (zzfvvVar) {
            set3 = zzfvvVar.seenExceptions;
            if (set3 == null) {
                zzfvvVar.seenExceptions = set2;
            }
        }
    }
}
