package com.google.android.ads.z__;

import java.util.Calendar;

/* renamed from: com.google.android.ads.z__.ac */
/* loaded from: classes8.dex */
public class C1049ac {
    /* renamed from: a */
    public static Long m1019a() {
        Calendar calendar = Calendar.getInstance();
        return Long.valueOf(Long.valueOf((calendar.get(16) + calendar.get(15)) / 60000).longValue() + 1440);
    }
}
