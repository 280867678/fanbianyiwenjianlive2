package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.ac */
/* loaded from: classes.dex */
public class C6460ac {

    /* renamed from: a */
    private static final String f26088a = "ro.build.version.emui";

    /* renamed from: b */
    private static final String f26089b = "hw_sc.build.platform.version";

    /* renamed from: a */
    public static AbstractC6603z m4004a(Context context) {
        String str = Build.BRAND;
        C6474al.m3997a("Device", "Brand", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equalsIgnoreCase("huawei") || str.equalsIgnoreCase("honor") || str.equalsIgnoreCase("华为")) {
            return new C6461ad();
        }
        if (str.equalsIgnoreCase("xiaomi") || str.equalsIgnoreCase("redmi") || str.equalsIgnoreCase("meitu") || str.equalsIgnoreCase("小米") || str.equalsIgnoreCase("blackshark")) {
            return new C6473ak();
        }
        if (str.equalsIgnoreCase("vivo")) {
            return new C6472aj();
        }
        if (str.equalsIgnoreCase("oppo") || str.equalsIgnoreCase("oneplus") || str.equalsIgnoreCase("realme")) {
            return new C6468ah();
        }
        if (str.equalsIgnoreCase("lenovo") || str.equalsIgnoreCase("zuk")) {
            return new C6465ae();
        }
        if (str.equalsIgnoreCase("nubia")) {
            return new C6467ag();
        }
        if (Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG")) {
            return new C6469ai();
        }
        if (UMUtils.isAppInstalled(context, "com.coolpad.deviceidsupport")) {
            return new C6458ab();
        }
        if (m4005a()) {
            return new C6461ad();
        }
        if (!str.equalsIgnoreCase("meizu") && !str.equalsIgnoreCase("mblu")) {
            return null;
        }
        return new C6466af();
    }

    /* renamed from: a */
    private static String m4003a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m4005a() {
        return !TextUtils.isEmpty(m4003a(f26088a)) || !TextUtils.isEmpty(m4003a(f26089b));
    }
}
