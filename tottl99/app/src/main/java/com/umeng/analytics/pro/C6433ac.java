package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.ac */
/* loaded from: classes.dex */
public class C6433ac {

    /* renamed from: a */
    private static final String f23927a = "ro.build.version.emui";

    /* renamed from: b */
    private static final String f23928b = "hw_sc.build.platform.version";

    /* renamed from: a */
    public static AbstractC6576z m28109a(Context context) {
        String str = Build.BRAND;
        C6447al.m28125a("Device", "Brand", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equalsIgnoreCase("huawei") || str.equalsIgnoreCase("honor") || str.equalsIgnoreCase("华为")) {
            return new C6434ad();
        }
        if (str.equalsIgnoreCase("xiaomi") || str.equalsIgnoreCase("redmi") || str.equalsIgnoreCase("meitu") || str.equalsIgnoreCase("小米") || str.equalsIgnoreCase("blackshark")) {
            return new C6446ak();
        }
        if (str.equalsIgnoreCase("vivo")) {
            return new C6445aj();
        }
        if (str.equalsIgnoreCase("oppo") || str.equalsIgnoreCase("oneplus") || str.equalsIgnoreCase("realme")) {
            return new C6441ah();
        }
        if (str.equalsIgnoreCase("lenovo") || str.equalsIgnoreCase("zuk")) {
            return new C6438ae();
        }
        if (str.equalsIgnoreCase("nubia")) {
            return new C6440ag();
        }
        if (Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG")) {
            return new C6442ai();
        }
        if (UMUtils.isAppInstalled(context, "com.coolpad.deviceidsupport")) {
            return new C6431ab();
        }
        if (m28111a()) {
            return new C6434ad();
        }
        if (!str.equalsIgnoreCase("meizu") && !str.equalsIgnoreCase("mblu")) {
            return null;
        }
        return new C6439af();
    }

    /* renamed from: a */
    private static String m28110a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m28111a() {
        return !TextUtils.isEmpty(m28110a(f23927a)) || !TextUtils.isEmpty(m28110a(f23928b));
    }
}
