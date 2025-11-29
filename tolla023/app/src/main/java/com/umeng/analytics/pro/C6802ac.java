package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.ac */
/* loaded from: classes2.dex */
public class C6802ac {

    /* renamed from: a */
    private static final String f26846a = "ro.build.version.emui";

    /* renamed from: b */
    private static final String f26847b = "hw_sc.build.platform.version";

    /* renamed from: a */
    public static AbstractC6945z m4133a(Context context) {
        String str = Build.BRAND;
        C6816al.m4126a("Device", "Brand", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equalsIgnoreCase("huawei") || str.equalsIgnoreCase("honor") || str.equalsIgnoreCase("华为")) {
            return new C6803ad();
        }
        if (str.equalsIgnoreCase("xiaomi") || str.equalsIgnoreCase("redmi") || str.equalsIgnoreCase("meitu") || str.equalsIgnoreCase("小米") || str.equalsIgnoreCase("blackshark")) {
            return new C6815ak();
        }
        if (str.equalsIgnoreCase("vivo")) {
            return new C6814aj();
        }
        if (str.equalsIgnoreCase("oppo") || str.equalsIgnoreCase("oneplus") || str.equalsIgnoreCase("realme")) {
            return new C6810ah();
        }
        if (str.equalsIgnoreCase("lenovo") || str.equalsIgnoreCase("zuk")) {
            return new C6807ae();
        }
        if (str.equalsIgnoreCase("nubia")) {
            return new C6809ag();
        }
        if (Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG")) {
            return new C6811ai();
        }
        if (UMUtils.isAppInstalled(context, "com.coolpad.deviceidsupport")) {
            return new C6800ab();
        }
        if (m4134a()) {
            return new C6803ad();
        }
        if (!str.equalsIgnoreCase("meizu") && !str.equalsIgnoreCase("mblu")) {
            return null;
        }
        return new C6808af();
    }

    /* renamed from: a */
    private static String m4132a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m4134a() {
        return !TextUtils.isEmpty(m4132a(f26846a)) || !TextUtils.isEmpty(m4132a(f26847b));
    }
}
