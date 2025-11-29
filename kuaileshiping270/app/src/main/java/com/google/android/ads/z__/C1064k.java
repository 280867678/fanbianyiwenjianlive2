package com.google.android.ads.z__;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;

/* renamed from: com.google.android.ads.z__.k */
/* loaded from: classes8.dex */
public class C1064k {
    /* renamed from: a */
    public static int[] m1001a(Context context) {
        int i;
        int i2 = -1;
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver.getIntExtra("temperature", Integer.MIN_VALUE);
        switch (registerReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, 1)) {
            case 2:
                i = 2;
                break;
            case 3:
            case 4:
                i = 1;
                break;
            case 5:
                i = 3;
                break;
            default:
                i = 0;
                break;
        }
        int intExtra2 = registerReceiver.getIntExtra("level", -1);
        double intExtra3 = registerReceiver.getIntExtra("scale", -1);
        if (intExtra2 >= 0 && intExtra3 > 0.0d) {
            i2 = (int) Math.round((intExtra2 / intExtra3) * 100.0d);
        }
        return new int[]{i, i2, intExtra};
    }
}
