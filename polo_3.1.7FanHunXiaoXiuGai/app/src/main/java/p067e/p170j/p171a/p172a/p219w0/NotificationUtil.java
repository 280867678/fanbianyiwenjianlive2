package p067e.p170j.p171a.p172a.p219w0;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.support.annotation.StringRes;

@SuppressLint({"InlinedApi"})
/* renamed from: e.j.a.a.w0.t */
/* loaded from: classes.dex */
public final class NotificationUtil {
    /* renamed from: a */
    public static void m6150a(Context context, String str, @StringRes int i, int i2) {
        if (C4643i0.f16423a >= 26) {
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(new NotificationChannel(str, context.getString(i), i2));
        }
    }
}
