package com.alipay.security.mobile.module.p327b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.security.mobile.module.p325a.C2654a;
import java.io.File;

/* renamed from: com.alipay.security.mobile.module.b.d */
/* loaded from: classes.dex */
public final class C2662d {

    /* renamed from: a */
    public static C2662d f9038a = new C2662d();

    /* renamed from: a */
    public static C2662d m35254a() {
        return f9038a;
    }

    /* renamed from: a */
    public static String m35252a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m35253a(Context context) {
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
                return C2654a.m35321a(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m35251b() {
        return "android";
    }

    /* renamed from: c */
    public static boolean m35250c() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i = 0; i < 5; i++) {
            try {
                if (new File(strArr[i] + "su").exists()) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: d */
    public static String m35249d() {
        return Build.BOARD;
    }

    /* renamed from: e */
    public static String m35248e() {
        return Build.BRAND;
    }

    /* renamed from: f */
    public static String m35247f() {
        return Build.DEVICE;
    }

    /* renamed from: g */
    public static String m35246g() {
        return Build.DISPLAY;
    }

    /* renamed from: h */
    public static String m35245h() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: i */
    public static String m35244i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m35243j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m35242k() {
        return Build.PRODUCT;
    }

    /* renamed from: l */
    public static String m35241l() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    public static String m35240m() {
        return Build.VERSION.SDK;
    }

    /* renamed from: n */
    public static String m35239n() {
        return Build.TAGS;
    }

    /* renamed from: o */
    public static String m35238o() {
        return m35252a("ro.kernel.qemu", "0");
    }
}
