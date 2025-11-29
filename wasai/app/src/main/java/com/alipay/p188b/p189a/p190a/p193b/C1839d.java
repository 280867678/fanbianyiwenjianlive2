package com.alipay.p188b.p189a.p190a.p193b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import java.io.File;

/* renamed from: com.alipay.b.a.a.b.d */
/* loaded from: classes.dex */
public final class C1839d {

    /* renamed from: a */
    private static C1839d f8107a = new C1839d();

    private C1839d() {
    }

    /* renamed from: a */
    public static C1839d m16548a() {
        return f8107a;
    }

    /* renamed from: a */
    private static String m16546a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m16547a(Context context) {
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
                return C1831a.m16621a(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m16545b() {
        return "android";
    }

    /* renamed from: c */
    public static boolean m16544c() {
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
    public static String m16543d() {
        return Build.BOARD;
    }

    /* renamed from: e */
    public static String m16542e() {
        return Build.BRAND;
    }

    /* renamed from: f */
    public static String m16541f() {
        return Build.DEVICE;
    }

    /* renamed from: g */
    public static String m16540g() {
        return Build.DISPLAY;
    }

    /* renamed from: h */
    public static String m16539h() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: i */
    public static String m16538i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m16537j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m16536k() {
        return Build.PRODUCT;
    }

    /* renamed from: l */
    public static String m16535l() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    public static String m16534m() {
        return Build.VERSION.SDK;
    }

    /* renamed from: n */
    public static String m16533n() {
        return Build.TAGS;
    }

    /* renamed from: o */
    public static String m16532o() {
        return m16546a("ro.kernel.qemu", "0");
    }
}
