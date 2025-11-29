package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import com.blankj.utilcode.util.ShellUtils;
import java.io.File;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* renamed from: com.blankj.utilcode.util.s */
/* loaded from: classes.dex */
public final class DeviceUtils {
    private DeviceUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m25999a() {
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
    public static boolean m25995b() {
        return Settings.Secure.getInt(Utils.m27424a().getContentResolver(), "adb_enabled", 0) > 0;
    }

    /* renamed from: c */
    public static String m25994c() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: d */
    public static int m25993d() {
        return Build.VERSION.SDK_INT;
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: e */
    public static String m25992e() {
        String string = Settings.Secure.getString(Utils.m27424a().getContentResolver(), "android_id");
        return string == null ? "" : string;
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: f */
    public static String m25991f() {
        return m25996a((String[]) null);
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: a */
    public static String m25996a(String... strArr) {
        String o = m25982o();
        if (m25997a(o, strArr)) {
            return o;
        }
        String p = m25981p();
        if (m25997a(p, strArr)) {
            return p;
        }
        String n = m25983n();
        if (m25997a(n, strArr)) {
            return n;
        }
        String r = m25979r();
        return m25997a(r, strArr) ? r : "";
    }

    /* renamed from: a */
    private static boolean m25997a(String str, String... strArr) {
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
    private static String m25983n() {
        WifiInfo connectionInfo;
        try {
            WifiManager wifiManager = (WifiManager) Utils.m27424a().getApplicationContext().getSystemService("wifi");
            return (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) ? "02:00:00:00:00:00" : connectionInfo.getMacAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:00";
        }
    }

    /* renamed from: o */
    private static String m25982o() {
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
    private static String m25981p() {
        NetworkInterface byInetAddress;
        byte[] hardwareAddress;
        try {
            InetAddress q = m25980q();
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
    private static InetAddress m25980q() {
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
    private static String m25979r() {
        String str;
        String str2;
        ShellUtils.C1684a a = ShellUtils.m26803a("getprop wifi.interface", false);
        if (a.f11014a != 0 || (str = a.f11015b) == null) {
            return "02:00:00:00:00:00";
        }
        ShellUtils.C1684a a2 = ShellUtils.m26803a("cat /sys/class/net/" + str + "/address", false);
        return (a2.f11014a != 0 || (str2 = a2.f11015b) == null || str2.length() <= 0) ? "02:00:00:00:00:00" : str2;
    }

    /* renamed from: g */
    public static String m25990g() {
        return Build.MANUFACTURER;
    }

    /* renamed from: h */
    public static String m25989h() {
        String str = Build.MODEL;
        return str != null ? str.trim().replaceAll("\\s*", "") : "";
    }

    /* renamed from: i */
    public static String[] m25988i() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Build.SUPPORTED_ABIS;
        }
        return !TextUtils.isEmpty(Build.CPU_ABI2) ? new String[]{Build.CPU_ABI, Build.CPU_ABI2} : new String[]{Build.CPU_ABI};
    }

    /* renamed from: j */
    public static void m25987j() {
        ShellUtils.m26803a("reboot -p", true);
        Intent intent = new Intent("android.intent.action.ACTION_REQUEST_SHUTDOWN");
        intent.putExtra("android.intent.extra.KEY_CONFIRM", false);
        Utils.m27424a().startActivity(intent.addFlags(268435456));
    }

    /* renamed from: k */
    public static void m25986k() {
        ShellUtils.m26803a("reboot", true);
        Intent intent = new Intent("android.intent.action.REBOOT");
        intent.putExtra("nowait", 1);
        intent.putExtra("interval", 1);
        intent.putExtra("window", 0);
        Utils.m27424a().sendBroadcast(intent);
    }

    /* renamed from: a */
    public static void m25998a(String str) {
        ((PowerManager) Utils.m27424a().getSystemService("power")).reboot(str);
    }

    /* renamed from: l */
    public static void m25985l() {
        ShellUtils.m26803a("reboot recovery", true);
    }

    /* renamed from: m */
    public static void m25984m() {
        ShellUtils.m26803a("reboot bootloader", true);
    }
}
