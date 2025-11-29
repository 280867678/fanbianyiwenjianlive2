package com.google.android.gms.internal.ads;

import java.util.HashSet;

/* loaded from: classes6.dex */
public final class zzt {
    public static final HashSet<String> zza = new HashSet<>();
    public static final String zzb = "goog.exo.core";

    public static synchronized String zza() {
        String str;
        synchronized (zzt.class) {
            str = zzb;
        }
        return str;
    }
}
