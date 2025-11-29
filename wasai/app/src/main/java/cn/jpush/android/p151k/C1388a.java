package cn.jpush.android.p151k;

import android.content.Context;
import cn.jpush.android.cache.C1351Sp;
import cn.jpush.android.cache.Key;
import cn.jpush.android.helper.C1374c;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.p166y.C1526c;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.k.a */
/* loaded from: classes.dex */
public class C1388a {
    /* renamed from: a */
    public static void m18306a(Context context) {
        Logger.m18398d("JAnalytics", "sendClickNotificationMessage");
        m18305a(context, 2025, "Click the notification bar message");
    }

    /* renamed from: a */
    public static void m18305a(Context context, int i, String str) {
        m18304a(context, i, str, null);
    }

    /* renamed from: a */
    public static void m18304a(Context context, int i, String str, JSONObject jSONObject) {
        try {
            C1374c.m18379a(context, i, str, jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m18303b(Context context) {
        m18305a(context, 2026, "Clear the notification bar message");
    }

    /* renamed from: c */
    public static void m18302c(Context context) {
        String str;
        int i;
        Logger.m18398d("JAnalytics", "sendNotificationPermissions");
        int d = C1526c.m17560d(context);
        if (d == ((Integer) C1351Sp.get(context, Key.IsNotificationEnabledLastTime())).intValue()) {
            Logger.m18398d("JAnalytics", "sendNotificationPermissions enabled == integer : " + d);
            return;
        }
        Key<Integer> IsNotificationEnabledLastTime = Key.IsNotificationEnabledLastTime();
        IsNotificationEnabledLastTime.set(Integer.valueOf(d));
        C1351Sp.set(context, IsNotificationEnabledLastTime);
        if (1 == d) {
            i = 2027;
            str = "Enable notification permissions";
        } else {
            i = 2028;
            str = "Turn off notification permissions";
        }
        m18305a(context, i, str);
    }

    /* renamed from: d */
    public static void m18301d(Context context) {
        m18305a(context, 2029, "App Browsing Page");
    }
}
