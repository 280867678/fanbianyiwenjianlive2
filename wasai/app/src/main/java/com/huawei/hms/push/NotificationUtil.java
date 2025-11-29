package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.huawei.hms.push.w */
/* loaded from: classes.dex */
public class NotificationUtil {
    @SuppressLint({"NewApi", "InlinedApi"})
    /* renamed from: b */
    private static boolean m8070b(Context context) {
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String packageName = context.getApplicationContext().getPackageName();
        int i = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            return ((Integer) cls.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m8071a(Context context) {
        if (new C3428g(context, "push_notify_flag").m8176a("notify_msg_enable")) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            return m8070b(context);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return m8070b(context);
        }
        return true;
    }
}
