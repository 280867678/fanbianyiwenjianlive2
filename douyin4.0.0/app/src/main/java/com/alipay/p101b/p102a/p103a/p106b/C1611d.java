package com.alipay.p101b.p102a.p103a.p106b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import java.io.File;

/* renamed from: com.alipay.b.a.a.b.d */
/* loaded from: classes.dex */
public final class C1611d {

    /* renamed from: a */
    private static C1611d f11043a = new C1611d();

    private C1611d() {
    }

    /* renamed from: a */
    public static C1611d m32891a() {
        return f11043a;
    }

    /* renamed from: a */
    private static String m32889a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m32890a(Context context) {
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
                return C1603a.m32958a(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m32888b() {
        return "android";
    }

    /* renamed from: c */
    public static boolean m32887c() {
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
    public static String m32886d() {
        return Build.BOARD;
    }

    /* renamed from: e */
    public static String m32885e() {
        return Build.BRAND;
    }

    /* renamed from: f */
    public static String m32884f() {
        return Build.DEVICE;
    }

    /* renamed from: g */
    public static String m32883g() {
        return Build.DISPLAY;
    }

    /* renamed from: h */
    public static String m32882h() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: i */
    public static String m32881i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m32880j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m32879k() {
        return Build.PRODUCT;
    }

    /* renamed from: l */
    public static String m32878l() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    public static String m32877m() {
        return Build.VERSION.SDK;
    }

    /* renamed from: n */
    public static String m32876n() {
        return Build.TAGS;
    }

    /* renamed from: o */
    public static String m32875o() {
        return m32889a("ro.kernel.qemu", "0");
    }
}
