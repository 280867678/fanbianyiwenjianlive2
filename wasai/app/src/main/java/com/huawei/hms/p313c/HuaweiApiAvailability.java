package com.huawei.hms.p313c;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.hms.c.e */
/* loaded from: classes.dex */
public abstract class HuaweiApiAvailability {

    /* renamed from: a */
    public static int f15411a = 30000100;

    /* renamed from: b */
    private static final Map<String, Integer> f15412b = new HashMap();

    /* renamed from: a */
    public abstract int mo9199a(Context context);

    /* renamed from: a */
    public abstract int mo9198a(Context context, int i);

    /* renamed from: a */
    public abstract PendingIntent mo9201a(Activity activity, int i);

    /* renamed from: a */
    public static Map<String, Integer> m9254a() {
        return f15412b;
    }

    static {
        f15412b.put("HuaweiID.API", 30000000);
        f15412b.put("HuaweiSns.API", 20503000);
        f15412b.put("HuaweiPay.API", 20503000);
        f15412b.put("HuaweiPush.API", 20503000);
        f15412b.put("HuaweiGame.API", 20503000);
        f15412b.put("HuaweiOpenDevice.API", 20601000);
        f15412b.put("HuaweiIap.API", 20700300);
        f15412b.put("HuaweiPPSkit.API", 20700300);
    }

    /* renamed from: b */
    public static HuaweiApiAvailability m9252b() {
        return HuaweiApiAvailabilityImpl.m9196d();
    }

    /* renamed from: c */
    public static int m9251c() {
        return f15411a;
    }

    /* renamed from: a */
    public static void m9253a(int i) {
        f15411a = i;
    }
}
