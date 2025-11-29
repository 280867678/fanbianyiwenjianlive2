package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Debug;
import android.provider.Settings;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0215am;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.blankj.utilcode.util.C3642au;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.utils.C16443b;
import com.wilbur.clingdemo.p436a.C16597c;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.File;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* renamed from: com.blankj.utilcode.util.s */
/* loaded from: classes3.dex */
public final class C3702s {
    private C3702s() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m58249a() {
        String[] strArr;
        for (String str : new String[]{"/system/bin/", "/system/xbin/", "/sbin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/xbin/", "/data/local/bin/", "/data/local/", "/system/sbin/", "/usr/bin/", "/vendor/bin/"}) {
            if (new File(str + "su").exists()) {
                return true;
            }
        }
        return false;
    }

    @AbstractC0213ak(m72228b = 17)
    /* renamed from: b */
    public static boolean m58246b() {
        return Settings.Secure.getInt(Utils.m59791a().getContentResolver(), "adb_enabled", 0) > 0;
    }

    /* renamed from: c */
    public static String m58245c() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: d */
    public static int m58244d() {
        return Build.VERSION.SDK_INT;
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: e */
    public static String m58243e() {
        String string = Settings.Secure.getString(Utils.m59791a().getContentResolver(), C16443b.f51489a);
        return string == null ? "" : string;
    }

    @AbstractC0215am(m72224b = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: f */
    public static String m58242f() {
        return m58247a(null);
    }

    @AbstractC0215am(m72224b = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: a */
    public static String m58247a(String... strArr) {
        String m = m58235m();
        if (m58248a(m, strArr)) {
            return m;
        }
        String n = m58234n();
        if (m58248a(n, strArr)) {
            return n;
        }
        String l = m58236l();
        if (m58248a(l, strArr)) {
            return l;
        }
        String p = m58232p();
        return m58248a(p, strArr) ? p : "";
    }

    /* renamed from: a */
    private static boolean m58248a(String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return !"02:00:00:00:00:00".equals(str);
        }
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return false;
            }
        }
        return true;
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: l */
    private static String m58236l() {
        WifiInfo connectionInfo;
        try {
            WifiManager wifiManager = (WifiManager) Utils.m59791a().getApplicationContext().getSystemService(AopConstants.WIFI);
            return (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) ? "02:00:00:00:00:00" : connectionInfo.getMacAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: m */
    private static String m58235m() {
        byte[] hardwareAddress;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement != null && nextElement.getName().equalsIgnoreCase(C16597c.f52142a) && (hardwareAddress = nextElement.getHardwareAddress()) != null && hardwareAddress.length > 0) {
                    StringBuilder sb = new StringBuilder();
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%02x:", Byte.valueOf(hardwareAddress[i])));
                    }
                    return sb.substring(0, sb.length() - 1);
                }
            }
            return "02:00:00:00:00:00";
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: n */
    private static String m58234n() {
        NetworkInterface byInetAddress;
        byte[] hardwareAddress;
        try {
            InetAddress o = m58233o();
            if (o == null || (byInetAddress = NetworkInterface.getByInetAddress(o)) == null || (hardwareAddress = byInetAddress.getHardwareAddress()) == null || hardwareAddress.length <= 0) {
                return "02:00:00:00:00:00";
            }
            StringBuilder sb = new StringBuilder();
            int length = hardwareAddress.length;
            for (int i = 0; i < length; i++) {
                sb.append(String.format("%02x:", Byte.valueOf(hardwareAddress[i])));
            }
            return sb.substring(0, sb.length() - 1);
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: o */
    private static InetAddress m58233o() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement.isUp()) {
                    Enumeration<InetAddress> inetAddresses = nextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement2 = inetAddresses.nextElement();
                        if (!nextElement2.isLoopbackAddress() && nextElement2.getHostAddress().indexOf(58) < 0) {
                            return nextElement2;
                        }
                    }
                    continue;
                }
            }
            return null;
        } catch (SocketException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: p */
    private static String m58232p() {
        String str;
        String str2;
        C3642au.C3644a a = C3642au.m59031a("getprop wifi.interface", false);
        if (a.f10965a != 0 || (str = a.f10966b) == null) {
            return "02:00:00:00:00:00";
        }
        C3642au.C3644a a2 = C3642au.m59031a("cat /sys/class/net/" + str + "/address", false);
        return (a2.f10965a != 0 || (str2 = a2.f10966b) == null || str2.length() <= 0) ? "02:00:00:00:00:00" : str2;
    }

    /* renamed from: g */
    public static String m58241g() {
        return Build.MANUFACTURER;
    }

    /* renamed from: h */
    public static String m58240h() {
        String str = Build.MODEL;
        return str != null ? str.trim().replaceAll("\\s*", "") : "";
    }

    /* renamed from: i */
    public static String[] m58239i() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Build.SUPPORTED_ABIS;
        }
        return !TextUtils.isEmpty(Build.CPU_ABI2) ? new String[]{Build.CPU_ABI, Build.CPU_ABI2} : new String[]{Build.CPU_ABI};
    }

    /* renamed from: j */
    public static boolean m58238j() {
        return (Utils.m59791a().getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* renamed from: k */
    public static boolean m58237k() {
        String str;
        if ((Build.FINGERPRINT.startsWith("generic") || Build.FINGERPRINT.toLowerCase().contains("vbox") || Build.FINGERPRINT.toLowerCase().contains("test-keys") || Build.MODEL.contains(CommonUtils.f55852c) || Build.MODEL.contains("Emulator") || Build.SERIAL.equalsIgnoreCase("unknown") || Build.SERIAL.equalsIgnoreCase("android") || Build.MODEL.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion") || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || CommonUtils.f55852c.equals(Build.PRODUCT)) || Debug.isDebuggerConnected()) {
            return true;
        }
        TelephonyManager telephonyManager = (TelephonyManager) Utils.m59791a().getSystemService("phone");
        if (telephonyManager == null || (str = telephonyManager.getNetworkOperatorName()) == null) {
            str = "";
        }
        if (str.toLowerCase().equals("android")) {
            return true;
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse("tel:123456"));
        intent.setAction("android.intent.action.DIAL");
        return intent.resolveActivity(Utils.m59791a().getPackageManager()) != null;
    }
}
