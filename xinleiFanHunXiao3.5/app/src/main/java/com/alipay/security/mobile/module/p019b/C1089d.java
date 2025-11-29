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
    public static C1089d m1824a() {
        return f751a;
    }

    /* renamed from: a */
    private static String m1822a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m1823a(Context context) {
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
                return C1081a.m1891a(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m1821b() {
        return Platform.ANDROID;
    }

    /* renamed from: c */
    public static boolean m1820c() {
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
    public static String m1819d() {
        return Build.BOARD;
    }

    /* renamed from: e */
    public static String m1818e() {
        return Build.BRAND;
    }

    /* renamed from: f */
    public static String m1817f() {
        return Build.DEVICE;
    }

    /* renamed from: g */
    public static String m1816g() {
        return Build.DISPLAY;
    }

    /* renamed from: h */
    public static String m1815h() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: i */
    public static String m1814i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m1813j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m1812k() {
        return Build.PRODUCT;
    }

    /* renamed from: l */
    public static String m1811l() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    public static String m1810m() {
        return Build.VERSION.SDK;
    }

    /* renamed from: n */
    public static String m1809n() {
        return Build.TAGS;
    }

    /* renamed from: o */
    public static String m1808o() {
        return m1822a("ro.kernel.qemu", "0");
    }
}
