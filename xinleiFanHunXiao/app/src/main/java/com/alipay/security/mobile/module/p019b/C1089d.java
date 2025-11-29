package com.alipay.security.mobile.module.p019b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.eclipsesource.p029v8.Platform;
import com.seven.movie.commonservice.operation.RecordConstant;
import java.io.File;

/* renamed from: com.alipay.security.mobile.module.b.d */
/* loaded from: classes.dex */
public final class C1089d {

    /* renamed from: a */
    private static C1089d f751a = new C1089d();

    private C1089d() {
    }

    /* renamed from: a */
    public static C1089d m1951a() {
        return f751a;
    }

    /* renamed from: a */
    private static String m1949a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m1950a(Context context) {
        boolean z;
        int length;
        try {
            if (!Build.HARDWARE.contains("goldfish") && !Build.PRODUCT.contains("sdk") && !Build.FINGERPRINT.contains("generic")) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    String deviceId = telephonyManager.getDeviceId();
                    if (!(deviceId == null || (length = deviceId.length()) == 0)) {
                        for (int i = 0; i < length; i++) {
                            if (!(Character.isWhitespace(deviceId.charAt(i)) || deviceId.charAt(i) == '0')) {
                                z = false;
                                break;
                            }
                        }
                    }
                    z = true;
                    if (z) {
                        return true;
                    }
                }
                return C1081a.m2018a(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m1948b() {
        return Platform.ANDROID;
    }

    /* renamed from: c */
    public static boolean m1947c() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i = 0; i < 5; i++) {
            try {
                if (new File(strArr[i] + RecordConstant.EFFECT_ID_SU).exists()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: d */
    public static String m1946d() {
        return Build.BOARD;
    }

    /* renamed from: e */
    public static String m1945e() {
        return Build.BRAND;
    }

    /* renamed from: f */
    public static String m1944f() {
        return Build.DEVICE;
    }

    /* renamed from: g */
    public static String m1943g() {
        return Build.DISPLAY;
    }

    /* renamed from: h */
    public static String m1942h() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: i */
    public static String m1941i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m1940j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m1939k() {
        return Build.PRODUCT;
    }

    /* renamed from: l */
    public static String m1938l() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    public static String m1937m() {
        return Build.VERSION.SDK;
    }

    /* renamed from: n */
    public static String m1936n() {
        return Build.TAGS;
    }

    /* renamed from: o */
    public static String m1935o() {
        return m1949a("ro.kernel.qemu", "0");
    }
}
