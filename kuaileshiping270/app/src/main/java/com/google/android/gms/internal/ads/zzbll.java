package com.google.android.gms.internal.ads;

import android.os.StrictMode;

/* loaded from: classes6.dex */
public final class zzbll {
    public static <T> T zza(zzfqs<T> zzfqsVar) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            return zzfqsVar.zza();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}
