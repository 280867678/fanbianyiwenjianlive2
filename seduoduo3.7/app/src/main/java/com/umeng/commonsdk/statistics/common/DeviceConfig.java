package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.lody.virtual.client.core.RomChecker;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Calendar;
import java.util.Locale;
import java.util.Properties;

/* loaded from: classes2.dex */
public class DeviceConfig {

    /* renamed from: a */
    public static final String f34758a = "com.umeng.commonsdk.statistics.common.DeviceConfig";

    /* renamed from: A */
    public static String m6688A(Context context) {
        String c;
        if (!FieldManager.m7128b("header_sub_os_version")) {
            return null;
        }
        Properties a = m6685a();
        try {
            String property = a.getProperty("ro.miui.ui.version.name");
            if (TextUtils.isEmpty(property)) {
                try {
                    if (m6665g()) {
                        c = m6676b(a);
                    } else if (m6670d(a)) {
                        c = m6680a(a);
                    } else {
                        c = m6673c(a);
                    }
                    return c;
                } catch (Throwable unused) {
                }
            }
            return property;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: B */
    public static int m6687B(Context context) {
        if (context != null && FieldManager.m7128b("header_timezone")) {
            try {
                Calendar calendar = Calendar.getInstance(m6654q(context));
                if (calendar != null) {
                    return calendar.getTimeZone().getRawOffset() / 3600000;
                }
            } catch (Throwable th) {
                MLog.m6621c(f34758a, "error in getTimeZone", th);
            }
        }
        return 8;
    }

    /* renamed from: C */
    public static boolean m6686C(Context context) {
        if (context == null) {
            return false;
        }
        return "Wi-Fi".equals(m6649v(context)[0]);
    }

    /* renamed from: a */
    public static String m6684a(Context context) {
        if (FieldManager.m7128b("header_tracking_android_id") && context != null) {
            try {
                return Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Exception unused) {
                if (AnalyticsConstants.f34725d) {
                    MLog.m6618d("can't read android id");
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m6678b() {
        if (!FieldManager.m7128b("header_cpu")) {
            return "";
        }
        String str = null;
        try {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader, 1024);
            str = bufferedReader.readLine();
            bufferedReader.close();
            fileReader.close();
        } catch (FileNotFoundException e) {
            MLog.m6626b(f34758a, "Could not open file /proc/cpuinfo", e);
        }
        return str != null ? str.substring(str.indexOf(58) + 1).trim() : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013 A[Catch: Throwable -> 0x0076, TryCatch #0 {Throwable -> 0x0076, blocks: (B:3:0x0001, B:5:0x0009, B:6:0x000d, B:8:0x0013, B:10:0x0025, B:12:0x0031, B:14:0x0037, B:17:0x003b, B:20:0x0046, B:21:0x005c, B:23:0x0062, B:24:0x006a), top: B:27:0x0001 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m6675c() {
        /*
            r0 = 0
            java.lang.String r1 = "header_device_id_mac"
            boolean r1 = com.umeng.commonsdk.config.FieldManager.m7128b(r1)     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L76
            java.util.Enumeration r1 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: java.lang.Throwable -> L76
        Ld:
            boolean r2 = r1.hasMoreElements()     // Catch: java.lang.Throwable -> L76
            if (r2 == 0) goto L76
            java.lang.Object r2 = r1.nextElement()     // Catch: java.lang.Throwable -> L76
            java.net.NetworkInterface r2 = (java.net.NetworkInterface) r2     // Catch: java.lang.Throwable -> L76
            java.lang.String r3 = "wlan0"
            java.lang.String r4 = r2.getName()     // Catch: java.lang.Throwable -> L76
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L76
            if (r3 != 0) goto L31
            java.lang.String r3 = "eth0"
            java.lang.String r4 = r2.getName()     // Catch: java.lang.Throwable -> L76
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L76
            if (r3 == 0) goto Ld
        L31:
            byte[] r1 = r2.getHardwareAddress()     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L76
            int r2 = r1.length     // Catch: java.lang.Throwable -> L76
            if (r2 != 0) goto L3b
            goto L76
        L3b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L76
            r2.<init>()     // Catch: java.lang.Throwable -> L76
            int r3 = r1.length     // Catch: java.lang.Throwable -> L76
            r4 = 0
            r5 = 0
        L43:
            r6 = 1
            if (r5 >= r3) goto L5c
            r7 = r1[r5]     // Catch: java.lang.Throwable -> L76
            java.lang.String r8 = "%02X:"
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L76
            java.lang.Byte r7 = java.lang.Byte.valueOf(r7)     // Catch: java.lang.Throwable -> L76
            r6[r4] = r7     // Catch: java.lang.Throwable -> L76
            java.lang.String r6 = java.lang.String.format(r8, r6)     // Catch: java.lang.Throwable -> L76
            r2.append(r6)     // Catch: java.lang.Throwable -> L76
            int r5 = r5 + 1
            goto L43
        L5c:
            int r1 = r2.length()     // Catch: java.lang.Throwable -> L76
            if (r1 <= 0) goto L6a
            int r1 = r2.length()     // Catch: java.lang.Throwable -> L76
            int r1 = r1 - r6
            r2.deleteCharAt(r1)     // Catch: java.lang.Throwable -> L76
        L6a:
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L76
            java.util.Locale r2 = java.util.Locale.getDefault()     // Catch: java.lang.Throwable -> L76
            java.lang.String r0 = r1.toLowerCase(r2)     // Catch: java.lang.Throwable -> L76
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.common.DeviceConfig.m6675c():java.lang.String");
    }

    /* renamed from: d */
    public static String m6672d() {
        try {
            if (!FieldManager.m7128b("header_device_id_mac")) {
                return null;
            }
            for (String str : new String[]{"/sys/class/net/wlan0/address", "/sys/class/net/eth0/address", "/sys/devices/virtual/net/wlan0/address"}) {
                String a = m6681a(str);
                if (a != null) {
                    return a;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static String m6669e() {
        int i;
        if (!FieldManager.m7128b("header_tracking_serial") || (i = Build.VERSION.SDK_INT) < 9) {
            return null;
        }
        if (i < 26) {
            return Build.SERIAL;
        }
        try {
            Class<?> cls = Class.forName("android.os.Build");
            return (String) cls.getMethod("getSerial", new Class[0]).invoke(cls, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static String m6666f(Context context) {
        return UMUtils.m6331a(context);
    }

    /* renamed from: g */
    public static String m6664g(Context context) {
        return UMUtils.m6327b(context);
    }

    /* renamed from: h */
    public static String m6663h(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && m6683a(context, "android.permission.READ_PHONE_STATE")) {
                str = telephonyManager.getDeviceId();
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (!TextUtils.isEmpty(string) || Build.VERSION.SDK_INT < 9) {
                return string;
            }
            if (Build.VERSION.SDK_INT < 26) {
                return Build.SERIAL;
            }
            Class<?> cls = Class.forName("android.os.Build");
            return (String) cls.getMethod("getSerial", new Class[0]).invoke(cls, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static String m6662i(Context context) {
        if (AnalyticsConstants.m6712a() == 2) {
            return m6661j(context);
        }
        return m6660k(context);
    }

    /* renamed from: j */
    public static String m6661j(Context context) {
        String str = "";
        if (context == null) {
            return str;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23) {
            if (FieldManager.m7128b("header_device_id_android_id")) {
                str = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (AnalyticsConstants.f34725d) {
                    String str2 = f34758a;
                    MLog.m6624b(str2, "getDeviceId, ANDROID_ID: " + str);
                }
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String u = m6650u(context);
            if (AnalyticsConstants.f34725d) {
                String str3 = f34758a;
                MLog.m6624b(str3, "getDeviceId, MAC: " + u);
            }
            if (!TextUtils.isEmpty(u)) {
                return u;
            }
            String f = m6667f();
            return TextUtils.isEmpty(f) ? m6657n(context) : f;
        } else if (i == 23) {
            if (FieldManager.m7128b("header_device_id_android_id")) {
                str = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (AnalyticsConstants.f34725d) {
                    String str4 = f34758a;
                    MLog.m6624b(str4, "getDeviceId, ANDROID_ID: " + str);
                }
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String c = m6675c();
            if (TextUtils.isEmpty(c)) {
                if (AnalyticsConstants.f34722a) {
                    c = m6672d();
                } else {
                    c = m6650u(context);
                }
            }
            if (AnalyticsConstants.f34725d) {
                String str5 = f34758a;
                MLog.m6624b(str5, "getDeviceId, MAC: " + c);
            }
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
            String f2 = m6667f();
            return TextUtils.isEmpty(f2) ? m6657n(context) : f2;
        } else {
            if (FieldManager.m7128b("header_device_id_android_id")) {
                str = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (AnalyticsConstants.f34725d) {
                    String str6 = f34758a;
                    MLog.m6624b(str6, "getDeviceId: ANDROID_ID: " + str);
                }
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String f3 = m6667f();
            if (!TextUtils.isEmpty(f3)) {
                return f3;
            }
            String n = m6657n(context);
            if (!TextUtils.isEmpty(n)) {
                return n;
            }
            String c2 = m6675c();
            if (!TextUtils.isEmpty(c2)) {
                return c2;
            }
            String u2 = m6650u(context);
            if (!AnalyticsConstants.f34725d) {
                return u2;
            }
            String str7 = f34758a;
            MLog.m6624b(str7, "getDeviceId, MAC: " + u2);
            return u2;
        }
    }

    /* renamed from: k */
    public static String m6660k(Context context) {
        if (context == null) {
            return "";
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23) {
            String n = m6657n(context);
            if (!TextUtils.isEmpty(n)) {
                return n;
            }
            if (AnalyticsConstants.f34725d) {
                MLog.m6619c(f34758a, "No IMEI.");
            }
            String u = m6650u(context);
            if (!TextUtils.isEmpty(u)) {
                return u;
            }
            if (FieldManager.m7128b("header_device_id_android_id")) {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (AnalyticsConstants.f34725d) {
                    String str = f34758a;
                    MLog.m6624b(str, "getDeviceId, ANDROID_ID: " + string);
                }
                u = string;
            }
            return TextUtils.isEmpty(u) ? m6667f() : u;
        } else if (i == 23) {
            String n2 = m6657n(context);
            if (!TextUtils.isEmpty(n2)) {
                return n2;
            }
            String c = m6675c();
            if (TextUtils.isEmpty(c)) {
                if (AnalyticsConstants.f34722a) {
                    c = m6672d();
                } else {
                    c = m6650u(context);
                }
            }
            if (AnalyticsConstants.f34725d) {
                String str2 = f34758a;
                MLog.m6624b(str2, "getDeviceId, MAC: " + c);
            }
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
            if (FieldManager.m7128b("header_device_id_android_id")) {
                String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (AnalyticsConstants.f34725d) {
                    String str3 = f34758a;
                    MLog.m6624b(str3, "getDeviceId, ANDROID_ID: " + string2);
                }
                c = string2;
            }
            return TextUtils.isEmpty(c) ? m6667f() : c;
        } else {
            String n3 = m6657n(context);
            if (!TextUtils.isEmpty(n3)) {
                return n3;
            }
            String f = m6667f();
            if (!TextUtils.isEmpty(f)) {
                return f;
            }
            if (FieldManager.m7128b("header_device_id_android_id")) {
                f = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (AnalyticsConstants.f34725d) {
                    String str4 = f34758a;
                    MLog.m6624b(str4, "getDeviceId, ANDROID_ID: " + f);
                }
            }
            if (!TextUtils.isEmpty(f)) {
                return f;
            }
            String c2 = m6675c();
            if (!TextUtils.isEmpty(c2)) {
                return c2;
            }
            String u2 = m6650u(context);
            if (!AnalyticsConstants.f34725d) {
                return u2;
            }
            String str5 = f34758a;
            MLog.m6624b(str5, "getDeviceId, MAC: " + u2);
            return u2;
        }
    }

    /* renamed from: l */
    public static String m6659l(Context context) {
        return HelperUtils.m6634c(m6662i(context));
    }

    /* renamed from: m */
    public static String m6658m(Context context) {
        if (!FieldManager.m7128b("header_device_type") || context == null) {
            return "Phone";
        }
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3 ? "Tablet" : "Phone";
    }

    /* renamed from: n */
    public static String m6657n(Context context) {
        TelephonyManager telephonyManager;
        Throwable th;
        String str = "";
        if (!FieldManager.m7128b("header_device_id_imei") || context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return str;
        }
        try {
            if (!m6683a(context, "android.permission.READ_PHONE_STATE")) {
                return str;
            }
            String deviceId = telephonyManager.getDeviceId();
            try {
                if (AnalyticsConstants.f34725d) {
                    String str2 = f34758a;
                    MLog.m6624b(str2, "getDeviceId, IMEI: " + deviceId);
                }
                return deviceId;
            } catch (Throwable th2) {
                th = th2;
                str = deviceId;
                if (!AnalyticsConstants.f34725d) {
                    return str;
                }
                MLog.m6617d(f34758a, "No IMEI.", th);
                return str;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: o */
    public static String m6656o(Context context) {
        TelephonyManager telephonyManager;
        String str = null;
        try {
            if (FieldManager.m7128b("header_tracking_imei") && context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null && m6683a(context, "android.permission.READ_PHONE_STATE")) {
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Method method = telephonyManager.getClass().getMethod("getImei", new Class[0]);
                        method.setAccessible(true);
                        str = (String) method.invoke(telephonyManager, new Object[0]);
                    } catch (Exception unused) {
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = telephonyManager.getDeviceId();
                    }
                } else {
                    str = telephonyManager.getDeviceId();
                }
            }
        } catch (Exception e) {
            if (AnalyticsConstants.f34725d) {
                MLog.m6620c("No IMEI.", e);
            }
        }
        return str;
    }

    /* renamed from: p */
    public static String m6655p(Context context) {
        if (context == null) {
            return null;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (!m6683a(context, "android.permission.READ_PHONE_STATE") || telephonyManager == null) {
            return null;
        }
        return telephonyManager.getSubscriberId();
    }

    /* renamed from: q */
    public static Locale m6654q(Context context) {
        Locale locale;
        if (context == null) {
            return Locale.getDefault();
        }
        try {
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            Settings.System.getConfiguration(context.getContentResolver(), configuration);
            locale = configuration.locale;
        } catch (Throwable unused) {
            MLog.m6629a(f34758a, "fail to read user config locale");
            locale = null;
        }
        return locale == null ? Locale.getDefault() : locale;
    }

    /* renamed from: r */
    public static String[] m6653r(Context context) {
        String[] strArr = {"Unknown", "Unknown"};
        if (!FieldManager.m7128b("header_local_info") || context == null) {
            return strArr;
        }
        try {
            Locale q = m6654q(context);
            if (q != null) {
                strArr[0] = q.getCountry();
                strArr[1] = q.getLanguage();
            }
            if (TextUtils.isEmpty(strArr[0])) {
                strArr[0] = "Unknown";
            }
            if (TextUtils.isEmpty(strArr[1])) {
                strArr[1] = "Unknown";
            }
            return strArr;
        } catch (Throwable th) {
            MLog.m6626b(f34758a, "error in getLocaleInfo", th);
            return strArr;
        }
    }

    /* renamed from: s */
    public static String m6652s(Context context) {
        if (!FieldManager.m7128b("header_mccmnc") || context == null || m6655p(context) == null) {
            return null;
        }
        int i = context.getResources().getConfiguration().mcc;
        int i2 = context.getResources().getConfiguration().mnc;
        if (i != 0) {
            String valueOf = String.valueOf(i2);
            if (i2 < 10) {
                valueOf = String.format("%02d", Integer.valueOf(i2));
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(String.valueOf(i));
            stringBuffer.append(valueOf);
            return stringBuffer.toString();
        }
        return null;
    }

    /* renamed from: t */
    public static String m6651t(Context context) {
        if ((!FieldManager.m7128b("header_mc") && !FieldManager.m7128b("header_tracking_mac")) || context == null) {
            return "";
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 23) {
            return m6650u(context);
        }
        if (i == 23) {
            String c = m6675c();
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
            if (AnalyticsConstants.f34722a) {
                return m6672d();
            }
            return m6650u(context);
        }
        String c2 = m6675c();
        return TextUtils.isEmpty(c2) ? m6650u(context) : c2;
    }

    /* renamed from: u */
    public static String m6650u(Context context) {
        if (context == null) {
            return "";
        }
        try {
            if (FieldManager.m7128b("header_device_id_mac")) {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (m6683a(context, "android.permission.ACCESS_WIFI_STATE")) {
                    if (wifiManager != null) {
                        return wifiManager.getConnectionInfo().getMacAddress();
                    }
                    return "";
                } else if (AnalyticsConstants.f34725d) {
                    MLog.m6619c(f34758a, "Could not get mac address.[no permission android.permission.ACCESS_WIFI_STATE");
                }
            }
            return "";
        } catch (Throwable th) {
            if (AnalyticsConstants.f34725d) {
                String str = f34758a;
                MLog.m6619c(str, "Could not get mac address." + th.toString());
            }
            return "";
        }
    }

    /* renamed from: v */
    public static String[] m6649v(Context context) {
        String[] strArr = {"", ""};
        if (context != null && FieldManager.m7128b("header_access")) {
            try {
                if (!m6683a(context, "android.permission.ACCESS_NETWORK_STATE")) {
                    strArr[0] = "";
                    return strArr;
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    strArr[0] = "";
                    return strArr;
                }
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                if (networkInfo == null || networkInfo.getState() != NetworkInfo.State.CONNECTED) {
                    NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
                    if (networkInfo2 != null && networkInfo2.getState() == NetworkInfo.State.CONNECTED) {
                        strArr[0] = "2G/3G";
                        strArr[1] = networkInfo2.getSubtypeName();
                    }
                } else {
                    strArr[0] = "Wi-Fi";
                    return strArr;
                }
            } catch (Throwable unused) {
            }
        }
        return strArr;
    }

    /* renamed from: w */
    public static String m6648w(Context context) {
        if (context != null && FieldManager.m7128b("header_carrier")) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (m6683a(context, "android.permission.READ_PHONE_STATE") && telephonyManager != null) {
                    return telephonyManager.getNetworkOperatorName();
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    /* renamed from: x */
    public static String m6647x(Context context) {
        if (context == null) {
            return null;
        }
        return context.getPackageName();
    }

    /* renamed from: y */
    public static int[] m6646y(Context context) {
        int i;
        int i2;
        if (context != null && FieldManager.m7128b("header_resolution")) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (windowManager == null) {
                    return null;
                }
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                if ((context.getApplicationInfo().flags & 8192) == 0) {
                    i = m6682a(displayMetrics, "noncompatWidthPixels");
                    i2 = m6682a(displayMetrics, "noncompatHeightPixels");
                } else {
                    i = -1;
                    i2 = -1;
                }
                if (i == -1 || i2 == -1) {
                    i = displayMetrics.widthPixels;
                    i2 = displayMetrics.heightPixels;
                }
                int[] iArr = new int[2];
                if (i > i2) {
                    iArr[0] = i2;
                    iArr[1] = i;
                } else {
                    iArr[0] = i;
                    iArr[1] = i2;
                }
                return iArr;
            } catch (Throwable th) {
                if (AnalyticsConstants.f34725d) {
                    MLog.m6626b(f34758a, "read resolution fail", th);
                }
            }
        }
        return null;
    }

    /* renamed from: z */
    public static String m6645z(Context context) {
        String str;
        if (!FieldManager.m7128b("header_sub_os_name")) {
            return null;
        }
        Properties a = m6685a();
        try {
            String property = a.getProperty("ro.miui.ui.version.name");
            if (!TextUtils.isEmpty(property)) {
                str = RomChecker.ROM_MIUI;
            } else if (m6665g()) {
                str = "Flyme";
            } else if (m6670d(a)) {
                str = "Emui";
            } else if (TextUtils.isEmpty(m6673c(a))) {
                return property;
            } else {
                str = "YunOS";
            }
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m6667f() {
        /*
            java.lang.String r0 = "header_device_id_serialNo"
            boolean r0 = com.umeng.commonsdk.config.FieldManager.m7128b(r0)
            r1 = 0
            if (r0 == 0) goto L2d
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 9
            if (r0 < r2) goto L2d
            r2 = 26
            if (r0 < r2) goto L2a
            java.lang.String r0 = "android.os.Build"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r2 = "getSerial"
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L2d
            java.lang.reflect.Method r2 = r0.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L2d
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r0 = r2.invoke(r0, r3)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L2d
            goto L2f
        L2a:
            java.lang.String r0 = android.os.Build.SERIAL
            goto L2f
        L2d:
            java.lang.String r0 = ""
        L2f:
            boolean r2 = com.umeng.commonsdk.statistics.AnalyticsConstants.f34725d
            if (r2 == 0) goto L4e
            java.lang.String r2 = com.umeng.commonsdk.statistics.common.DeviceConfig.f34758a
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "getDeviceId, serial no: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3[r1] = r4
            com.umeng.commonsdk.statistics.common.MLog.m6624b(r2, r3)
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.common.DeviceConfig.m6667f():java.lang.String");
    }

    /* renamed from: g */
    public static boolean m6665g() {
        try {
            Build.class.getMethod("hasSmartBar", new Class[0]);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m6683a(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() != 0) {
                    return false;
                }
            } catch (Throwable unused) {
                return false;
            }
        } else if (context.getPackageManager().checkPermission(str, context.getPackageName()) != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public static String m6671d(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th) {
            if (!AnalyticsConstants.f34725d) {
                return null;
            }
            MLog.m6625b(f34758a, th);
            return null;
        }
    }

    /* renamed from: e */
    public static String m6668e(Context context) {
        try {
            return m6679a(MessageDigest.getInstance("SHA1").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(m6647x(context), 64).signatures[0].toByteArray()))).getEncoded()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m6681a(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        String str2 = null;
        try {
            FileReader fileReader = new FileReader(str);
            try {
                bufferedReader = new BufferedReader(fileReader, 1024);
                try {
                    str2 = bufferedReader.readLine();
                    try {
                        fileReader.close();
                    } catch (Throwable unused) {
                    }
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        fileReader.close();
                    } catch (Throwable unused2) {
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable unused4) {
        }
        return str2;
    }

    /* renamed from: d */
    public static boolean m6670d(Properties properties) {
        return properties.getProperty("ro.build.hw_emui_api_level", null) != null;
    }

    /* renamed from: b */
    public static String m6677b(Context context) {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(m6647x(context), 64).signatures;
            if (signatureArr.length <= 0) {
                return null;
            }
            Signature signature = signatureArr[0];
            MessageDigest messageDigest = MessageDigest.getInstance("SHA");
            messageDigest.update(signature.toByteArray());
            return Base64.encodeToString(messageDigest.digest(), 0).trim();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m6674c(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return m6679a(MessageDigest.getInstance("MD5").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(m6647x(context), 64).signatures[0].toByteArray()))).getEncoded()));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m6676b(Properties properties) {
        try {
            String lowerCase = properties.getProperty("ro.build.display.id").toLowerCase(Locale.getDefault());
            if (lowerCase.contains("flyme os")) {
                return lowerCase.split(" ")[2];
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static int m6682a(Object obj, String str) {
        try {
            Field declaredField = DisplayMetrics.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.getInt(obj);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static String m6679a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0" + hexString;
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase(Locale.getDefault()));
            if (i < bArr.length - 1) {
                sb.append(':');
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static String m6673c(Properties properties) {
        String property = properties.getProperty("ro.yunos.version");
        if (!TextUtils.isEmpty(property)) {
            return property;
        }
        return null;
    }

    /* renamed from: a */
    public static String m6680a(Properties properties) {
        try {
            return properties.getProperty("ro.build.hw_emui_api_level", null);
        } catch (Exception unused) {
            return null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:6:0x001d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static java.util.Properties m6685a() {
        /*
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L29
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L29
            java.io.File r4 = android.os.Environment.getRootDirectory()     // Catch: java.lang.Throwable -> L29
            java.lang.String r5 = "build.prop"
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L29
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L29
            r0.load(r2)     // Catch: java.lang.Throwable -> L20
            r2.close()     // Catch: java.lang.Throwable -> L2f
            goto L2f
        L1d:
            r0 = move-exception
            r1 = r2
            goto L23
        L20:
            r1 = r2
            goto L2a
        L22:
            r0 = move-exception
        L23:
            if (r1 == 0) goto L28
            r1.close()     // Catch: java.lang.Throwable -> L28
        L28:
            throw r0
        L29:
        L2a:
            if (r1 == 0) goto L2f
            r1.close()     // Catch: java.lang.Throwable -> L2f
        L2f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.common.DeviceConfig.m6685a():java.util.Properties");
    }
}
