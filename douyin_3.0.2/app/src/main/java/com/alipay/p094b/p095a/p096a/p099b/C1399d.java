package com.alipay.p094b.p095a.p096a.p099b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import java.io.File;

/* renamed from: com.alipay.b.a.a.b.d */
/* loaded from: classes.dex */
public final class C1399d {

    /* renamed from: a */
    private static C1399d f9513a = new C1399d();

    private C1399d() {
    }

    /* renamed from: a */
    public static C1399d m29047a() {
        return f9513a;
    }

    /* renamed from: a */
    private static String m29045a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m29046a(Context context) {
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
                return C1391a.m29114a(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m29044b() {
        return "android";
    }

    /* renamed from: c */
    public static boolean m29043c() {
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
    public static String m29042d() {
        return Build.BOARD;
    }

    /* renamed from: e */
    public static String m29041e() {
        return Build.BRAND;
    }

    /* renamed from: f */
    public static String m29040f() {
        return Build.DEVICE;
    }

    /* renamed from: g */
    public static String m29039g() {
        return Build.DISPLAY;
    }

    /* renamed from: h */
    public static String m29038h() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: i */
    public static String m29037i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m29036j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m29035k() {
        return Build.PRODUCT;
    }

    /* renamed from: l */
    public static String m29034l() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    public static String m29033m() {
        return Build.VERSION.SDK;
    }

    /* renamed from: n */
    public static String m29032n() {
        return Build.TAGS;
    }

    /* renamed from: o */
    public static String m29031o() {
        return m29045a("ro.kernel.qemu", "0");
    }
}
