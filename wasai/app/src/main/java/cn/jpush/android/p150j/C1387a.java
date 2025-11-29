package cn.jpush.android.p150j;

import android.app.Activity;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.p149i.C1386b;

/* renamed from: cn.jpush.android.j.a */
/* loaded from: classes.dex */
public final class C1387a {

    /* renamed from: a */
    private static String f6815a = "";

    /* renamed from: b */
    private static String f6816b = "";

    /* renamed from: c */
    private static final String f6817c = "".toLowerCase();

    /* renamed from: a */
    public static ComponentInfo m18307a(Context context, String str, Class<?> cls) {
        int i;
        ComponentInfo[] componentInfoArr;
        if (context == null || TextUtils.isEmpty(str)) {
            C1386b.m18312d("AndroidUtils", "Action - hasComponent, invalide param, context:" + context + ",packageName:" + str + ",cls:" + cls);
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
            C1386b.m18311e("AndroidUtils", "hasComponent error:" + th);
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

    /* renamed from: a */
    public static boolean m18308a(Context context) {
        String str;
        String str2;
        if (context == null) {
            str = "AndroidUtils";
            str2 = "context was null";
        } else {
            String str3 = null;
            try {
                str3 = Build.MANUFACTURER;
                C1386b.m18315a("AndroidUtils", "MANUFACTURER:" + str3);
            } catch (Throwable th) {
                C1386b.m18311e("AndroidUtils", "get MANUFACTURER failed - error:" + th);
            }
            if (!TextUtils.isEmpty(str3)) {
                return TextUtils.isEmpty(f6817c) || TextUtils.equals(f6817c, str3.toLowerCase());
            }
            str = "AndroidUtils";
            str2 = "MANUFACTURER was empty";
        }
        C1386b.m18311e(str, str2);
        return false;
    }
}
