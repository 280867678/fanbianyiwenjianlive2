package com.alipay.p066b.p067a.p068a.p071b;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.umeng.socialize.net.utils.C16443b;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.File;

/* renamed from: com.alipay.b.a.a.b.d */
/* loaded from: classes2.dex */
public final class C2696d {

    /* renamed from: a */
    private static C2696d f5285a = new C2696d();

    private C2696d() {
    }

    /* renamed from: a */
    public static C2696d m66937a() {
        return f5285a;
    }

    /* renamed from: a */
    private static String m66935a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m66936a(Context context) {
        boolean z;
        int length;
        try {
            if (!Build.HARDWARE.contains("goldfish") && !Build.PRODUCT.contains(CommonUtils.f55853d) && !Build.FINGERPRINT.contains("generic")) {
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
                return C2688a.m67004a(Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static String m66934b() {
        return "android";
    }

    /* renamed from: c */
    public static boolean m66933c() {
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
    public static String m66932d() {
        return Build.BOARD;
    }

    /* renamed from: e */
    public static String m66931e() {
        return Build.BRAND;
    }

    /* renamed from: f */
    public static String m66930f() {
        return Build.DEVICE;
    }

    /* renamed from: g */
    public static String m66929g() {
        return Build.DISPLAY;
    }

    /* renamed from: h */
    public static String m66928h() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: i */
    public static String m66927i() {
        return Build.MANUFACTURER;
    }

    /* renamed from: j */
    public static String m66926j() {
        return Build.MODEL;
    }

    /* renamed from: k */
    public static String m66925k() {
        return Build.PRODUCT;
    }

    /* renamed from: l */
    public static String m66924l() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: m */
    public static String m66923m() {
        return Build.VERSION.SDK;
    }

    /* renamed from: n */
    public static String m66922n() {
        return Build.TAGS;
    }

    /* renamed from: o */
    public static String m66921o() {
        return m66935a("ro.kernel.qemu", "0");
    }
}
