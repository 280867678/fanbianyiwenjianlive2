package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* renamed from: com.kuaishou.weapon.p0.ʻᵔ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0083 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1523(Context context) {
        try {
            int intExtra = m1526(context).getIntExtra("plugged", -1);
            return intExtra != 1 ? intExtra != 2 ? intExtra != 4 ? "" : "Wireless charger" : "USB charger" : "AC charger";
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static int m1524(Context context) {
        int i = -1;
        try {
            int intExtra = m1526(context).getIntExtra("health", -1);
            i = 3;
            if (intExtra != 2) {
                if (intExtra == 3) {
                    return 4;
                }
                if (intExtra == 4) {
                    return 2;
                }
                if (intExtra == 5) {
                    return 5;
                }
                return intExtra != 7 ? 6 : 1;
            }
        } catch (Throwable unused) {
        }
        return i;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static String m1525(Context context) {
        int i;
        try {
            Intent m1526 = m1526(context);
            if (m1526 != null) {
                i = (int) ((m1526.getIntExtra("level", -1) / m1526.getIntExtra("scale", -1)) * 100.0f);
            } else {
                i = 0;
            }
            return i + "%";
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public static Intent m1526(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }
}
