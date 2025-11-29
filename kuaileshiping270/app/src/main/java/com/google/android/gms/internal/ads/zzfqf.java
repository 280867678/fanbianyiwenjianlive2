package com.google.android.gms.internal.ads;

import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzfqf {
    public static final Logger zza = Logger.getLogger(zzfqf.class.getName());
    public static final zzfqe zzb = new zzfqe(null);

    public static String zza(@CheckForNull String str) {
        return str == null ? "" : str;
    }

    public static boolean zzb(@CheckForNull String str) {
        return str == null || str.isEmpty();
    }
}
