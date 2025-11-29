package com.umeng.commonsdk.p406a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.C16111a;
import com.umeng.commonsdk.statistics.p407a.C16115d;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Locale;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: com.umeng.commonsdk.a.a */
/* loaded from: classes3.dex */
public class C15963a {

    /* renamed from: a */
    public static final String f49534a = "";

    /* renamed from: b */
    public static final String f49535b = "2G/3G";

    /* renamed from: c */
    public static final String f49536c = "Wi-Fi";

    /* renamed from: d */
    public static final int f49537d = 8;

    /* renamed from: e */
    private static final String f49538e = "UMUtils";

    /* renamed from: f */
    private static final String f49539f = "umeng_common_config";

    /* renamed from: g */
    private static final String f49540g = "appkey";

    /* renamed from: h */
    private static final String f49541h = "last_appkey";

    /* renamed from: i */
    private static final String f49542i = "channel";

    /* renamed from: j */
    private static final String f49543j = "ro.miui.ui.version.name";

    /* renamed from: k */
    private static final String f49544k = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* renamed from: l */
    private static final Pattern f49545l = Pattern.compile("UTDID\">([^<]+)");

    /* renamed from: a */
    public static void m24754a(Context context, String str) {
        if (context != null && str != null) {
            try {
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("umeng_common_config", 0);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putString(f49541h, str).commit();
                }
            } catch (Exception e) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "set last app key e is " + e);
                }
                C16030ag.m24421a(context, e);
            } catch (Throwable th) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "set last app key e is " + th);
                }
                C16030ag.m24421a(context, th);
            }
        }
    }

    /* renamed from: a */
    public static String m24755a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("umeng_common_config", 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(f49541h, null);
            }
            return null;
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get last app key e is " + e);
            }
            C16030ag.m24421a(context, e);
            return null;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get last app key e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: b */
    public static synchronized void m24745b(Context context, String str) {
        synchronized (C15963a.class) {
            if (context != null && str != null) {
                try {
                    SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("umeng_common_config", 0);
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("appkey", str).commit();
                    }
                } catch (Exception e) {
                    if (C16111a.f50125f) {
                        Log.e(f49538e, "set app key e is " + e);
                    }
                    C16030ag.m24421a(context, e);
                }
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m24746b(Context context) {
        synchronized (C15963a.class) {
            if (context == null) {
                return null;
            }
            try {
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("umeng_common_config", 0);
                if (sharedPreferences == null) {
                    return null;
                }
                return sharedPreferences.getString("appkey", null);
            } catch (Exception e) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get app key e is " + e);
                }
                C16030ag.m24421a(context, e);
                return null;
            } catch (Throwable th) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get app key e is " + th);
                }
                C16030ag.m24421a(context, th);
                return null;
            }
        }
    }

    /* renamed from: c */
    public static void m24738c(Context context, String str) {
        if (context != null && str != null) {
            try {
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("umeng_common_config", 0);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putString("channel", str).commit();
                }
            } catch (Exception e) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "set channel e is " + e);
                }
                C16030ag.m24421a(context, e);
            } catch (Throwable th) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "set channel e is " + th);
                }
                C16030ag.m24421a(context, th);
            }
        }
    }

    /* renamed from: c */
    public static String m24739c(Context context) {
        if (context == null) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("umeng_common_config", 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString("channel", null);
            }
            return null;
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get channel e is " + e);
            }
            C16030ag.m24421a(context, e);
            return null;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get channel e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: d */
    public static String m24735d(Context context) {
        try {
            if (context == null) {
                return null;
            }
            try {
                try {
                    return (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, context.getApplicationContext());
                } catch (Exception unused) {
                    return m24711y(context);
                }
            } catch (Exception e) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get utiid e is " + e);
                }
                return null;
            }
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get utiid e is " + th);
            }
            return null;
        }
    }

    /* renamed from: y */
    private static String m24711y(Context context) {
        File z;
        if (!(context == null || (z = m24710z(context)) == null || !z.exists())) {
            try {
                FileInputStream fileInputStream = new FileInputStream(z);
                String c = m24737c(m24744b(fileInputStream));
                m24752a(fileInputStream);
                return c;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    private static void m24752a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    private static String m24737c(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f49545l.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: b */
    private static String m24744b(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        char[] cArr = new char[1024];
        StringWriter stringWriter = new StringWriter();
        while (true) {
            int read = inputStreamReader.read(cArr);
            if (-1 == read) {
                return stringWriter.toString();
            }
            stringWriter.write(cArr, 0, read);
        }
    }

    /* renamed from: z */
    private static File m24710z(Context context) {
        if (context != null && m24730f(context, f49544k) && Environment.getExternalStorageState().equals("mounted")) {
            try {
                return new File(Environment.getExternalStorageDirectory().getCanonicalPath(), ".UTSystemConfig/Global/Alvin2.xml");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String[] m24749a(GL10 gl10) {
        try {
            return new String[]{gl10.glGetString(7936), gl10.glGetString(7937)};
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "Could not read gpu infor, e is " + e);
            }
            return new String[0];
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "Could not read gpu infor, e is " + th);
            }
            return new String[0];
        }
    }

    /* renamed from: a */
    public static String m24756a() {
        String str = null;
        try {
            try {
                FileReader fileReader = new FileReader("/proc/cpuinfo");
                try {
                    BufferedReader bufferedReader = new BufferedReader(fileReader, 1024);
                    str = bufferedReader.readLine();
                    bufferedReader.close();
                    fileReader.close();
                } catch (IOException e) {
                    if (C16111a.f50125f) {
                        Log.e(f49538e, "Could not read from file /proc/cpuinfo, e is " + e);
                    }
                }
            } catch (FileNotFoundException e2) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "Could not read from file /proc/cpuinfo, e is " + e2);
                }
            }
            return str != null ? str.substring(str.indexOf(58) + 1).trim() : "";
        } catch (Exception e3) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get cpu e is " + e3);
            }
            return "";
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get cpu e is " + th);
            }
            return "";
        }
    }

    /* renamed from: e */
    public static String m24733e(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (m24730f(context, "android.permission.READ_PHONE_STATE")) {
                return telephonyManager.getSubscriberId();
            }
            return null;
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get imei e is " + e);
            }
            C16030ag.m24421a(context, e);
            return null;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get imei e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: f */
    public static String m24731f(Context context) {
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (m24730f(context, "android.permission.READ_PHONE_STATE")) {
                return telephonyManager.getNetworkOperator();
            }
            return null;
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get registered operator e is " + e);
            }
            C16030ag.m24421a(context, e);
            return null;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get registered operator e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: g */
    public static String m24729g(Context context) {
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return (m24730f(context, "android.permission.READ_PHONE_STATE") && telephonyManager != null) ? telephonyManager.getNetworkOperatorName() : "";
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get network operator e is " + e);
            }
            C16030ag.m24421a(context, e);
            return "";
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get network operator e is " + th);
            }
            C16030ag.m24421a(context, th);
            return "";
        }
    }

    /* renamed from: h */
    public static String m24728h(Context context) {
        if (context == null) {
            return "";
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            return String.valueOf(i2) + "*" + String.valueOf(i);
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get display resolution e is " + e);
            }
            C16030ag.m24421a(context, e);
            return "";
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get display resolution e is " + th);
            }
            C16030ag.m24421a(context, th);
            return "";
        }
    }

    /* renamed from: i */
    public static String[] m24727i(Context context) {
        String[] strArr = {"", ""};
        if (context == null) {
            return strArr;
        }
        try {
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get network access mode e is " + e);
            }
            C16030ag.m24421a(context, e);
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get network access mode e is " + th);
            }
            C16030ag.m24421a(context, th);
        }
        if (!m24730f(context, "android.permission.ACCESS_NETWORK_STATE")) {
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
                return strArr;
            }
            return strArr;
        }
        strArr[0] = "Wi-Fi";
        return strArr;
    }

    /* renamed from: b */
    public static boolean m24747b() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    /* renamed from: j */
    public static Locale m24726j(Context context) {
        Locale locale;
        try {
            if (context == null) {
                return null;
            }
            try {
                Configuration configuration = new Configuration();
                configuration.setToDefaults();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                locale = configuration.locale;
            } catch (Exception e) {
                try {
                    if (C16111a.f50125f) {
                        Log.e(f49538e, "fail to read user config locale, e is " + e);
                    }
                    locale = null;
                } catch (Exception e2) {
                    if (C16111a.f50125f) {
                        Log.e(f49538e, "get locale e is " + e2);
                    }
                    C16030ag.m24421a(context, e2);
                    return null;
                }
            }
            return locale == null ? Locale.getDefault() : locale;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get locale e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: k */
    public static String m24725k(Context context) {
        if (context == null) {
            return null;
        }
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
            if (m24730f(context, "android.permission.ACCESS_WIFI_STATE")) {
                return wifiManager.getConnectionInfo().getMacAddress();
            }
            if (!C16111a.f50125f) {
                return "";
            }
            Log.e(f49538e, "Could not get mac address.[no permission android.permission.ACCESS_WIFI_STATE");
            return "";
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get mac e is " + e);
            }
            C16030ag.m24421a(context, e);
            return null;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get mac e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: l */
    public static String m24724l(Context context) {
        if (context == null) {
            return "Unknown";
        }
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get get operator e is " + e);
            }
            C16030ag.m24421a(context, e);
            return "Unknown";
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get get operator e is " + th);
            }
            C16030ag.m24421a(context, th);
            return "Unknown";
        }
    }

    /* renamed from: m */
    public static String m24723m(Context context) {
        String str;
        if (context == null) {
            return null;
        }
        try {
            try {
                Properties c = m24740c();
                try {
                    String property = c.getProperty(f49543j);
                    if (!TextUtils.isEmpty(property)) {
                        str = "MIUI";
                    } else if (m24736d()) {
                        str = "Flyme";
                    } else if (TextUtils.isEmpty(m24750a(c))) {
                        return property;
                    } else {
                        str = "YunOS";
                    }
                    return str;
                } catch (Exception e) {
                    C16030ag.m24421a(context, e);
                    return null;
                }
            } catch (Exception e2) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get sub os name e is " + e2);
                }
                C16030ag.m24421a(context, e2);
                return null;
            }
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get sub os name e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: n */
    public static String m24722n(Context context) {
        String str;
        if (context == null) {
            return null;
        }
        try {
            try {
                Properties c = m24740c();
                try {
                    String property = c.getProperty(f49543j);
                    if (TextUtils.isEmpty(property)) {
                        try {
                            if (m24736d()) {
                                str = m24742b(c);
                            } else {
                                str = m24750a(c);
                            }
                            return str;
                        } catch (Exception unused) {
                        }
                    }
                    return property;
                } catch (Exception e) {
                    C16030ag.m24421a(context, e);
                    return null;
                }
            } catch (Exception e2) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get sub os version e is " + e2);
                }
                C16030ag.m24421a(context, e2);
                return null;
            }
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get sub os version e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: a */
    private static String m24750a(Properties properties) {
        String property = properties.getProperty("ro.yunos.version");
        if (!TextUtils.isEmpty(property)) {
            return property;
        }
        return null;
    }

    /* renamed from: b */
    private static String m24742b(Properties properties) {
        try {
            String lowerCase = properties.getProperty("ro.build.display.id").toLowerCase(Locale.getDefault());
            if (lowerCase.contains("flyme os")) {
                return lowerCase.split(ConstantUtils.PLACEHOLDER_STR_ONE)[2];
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Properties m24740c() {
        Throwable th;
        FileInputStream fileInputStream;
        Properties properties = new Properties();
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
            } catch (IOException unused) {
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException unused3) {
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            return properties;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
        return properties;
    }

    /* renamed from: d */
    private static boolean m24736d() {
        try {
            Build.class.getMethod("hasSmartBar", new Class[0]);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: o */
    public static String m24721o(Context context) {
        if (context == null) {
            return "Phone";
        }
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3 ? "Tablet" : "Phone";
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get device type e is " + e);
            }
            C16030ag.m24421a(context, e);
            return null;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get device type e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: p */
    public static String m24720p(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get app version code e is " + e);
            }
            return "";
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get app version code e is " + th);
            }
            return "";
        }
    }

    /* renamed from: d */
    public static String m24734d(Context context, String str) {
        if (!(context == null || str == null)) {
            try {
                return String.valueOf(context.getPackageManager().getPackageInfo(str, 0).versionCode);
            } catch (Exception e) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get app version code e is " + e);
                }
            } catch (Throwable th) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get app version code e is " + th);
                }
                return "";
            }
        }
        return "";
    }

    /* renamed from: q */
    public static String m24719q(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get app version name e is " + e);
            }
            return "";
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get app version name e is " + th);
            }
            return "";
        }
    }

    /* renamed from: e */
    public static String m24732e(Context context, String str) {
        if (!(context == null || str == null)) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0).versionName;
            } catch (PackageManager.NameNotFoundException e) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get app version name e is " + e);
                }
                C16030ag.m24421a(context, e);
            } catch (Throwable th) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get app version name e is " + th);
                }
                C16030ag.m24421a(context, th);
                return "";
            }
        }
        return "";
    }

    /* renamed from: f */
    public static boolean m24730f(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() != 0) {
                    return false;
                }
            } catch (Exception e) {
                C16030ag.m24421a(context, e);
                return false;
            }
        } else if (context.getPackageManager().checkPermission(str, context.getPackageName()) != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: r */
    public static String m24718r(Context context) {
        PackageInfo packageInfo;
        CertificateFactory certificateFactory;
        X509Certificate x509Certificate;
        if (context == null) {
            return null;
        }
        try {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(packageInfo.signatures[0].toByteArray());
            try {
                certificateFactory = CertificateFactory.getInstance("X509");
            } catch (CertificateException unused2) {
                certificateFactory = null;
            }
            try {
                x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
            } catch (CertificateException unused3) {
                x509Certificate = null;
            }
            try {
                return m24748a(MessageDigest.getInstance("MD5").digest(x509Certificate.getEncoded()));
            } catch (NoSuchAlgorithmException | CertificateEncodingException unused4) {
                return null;
            }
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get app MD5 signature e is " + e);
            }
            C16030ag.m24421a(context, e);
            return null;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get app MD5 signature e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: a */
    private static String m24748a(byte[] bArr) {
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
            sb.append(hexString.toUpperCase());
            if (i < bArr.length - 1) {
                sb.append(':');
            }
        }
        return sb.toString();
    }

    /* renamed from: s */
    public static boolean m24717s(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
            return false;
        }
    }

    /* renamed from: t */
    public static String m24716t(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get app name e is " + e);
            }
            C16030ag.m24421a(context, e);
            return null;
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get app name e is " + th);
            }
            C16030ag.m24421a(context, th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m24751a(String str) {
        try {
            if (str == null) {
                return null;
            }
            try {
                try {
                    byte[] bytes = str.getBytes();
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.reset();
                    messageDigest.update(bytes);
                    byte[] digest = messageDigest.digest();
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i = 0; i < digest.length; i++) {
                        stringBuffer.append(String.format("%02X", Byte.valueOf(digest[i])));
                    }
                    return stringBuffer.toString();
                } catch (Exception e) {
                    if (C16111a.f50125f) {
                        Log.e(f49538e, "MD5 e is " + e);
                    }
                    return null;
                }
            } catch (Exception unused) {
                return str.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
            }
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "MD5 e is " + th);
            }
            return null;
        }
    }

    /* renamed from: a */
    public static String m24753a(File file) {
        try {
            try {
                byte[] bArr = new byte[1024];
                try {
                    if (!file.isFile()) {
                        return "";
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    FileInputStream fileInputStream = new FileInputStream(file);
                    while (true) {
                        int read = fileInputStream.read(bArr, 0, 1024);
                        if (read != -1) {
                            messageDigest.update(bArr, 0, read);
                        } else {
                            fileInputStream.close();
                            return String.format("%1$032x", new BigInteger(1, messageDigest.digest()));
                        }
                    }
                } catch (Exception unused) {
                    return null;
                }
            } catch (Exception e) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "get file MD5 e is " + e);
                }
                return null;
            }
        } catch (Throwable th) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "get file MD5 e is " + th);
            }
            return null;
        }
    }

    /* renamed from: b */
    public static String m24743b(String str) {
        try {
            try {
                byte[] bytes = str.getBytes();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    messageDigest.update(bytes);
                    return m24741b(messageDigest.digest());
                } catch (Exception unused) {
                    return null;
                }
            } catch (Throwable th) {
                if (C16111a.f50125f) {
                    Log.e(f49538e, "encrypt by SHA1 e is " + th);
                }
                return null;
            }
        } catch (Exception e) {
            if (C16111a.f50125f) {
                Log.e(f49538e, "encrypt by SHA1 e is " + e);
            }
            return null;
        }
    }

    /* renamed from: b */
    private static String m24741b(byte[] bArr) {
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                str = str + "0";
            }
            str = str + hexString;
        }
        return str;
    }

    /* renamed from: u */
    public static String m24715u(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return C15970a.m24685a(context.getApplicationContext(), "umid", (String) null);
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
            return null;
        }
    }

    /* renamed from: v */
    public static String m24714v(Context context) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            Class<?> cls = Class.forName("com.umeng.message.MessageSharedPrefs");
            if (cls == null || (method = cls.getMethod("getInstance", Context.class)) == null || (invoke = method.invoke(cls, applicationContext)) == null || (method2 = cls.getMethod("getDeviceToken", new Class[0])) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null || !(invoke2 instanceof String)) {
                return null;
            }
            return (String) invoke2;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: w */
    public static String m24713w(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null) {
                return null;
            }
            String string = applicationInfo.metaData.getString("UMENG_APPKEY");
            if (string != null) {
                return string.trim();
            }
            C16115d.m23958c(C16111a.f50122c, "getAppkey failed. the applicationinfo is null!");
            return null;
        } catch (Throwable th) {
            C16115d.m23948e(C16111a.f50122c, "Could not read UMENG_APPKEY meta-data from AndroidManifest.xml.", th);
            return null;
        }
    }

    /* renamed from: x */
    public static String m24712x(Context context) {
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("UMENG_CHANNEL")) == null) {
                return null;
            }
            String obj2 = obj.toString();
            if (obj2 != null) {
                return obj2.trim();
            }
            if (!C16111a.f50125f) {
                return null;
            }
            C16115d.m23970a(C16111a.f50122c, "Could not read UMENG_CHANNEL meta-data from AndroidManifest.xml.");
            return null;
        } catch (Throwable th) {
            C16115d.m23948e(C16111a.f50122c, "Could not read UMENG_CHANNEL meta-data from AndroidManifest.xml.", th);
            return null;
        }
    }
}
