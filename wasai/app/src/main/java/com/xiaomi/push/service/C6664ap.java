package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6340bh;
import com.xiaomi.push.C6501g;

/* renamed from: com.xiaomi.push.service.ap */
/* loaded from: classes2.dex */
public class C6664ap {

    /* renamed from: a */
    private static final String[] f25877a = {"com.mi.globalbrowser", "com.android.browser"};

    /* renamed from: a */
    private static String f25876a = null;

    /* renamed from: a */
    public static int m685a(ContentResolver contentResolver) {
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                return Settings.Global.getInt(contentResolver, "user_aggregate", 0);
            } catch (Exception e) {
                AbstractC6188c.m3173a("get user aggregate failed, " + e);
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m682a(Context context, String str) {
        return C6501g.m1801b(context, str);
    }

    /* renamed from: a */
    public static String m687a(Notification notification) {
        Object a;
        String str = null;
        try {
            if (Build.VERSION.SDK_INT >= 19 && notification.extras != null) {
                str = notification.extras.getString("target_package");
            }
            if (TextUtils.isEmpty(str) && (a = C6340bh.m2551a(notification, "extraNotification")) != null) {
                return (String) C6340bh.m2549a(a, "getTargetPkg", new Object[0]);
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m686a(Notification notification, String str) {
        try {
            if (Build.VERSION.SDK_INT >= 19 && notification.extras != null) {
                notification.extras.putString("target_package", str);
            }
            Object a = C6340bh.m2551a(notification, "extraNotification");
            if (a != null) {
                C6340bh.m2549a(a, "setTargetPkg", str);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m683a(Context context, Intent intent) {
        String str;
        int i = -1;
        while (true) {
            str = i < 0 ? f25876a : f25877a[i];
            if (!TextUtils.isEmpty(str)) {
                intent.setPackage(str);
                try {
                    if (context.getPackageManager().resolveActivity(intent, 65536) != null) {
                        break;
                    }
                } catch (Exception e) {
                    AbstractC6188c.m3173a("not found xm browser:" + e);
                }
            }
            i++;
            if (i >= f25877a.length) {
                str = null;
                break;
            }
        }
        intent.setPackage(str);
        f25876a = str;
    }

    /* renamed from: a */
    public static boolean m688a(Notification.Builder builder, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setGroupAlertBehavior(z ? 2 : 1);
            return true;
        }
        AbstractC6188c.m3168b("not support setGroupAlertBehavior");
        return false;
    }

    /* renamed from: a */
    public static boolean m684a(ContentResolver contentResolver) {
        int a = m685a(contentResolver);
        return a == 1 || a == 2;
    }
}
