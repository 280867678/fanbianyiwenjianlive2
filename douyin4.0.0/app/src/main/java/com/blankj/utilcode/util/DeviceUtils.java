package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import com.blankj.utilcode.util.ShellUtils;
import java.io.File;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.UUID;

/* renamed from: com.blankj.utilcode.util.u */
/* loaded from: classes.dex */
public final class DeviceUtils {

    /* renamed from: a */
    private static final String f12901a = "KEY_UDID";

    /* renamed from: b */
    private static volatile String f12902b;

    private DeviceUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m29028a() {
        String[] strArr;
        for (String str : new String[]{"/system/bin/", "/system/xbin/", "/sbin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/xbin/", "/data/local/bin/", "/data/local/", "/system/sbin/", "/usr/bin/", "/vendor/bin/"}) {
            if (new File(str + "su").exists()) {
                return true;
            }
        }
        return false;
    }

    @RequiresApi(api = 17)
    /* renamed from: b */
    public static boolean m29021b() {
        return Settings.Secure.getInt(C1973bg.m29992a().getContentResolver(), "adb_enabled", 0) > 0;
    }

    /* renamed from: c */
    public static String m29017c() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: d */
    public static int m29015d() {
        return Build.VERSION.SDK_INT;
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: e */
    public static String m29014e() {
        String string = Settings.Secure.getString(C1973bg.m29992a().getContentResolver(), "android_id");
        return (!"9774d56d682e549c".equals(string) && string != null) ? string : "";
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET", "android.permission.CHANGE_WIFI_STATE"})
    /* renamed from: f */
    public static String m29013f() {
        String[] strArr = null;
        String a = m29022a(strArr);
        if (!a.equals("") || m29006m()) {
            return a;
        }
        m29018b(true);
        m29018b(false);
        return m29022a(strArr);
    }

    /* renamed from: m */
    private static boolean m29006m() {
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getSystemService("wifi");
        if (wifiManager == null) {
            return false;
        }
        return wifiManager.isWifiEnabled();
    }

    @RequiresPermission("android.permission.CHANGE_WIFI_STATE")
    /* renamed from: b */
    private static void m29018b(boolean z) {
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getSystemService("wifi");
        if (wifiManager != null && z != wifiManager.isWifiEnabled()) {
            wifiManager.setWifiEnabled(z);
        }
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: a */
    public static String m29022a(String... strArr) {
        String o = m29004o();
        if (m29024a(o, strArr)) {
            return o;
        }
        String p = m29003p();
        if (m29024a(p, strArr)) {
            return p;
        }
        String n = m29005n();
        if (m29024a(n, strArr)) {
            return n;
        }
        String r = m29001r();
        return m29024a(r, strArr) ? r : "";
    }

    /* renamed from: a */
    private static boolean m29024a(String str, String... strArr) {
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
    /* renamed from: n */
    private static String m29005n() {
        WifiInfo connectionInfo;
        try {
            WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getApplicationContext().getSystemService("wifi");
            return (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) ? "02:00:00:00:00:00" : connectionInfo.getMacAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: o */
    private static String m29004o() {
        byte[] hardwareAddress;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement != null && nextElement.getName().equalsIgnoreCase("wlan0") && (hardwareAddress = nextElement.getHardwareAddress()) != null && hardwareAddress.length > 0) {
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

    /* renamed from: p */
    private static String m29003p() {
        NetworkInterface byInetAddress;
        byte[] hardwareAddress;
        try {
            InetAddress q = m29002q();
            if (q == null || (byInetAddress = NetworkInterface.getByInetAddress(q)) == null || (hardwareAddress = byInetAddress.getHardwareAddress()) == null || hardwareAddress.length <= 0) {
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

    /* renamed from: q */
    private static InetAddress m29002q() {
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

    /* renamed from: r */
    private static String m29001r() {
        String str;
        String str2;
        ShellUtils.C1935a b = UtilsBridge.m29898b("getprop wifi.interface", false);
        if (b.f12700a != 0 || (str = b.f12701b) == null) {
            return "02:00:00:00:00:00";
        }
        ShellUtils.C1935a b2 = UtilsBridge.m29898b("cat /sys/class/net/" + str + "/address", false);
        return (b2.f12700a != 0 || (str2 = b2.f12701b) == null || str2.length() <= 0) ? "02:00:00:00:00:00" : str2;
    }

    /* renamed from: g */
    public static String m29012g() {
        return Build.MANUFACTURER;
    }

    /* renamed from: h */
    public static String m29011h() {
        String str = Build.MODEL;
        return str != null ? str.trim().replaceAll("\\s*", "") : "";
    }

    /* renamed from: i */
    public static String[] m29010i() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Build.SUPPORTED_ABIS;
        }
        return !TextUtils.isEmpty(Build.CPU_ABI2) ? new String[]{Build.CPU_ABI, Build.CPU_ABI2} : new String[]{Build.CPU_ABI};
    }

    /* renamed from: j */
    public static boolean m29009j() {
        return (Resources.getSystem().getConfiguration().screenLayout & 15) >= 3;
    }

    /* renamed from: k */
    public static boolean m29008k() {
        String networkOperatorName;
        if (Build.FINGERPRINT.startsWith("generic") || Build.FINGERPRINT.toLowerCase().contains("vbox") || Build.FINGERPRINT.toLowerCase().contains("test-keys") || Build.MODEL.contains("google_sdk") || Build.MODEL.contains("Emulator") || Build.MODEL.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion") || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT)) {
            return true;
        }
        String str = "";
        TelephonyManager telephonyManager = (TelephonyManager) C1973bg.m29992a().getSystemService("phone");
        if (!(telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null)) {
            str = networkOperatorName;
        }
        if (str.toLowerCase().equals("android")) {
            return true;
        }
        Intent intent = new Intent();
        intent.setData(Uri.parse("tel:123456"));
        intent.setAction("android.intent.action.DIAL");
        return intent.resolveActivity(C1973bg.m29992a().getPackageManager()) == null;
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: l */
    public static String m29007l() {
        return m29025a("", true);
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: a */
    public static String m29027a(String str) {
        return m29025a(str, true);
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: a */
    public static String m29023a(boolean z) {
        return m29025a("", z);
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: a */
    public static String m29025a(String str, boolean z) {
        if (!z) {
            return m29016c(str);
        }
        if (f12902b == null) {
            synchronized (DeviceUtils.class) {
                if (f12902b == null) {
                    String b = UtilsBridge.m29847u().m30401b(f12901a, (String) null);
                    if (b != null) {
                        f12902b = b;
                        return f12902b;
                    }
                    return m29016c(str);
                }
            }
        }
        return f12902b;
    }

    /* renamed from: c */
    private static String m29016c(String str) {
        try {
            String e = m29014e();
            if (!TextUtils.isEmpty(e)) {
                return m29026a(str + 2, e);
            }
        } catch (Exception unused) {
        }
        return m29026a(str + 9, "");
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: b */
    public static boolean m29020b(String str) {
        if (TextUtils.isEmpty(str) && str.length() < 33) {
            return false;
        }
        if (str.equals(f12902b) || str.equals(UtilsBridge.m29847u().m30401b(f12901a, (String) null))) {
            return true;
        }
        int length = str.length() - 33;
        int i = length + 1;
        String substring = str.substring(length, i);
        if (substring.startsWith("1")) {
            String f = m29013f();
            if (f.equals("")) {
                return false;
            }
            return str.substring(i).equals(m29019b("", f));
        } else if (!substring.startsWith("2")) {
            return false;
        } else {
            String e = m29014e();
            if (TextUtils.isEmpty(e)) {
                return false;
            }
            return str.substring(i).equals(m29019b("", e));
        }
    }

    /* renamed from: a */
    private static String m29026a(String str, String str2) {
        f12902b = m29019b(str, str2);
        UtilsBridge.m29847u().m30413a(f12901a, f12902b);
        return f12902b;
    }

    /* renamed from: b */
    private static String m29019b(String str, String str2) {
        if (str2.equals("")) {
            return str + UUID.randomUUID().toString().replace("-", "");
        }
        return str + UUID.nameUUIDFromBytes(str2.getBytes()).toString().replace("-", "");
    }
}
