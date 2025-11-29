package com.p232b;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.tencent.connect.common.Constants;
import com.tencent.imsdk.TIMImageElem;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Random;
import org.json.JSONObject;

/* compiled from: Utils.java */
/* renamed from: com.b.cu */
/* loaded from: classes.dex */
public final class C2613cu {

    /* renamed from: b */
    private static int f13000b;

    /* renamed from: c */
    private static String[] f13001c;

    /* renamed from: d */
    private static Hashtable<String, Long> f13002d = new Hashtable<>();

    /* renamed from: e */
    private static SparseArray<String> f13003e = null;

    /* renamed from: f */
    private static String[] f13004f = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    /* renamed from: a */
    static WifiManager f12999a = null;

    /* renamed from: g */
    private static boolean f13005g = false;

    /* renamed from: a */
    public static double m12011a(double d) {
        return ((long) (d * 1000000.0d)) / 1000000.0d;
    }

    /* renamed from: a */
    public static float m12010a(float f) {
        return (float) (((long) (f * 100.0d)) / 100.0d);
    }

    /* renamed from: a */
    public static float m11997a(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        return m11990a(new double[]{aMapLocation.getLatitude(), aMapLocation.getLongitude(), aMapLocation2.getLatitude(), aMapLocation2.getLongitude()});
    }

    /* renamed from: a */
    public static float m11996a(DPoint dPoint, DPoint dPoint2) {
        return m11990a(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), dPoint2.getLatitude(), dPoint2.getLongitude()});
    }

    /* renamed from: a */
    public static float m11990a(double[] dArr) {
        if (dArr.length != 4) {
            return 0.0f;
        }
        float[] fArr = new float[1];
        Location.distanceBetween(dArr[0], dArr[1], dArr[2], dArr[3], fArr);
        return fArr[0];
    }

    /* renamed from: a */
    public static int m12009a(int i) {
        return (i * 2) - 113;
    }

    /* renamed from: a */
    public static int m12000a(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected()) {
            return networkInfo.getType();
        }
        return -1;
    }

    /* renamed from: a */
    public static long m12012a() {
        return System.currentTimeMillis();
    }

    /* renamed from: a */
    public static Object m12003a(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getApplicationContext().getSystemService(str);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Utils", "getServ");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m12005a(long r4, java.lang.String r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L_0x0008
            java.lang.String r6 = "yyyy-MM-dd HH:mm:ss"
        L_0x0008:
            r0 = 0
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat     // Catch: Throwable -> 0x0016
            java.util.Locale r2 = java.util.Locale.CHINA     // Catch: Throwable -> 0x0016
            r1.<init>(r6, r2)     // Catch: Throwable -> 0x0016
            r1.applyPattern(r6)     // Catch: Throwable -> 0x0014
            goto L_0x001f
        L_0x0014:
            r6 = move-exception
            goto L_0x0018
        L_0x0016:
            r6 = move-exception
            r1 = r0
        L_0x0018:
            java.lang.String r0 = "Utils"
            java.lang.String r2 = "formatUTC"
            com.p232b.C2607cm.m12093a(r6, r0, r2)
        L_0x001f:
            r2 = 0
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 > 0) goto L_0x0029
            long r4 = java.lang.System.currentTimeMillis()
        L_0x0029:
            if (r1 != 0) goto L_0x002e
            java.lang.String r4 = "NULL"
            return r4
        L_0x002e:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = r1.format(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2613cu.m12005a(long, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static boolean m12006a(long j, long j2) {
        String a = m12005a(j, "yyyyMMddHH");
        String a2 = m12005a(j2, "yyyyMMddHH");
        if ("NULL".equals(a) || "NULL".equals(a2)) {
            return false;
        }
        return a.equals(a2);
    }

    /* renamed from: a */
    public static boolean m12004a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return m11978c() < 17 ? m11974c(context, "android.provider.Settings$System") : m11974c(context, "android.provider.Settings$Global");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m12002a(SQLiteDatabase sQLiteDatabase, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String replace = "2.0.201501131131".replace(".", "");
        if (sQLiteDatabase != null) {
            Cursor cursor = null;
            try {
                if (sQLiteDatabase.isOpen()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SELECT count(*) as c FROM sqlite_master WHERE type = 'table' AND name = '");
                    sb.append(str.trim());
                    sb.append(replace);
                    sb.append("' ");
                    cursor = sQLiteDatabase.rawQuery(sb.toString(), null);
                    boolean z = cursor != null && cursor.moveToFirst() && cursor.getInt(0) > 0;
                    sb.delete(0, sb.length());
                    if (cursor == null) {
                        return z;
                    }
                    cursor.close();
                    return z;
                }
            } catch (Throwable unused) {
                if (cursor != null) {
                    cursor.close();
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m12001a(Location location, int i) {
        Bundle extras = location.getExtras();
        if ((extras != null ? extras.getInt("satellites") : 0) <= 0) {
            return true;
        }
        return i == 0 && location.getAltitude() == 0.0d && location.getBearing() == 0.0f && location.getSpeed() == 0.0f;
    }

    /* renamed from: a */
    public static boolean m11998a(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            return m11981b(aMapLocation);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m11995a(AMapLocationServer aMapLocationServer) {
        if (aMapLocationServer != null && !Constants.VIA_SHARE_TYPE_PUBLISHVIDEO.equals(aMapLocationServer.m12642d()) && !"5".equals(aMapLocationServer.m12642d()) && !Constants.VIA_SHARE_TYPE_INFO.equals(aMapLocationServer.m12642d())) {
            return m11981b(aMapLocationServer);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m11994a(String str) {
        return !TextUtils.isEmpty(str) && !"00:00:00:00:00:00".equals(str) && !str.contains(" :");
    }

    /* renamed from: a */
    public static boolean m11993a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ArrayList<String> d = m11969d(str);
            String[] split = str2.toString().split("#");
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < split.length; i3++) {
                if (split[i3].contains(",nb") || split[i3].contains(",access")) {
                    i++;
                    if (d.contains(split[i3])) {
                        i2++;
                    }
                }
            }
            if (i2 * 2 >= (d.size() + i) * 0.618d) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m11992a(JSONObject jSONObject, String str) {
        return C2653do.m11721a(jSONObject, str);
    }

    /* renamed from: a */
    public static byte[] m12008a(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            bArr = new byte[2];
        }
        bArr[0] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        bArr[1] = (byte) ((i & 65280) >> 8);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m12007a(long j) {
        byte[] bArr = new byte[8];
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) ((j >> (i * 8)) & 255);
        }
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m11991a(byte[] bArr) {
        try {
            return C2653do.m11716b(bArr);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Utils", "gz");
            return null;
        }
    }

    /* renamed from: a */
    public static String[] m11999a(TelephonyManager telephonyManager) {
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
            C2607cm.m12093a(th, "Utils", "getMccMnc");
            i = 0;
        }
        if (i == 0) {
            strArr2[0] = "0";
        }
        if (!"0".equals(strArr2[0]) && !"0".equals(strArr2[1])) {
            f13001c = strArr2;
        } else if ("0".equals(strArr2[0]) && "0".equals(strArr2[1]) && (strArr = f13001c) != null) {
            return strArr;
        }
        return strArr2;
    }

    /* renamed from: b */
    public static double m11988b(double d) {
        return ((long) (d * 100.0d)) / 100.0d;
    }

    /* renamed from: b */
    public static long m11989b() {
        return SystemClock.elapsedRealtime();
    }

    /* renamed from: b */
    public static String m11987b(int i) {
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
    public static String m11984b(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(C2607cm.f12959g)) {
            return C2607cm.f12959g;
        }
        CharSequence charSequence = null;
        if (context == null) {
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(C2627dd.m11855c(context), 64);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Utils", "getAppName part");
            packageInfo = null;
        }
        try {
            if (TextUtils.isEmpty(C2607cm.f12960h)) {
                C2607cm.f12960h = null;
            }
        } catch (Throwable th2) {
            C2607cm.m12093a(th2, "Utils", "getAppName");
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
        String c = C2627dd.m11855c(context);
        if (!TextUtils.isEmpty(c)) {
            sb.append(",");
            sb.append(c);
        }
        if (!TextUtils.isEmpty(C2607cm.f12960h)) {
            sb.append(",");
            sb.append(C2607cm.f12960h);
        }
        String sb2 = sb.toString();
        C2607cm.f12959g = sb2;
        return sb2;
    }

    /* renamed from: b */
    public static String m11982b(TelephonyManager telephonyManager) {
        int i = 0;
        if (f13003e == null) {
            SparseArray<String> sparseArray = new SparseArray<>();
            f13003e = sparseArray;
            sparseArray.append(0, "UNKWN");
            f13003e.append(1, "GPRS");
            f13003e.append(2, "EDGE");
            f13003e.append(3, "UMTS");
            f13003e.append(4, "CDMA");
            f13003e.append(5, "EVDO_0");
            f13003e.append(6, "EVDO_A");
            f13003e.append(7, "1xRTT");
            f13003e.append(8, "HSDPA");
            f13003e.append(9, "HSUPA");
            f13003e.append(10, "HSPA");
            f13003e.append(11, "IDEN");
            f13003e.append(12, "EVDO_B");
            f13003e.append(13, "LTE");
            f13003e.append(14, "EHRPD");
            f13003e.append(15, "HSPAP");
        }
        if (telephonyManager != null) {
            i = telephonyManager.getNetworkType();
        }
        return f13003e.get(i, "UNKWN");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ad, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:?, code lost:
        return;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m11979b(java.lang.String r7, java.lang.String r8) {
        /*
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: Throwable -> 0x00b9
            r1.<init>(r7)     // Catch: Throwable -> 0x00b9
            boolean r7 = r1.exists()     // Catch: Throwable -> 0x00b9
            if (r7 == 0) goto L_0x00b6
            boolean r7 = r1.isDirectory()     // Catch: Throwable -> 0x00b9
            if (r7 == 0) goto L_0x0014
            goto L_0x00b6
        L_0x0014:
            java.lang.String r7 = java.io.File.separator     // Catch: Throwable -> 0x00b9
            boolean r7 = r8.endsWith(r7)     // Catch: Throwable -> 0x00b9
            if (r7 != 0) goto L_0x002d
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: Throwable -> 0x00b9
            r7.<init>()     // Catch: Throwable -> 0x00b9
            r7.append(r8)     // Catch: Throwable -> 0x00b9
            java.lang.String r8 = java.io.File.separator     // Catch: Throwable -> 0x00b9
            r7.append(r8)     // Catch: Throwable -> 0x00b9
            java.lang.String r8 = r7.toString()     // Catch: Throwable -> 0x00b9
        L_0x002d:
            java.util.zip.ZipInputStream r7 = new java.util.zip.ZipInputStream     // Catch: Throwable -> 0x00b9
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: Throwable -> 0x00b9
            r2.<init>(r1)     // Catch: Throwable -> 0x00b9
            r7.<init>(r2)     // Catch: Throwable -> 0x00b9
        L_0x0037:
            java.util.zip.ZipEntry r1 = r7.getNextEntry()     // Catch: Throwable -> 0x00b2
            if (r1 == 0) goto L_0x00a7
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r2]     // Catch: all -> 0x009c, Exception -> 0x00a3
            java.lang.String r4 = r1.getName()     // Catch: all -> 0x009c, Exception -> 0x00a3
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: all -> 0x009c, Exception -> 0x00a3
            if (r5 != 0) goto L_0x00a7
            java.lang.String r5 = "../"
            boolean r5 = r4.contains(r5)     // Catch: all -> 0x009c, Exception -> 0x00a3
            if (r5 == 0) goto L_0x0054
            goto L_0x00a7
        L_0x0054:
            boolean r1 = r1.isDirectory()     // Catch: all -> 0x009c, Exception -> 0x00a3
            if (r1 == 0) goto L_0x005b
            goto L_0x0037
        L_0x005b:
            java.io.File r1 = new java.io.File     // Catch: all -> 0x009c, Exception -> 0x00a3
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x009c, Exception -> 0x00a3
            r5.<init>()     // Catch: all -> 0x009c, Exception -> 0x00a3
            r5.append(r8)     // Catch: all -> 0x009c, Exception -> 0x00a3
            r5.append(r4)     // Catch: all -> 0x009c, Exception -> 0x00a3
            java.lang.String r4 = r5.toString()     // Catch: all -> 0x009c, Exception -> 0x00a3
            r1.<init>(r4)     // Catch: all -> 0x009c, Exception -> 0x00a3
            java.io.File r4 = new java.io.File     // Catch: all -> 0x009c, Exception -> 0x00a3
            java.lang.String r5 = r1.getParent()     // Catch: all -> 0x009c, Exception -> 0x00a3
            r4.<init>(r5)     // Catch: all -> 0x009c, Exception -> 0x00a3
            boolean r5 = r4.exists()     // Catch: all -> 0x009c, Exception -> 0x00a3
            if (r5 != 0) goto L_0x0081
            r4.mkdirs()     // Catch: all -> 0x009c, Exception -> 0x00a3
        L_0x0081:
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: all -> 0x009c, Exception -> 0x00a3
            r4.<init>(r1)     // Catch: all -> 0x009c, Exception -> 0x00a3
        L_0x0086:
            r1 = 0
            int r5 = r7.read(r3, r1, r2)     // Catch: all -> 0x0099, Exception -> 0x00a4
            r6 = -1
            if (r5 == r6) goto L_0x0092
            r4.write(r3, r1, r5)     // Catch: all -> 0x0099, Exception -> 0x00a4
            goto L_0x0086
        L_0x0092:
            r4.flush()     // Catch: all -> 0x0099, Exception -> 0x00a4
        L_0x0095:
            r4.close()     // Catch: Throwable -> 0x0037
            goto L_0x0037
        L_0x0099:
            r8 = move-exception
            r0 = r4
            goto L_0x009d
        L_0x009c:
            r8 = move-exception
        L_0x009d:
            if (r0 == 0) goto L_0x00a2
            r0.close()     // Catch: Throwable -> 0x00a2
        L_0x00a2:
            throw r8     // Catch: Throwable -> 0x00b2
        L_0x00a3:
            r4 = r0
        L_0x00a4:
            if (r4 == 0) goto L_0x0037
            goto L_0x0095
        L_0x00a7:
            r7.closeEntry()     // Catch: Throwable -> 0x00ad
            r7.close()     // Catch: Throwable -> 0x00ad
        L_0x00ad:
            return
        L_0x00ae:
            r8 = move-exception
            r0 = r7
            r7 = r8
            goto L_0x00ca
        L_0x00b2:
            r8 = move-exception
            r0 = r7
            r7 = r8
            goto L_0x00ba
        L_0x00b6:
            return
        L_0x00b7:
            r7 = move-exception
            goto L_0x00ca
        L_0x00b9:
            r7 = move-exception
        L_0x00ba:
            java.lang.String r8 = "Utils"
            java.lang.String r1 = "unZip"
            com.p232b.C2607cm.m12093a(r7, r8, r1)     // Catch: all -> 0x00b7
            if (r0 == 0) goto L_0x00c9
            r0.closeEntry()     // Catch: Throwable -> 0x00c9
            r0.close()     // Catch: Throwable -> 0x00c9
        L_0x00c9:
            return
        L_0x00ca:
            if (r0 == 0) goto L_0x00d2
            r0.closeEntry()     // Catch: Throwable -> 0x00d2
            r0.close()     // Catch: Throwable -> 0x00d2
        L_0x00d2:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2613cu.m11979b(java.lang.String, java.lang.String):void");
    }

    /* renamed from: b */
    public static boolean m11985b(long j, long j2) {
        String a = m12005a(j, "yyyyMMdd");
        String a2 = m12005a(j2, "yyyyMMdd");
        if ("NULL".equals(a) || "NULL".equals(a2)) {
            return false;
        }
        return a.equals(a2);
    }

    /* renamed from: b */
    public static boolean m11983b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m11981b(AMapLocation aMapLocation) {
        double longitude = aMapLocation.getLongitude();
        double latitude = aMapLocation.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }

    /* renamed from: b */
    public static byte[] m11986b(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            bArr = new byte[4];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((i >> (i2 * 8)) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        }
        return bArr;
    }

    /* renamed from: b */
    public static byte[] m11980b(String str) {
        return m12008a(Integer.parseInt(str), (byte[]) null);
    }

    /* renamed from: c */
    public static double m11977c(double d) {
        return ((long) (d * 1000000.0d)) / 1000000.0d;
    }

    /* renamed from: c */
    public static int m11978c() {
        int i = f13000b;
        if (i > 0) {
            return i;
        }
        try {
            try {
                return C2609cp.m12062b("android.os.Build$VERSION", "SDK_INT");
            } catch (Throwable unused) {
                return 0;
            }
        } catch (Throwable unused2) {
            return Integer.parseInt(C2609cp.m12065a("android.os.Build$VERSION", "SDK").toString());
        }
    }

    /* renamed from: c */
    public static NetworkInfo m11975c(Context context) {
        try {
            return C2641dh.m11802s(context);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Utils", "getNetWorkInfo");
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m11976c(long j, long j2) {
        if (!m11985b(j, j2)) {
            return false;
        }
        Calendar instance = Calendar.getInstance(Locale.CHINA);
        instance.setTimeInMillis(j);
        int i = instance.get(11);
        instance.setTimeInMillis(j2);
        int i2 = instance.get(11);
        if (i > 12) {
            if (i2 > 12) {
                return true;
            }
        } else if (i2 <= 12) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    private static boolean m11974c(Context context, String str) throws Throwable {
        return ((Integer) C2609cp.m12064a(str, "getInt", new Object[]{context.getContentResolver(), ((String) C2609cp.m12065a(str, "AIRPLANE_MODE_ON")).toString()}, new Class[]{ContentResolver.class, String.class})).intValue() == 1;
    }

    /* renamed from: c */
    public static boolean m11972c(String str, String str2) {
        File[] listFiles;
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return false;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory() && file2.getName().equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static byte[] m11973c(String str) {
        return m11986b(Integer.parseInt(str), (byte[]) null);
    }

    /* renamed from: d */
    public static String m11971d() {
        return Build.MODEL;
    }

    /* renamed from: d */
    public static ArrayList<String> m11969d(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("#");
            for (int i = 0; i < split.length; i++) {
                if (split[i].contains(",nb") || split[i].contains(",access")) {
                    arrayList.add(split[i]);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static boolean m11970d(Context context) {
        try {
            NetworkInfo c = m11975c(context);
            if (c != null) {
                if (c.isConnectedOrConnecting()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: e */
    public static String m11968e() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: e */
    public static void m11966e(String str) {
        File[] listFiles;
        try {
            if (!str.endsWith(File.separator)) {
                str = str + File.separator;
            }
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    if (file2.isDirectory()) {
                        m11966e(file2.getAbsolutePath());
                    } else {
                        file2.delete();
                    }
                }
                file.delete();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
        if (r2.importance == 100) goto L_0x0031;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
        return true;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m11967e(android.content.Context r6) {
        /*
            r0 = 1
            java.lang.String r1 = "activity"
            java.lang.Object r1 = r6.getSystemService(r1)     // Catch: Throwable -> 0x0032
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: Throwable -> 0x0032
            java.util.List r1 = r1.getRunningAppProcesses()     // Catch: Throwable -> 0x0032
            java.util.Iterator r1 = r1.iterator()     // Catch: Throwable -> 0x0032
        L_0x0011:
            boolean r2 = r1.hasNext()     // Catch: Throwable -> 0x0032
            r3 = 0
            if (r2 == 0) goto L_0x0031
            java.lang.Object r2 = r1.next()     // Catch: Throwable -> 0x0032
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2     // Catch: Throwable -> 0x0032
            java.lang.String r4 = r2.processName     // Catch: Throwable -> 0x0032
            java.lang.String r5 = com.p232b.C2627dd.m11855c(r6)     // Catch: Throwable -> 0x0032
            boolean r4 = r4.equals(r5)     // Catch: Throwable -> 0x0032
            if (r4 == 0) goto L_0x0011
            int r6 = r2.importance     // Catch: Throwable -> 0x0032
            r1 = 100
            if (r6 == r1) goto L_0x0031
            return r0
        L_0x0031:
            return r3
        L_0x0032:
            r6 = move-exception
            java.lang.String r1 = "Utils"
            java.lang.String r2 = "isApplicationBroughtToBackground"
            com.p232b.C2607cm.m12093a(r6, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2613cu.m11967e(android.content.Context):boolean");
    }

    /* renamed from: f */
    public static double m11963f(String str) throws NumberFormatException {
        return Double.parseDouble(str);
    }

    /* renamed from: f */
    public static int m11965f() {
        return new Random().nextInt(65536) - 32768;
    }

    /* renamed from: f */
    public static boolean m11964f(Context context) {
        int i;
        if (Build.VERSION.SDK_INT < 23 || context.getApplicationInfo().targetSdkVersion < 23) {
            for (String str : f13004f) {
                if (context.checkCallingOrSelfPermission(str) != 0) {
                    return false;
                }
            }
        } else {
            Application application = (Application) context;
            for (String str2 : f13004f) {
                try {
                    i = C2609cp.m12063b(application.getBaseContext(), "checkSelfPermission", str2);
                } catch (Throwable unused) {
                    i = 0;
                }
                if (i != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: g */
    public static float m11960g(String str) throws NumberFormatException {
        return Float.parseFloat(str);
    }

    /* renamed from: g */
    public static void m11962g() {
        f13002d.clear();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: g */
    public static boolean m11961g(Context context) {
        boolean z;
        if (context == null) {
            return true;
        }
        if (f12999a == null) {
            f12999a = (WifiManager) m12003a(context, "wifi");
        }
        try {
            z = f12999a.isWifiEnabled();
        } catch (Throwable unused) {
            z = false;
        }
        if (z || m11978c() <= 17) {
            return z;
        }
        try {
            return "true".equals(String.valueOf(C2609cp.m12066a(f12999a, "isScanAlwaysAvailable", new Object[0])));
        } catch (Throwable unused2) {
            return z;
        }
    }

    /* renamed from: h */
    public static int m11957h(String str) throws NumberFormatException {
        return Integer.parseInt(str);
    }

    /* renamed from: h */
    public static String m11959h() {
        try {
            return C2643di.m11788b("S128DF1572465B890OE3F7A13167KLEI".getBytes("UTF-8")).substring(20);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m11958h(android.content.Context r3) {
        /*
            android.net.NetworkInfo r3 = m11975c(r3)
            if (r3 == 0) goto L_0x0052
            boolean r0 = r3.isConnectedOrConnecting()
            if (r0 != 0) goto L_0x000d
            goto L_0x0052
        L_0x000d:
            java.lang.String r0 = "UNKNOWN"
            int r1 = r3.getType()
            r2 = 1
            if (r1 != r2) goto L_0x0019
            java.lang.String r0 = "WIFI"
            goto L_0x0051
        L_0x0019:
            if (r1 != 0) goto L_0x0051
            java.lang.String r0 = r3.getSubtypeName()
            int r3 = r3.getSubtype()
            switch(r3) {
                case 1: goto L_0x0035;
                case 2: goto L_0x0035;
                case 3: goto L_0x0032;
                case 4: goto L_0x0035;
                case 5: goto L_0x0032;
                case 6: goto L_0x0032;
                case 7: goto L_0x0035;
                case 8: goto L_0x0032;
                case 9: goto L_0x0032;
                case 10: goto L_0x0032;
                case 11: goto L_0x0035;
                case 12: goto L_0x0032;
                case 13: goto L_0x002f;
                case 14: goto L_0x0032;
                case 15: goto L_0x0032;
                case 16: goto L_0x0035;
                case 17: goto L_0x0032;
                default: goto L_0x0026;
            }
        L_0x0026:
            java.lang.String r3 = "GSM"
            boolean r3 = r3.equalsIgnoreCase(r0)
            if (r3 == 0) goto L_0x0038
            goto L_0x0035
        L_0x002f:
            java.lang.String r0 = "4G"
            goto L_0x0051
        L_0x0032:
            java.lang.String r0 = "3G"
            goto L_0x0051
        L_0x0035:
            java.lang.String r0 = "2G"
            goto L_0x0051
        L_0x0038:
            java.lang.String r3 = "TD-SCDMA"
            boolean r3 = r3.equalsIgnoreCase(r0)
            if (r3 != 0) goto L_0x0032
            java.lang.String r3 = "WCDMA"
            boolean r3 = r3.equalsIgnoreCase(r0)
            if (r3 != 0) goto L_0x0032
            java.lang.String r3 = "CDMA2000"
            boolean r3 = r3.equalsIgnoreCase(r0)
            if (r3 == 0) goto L_0x0051
            goto L_0x0032
        L_0x0051:
            return r0
        L_0x0052:
            java.lang.String r3 = "DISCONNECTED"
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2613cu.m11958h(android.content.Context):java.lang.String");
    }

    /* renamed from: i */
    public static int m11954i(String str) throws NumberFormatException {
        return Integer.parseInt(str, 16);
    }

    /* renamed from: i */
    public static String m11956i() {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return null;
        }
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "amap" + File.separator + "openamaplocationsdk" + File.separator;
    }

    /* renamed from: i */
    public static String m11955i(Context context) {
        String m = C2641dh.m11808m(context);
        if (TextUtils.isEmpty(m) || m.equals("00:00:00:00:00:00")) {
            m = "00:00:00:00:00:00";
            if (context != null) {
                m = C2611ct.m12015b(context, "pref", "smac", m);
            }
        }
        if (TextUtils.isEmpty(m)) {
            m = "00:00:00:00:00:00";
        }
        if (!f13005g) {
            if (context != null && !TextUtils.isEmpty(m)) {
                C2611ct.m12020a(context, "pref", "smac", m);
            }
            f13005g = true;
        }
        return m;
    }

    /* renamed from: j */
    public static byte m11952j(String str) throws NumberFormatException {
        return Byte.parseByte(str);
    }

    /* renamed from: j */
    public static boolean m11953j(Context context) {
        return Build.VERSION.SDK_INT >= 28 && context.getApplicationInfo().targetSdkVersion >= 28;
    }

    /* renamed from: k */
    public static boolean m11951k(Context context) {
        ServiceInfo serviceInfo;
        try {
            serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, "com.amap.api.location.APSService"), 128);
        } catch (Throwable unused) {
            serviceInfo = null;
        }
        return serviceInfo != null;
    }
}
