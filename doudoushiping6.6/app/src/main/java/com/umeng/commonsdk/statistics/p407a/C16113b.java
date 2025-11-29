package com.umeng.commonsdk.statistics.p407a;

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
import com.blankj.utilcode.p116a.C3550e;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.commonsdk.statistics.C16111a;
import com.umeng.socialize.net.utils.C16443b;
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
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.umeng.commonsdk.statistics.a.b */
/* loaded from: classes3.dex */
public class C16113b {

    /* renamed from: a */
    protected static final String f50131a = "com.umeng.commonsdk.statistics.a.b";

    /* renamed from: b */
    public static final String f50132b = "";

    /* renamed from: c */
    public static final String f50133c = "2G/3G";

    /* renamed from: d */
    public static final String f50134d = "Wi-Fi";

    /* renamed from: e */
    public static final int f50135e = 8;

    /* renamed from: f */
    private static final String f50136f = "ro.miui.ui.version.name";

    /* renamed from: g */
    private static final String f50137g = "ro.build.hw_emui_api_level";

    /* renamed from: a */
    public static String m24026a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null || !m24025a(context, "android.permission.READ_PHONE_STATE")) {
                return null;
            }
            return telephonyManager.getDeviceId();
        } catch (Exception e) {
            if (!C16111a.f50125f) {
                return null;
            }
            C16115d.m23959c("No IMEI.", e);
            return null;
        }
    }

    /* renamed from: b */
    public static String m24018b(Context context) {
        String str = null;
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null && m24025a(context, "android.permission.READ_PHONE_STATE")) {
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
                if (C16111a.f50125f) {
                    C16115d.m23959c("No IMEI.", e);
                }
            }
        }
        return str;
    }

    /* renamed from: c */
    public static String m24015c(Context context) {
        if (context != null) {
            try {
                return Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            } catch (Exception unused) {
                if (C16111a.f50125f) {
                    C16115d.m23955d("can't read android id");
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m24027a() {
        if (Build.VERSION.SDK_INT < 9) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        try {
            Class<?> cls = Class.forName("android.os.Build");
            return (String) cls.getMethod("getSerial", new Class[0]).invoke(cls, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static String m24012d(Context context) {
        return C15963a.m24720p(context);
    }

    /* renamed from: e */
    public static String m24009e(Context context) {
        return C15963a.m24719q(context);
    }

    /* renamed from: a */
    public static boolean m24025a(Context context, String str) {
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

    /* renamed from: a */
    public static String[] m24021a(GL10 gl10) {
        try {
            return new String[]{gl10.glGetString(7936), gl10.glGetString(7937)};
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                C16115d.m23948e(f50131a, "Could not read gpu infor:", th);
            }
            return new String[0];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[Catch: Throwable -> 0x006f, TryCatch #0 {Throwable -> 0x006f, blocks: (B:3:0x0001, B:4:0x0005, B:6:0x000b, B:8:0x001e, B:10:0x002a, B:12:0x0030, B:15:0x0034, B:18:0x003f, B:19:0x0055, B:21:0x005b, B:22:0x0063), top: B:25:0x0001 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m24016c() {
        /*
            r0 = 0
            java.util.Enumeration r1 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: java.lang.Throwable -> L6f
        L5:
            boolean r2 = r1.hasMoreElements()     // Catch: java.lang.Throwable -> L6f
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r1.nextElement()     // Catch: java.lang.Throwable -> L6f
            java.net.NetworkInterface r2 = (java.net.NetworkInterface) r2     // Catch: java.lang.Throwable -> L6f
            java.lang.String r3 = "wlan0"
            java.lang.String r4 = r2.getName()     // Catch: java.lang.Throwable -> L6f
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L6f
            if (r3 != 0) goto L2a
            java.lang.String r3 = "eth0"
            java.lang.String r4 = r2.getName()     // Catch: java.lang.Throwable -> L6f
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L6f
            if (r3 == 0) goto L5
        L2a:
            byte[] r1 = r2.getHardwareAddress()     // Catch: java.lang.Throwable -> L6f
            if (r1 == 0) goto L6f
            int r2 = r1.length     // Catch: java.lang.Throwable -> L6f
            if (r2 != 0) goto L34
            goto L6f
        L34:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6f
            r2.<init>()     // Catch: java.lang.Throwable -> L6f
            int r3 = r1.length     // Catch: java.lang.Throwable -> L6f
            r4 = 0
            r5 = 0
        L3c:
            r6 = 1
            if (r5 >= r3) goto L55
            r7 = r1[r5]     // Catch: java.lang.Throwable -> L6f
            java.lang.String r8 = "%02X:"
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L6f
            java.lang.Byte r7 = java.lang.Byte.valueOf(r7)     // Catch: java.lang.Throwable -> L6f
            r6[r4] = r7     // Catch: java.lang.Throwable -> L6f
            java.lang.String r6 = java.lang.String.format(r8, r6)     // Catch: java.lang.Throwable -> L6f
            r2.append(r6)     // Catch: java.lang.Throwable -> L6f
            int r5 = r5 + 1
            goto L3c
        L55:
            int r1 = r2.length()     // Catch: java.lang.Throwable -> L6f
            if (r1 <= 0) goto L63
            int r1 = r2.length()     // Catch: java.lang.Throwable -> L6f
            int r1 = r1 - r6
            r2.deleteCharAt(r1)     // Catch: java.lang.Throwable -> L6f
        L63:
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L6f
            java.util.Locale r2 = java.util.Locale.getDefault()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = r1.toLowerCase(r2)     // Catch: java.lang.Throwable -> L6f
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.p407a.C16113b.m24016c():java.lang.String");
    }

    /* renamed from: d */
    private static String m24013d() {
        try {
            for (String str : new String[]{"/sys/class/net/wlan0/address", "/sys/class/net/eth0/address", "/sys/devices/virtual/net/wlan0/address"}) {
                String a = m24023a(str);
                if (a != null) {
                    return a;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m24023a(String str) {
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

    /* renamed from: b */
    public static String m24019b() {
        String str = null;
        try {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader, 1024);
            str = bufferedReader.readLine();
            bufferedReader.close();
            fileReader.close();
        } catch (FileNotFoundException e) {
            C16115d.m23948e(f50131a, "Could not open file /proc/cpuinfo", e);
        }
        return str != null ? str.substring(str.indexOf(58) + 1).trim() : "";
    }

    /* renamed from: f */
    public static String m24007f(Context context) {
        if (C16111a.m24049a() == 2) {
            return m24035B(context);
        }
        return m24036A(context);
    }

    /* renamed from: g */
    public static String m24005g(Context context) {
        return C16114c.m23976b(m24007f(context));
    }

    /* renamed from: h */
    public static String m24004h(Context context) {
        if (context == null || m24003i(context) == null) {
            return null;
        }
        int i = context.getResources().getConfiguration().mcc;
        int i2 = context.getResources().getConfiguration().mnc;
        if (i == 0) {
            return null;
        }
        String valueOf = String.valueOf(i2);
        if (i2 < 10) {
            valueOf = String.format("%02d", Integer.valueOf(i2));
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.valueOf(i));
        stringBuffer.append(valueOf);
        return stringBuffer.toString();
    }

    /* renamed from: i */
    public static String m24003i(Context context) {
        if (context == null) {
            return null;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (m24025a(context, "android.permission.READ_PHONE_STATE")) {
            return telephonyManager.getSubscriberId();
        }
        return null;
    }

    /* renamed from: j */
    public static String m24002j(Context context) {
        if (context == null) {
            return null;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (m24025a(context, "android.permission.READ_PHONE_STATE")) {
            return telephonyManager.getNetworkOperator();
        }
        return null;
    }

    /* renamed from: k */
    public static String m24001k(Context context) {
        if (context == null) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (m24025a(context, "android.permission.READ_PHONE_STATE") && telephonyManager != null) {
                return telephonyManager.getNetworkOperatorName();
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* renamed from: l */
    public static String m24000l(Context context) {
        if (context == null) {
            return "";
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            return String.valueOf(i2) + "*" + String.valueOf(i);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: m */
    public static String[] m23999m(Context context) {
        String[] strArr = {"", ""};
        if (context == null) {
            return strArr;
        }
        if (!m24025a(context, "android.permission.ACCESS_NETWORK_STATE")) {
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
            return strArr;
        }
        strArr[0] = "Wi-Fi";
        return strArr;
    }

    /* renamed from: n */
    public static boolean m23998n(Context context) {
        if (context == null) {
            return false;
        }
        return "Wi-Fi".equals(m23999m(context)[0]);
    }

    /* renamed from: o */
    public static boolean m23997o(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return false;
        }
        try {
            if (!(!m24025a(context, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null)) {
                return activeNetworkInfo.isConnectedOrConnecting();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: p */
    public static int m23996p(Context context) {
        if (context == null) {
            return 8;
        }
        try {
            Calendar calendar = Calendar.getInstance(m24030G(context));
            if (calendar != null) {
                return calendar.getTimeZone().getRawOffset() / C3550e.f10644d;
            }
        } catch (Throwable th) {
            C16115d.m23960c(f50131a, "error in getTimeZone", th);
        }
        return 8;
    }

    /* renamed from: q */
    public static boolean m23995q(Context context) {
        if (context == null) {
            return false;
        }
        String a = C15970a.m24685a(context, "country", "");
        if (!TextUtils.isEmpty(a)) {
            return a.equals("cn");
        }
        if (m24003i(context) == null) {
            String str = m23994r(context)[0];
            if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("cn")) {
                return true;
            }
        } else {
            int i = context.getResources().getConfiguration().mcc;
            if (i == 460 || i == 461) {
                return true;
            }
            if (i == 0) {
                String str2 = m23994r(context)[0];
                if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase("cn")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: r */
    public static String[] m23994r(Context context) {
        String[] strArr = {"Unknown", "Unknown"};
        if (context == null) {
            return strArr;
        }
        try {
            Locale G = m24030G(context);
            if (G != null) {
                strArr[0] = G.getCountry();
                strArr[1] = G.getLanguage();
            }
            if (TextUtils.isEmpty(strArr[0])) {
                strArr[0] = "Unknown";
            }
            if (TextUtils.isEmpty(strArr[1])) {
                strArr[1] = "Unknown";
            }
            return strArr;
        } catch (Throwable th) {
            C16115d.m23948e(f50131a, "error in getLocaleInfo", th);
            return strArr;
        }
    }

    /* renamed from: G */
    private static Locale m24030G(Context context) {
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
            C16115d.m23958c(f50131a, "fail to read user config locale");
            locale = null;
        }
        return locale == null ? Locale.getDefault() : locale;
    }

    /* renamed from: s */
    public static String m23993s(Context context) {
        String str;
        if (context == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 23) {
            return m24029H(context);
        }
        if (Build.VERSION.SDK_INT == 23) {
            str = m24016c();
            if (TextUtils.isEmpty(str)) {
                if (C16111a.f50123d) {
                    return m24013d();
                }
                return m24029H(context);
            }
        } else {
            str = m24016c();
            if (TextUtils.isEmpty(str)) {
                return m24029H(context);
            }
        }
        return str;
    }

    /* renamed from: H */
    private static String m24029H(Context context) {
        if (context == null) {
            return "";
        }
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
            if (m24025a(context, "android.permission.ACCESS_WIFI_STATE")) {
                return wifiManager.getConnectionInfo().getMacAddress();
            }
            if (C16111a.f50125f) {
                C16115d.m23946e(f50131a, "Could not get mac address.[no permission android.permission.ACCESS_WIFI_STATE");
            }
            return "";
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                String str = f50131a;
                C16115d.m23946e(str, "Could not get mac address." + th.toString());
            }
            return "";
        }
    }

    /* renamed from: t */
    public static int[] m23992t(Context context) {
        int i;
        int i2;
        if (context == null) {
            return null;
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            if ((context.getApplicationInfo().flags & 8192) == 0) {
                i = m24024a(displayMetrics, "noncompatWidthPixels");
                i2 = m24024a(displayMetrics, "noncompatHeightPixels");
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
            if (C16111a.f50125f) {
                C16115d.m23948e(f50131a, "read resolution fail", th);
            }
            return null;
        }
    }

    /* renamed from: a */
    private static int m24024a(Object obj, String str) {
        try {
            Field declaredField = DisplayMetrics.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.getInt(obj);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: u */
    public static String m23991u(Context context) {
        if (context == null) {
            return null;
        }
        return context.getPackageName();
    }

    /* renamed from: v */
    public static String m23990v(Context context) {
        try {
            return m24020a(MessageDigest.getInstance("SHA1").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(m23991u(context), 64).signatures[0].toByteArray()))).getEncoded()));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: w */
    public static String m23989w(Context context) {
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(m23991u(context), 64).signatures;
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

    /* renamed from: x */
    public static String m23988x(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return m24020a(MessageDigest.getInstance("MD5").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(m23991u(context), 64).signatures[0].toByteArray()))).getEncoded()));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m24020a(byte[] bArr) {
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

    /* renamed from: y */
    public static String m23987y(Context context) {
        return context == null ? "" : context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
    }

    /* renamed from: z */
    public static String m23986z(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th) {
            if (!C16111a.f50125f) {
                return null;
            }
            C16115d.m23971a(f50131a, th);
            return null;
        }
    }

    /* renamed from: A */
    public static String m24036A(Context context) {
        if (context == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 23) {
            String I = m24028I(context);
            if (!TextUtils.isEmpty(I)) {
                return I;
            }
            if (C16111a.f50125f) {
                C16115d.m23946e(f50131a, "No IMEI.");
            }
            String H = m24029H(context);
            if (!TextUtils.isEmpty(H)) {
                return H;
            }
            String string = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            if (C16111a.f50125f) {
                String str = f50131a;
                C16115d.m23970a(str, "getDeviceId, ANDROID_ID: " + string);
            }
            return TextUtils.isEmpty(string) ? m24010e() : string;
        } else if (Build.VERSION.SDK_INT == 23) {
            String I2 = m24028I(context);
            if (!TextUtils.isEmpty(I2)) {
                return I2;
            }
            String c = m24016c();
            if (TextUtils.isEmpty(c)) {
                if (C16111a.f50123d) {
                    c = m24013d();
                } else {
                    c = m24029H(context);
                }
            }
            if (C16111a.f50125f) {
                String str2 = f50131a;
                C16115d.m23970a(str2, "getDeviceId, MAC: " + c);
            }
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
            String string2 = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            if (C16111a.f50125f) {
                String str3 = f50131a;
                C16115d.m23970a(str3, "getDeviceId, ANDROID_ID: " + string2);
            }
            return TextUtils.isEmpty(string2) ? m24010e() : string2;
        } else {
            String I3 = m24028I(context);
            if (!TextUtils.isEmpty(I3)) {
                return I3;
            }
            String e = m24010e();
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            String string3 = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            if (C16111a.f50125f) {
                String str4 = f50131a;
                C16115d.m23970a(str4, "getDeviceId, ANDROID_ID: " + string3);
            }
            if (!TextUtils.isEmpty(string3)) {
                return string3;
            }
            String c2 = m24016c();
            if (!TextUtils.isEmpty(c2)) {
                return c2;
            }
            String H2 = m24029H(context);
            if (!C16111a.f50125f) {
                return H2;
            }
            String str5 = f50131a;
            C16115d.m23970a(str5, "getDeviceId, MAC: " + H2);
            return H2;
        }
    }

    /* renamed from: B */
    public static String m24035B(Context context) {
        if (context == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 23) {
            String string = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            if (C16111a.f50125f) {
                String str = f50131a;
                C16115d.m23970a(str, "getDeviceId, ANDROID_ID: " + string);
            }
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String H = m24029H(context);
            if (C16111a.f50125f) {
                String str2 = f50131a;
                C16115d.m23970a(str2, "getDeviceId, MAC: " + H);
            }
            if (!TextUtils.isEmpty(H)) {
                return H;
            }
            String e = m24010e();
            return TextUtils.isEmpty(e) ? m24028I(context) : e;
        } else if (Build.VERSION.SDK_INT == 23) {
            String string2 = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            if (C16111a.f50125f) {
                String str3 = f50131a;
                C16115d.m23970a(str3, "getDeviceId, ANDROID_ID: " + string2);
            }
            if (!TextUtils.isEmpty(string2)) {
                return string2;
            }
            String c = m24016c();
            if (TextUtils.isEmpty(c)) {
                if (C16111a.f50123d) {
                    c = m24013d();
                } else {
                    c = m24029H(context);
                }
            }
            if (C16111a.f50125f) {
                String str4 = f50131a;
                C16115d.m23970a(str4, "getDeviceId, MAC: " + c);
            }
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
            String e2 = m24010e();
            return TextUtils.isEmpty(e2) ? m24028I(context) : e2;
        } else {
            String string3 = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            if (C16111a.f50125f) {
                String str5 = f50131a;
                C16115d.m23970a(str5, "getDeviceId: ANDROID_ID: " + string3);
            }
            if (!TextUtils.isEmpty(string3)) {
                return string3;
            }
            String e3 = m24010e();
            if (!TextUtils.isEmpty(e3)) {
                return e3;
            }
            String I = m24028I(context);
            if (!TextUtils.isEmpty(I)) {
                return I;
            }
            String c2 = m24016c();
            if (!TextUtils.isEmpty(c2)) {
                return c2;
            }
            String H2 = m24029H(context);
            if (!C16111a.f50125f) {
                return H2;
            }
            String str6 = f50131a;
            C16115d.m23970a(str6, "getDeviceId, MAC: " + H2);
            return H2;
        }
    }

    /* renamed from: I */
    private static String m24028I(Context context) {
        TelephonyManager telephonyManager;
        String str;
        Throwable th;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return "";
        }
        try {
        } catch (Throwable th2) {
            th = th2;
            str = "";
        }
        if (!m24025a(context, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        str = telephonyManager.getDeviceId();
        try {
            if (C16111a.f50125f) {
                String str2 = f50131a;
                C16115d.m23970a(str2, "getDeviceId, IMEI: " + str);
            }
        } catch (Throwable th3) {
            th = th3;
            if (C16111a.f50125f) {
                C16115d.m23954d(f50131a, "No IMEI.", th);
            }
            return str;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m24010e() {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 0
            r2 = 9
            if (r0 < r2) goto L27
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r0 < r2) goto L24
            java.lang.String r0 = "android.os.Build"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = "getSerial"
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L27
            java.lang.reflect.Method r2 = r0.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L27
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L27
            java.lang.Object r0 = r2.invoke(r0, r3)     // Catch: java.lang.Throwable -> L27
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L27
            goto L29
        L24:
            java.lang.String r0 = android.os.Build.SERIAL
            goto L29
        L27:
            java.lang.String r0 = ""
        L29:
            boolean r2 = com.umeng.commonsdk.statistics.C16111a.f50125f
            if (r2 == 0) goto L48
            java.lang.String r2 = com.umeng.commonsdk.statistics.p407a.C16113b.f50131a
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "getDeviceId, serial no: "
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r3[r1] = r4
            com.umeng.commonsdk.statistics.p407a.C16115d.m23970a(r2, r3)
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.p407a.C16113b.m24010e():java.lang.String");
    }

    /* renamed from: C */
    public static String m24034C(Context context) {
        Properties f = m24008f();
        try {
            String property = f.getProperty(f50136f);
            return TextUtils.isEmpty(property) ? m24006g() ? "Flyme" : m24011d(f) ? "Emui" : !TextUtils.isEmpty(m24022a(f)) ? "YunOS" : property : "MIUI";
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static String m24033D(Context context) {
        Properties f = m24008f();
        try {
            String property = f.getProperty(f50136f);
            if (!TextUtils.isEmpty(property)) {
                return property;
            }
            try {
                if (m24006g()) {
                    property = m24017b(f);
                } else if (m24011d(f)) {
                    property = m24014c(f);
                } else {
                    property = m24022a(f);
                }
                return property;
            } catch (Throwable unused) {
                return property;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m24022a(Properties properties) {
        String property = properties.getProperty("ro.yunos.version");
        if (!TextUtils.isEmpty(property)) {
            return property;
        }
        return null;
    }

    /* renamed from: b */
    private static String m24017b(Properties properties) {
        try {
            String lowerCase = properties.getProperty("ro.build.display.id").toLowerCase(Locale.getDefault());
            if (lowerCase.contains("flyme os")) {
                return lowerCase.split(ConstantUtils.PLACEHOLDER_STR_ONE)[2];
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static String m24014c(Properties properties) {
        try {
            return properties.getProperty(f50137g, null);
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
    /* renamed from: f */
    private static java.util.Properties m24008f() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.p407a.C16113b.m24008f():java.util.Properties");
    }

    /* renamed from: g */
    private static boolean m24006g() {
        try {
            Build.class.getMethod("hasSmartBar", new Class[0]);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    private static boolean m24011d(Properties properties) {
        return properties.getProperty(f50137g, null) != null;
    }

    /* renamed from: E */
    public static String m24032E(Context context) {
        if (context == null) {
            return "Phone";
        }
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3 ? "Tablet" : "Phone";
    }

    /* renamed from: F */
    public static String m24031F(Context context) {
        String str = null;
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null && m24025a(context, "android.permission.READ_PHONE_STATE")) {
                str = telephonyManager.getDeviceId();
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String string = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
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
}
