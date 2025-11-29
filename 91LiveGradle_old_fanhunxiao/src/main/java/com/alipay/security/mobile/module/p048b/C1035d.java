package com.alipay.security.mobile.module.p048b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.eclipsesource.p057v8.Platform;
import java.io.File;

/* renamed from: com.alipay.security.mobile.module.b.d */
public final class C1035d {

    /* renamed from: a */
    private static C1035d f1136a = new C1035d();

    private C1035d() {
    }

    /* renamed from: a */
    public static C1035d m1531a() {
        return f1136a;
    }

    /* renamed from: a */
    private static String m1532a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0059 A[Catch:{ Exception -> 0x006b }, RETURN] */
    /* renamed from: a */
    public static boolean m1533a(Context context) {
        boolean z;
        try {
            if (!Build.HARDWARE.contains("goldfish") && !Build.PRODUCT.contains("sdk")) {
                if (!Build.FINGERPRINT.contains("generic")) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager != null) {
                        String deviceId = telephonyManager.getDeviceId();
                        if (deviceId != null) {
                            int length = deviceId.length();
                            if (length != 0) {
                                int i = 0;
                                while (true) {
                                    if (i < length) {
                                        if (!Character.isWhitespace(deviceId.charAt(i)) && deviceId.charAt(i) != '0') {
                                            z = false;
                                            break;
                                        }
                                        i++;
                                    } else {
                                        break;
                                    }
                                }
                                if (z) {
                                    return true;
                                }
                            }
                        }
                        z = true;
                        if (z) {
                        }
                    }
                    return C1027a.m1466a(Settings.Secure.getString(context.getContentResolver(), "android_id"));
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m1534b() {
        return Platform.ANDROID;
    }

    /* renamed from: c */
    public static boolean m1535c() {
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
    public static String m1536d() {
        return Build.BOARD;
    }

    /* renamed from: e */
    public static String m1537e() {
        return Build.BRAND;
    }

    /* renamed from: f */
    public static String m1538f() {
        return Build.DEVICE;
    }

    /* renamed from: g */
    public static String m1539g() {
        return Build.DISPLAY;
    }

    /* renamed from: h */
    public static String m1540h() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: i */
    public static String m1541i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m1542j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m1543k() {
        return Build.PRODUCT;
    }

    /* renamed from: l */
    public static String m1544l() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    public static String m1545m() {
        return Build.VERSION.SDK;
    }

    /* renamed from: n */
    public static String m1546n() {
        return Build.TAGS;
    }

    /* renamed from: o */
    public static String m1547o() {
        return m1532a("ro.kernel.qemu", "0");
    }
}
