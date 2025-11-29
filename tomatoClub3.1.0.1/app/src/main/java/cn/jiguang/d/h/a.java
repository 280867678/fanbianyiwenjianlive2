package cn.jiguang.d.h;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.v4.app.NotificationCompat;

/* loaded from: classes.dex */
public final class a {
    public static b a(Context context) {
        b bVar = new b();
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                bVar.a = registerReceiver.getIntExtra("level", -1);
                bVar.b = registerReceiver.getIntExtra("scale", -1);
                int intExtra = registerReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
                if (intExtra != 1) {
                    int i = 2;
                    if (intExtra != 2) {
                        i = 3;
                        if (intExtra == 3 || intExtra == 4) {
                            bVar.c = 1;
                        } else if (intExtra != 5) {
                        }
                    }
                    bVar.c = i;
                } else {
                    bVar.c = 0;
                }
                bVar.d = registerReceiver.getIntExtra("voltage", -1);
                bVar.e = registerReceiver.getIntExtra("temperature", -1);
            }
            return bVar;
        } catch (Throwable unused) {
            return null;
        }
    }
}
