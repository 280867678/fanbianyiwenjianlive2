package cn.jiguang.p086as;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.as.a */
/* loaded from: classes.dex */
public class C0973a {
    /* renamed from: a */
    public static void m20670a(Context context, int i) {
        boolean z;
        boolean z2;
        if (C1199a.m19304a().m19303a(1800)) {
            String h = C1229b.m19170h(context);
            boolean a = new C0973a().m20671a(context);
            boolean z3 = true;
            if (!TextUtils.isEmpty(h)) {
                if (TextUtils.equals("ON", h)) {
                    z2 = false;
                    z = true;
                } else {
                    z2 = !TextUtils.equals("OFF", h);
                    z = false;
                }
                if (z2) {
                    C0972a.m20678b("JNotificationState", "notification state do not changed");
                    z3 = z2;
                } else if (z == a) {
                    z3 = false;
                }
            }
            C0972a.m20678b("JNotificationState", "lastCacheNotificationState:" + h + ",currentNotificationSate:" + a + ",isNeedReport:" + z3 + ",triggerScene:" + i);
            if (z3) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("notification_state", a);
                    if (C1199a.m19304a().m19303a(1801)) {
                        jSONObject.put("imei", C1232d.m19097e(context, C1232d.m19097e(context, "")));
                    }
                    if (C1199a.m19304a().m19303a(1802)) {
                        jSONObject.put("device_id", C1232d.m19090g(context));
                    }
                    jSONObject.put("trigger_scene", i);
                    C1232d.m19122a(context, jSONObject, "android_notification_state");
                    C1232d.m19127a(context, (Object) jSONObject);
                    C1229b.m19143u(context, a ? "ON" : "OFF");
                } catch (Throwable th) {
                    C0972a.m20675e("JNotificationState", "report notification state failed, error:" + th.getMessage());
                }
            } else {
                C0972a.m20678b("JNotificationState", "do not need report notification state");
            }
        }
    }

    /* renamed from: a */
    private boolean m20671a(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? m20669b(context) : m20668c(context);
    }

    @TargetApi(24)
    /* renamed from: b */
    private boolean m20669b(Context context) {
        try {
            return ((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled();
        } catch (Throwable th) {
            C0972a.m20675e("JNotificationState", "invoke areNotificationsEnabled method failed, error:" + th.getMessage());
            return true;
        }
    }

    /* renamed from: c */
    private boolean m20668c(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i = applicationInfo.uid;
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) context.getSystemService("appops"), Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        } catch (Throwable th) {
            C0972a.m20675e("JNotificationState", "getNotificationStateCommon failed, other error:" + th.getMessage());
            return true;
        }
    }
}
