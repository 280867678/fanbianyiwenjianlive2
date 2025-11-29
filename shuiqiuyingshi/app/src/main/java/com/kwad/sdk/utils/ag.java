package com.kwad.sdk.utils;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import com.alibaba.android.arouter.utils.Consts;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public final class ag {

    /* renamed from: a */
    private static Map<String, Integer> f3705a;

    /* renamed from: b */
    private static Set<String> f3706b;
    private static Method c;

    static {
        HashSet hashSet = new HashSet();
        f3706b = hashSet;
        hashSet.add("android.permission.REQUEST_INSTALL_PACKAGES");
        f3706b.add("android.permission.WRITE_SETTINGS");
        f3706b.add("android.permission.SYSTEM_ALERT_WINDOW");
    }

    public static int a(Context context, String str) {
        int b2;
        if (f3705a == null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
                if (packageInfo != null) {
                    a(packageInfo.requestedPermissions);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!f3706b.contains(str) || (b2 = b(context, str)) == -2) {
            int c2 = c(context, str);
            return c2 != -2 ? c2 : context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return b2;
    }

    private static String a(String str) {
        if (str == null) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(Consts.DOT);
        if (lastIndexOf < 0) {
            return str;
        }
        try {
            return str.substring(lastIndexOf + 1);
        } catch (Exception unused) {
            return str;
        }
    }

    private static void a(String[] strArr) {
        if (Build.VERSION.SDK_INT < 19 || strArr == null) {
            return;
        }
        f3705a = new HashMap();
        for (String str : strArr) {
            try {
                int intValue = ((Integer) q.a((Class<?>) AppOpsManager.class, "OP_" + a(str))).intValue();
                if (intValue >= 0) {
                    f3705a.put(str, Integer.valueOf(intValue));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean a(Context context) {
        int i;
        try {
            i = Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled");
        } catch (Throwable unused) {
            i = 0;
        }
        return i == 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0045 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int b(Context context, String str) {
        char c2;
        str.hashCode();
        switch (str.hashCode()) {
            case -2078357533:
                if (str.equals("android.permission.WRITE_SETTINGS")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1561629405:
                if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1777263169:
                if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                if (Build.VERSION.SDK_INT >= 23) {
                    return Settings.System.canWrite(context) ? 0 : -1;
                }
                return -2;
            case 1:
                if (Build.VERSION.SDK_INT >= 23) {
                    if (Settings.canDrawOverlays(context)) {
                        return 0;
                    }
                }
                return -2;
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    if (context.getPackageManager().canRequestPackageInstalls()) {
                        return 0;
                    }
                }
                return -2;
            default:
                return -2;
        }
    }

    private static int c(Context context, String str) {
        if (str == null) {
            return -2;
        }
        if (Build.VERSION.SDK_INT < 19) {
            return 0;
        }
        if (!f3705a.containsKey(str)) {
            return -2;
        }
        int intValue = f3705a.get(str).intValue();
        try {
            if (c == null) {
                Method declaredMethod = AppOpsManager.class.getDeclaredMethod("checkOp", Integer.TYPE, Integer.TYPE, String.class);
                c = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            return ((Integer) c.invoke((AppOpsManager) context.getSystemService("appops"), Integer.valueOf(intValue), Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0 ? 0 : -1;
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
            return 0;
        }
    }
}
