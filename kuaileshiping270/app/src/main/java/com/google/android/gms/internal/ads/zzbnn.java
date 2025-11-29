package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class zzbnn {
    public static final AtomicReference<zzbnl> zzb = new AtomicReference<>();
    public static final AtomicReference<zzbnm> zzc = new AtomicReference<>();
    public static final AtomicBoolean zza = new AtomicBoolean();

    public static zzbnl zza() {
        return zzb.get();
    }

    public static zzbnm zzb() {
        return zzc.get();
    }

    public static void zzc(zzbnl zzbnlVar) {
        zzb.set(zzbnlVar);
    }
}
