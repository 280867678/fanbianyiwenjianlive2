package com.tencent.liteav.basic.datareport;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.sdk.util.C2794j;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.socialize.net.utils.C16443b;
import com.xiaomi.mipush.sdk.C16737c;
import java.security.MessageDigest;
import java.util.UUID;

/* loaded from: classes5.dex */
public class TXCDRApi {
    static final int NETWORK_TYPE_2G = 4;
    static final int NETWORK_TYPE_3G = 3;
    static final int NETWORK_TYPE_4G = 2;
    static final int NETWORK_TYPE_UNKNOWN = 255;
    static final int NETWORK_TYPE_WIFI = 1;
    private static String mAppName = "";
    private static String mDevId = "";
    private static String mDevType = "";
    private static String mDevUUID = "";
    private static String mMacAddr = "";
    private static String mNetType = "";
    private static String mSysVersion = "";
    private static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    static boolean initRpt = false;

    public static native int nativeGetStatusReportInterval();

    private static native void nativeInitDataReport();

    private static native void nativeInitEventInternal(String str, int i, int i2, TXCDRExtInfo tXCDRExtInfo);

    private static native void nativeReportDAUInterval(int i, int i2, String str);

    public static native void nativeReportEvent(String str, int i);

    public static native void nativeReportEvent40003(String str, int i, String str2, String str3);

    public static native void nativeSetCommonValue(String str, String str2);

    private static native void nativeSetEventValueInterval(String str, int i, String str2, String str3);

    private static native void nativeUninitDataReport();

    public static void InitEvent(Context context, String str, int i, int i2, TXCDRExtInfo tXCDRExtInfo) {
        setCommonInfo(context);
        if (str != null) {
            nativeInitEventInternal(str, i, i2, tXCDRExtInfo);
        }
    }

    public static void txSetEventValue(String str, int i, String str2, String str3) {
        nativeSetEventValueInterval(str, i, str2, str3);
    }

    public static void txSetEventIntValue(String str, int i, String str2, long j) {
        nativeSetEventValueInterval(str, i, str2, "" + j);
    }

    public static void txReportDAU(Context context, int i) {
        if (context != null) {
            setCommonInfo(context);
        }
        nativeReportDAUInterval(i, 0, "");
    }

    public static void txReportDAU(Context context, int i, int i2, String str) {
        if (context != null) {
            setCommonInfo(context);
        }
        nativeReportDAUInterval(i, i2, str);
    }

    public static void reportEvent40003(String str, int i, String str2, String str3) {
        nativeReportEvent40003(str, i, str2, str3);
    }

    public static int getStatusReportInterval() {
        return nativeGetStatusReportInterval();
    }

    public static void setCommonInfo(Context context) {
        mDevType = Build.MODEL;
        mNetType = Integer.toString(getNetworkType(context));
        if (mDevId.isEmpty()) {
            mDevId = getSimulateIDFA(context);
        }
        if (mDevUUID.isEmpty()) {
            mDevUUID = getDevUUID(context, mDevId);
        }
        String packageName = getPackageName(context);
        mAppName = getApplicationNameByPackageName(context, packageName) + C16737c.f52579I + packageName;
        mSysVersion = String.valueOf(Build.VERSION.SDK_INT);
        mMacAddr = getOrigMacAddr(context);
        txSetCommonInfo();
    }

    public static void txSetCommonInfo() {
        if (mDevType != null) {
            nativeSetCommonValue(C12415a.f42500f, mDevType);
        }
        if (mNetType != null) {
            nativeSetCommonValue(C12415a.f42501g, mNetType);
        }
        if (mDevId != null) {
            nativeSetCommonValue(C12415a.f42502h, mDevId);
        }
        if (mDevUUID != null) {
            nativeSetCommonValue(C12415a.f42503i, mDevUUID);
        }
        if (mAppName != null) {
            nativeSetCommonValue(C12415a.f42504j, mAppName);
        }
        if (mSysVersion != null) {
            nativeSetCommonValue(C12415a.f42506l, mSysVersion);
        }
        if (mMacAddr != null) {
            nativeSetCommonValue(C12415a.f42507m, mMacAddr);
        }
    }

    public static void txSetAppVersion(String str) {
        if (str != null) {
            nativeSetCommonValue(C12415a.f42505k, str);
        }
    }

    public static String txCreateToken() {
        return UUID.randomUUID().toString();
    }

    private static String byteArrayToHexString(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = DIGITS_LOWER;
            cArr[i] = cArr2[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & C16075n.f50006m];
        }
        return new String(cArr);
    }

    static {
        C12462b.m29875e();
        nativeInitDataReport();
    }

    public static String string2Md5(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        try {
            str2 = byteArrayToHexString(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8")));
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "";
        }
        return str2 == null ? "" : str2;
    }

    public static String doRead(Context context) {
        String str = "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            String deviceId = telephonyManager != null ? telephonyManager.getDeviceId() : str;
            if (deviceId != null) {
                str = deviceId;
            }
        } catch (Exception unused) {
        }
        TXCLog.m29917d("rtmpsdk", "deviceinfo:" + str);
        return string2Md5(str);
    }

    public static String getOrigAndroidID(Context context) {
        String str;
        try {
            str = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
        } catch (Throwable unused) {
            str = "";
        }
        return string2Md5(str);
    }

    public static String getOrigMacAddr(Context context) {
        String str;
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            str = connectionInfo != null ? connectionInfo.getMacAddress() : null;
            if (str != null) {
                try {
                    str = string2Md5(str.replaceAll(C16737c.f52579I, "").toUpperCase());
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            str = "";
        }
        return str == null ? "" : str;
    }

    public static String getSimulateIDFA(Context context) {
        return doRead(context) + C2794j.f5764b + getOrigMacAddr(context) + C2794j.f5764b + getOrigAndroidID(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getDevUUID(android.content.Context r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "/txrtmp/spuid"
            java.lang.String r1 = "com.tencent.liteav.dev_uuid"
            r2 = 0
            android.content.SharedPreferences r7 = r7.getSharedPreferences(r1, r2)
            java.lang.String r1 = ""
            java.lang.String r2 = "com.tencent.liteav.key_dev_uuid"
            java.lang.String r2 = r7.getString(r2, r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L54
            r3.<init>()     // Catch: java.lang.Exception -> L54
            java.io.File r4 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Exception -> L54
            java.lang.String r4 = r4.getAbsolutePath()     // Catch: java.lang.Exception -> L54
            r3.append(r4)     // Catch: java.lang.Exception -> L54
            r3.append(r0)     // Catch: java.lang.Exception -> L54
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L54
            java.io.File r4 = new java.io.File     // Catch: java.lang.Exception -> L54
            r4.<init>(r3)     // Catch: java.lang.Exception -> L54
            boolean r3 = r4.exists()     // Catch: java.lang.Exception -> L54
            if (r3 == 0) goto L52
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L54
            r3.<init>(r4)     // Catch: java.lang.Exception -> L54
            int r4 = r3.available()     // Catch: java.lang.Exception -> L54
            if (r4 <= 0) goto L4b
            byte[] r4 = new byte[r4]     // Catch: java.lang.Exception -> L54
            r3.read(r4)     // Catch: java.lang.Exception -> L54
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L54
            java.lang.String r6 = "UTF-8"
            r5.<init>(r4, r6)     // Catch: java.lang.Exception -> L54
            goto L4c
        L4b:
            r5 = r1
        L4c:
            r3.close()     // Catch: java.lang.Exception -> L50
            goto L59
        L50:
            r3 = move-exception
            goto L56
        L52:
            r5 = r1
            goto L59
        L54:
            r3 = move-exception
            r5 = r1
        L56:
            r3.printStackTrace()
        L59:
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L60
            r1 = r2
        L60:
            boolean r3 = r5.isEmpty()
            if (r3 != 0) goto L67
            r1 = r5
        L67:
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L89
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r8)
            java.util.UUID r8 = java.util.UUID.randomUUID()
            java.lang.String r8 = r8.toString()
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            java.lang.String r8 = string2Md5(r8)
            goto L8a
        L89:
            r8 = r1
        L8a:
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto Lf1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lec
            r1.<init>()     // Catch: java.lang.Exception -> Lec
            java.io.File r3 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Exception -> Lec
            java.lang.String r3 = r3.getAbsolutePath()     // Catch: java.lang.Exception -> Lec
            r1.append(r3)     // Catch: java.lang.Exception -> Lec
            java.lang.String r3 = "/txrtmp"
            r1.append(r3)     // Catch: java.lang.Exception -> Lec
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> Lec
            java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> Lec
            r3.<init>(r1)     // Catch: java.lang.Exception -> Lec
            boolean r1 = r3.exists()     // Catch: java.lang.Exception -> Lec
            if (r1 != 0) goto Lb7
            r3.mkdir()     // Catch: java.lang.Exception -> Lec
        Lb7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lec
            r1.<init>()     // Catch: java.lang.Exception -> Lec
            java.io.File r3 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Exception -> Lec
            java.lang.String r3 = r3.getAbsolutePath()     // Catch: java.lang.Exception -> Lec
            r1.append(r3)     // Catch: java.lang.Exception -> Lec
            r1.append(r0)     // Catch: java.lang.Exception -> Lec
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> Lec
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> Lec
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lec
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> Lec
            if (r0 != 0) goto Ldc
            r1.createNewFile()     // Catch: java.lang.Exception -> Lec
        Ldc:
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> Lec
            r0.<init>(r1)     // Catch: java.lang.Exception -> Lec
            byte[] r1 = r8.getBytes()     // Catch: java.lang.Exception -> Lec
            r0.write(r1)     // Catch: java.lang.Exception -> Lec
            r0.close()     // Catch: java.lang.Exception -> Lec
            goto Lf0
        Lec:
            r0 = move-exception
            r0.printStackTrace()
        Lf0:
            r5 = r8
        Lf1:
            boolean r0 = r2.equals(r5)
            if (r0 != 0) goto L103
            android.content.SharedPreferences$Editor r7 = r7.edit()
            java.lang.String r0 = "key_user_id"
            r7.putString(r0, r8)
            r7.commit()
        L103:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.basic.datareport.TXCDRApi.getDevUUID(android.content.Context, java.lang.String):java.lang.String");
    }

    public static int getNetworkType(Context context) {
        if (context == null) {
            return 255;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return 255;
        }
        if (activeNetworkInfo.getType() == 1) {
            return 1;
        }
        if (activeNetworkInfo.getType() != 0) {
            return 255;
        }
        switch (telephonyManager.getNetworkType()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return 4;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return 3;
            case 13:
            default:
                return 2;
        }
    }

    private static String getPackageName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getApplicationNameByPackageName(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 128)).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static void initCrashReport(Context context) {
        String sDKVersionStr;
        try {
            synchronized (TXCDRApi.class) {
                if (!(initRpt || context == null || (sDKVersionStr = TXCCommonUtil.getSDKVersionStr()) == null)) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("BuglySdkInfos", 0).edit();
                    edit.putString("8e50744bf0", sDKVersionStr);
                    edit.commit();
                    initRpt = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
