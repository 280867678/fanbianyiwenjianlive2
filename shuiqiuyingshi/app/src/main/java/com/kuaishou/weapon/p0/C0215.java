package com.kuaishou.weapon.p0;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.NotificationCompat;

/* renamed from: com.kuaishou.weapon.p0.ᵢᵢ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0215 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final long f623 = 3600000;

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final long f624 = 60000;

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m2269(Context context, String str, int i, long j, String str2) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent(str);
            intent.setData(Uri.parse(str2));
            intent.setPackage(context.getPackageName());
            int i2 = 134217728;
            if (context.getApplicationInfo().targetSdkVersion >= 31) {
                i2 = 201326592;
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent, i2);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable unused) {
            }
            alarmManager.set(0, System.currentTimeMillis() + j, broadcast);
        } catch (Throwable unused2) {
        }
    }
}
