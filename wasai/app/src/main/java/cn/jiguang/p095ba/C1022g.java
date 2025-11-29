package cn.jiguang.p095ba;

import android.app.Activity;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p093az.C1001b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: cn.jiguang.ba.g */
/* loaded from: classes.dex */
public class C1022g {

    /* renamed from: a */
    private static String f5547a;

    /* renamed from: b */
    private static String f5548b;

    /* renamed from: c */
    private static String f5549c;

    /* renamed from: a */
    private static ComponentInfo m20438a(Context context, String str, Class<?> cls) {
        int i;
        ComponentInfo[] componentInfoArr;
        if (context == null || TextUtils.isEmpty(str) || cls == null) {
            C1001b.m20544e("JDyAndroidUtils", "Action - hasComponent, invalide param, context:" + context + ",packageName:" + str + ",cls:" + cls);
            return null;
        }
        try {
            int i2 = Service.class.isAssignableFrom(cls) ? 4 : BroadcastReceiver.class.isAssignableFrom(cls) ? 2 : Activity.class.isAssignableFrom(cls) ? 1 : ContentProvider.class.isAssignableFrom(cls) ? 8 : 0;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, i2);
            if (i2 == 4) {
                componentInfoArr = packageInfo.services;
            } else if (i2 != 8) {
                switch (i2) {
                    case 1:
                        componentInfoArr = packageInfo.activities;
                        break;
                    case 2:
                        componentInfoArr = packageInfo.receivers;
                        break;
                    default:
                        componentInfoArr = null;
                        break;
                }
            } else {
                componentInfoArr = packageInfo.providers;
            }
        } catch (Throwable th) {
            C1001b.m20543f("JDyAndroidUtils", "hasComponent error:" + th);
        }
        if (componentInfoArr == null) {
            return null;
        }
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (cls.isAssignableFrom(Class.forName(componentInfo.name))) {
                return componentInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
        cn.jiguang.p095ba.C1022g.f5547a = r1.processName;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m20441a(android.content.Context r3) {
        /*
            java.lang.String r0 = cn.jiguang.p095ba.C1022g.f5547a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x000b
            java.lang.String r3 = cn.jiguang.p095ba.C1022g.f5547a
            return r3
        L_0x000b:
            r0 = 0
            if (r3 == 0) goto L_0x0015
            android.content.Context r3 = r3.getApplicationContext()     // Catch: Throwable -> 0x0013
            goto L_0x0016
        L_0x0013:
            r3 = move-exception
            goto L_0x0044
        L_0x0015:
            r3 = r0
        L_0x0016:
            if (r3 == 0) goto L_0x0021
            java.lang.String r0 = "activity"
            java.lang.Object r3 = r3.getSystemService(r0)     // Catch: Throwable -> 0x0013
            r0 = r3
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: Throwable -> 0x0013
        L_0x0021:
            if (r0 == 0) goto L_0x005e
            int r3 = android.os.Process.myPid()     // Catch: Throwable -> 0x0013
            java.util.List r0 = r0.getRunningAppProcesses()     // Catch: Throwable -> 0x0013
            java.util.Iterator r0 = r0.iterator()     // Catch: Throwable -> 0x0013
        L_0x002f:
            boolean r1 = r0.hasNext()     // Catch: Throwable -> 0x0013
            if (r1 == 0) goto L_0x005e
            java.lang.Object r1 = r0.next()     // Catch: Throwable -> 0x0013
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: Throwable -> 0x0013
            int r2 = r1.pid     // Catch: Throwable -> 0x0013
            if (r2 != r3) goto L_0x002f
            java.lang.String r3 = r1.processName     // Catch: Throwable -> 0x0013
            cn.jiguang.p095ba.C1022g.f5547a = r3     // Catch: Throwable -> 0x0013
            goto L_0x005e
        L_0x0044:
            java.lang.String r0 = "JDyAndroidUtils"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "#unexcepted - getCurProcessName failed:"
            r1.append(r2)
            java.lang.String r3 = r3.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            cn.jiguang.p093az.C1001b.m20543f(r0, r3)
        L_0x005e:
            java.lang.String r3 = cn.jiguang.p095ba.C1022g.f5547a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p095ba.C1022g.m20441a(android.content.Context):java.lang.String");
    }

    /* renamed from: a */
    private static String m20439a(Context context, String str) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), str), 128).processName;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static List<String> m20440a(Context context, Intent intent, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            PackageManager packageManager = context.getPackageManager();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (resolveInfo.serviceInfo != null) {
                    String str2 = resolveInfo.serviceInfo.name;
                    if (!TextUtils.isEmpty(str2)) {
                        boolean z = true;
                        if (!TextUtils.isEmpty(str) && packageManager.checkPermission(str, resolveInfo.activityInfo.packageName) != 0) {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* renamed from: b */
    public static boolean m20437b(Context context) {
        if (context == null) {
            return false;
        }
        String a = m20441a(context);
        if (!TextUtils.isEmpty(a)) {
            return a.equals(m20436c(context));
        }
        return false;
    }

    /* renamed from: c */
    public static String m20436c(Context context) {
        String str = f5549c;
        if (str != null) {
            return str;
        }
        String d = m20435d(context);
        if (TextUtils.isEmpty(d)) {
            f5549c = "";
        } else {
            f5549c = m20439a(context, d);
            C1001b.m20547b("JDyAndroidUtils", "user serviceProcess is:" + f5549c);
        }
        return f5549c;
    }

    /* renamed from: d */
    private static String m20435d(Context context) {
        ComponentInfo a;
        Class<?> cls = null;
        try {
        } catch (Throwable th) {
            C1001b.m20547b("JDyAndroidUtils", "getUserServiceClass failed:" + th);
        }
        if (f5548b != null) {
            return f5548b;
        }
        cls = Class.forName("cn.jpush.android.service.JCommonService");
        Intent intent = new Intent();
        intent.setAction(JConstants.USER_SERVICE_ACTION);
        intent.setPackage(context.getPackageName());
        List<String> a2 = m20440a(context, intent, "");
        if (a2 != null && a2.size() >= 1 && cls.isAssignableFrom(Class.forName(a2.get(0)))) {
            f5548b = a2.get(0);
            C1001b.m20545d("JDyAndroidUtils", "found userServiceClass :" + f5548b + " by getCommonServiceNames");
        }
        if (TextUtils.isEmpty(f5548b) && (a = m20438a(context, context.getPackageName(), cls)) != null) {
            f5548b = a.name;
            C1001b.m20545d("JDyAndroidUtils", "found userServiceClass :" + f5548b + " by getComponentInfo");
        }
        if (TextUtils.isEmpty(f5548b)) {
            f5548b = "";
        }
        return f5548b;
    }
}
