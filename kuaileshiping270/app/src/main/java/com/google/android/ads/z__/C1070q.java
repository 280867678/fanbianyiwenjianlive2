package com.google.android.ads.z__;

import android.net.NetworkCapabilities;

/* renamed from: com.google.android.ads.z__.q */
/* loaded from: classes8.dex */
public class C1070q {
    /* renamed from: a */
    public static long m986a(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(4)) {
                return 2L;
            }
            if (networkCapabilities.hasTransport(1)) {
                return 1L;
            }
            if (networkCapabilities.hasTransport(0)) {
                return 0L;
            }
        }
        return -1L;
    }
}
