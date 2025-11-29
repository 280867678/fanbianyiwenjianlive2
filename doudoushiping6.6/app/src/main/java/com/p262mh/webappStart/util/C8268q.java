package com.p262mh.webappStart.util;

import android.content.Context;
import android.os.Vibrator;

/* renamed from: com.mh.webappStart.util.q */
/* loaded from: classes4.dex */
public class C8268q {
    /* renamed from: a */
    public static boolean m43301a(Context context, long j) {
        ((Vibrator) context.getSystemService("vibrator")).vibrate(new long[]{0, j}, -1);
        return true;
    }
}
