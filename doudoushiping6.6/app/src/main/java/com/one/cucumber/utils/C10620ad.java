package com.one.cucumber.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.support.p019v4.content.PermissionChecker;
import android.telephony.TelephonyManager;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.utils.C16443b;
import com.wilbur.clingdemo.p436a.C16597c;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Enumeration;
import java.util.UUID;

/* renamed from: com.one.cucumber.utils.ad */
/* loaded from: classes2.dex */
public class C10620ad {

    /* renamed from: a */
    private static Context f36096a = BaseApplication.application();

    /* renamed from: b */
    private static String f36097b = "qqgame.dev.json";

    /* renamed from: a */
    public static void m36682a(Context context) {
        for (int size = C10680c.f36273a.size() - 1; size >= 0; size--) {
            String type = context.getContentResolver().getType(Uri.parse("content://" + C10680c.f36273a.get(size) + ".deviceId"));
            if (type == null) {
                if (PermissionChecker.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                    type = C10723w.m36017f(Environment.getExternalStorageDirectory() + "/di.txt");
                }
            }
            if (type != null) {
                C10633an.m36595a().m36582a(C8911g.f29066b, type);
                return;
            }
        }
    }

    /* renamed from: a */
    public static String m36684a() {
        String str;
        Exception e;
        synchronized ("") {
            try {
                str = C10633an.m36595a().m36566f(C8911g.f29066b);
            } catch (Exception e2) {
                e = e2;
                str = "";
            }
            try {
                C10624ag.m36653d("----->uniqueID 本地保存的：", str);
                if (!m36680a(str)) {
                    String f = m36672f();
                    String e3 = m36673e();
                    String h = m36670h();
                    String str2 = f + e3 + h;
                    C10624ag.m36653d("----->device_id ：", f);
                    C10624ag.m36653d("----->android_id ：", e3);
                    C10624ag.m36653d("----->mac ：", h);
                    if (str2.equals("")) {
                        str = m36677b(UUID.randomUUID().toString());
                        C10624ag.m36653d("----->uniqueID 随机字符串MD5加密：", str);
                    } else {
                        str = m36677b(str2);
                        C10624ag.m36653d("----->uniqueID 三个值合并为一个字符串MD5加密：", str);
                    }
                    C10723w.m36022d(Environment.getExternalStorageDirectory() + "/di.txt", str);
                    C10633an.m36595a().m36582a(C8911g.f29066b, str);
                }
            } catch (Exception e4) {
                e = e4;
                e.printStackTrace();
                C10624ag.m36653d("----->uniqueID 方法返回的数据：", str);
                return str;
            }
            C10624ag.m36653d("----->uniqueID 方法返回的数据：", str);
        }
        return str;
    }

    /* renamed from: a */
    public static boolean m36680a(String str) {
        return str != null && !str.equals("");
    }

    /* renamed from: b */
    private static String m36677b(String str) {
        if (!m36680a(str)) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            char[] charArray = str.toCharArray();
            byte[] bArr = new byte[charArray.length];
            for (int i = 0; i < charArray.length; i++) {
                bArr[i] = (byte) charArray[i];
            }
            byte[] digest = messageDigest.digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                int i2 = b & 255;
                if (i2 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i2));
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    /* renamed from: e */
    private static String m36673e() {
        String string = Settings.Secure.getString(f36096a.getContentResolver(), C16443b.f51489a);
        if (string == null) {
            string = "";
        }
        String lowerCase = string.toLowerCase();
        return lowerCase.equals("9774d56d682e549c") ? "" : lowerCase;
    }

    /* renamed from: a */
    private static boolean m36681a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() == 0) {
                    return true;
                }
            } catch (Exception unused) {
            }
        } else if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    private static String m36672f() {
        String deviceId;
        try {
            if (!m36681a(f36096a, "android.permission.READ_PHONE_STATE") || (deviceId = ((TelephonyManager) f36096a.getSystemService("phone")).getDeviceId()) == null) {
                return "";
            }
            C10624ag.m36653d("----->IMEI", deviceId);
            return deviceId;
        } catch (Exception e) {
            C10624ag.m36653d("----->TelephonyManager", "getDeviceId:" + e.toString());
            e.printStackTrace();
        }
        return "";
    }

    /* renamed from: b */
    private static boolean m36678b(Context context) {
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_WIFI_STATE") != 0) {
            return false;
        }
        C10624ag.m36653d("----->NetInfoManager", "isAccessWifiStateAuthorized:access wifi state is enabled");
        return true;
    }

    /* renamed from: c */
    private static String m36675c(Context context) {
        if (Build.VERSION.SDK_INT >= 23 || !m36678b(context)) {
            return "";
        }
        try {
            return ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo().getMacAddress();
        } catch (Exception e) {
            C10624ag.m36653d("----->NetInfoManager", "getMacAddressFirst:" + e.toString());
            return "";
        }
    }

    /* renamed from: g */
    private static String m36671g() {
        try {
            C10624ag.m36653d("----->NetInfoManager", "getMacAddressSecond");
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase(C16597c.f52142a)) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: h */
    private static String m36670h() {
        String c = m36675c(f36096a.getApplicationContext());
        if (c.equals(null) || c.equals("") || c.equals("02:00:00:00:00:00")) {
            c = m36671g();
        }
        if (c.equals("02:00:00:00:00:00")) {
            c = "";
        }
        return c.toLowerCase();
    }

    /* renamed from: b */
    public static String m36679b() {
        return Build.MODEL;
    }

    /* renamed from: c */
    public static String m36676c() {
        return Build.BRAND;
    }

    /* renamed from: d */
    public static String m36674d() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) f36096a.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 0) {
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress nextElement = inetAddresses.nextElement();
                            if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                                return nextElement.getHostAddress();
                            }
                        }
                    }
                } catch (SocketException e) {
                    e.printStackTrace();
                    return "";
                }
            } else if (activeNetworkInfo.getType() == 1) {
                return m36683a(((WifiManager) f36096a.getSystemService(AopConstants.WIFI)).getConnectionInfo().getIpAddress());
            }
        }
        return "";
    }

    /* renamed from: a */
    public static String m36683a(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }
}
