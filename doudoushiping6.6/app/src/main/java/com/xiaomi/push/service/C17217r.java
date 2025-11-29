package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16793an;
import com.xiaomi.push.C16978g;

/* renamed from: com.xiaomi.push.service.r */
/* loaded from: classes3.dex */
public class C17217r {

    /* renamed from: a */
    private static final String[] f54797a = {"com.mi.globalbrowser", "com.android.browser"};

    /* renamed from: b */
    private static String f54798b = null;

    /* renamed from: a */
    public static int m19110a(ContentResolver contentResolver) {
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                return Settings.Global.getInt(contentResolver, "user_aggregate", 0);
            } catch (Exception e) {
                AbstractC16662c.m22023a("get user aggregate failed, " + e);
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m19108a(Context context, String str) {
        return C16978g.m20447g(context, str);
    }

    /* renamed from: a */
    public static String m19112a(Notification notification) {
        Object a;
        String str = null;
        try {
            if (Build.VERSION.SDK_INT >= 19 && notification.extras != null) {
                str = notification.extras.getString("target_package");
            }
            if (TextUtils.isEmpty(str) && (a = C16793an.m21384a(notification, "extraNotification")) != null) {
                return (String) C16793an.m21382a(a, "getTargetPkg", new Object[0]);
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m19111a(Notification notification, String str) {
        try {
            if (Build.VERSION.SDK_INT >= 19 && notification.extras != null) {
                notification.extras.putString("target_package", str);
            }
            Object a = C16793an.m21384a(notification, "extraNotification");
            if (a != null) {
                C16793an.m21382a(a, "setTargetPkg", str);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m19109a(Context context, Intent intent) {
        String str;
        int i = -1;
        while (true) {
            str = i < 0 ? f54798b : f54797a[i];
            if (!TextUtils.isEmpty(str)) {
                intent.setPackage(str);
                try {
                    if (context.getPackageManager().resolveActivity(intent, 65536) != null) {
                        break;
                    }
                } catch (Exception e) {
                    AbstractC16662c.m22023a("not found xm browser:" + e);
                }
            }
            i++;
            if (i >= f54797a.length) {
                str = null;
                break;
            }
        }
        intent.setPackage(str);
        f54798b = str;
    }

    /* renamed from: a */
    public static boolean m19113a(Notification.Builder builder, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setGroupAlertBehavior(z ? 2 : 1);
            return true;
        }
        AbstractC16662c.m22018b("not support setGroupAlertBehavior");
        return false;
    }

    /* renamed from: b */
    public static boolean m19107b(ContentResolver contentResolver) {
        int a = m19110a(contentResolver);
        return a == 1 || a == 2;
    }
}
