package com.blankj.utilcode.util;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

/* renamed from: com.blankj.utilcode.util.af */
/* loaded from: classes.dex */
public class NotificationUtils {
    private NotificationUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m27096a(Context context, int i, Intent intent, int i2, String str, String str2) {
        ((NotificationManager) context.getSystemService("notification")).notify(i, new NotificationCompat.C0350c(context).m36404a(PendingIntent.getActivity(Utils.m27424a(), 0, intent, 134217728)).m36394a((CharSequence) str).m36379b((CharSequence) str2).m36412a(i2).m36355f(true).m36376c());
    }

    /* renamed from: a */
    public static void m27095a(Context context, int i, String str, Intent intent, int i2, String str2, String str3) {
        ((NotificationManager) context.getSystemService("notification")).notify(i, new NotificationCompat.C0350c(context).m36404a(intent != null ? PendingIntent.getActivity(Utils.m27424a(), 0, intent, 134217728) : null).m36394a((CharSequence) str2).m36379b((CharSequence) str3).m36412a(i2).m36372c(str).m36355f(true).m36376c());
    }

    /* renamed from: a */
    public static void m27097a(int i, String str, String str2) {
        ((NotificationManager) Utils.m27424a().getSystemService("notification")).notify(0, new NotificationCompat.C0350c(Utils.m27424a()).m36394a((CharSequence) str).m36379b((CharSequence) str2).m36412a(i).m36355f(true).m36376c());
    }

    /* renamed from: a */
    public static void m27094a(@Nullable String str, int i) {
        NotificationManagerCompat.m36099a(Utils.m27424a()).m36096a(str, i);
    }

    /* renamed from: a */
    public static void m27098a(int i) {
        NotificationManagerCompat.m36099a(Utils.m27424a()).m36104a(i);
    }

    /* renamed from: a */
    public static void m27099a() {
        NotificationManagerCompat.m36099a(Utils.m27424a()).m36105a();
    }
}
