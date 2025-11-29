package com.google.android.ads.z__;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;

/* renamed from: com.google.android.ads.z__.z */
/* loaded from: classes8.dex */
public class C1079z {
    /* renamed from: a */
    public static long m977a(Context context, boolean z) {
        long j = 0;
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (!((PowerManager) context.getSystemService("power")).isScreenOn()) {
            j = 0 | 2;
        }
        long j2 = (keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode()) ? j : 1 | j;
        return !z ? j2 | 4 : j2;
    }
}
