package com.amap.api.p213a.p214a;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.location.Location;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.imsdk.TIMImageElem;
import java.util.Hashtable;
import java.util.Random;
import org.json.JSONObject;

/* compiled from: Utils.java */
/* renamed from: com.amap.api.a.a.le */
/* loaded from: classes.dex */
public final class C2187le {

    /* renamed from: b */
    private static int f10679b;

    /* renamed from: c */
    private static String[] f10680c;

    /* renamed from: d */
    private static Hashtable<String, Long> f10681d = new Hashtable<>();

    /* renamed from: e */
    private static SparseArray<String> f10682e = null;

    /* renamed from: f */
    private static String[] f10683f = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    /* renamed from: a */
    static WifiManager f10678a = null;

    /* renamed from: g */
    private static boolean f10684g = false;

    /* renamed from: a */
    public static double m14110a(double d) {
        return ((long) (d * 1000000.0d)) / 1000000.0d;
    }

    /* renamed from: a */
    public static float m14109a(float f) {
        return (float) (((long) (f * 100.0d)) / 100.0d);
    }

    /* renamed from: a */
    public static float m14098a(double[] dArr) {
        if (dArr.length != 4) {
            return 0.0f;
        }
        float[] fArr = new float[1];
        Location.distanceBetween(dArr[0], dArr[1], dArr[2], dArr[3], fArr);
        return fArr[0];
    }

    /* renamed from: a */
    public static int m14108a(int i) {
        return (i * 2) - 113;
    }

    /* renamed from: a */
    public static int m14103a(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected()) {
            return networkInfo.getType();
        }
        return -1;
    }

    /* renamed from: a */
    public static long m14111a() {
        return System.currentTimeMillis();
    }

    /* renamed from: a */
    public static Object m14104a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getApplicationContext().getSystemService(str);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "Utils", "getServ");
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m14105a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return m14089c() < 17 ? m14092b(context, "android.provider.Settings$System") : m14092b(context, "android.provider.Settings$Global");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m14101a(String str) {
        return !TextUtils.isEmpty(str) && !"00:00:00:00:00:00".equals(str) && !str.contains(" :");
    }

    /* renamed from: a */
    public static boolean m14100a(JSONObject jSONObject, String str) {
        return C2109gm.m14879a(jSONObject, str);
    }

    /* renamed from: a */
    public static byte[] m14107a(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            bArr = new byte[2];
        }
        bArr[0] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        bArr[1] = (byte) ((i & 65280) >> 8);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m14106a(long j) {
        byte[] bArr = new byte[8];
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) ((j >> (i * 8)) & 255);
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m14099a(byte[] bArr) {
        try {
            return C2109gm.m14873b(bArr);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "Utils", "gz");
            return null;
        }
    }

    /* renamed from: a */
    public static String[] m14102a(TelephonyManager telephonyManager) {
        int i;
        String[] strArr;
        String networkOperator = telephonyManager != null ? telephonyManager.getNetworkOperator() : null;
        String[] strArr2 = {"0", "0"};
        if (!TextUtils.isEmpty(networkOperator) && TextUtils.isDigitsOnly(networkOperator) && networkOperator.length() > 4) {
            strArr2[0] = networkOperator.substring(0, 3);
            char[] charArray = networkOperator.substring(3).toCharArray();
            int i2 = 0;
            while (i2 < charArray.length && Character.isDigit(charArray[i2])) {
                i2++;
            }
            strArr2[1] = networkOperator.substring(3, i2 + 3);
        }
        try {
            i = Integer.parseInt(strArr2[0]);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "Utils", "getMccMnc");
            i = 0;
        }
        if (i == 0) {
            strArr2[0] = "0";
        }
        if (!"0".equals(strArr2[0]) && !"0".equals(strArr2[1])) {
            f10680c = strArr2;
        } else if ("0".equals(strArr2[0]) && "0".equals(strArr2[1]) && (strArr = f10680c) != null) {
            return strArr;
        }
        return strArr2;
    }

    /* renamed from: b */
    public static double m14096b(double d) {
        return ((long) (d * 100.0d)) / 100.0d;
    }

    /* renamed from: b */
    public static long m14097b() {
        return SystemClock.elapsedRealtime();
    }

    /* renamed from: b */
    public static String m14095b(int i) {
        switch (i) {
            case 0:
                return "success";
            case 1:
                return "重要参数为空";
            case 2:
                return "WIFI信息不足";
            case 3:
                return "请求参数获取出现异常";
            case 4:
                return "网络连接异常";
            case 5:
                return "解析数据异常";
            case 6:
                return "定位结果错误";
            case 7:
                return "KEY错误";
            case 8:
                return "其他错误";
            case 9:
                return "初始化异常";
            case 10:
                return "定位服务启动失败";
            case 11:
                return "错误的基站信息，请检查是否插入SIM卡";
            case 12:
                return "缺少定位权限";
            case 13:
                return "网络定位失败，请检查设备是否插入sim卡，是否开启移动网络或开启了wifi模块";
            case 14:
                return "GPS 定位失败，由于设备当前 GPS 状态差,建议持设备到相对开阔的露天场所再次尝试";
            case 15:
                return "当前返回位置为模拟软件返回，请关闭模拟软件，或者在option中设置允许模拟";
            case 16:
            case 17:
            default:
                return "其他错误";
            case 18:
                return "定位失败，飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关";
            case 19:
                return "定位失败，没有检查到SIM卡，并且关闭了WIFI开关，请打开WIFI开关或者插入SIM卡";
        }
    }

    /* renamed from: b */
    public static String m14093b(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(C2184lb.f10669g)) {
            return C2184lb.f10669g;
        }
        CharSequence charSequence = null;
        if (context == null) {
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(AppInfo.m15056c(context), 64);
        } catch (Throwable th) {
            C2184lb.m14130a(th, "Utils", "getAppName part");
            packageInfo = null;
        }
        try {
            if (TextUtils.isEmpty(C2184lb.f10670h)) {
                C2184lb.f10670h = null;
            }
        } catch (Throwable th2) {
            C2184lb.m14130a(th2, "Utils", "getAppName");
        }
        StringBuilder sb = new StringBuilder();
        if (packageInfo != null) {
            if (packageInfo.applicationInfo != null) {
                charSequence = packageInfo.applicationInfo.loadLabel(context.getPackageManager());
            }
            if (charSequence != null) {
                sb.append(charSequence.toString());
            }
            if (!TextUtils.isEmpty(packageInfo.versionName)) {
                sb.append(packageInfo.versionName);
            }
        }
        String c = AppInfo.m15056c(context);
        if (!TextUtils.isEmpty(c)) {
            sb.append(",");
            sb.append(c);
        }
        if (!TextUtils.isEmpty(C2184lb.f10670h)) {
            sb.append(",");
            sb.append(C2184lb.f10670h);
        }
        String sb2 = sb.toString();
        C2184lb.f10669g = sb2;
        return sb2;
    }

    /* renamed from: b */
    public static String m14091b(TelephonyManager telephonyManager) {
        int i = 0;
        if (f10682e == null) {
            SparseArray<String> sparseArray = new SparseArray<>();
            f10682e = sparseArray;
            sparseArray.append(0, "UNKWN");
            f10682e.append(1, "GPRS");
            f10682e.append(2, "EDGE");
            f10682e.append(3, "UMTS");
            f10682e.append(4, "CDMA");
            f10682e.append(5, "EVDO_0");
            f10682e.append(6, "EVDO_A");
            f10682e.append(7, "1xRTT");
            f10682e.append(8, "HSDPA");
            f10682e.append(9, "HSUPA");
            f10682e.append(10, "HSPA");
            f10682e.append(11, "IDEN");
            f10682e.append(12, "EVDO_B");
            f10682e.append(13, "LTE");
            f10682e.append(14, "EHRPD");
            f10682e.append(15, "HSPAP");
        }
        if (telephonyManager != null) {
            i = telephonyManager.getNetworkType();
        }
        return f10682e.get(i, "UNKWN");
    }

    /* renamed from: b */
    private static boolean m14092b(Context context, String str) throws Throwable {
        return ((Integer) Reflect.m14123a(str, "getInt", new Object[]{context.getContentResolver(), ((String) Reflect.m14124a(str, "AIRPLANE_MODE_ON")).toString()}, new Class[]{ContentResolver.class, String.class})).intValue() == 1;
    }

    /* renamed from: b */
    public static byte[] m14094b(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            bArr = new byte[4];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((i >> (i2 * 8)) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        }
        return bArr;
    }

    /* renamed from: b */
    public static byte[] m14090b(String str) {
        return m14107a(m14084d(str), (byte[]) null);
    }

    /* renamed from: c */
    public static int m14089c() {
        int i = f10679b;
        if (i > 0) {
            return i;
        }
        try {
            try {
                return Reflect.m14121b("android.os.Build$VERSION", "SDK_INT");
            } catch (Throwable unused) {
                return 0;
            }
        } catch (Throwable unused2) {
            return Integer.parseInt(Reflect.m14124a("android.os.Build$VERSION", "SDK").toString());
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public static boolean m14088c(Context context) {
        boolean z;
        if (context == null) {
            return true;
        }
        if (f10678a == null) {
            f10678a = (WifiManager) m14104a(context, "wifi");
        }
        try {
            z = f10678a.isWifiEnabled();
        } catch (Throwable unused) {
            z = false;
        }
        if (z || m14089c() <= 17) {
            return z;
        }
        try {
            return "true".equals(String.valueOf(Reflect.m14125a(f10678a, "isScanAlwaysAvailable", new Object[0])));
        } catch (Throwable unused2) {
            return z;
        }
    }

    /* renamed from: c */
    public static byte[] m14087c(String str) {
        return m14094b(m14084d(str), (byte[]) null);
    }

    /* renamed from: d */
    public static int m14084d(String str) throws NumberFormatException {
        return Integer.parseInt(str);
    }

    /* renamed from: d */
    public static String m14086d() {
        return Build.MODEL;
    }

    /* renamed from: d */
    public static String m14085d(Context context) {
        String m = DeviceInfo.m14990m(context);
        if (TextUtils.isEmpty(m) || m.equals("00:00:00:00:00:00")) {
            m = C2185ld.m14120a(context);
        }
        if (TextUtils.isEmpty(m)) {
            m = "00:00:00:00:00:00";
        }
        if (!f10684g) {
            C2185ld.m14119a(context, m);
            f10684g = true;
        }
        return m;
    }

    /* renamed from: e */
    public static byte m14081e(String str) throws NumberFormatException {
        return Byte.parseByte(str);
    }

    /* renamed from: e */
    public static String m14083e() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: e */
    public static boolean m14082e(Context context) {
        return Build.VERSION.SDK_INT >= 28 && context.getApplicationInfo().targetSdkVersion >= 28;
    }

    /* renamed from: f */
    public static int m14080f() {
        return new Random().nextInt(65536) - 32768;
    }
}
