package com.bytedance.sdk.openadsdk.core;

import a.b.a.n0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.github.mjdev.libaums.e.e;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.List;

/* compiled from: IdUtils.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private static String f2204a;

    /* renamed from: b  reason: collision with root package name */
    private static String f2205b;

    /* renamed from: c  reason: collision with root package name */
    private static String f2206c;

    /* renamed from: d  reason: collision with root package name */
    private static String f2207d;

    /* renamed from: e  reason: collision with root package name */
    private static String f2208e;

    /* renamed from: f  reason: collision with root package name */
    private static String f2209f;

    /* renamed from: g  reason: collision with root package name */
    private static String f2210g;

    /* renamed from: h  reason: collision with root package name */
    private static String f2211h;

    /* renamed from: i  reason: collision with root package name */
    private static String f2212i;

    /* renamed from: j  reason: collision with root package name */
    private static String f2213j;

    /* renamed from: k  reason: collision with root package name */
    private static boolean f2214k;

    public static String a(Context context) {
        if (TextUtils.isEmpty(f2204a) && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        try {
            if (TextUtils.isEmpty(f2204a) && b.b()) {
                f2204a = d.a(k(context)).b("did", (String) null);
            }
        } catch (Exception unused) {
        }
        return f2204a;
    }

    public static String b(Context context) {
        if (f2211h == null && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        return f2211h;
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(f2205b) && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        return f2205b;
    }

    public static String d(Context context) {
        TTCustomController c2 = h.b().c();
        if (c2 != null && !c2.isCanUsePhoneState()) {
            return c2.getDevImei();
        }
        if (TextUtils.isEmpty(f2206c) && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        return f2206c;
    }

    public static String e(Context context) {
        if (TextUtils.isEmpty(f2212i) && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        return f2212i;
    }

    public static String f(Context context) {
        TTCustomController c2 = h.b().c();
        if (c2 != null && !c2.isCanUsePhoneState()) {
            return null;
        }
        if (TextUtils.isEmpty(f2209f) && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        return f2209f;
    }

    public static String g(Context context) {
        TTCustomController c2 = h.b().c();
        if (c2 != null && !c2.isCanUseWifiState()) {
            return null;
        }
        if (TextUtils.isEmpty(f2207d) && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        return f2207d;
    }

    public static String h(Context context) {
        TTCustomController c2 = h.b().c();
        if (c2 != null && !c2.isCanUseWifiState()) {
            return null;
        }
        if (TextUtils.isEmpty(f2208e) && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        return f2208e;
    }

    public static String i(Context context) {
        TTCustomController c2;
        if (Build.VERSION.SDK_INT >= 28 && (c2 = h.b().c()) != null && !c2.isCanUsePhoneState()) {
            return null;
        }
        if (TextUtils.isEmpty(f2213j) && !f2214k) {
            synchronized (i.class) {
                if (!f2214k) {
                    l(context);
                }
            }
        }
        return f2213j;
    }

    public static void j(Context context) {
        Context k2;
        if (TextUtils.isEmpty(f2206c) && (k2 = k(context)) != null) {
            try {
                m(k2);
            } catch (Exception unused) {
            }
        }
    }

    private static Context k(Context context) {
        return context == null ? n.a() : context;
    }

    @n0(anyOf = {"android.permission.ACCESS_WIFI_STATE"})
    @SuppressLint({"HardwareIds"})
    private static void l(Context context) {
        Context k2;
        if (!f2214k && (k2 = k(context)) != null) {
            try {
                m(k2);
            } catch (Exception unused) {
            }
            try {
                WifiManager wifiManager = (WifiManager) k2.getSystemService("wifi");
                WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                if (connectionInfo != null) {
                    f2207d = connectionInfo.getSSID();
                }
                f2208e = a(wifiManager);
                if (Build.VERSION.SDK_INT >= 28) {
                    f2213j = Build.getSerial();
                } else {
                    f2213j = Build.SERIAL;
                }
            } catch (Exception unused2) {
            }
            f2205b = a(k2, true);
            f2204a = d.a(k2).b("did", (String) null);
            f2210g = a();
            f2211h = String.valueOf(Build.TIME);
            f2212i = d.a(k2).b("uuid", (String) null);
            f2214k = true;
        }
    }

    @SuppressLint({"HardwareIds"})
    private static void m(Context context) {
        TelephonyManager telephonyManager;
        TTCustomController c2 = h.b().c();
        if ((c2 == null || c2.isCanUsePhoneState()) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            f2206c = telephonyManager.getDeviceId();
            f2209f = telephonyManager.getSubscriberId();
        }
    }

    public static void a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(f2204a)) {
            d.a(context).a("did", str);
            f2204a = str;
        }
        if (!TextUtils.isEmpty(f2204a)) {
            r.b(f2204a).a(f2204a);
        }
    }

    public static String a(WifiManager wifiManager) {
        String str = "02:00:00:00:00:00";
        if (wifiManager == null) {
            return str;
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (!(scanResults == null || connectionInfo == null || connectionInfo.getBSSID() == null)) {
                for (int i2 = 0; i2 < scanResults.size(); i2++) {
                    ScanResult scanResult = scanResults.get(i2);
                    if (connectionInfo.getBSSID().equals(scanResult.BSSID)) {
                        str = scanResult.BSSID;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
        if (r2.length() >= 13) goto L_0x008f;
     */
    @android.annotation.SuppressLint({"TrulyRandom", "HardwareIds"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static synchronized java.lang.String a(android.content.Context r6, boolean r7) {
        /*
            java.lang.Class<com.bytedance.sdk.openadsdk.core.i> r0 = com.bytedance.sdk.openadsdk.core.i.class
            monitor-enter(r0)
            android.content.Context r6 = k(r6)     // Catch: all -> 0x0091
            r1 = 0
            if (r6 != 0) goto L_0x000c
            monitor-exit(r0)
            return r1
        L_0x000c:
            android.content.ContentResolver r2 = r6.getContentResolver()     // Catch: Exception -> 0x0017, all -> 0x0091
            java.lang.String r3 = "android_id"
            java.lang.String r2 = android.provider.Settings.Secure.getString(r2, r3)     // Catch: Exception -> 0x0017, all -> 0x0091
            goto L_0x0018
        L_0x0017:
            r2 = r1
        L_0x0018:
            r3 = 13
            if (r2 == 0) goto L_0x002a
            java.lang.String r4 = "9774d56d682e549c"
            boolean r4 = r2.equals(r4)     // Catch: Exception -> 0x008f, all -> 0x0091
            if (r4 != 0) goto L_0x002a
            int r4 = r2.length()     // Catch: Exception -> 0x008f, all -> 0x0091
            if (r4 >= r3) goto L_0x008f
        L_0x002a:
            com.bytedance.sdk.openadsdk.core.d r6 = com.bytedance.sdk.openadsdk.core.d.a(r6)     // Catch: Exception -> 0x008f, all -> 0x0091
            java.lang.String r4 = "openudid"
            java.lang.String r1 = r6.b(r4, r1)     // Catch: Exception -> 0x008f, all -> 0x0091
            boolean r4 = a(r1)     // Catch: Exception -> 0x008f, all -> 0x0091
            if (r4 != 0) goto L_0x008e
            java.security.SecureRandom r1 = new java.security.SecureRandom     // Catch: Exception -> 0x008f, all -> 0x0091
            r1.<init>()     // Catch: Exception -> 0x008f, all -> 0x0091
            java.math.BigInteger r4 = new java.math.BigInteger     // Catch: Exception -> 0x008f, all -> 0x0091
            r5 = 64
            r4.<init>(r5, r1)     // Catch: Exception -> 0x008f, all -> 0x0091
            r1 = 16
            java.lang.String r1 = r4.toString(r1)     // Catch: Exception -> 0x008f, all -> 0x0091
            r4 = 0
            char r4 = r1.charAt(r4)     // Catch: Exception -> 0x008f, all -> 0x0091
            r5 = 45
            if (r4 != r5) goto L_0x005a
            r4 = 1
            java.lang.String r1 = r1.substring(r4)     // Catch: Exception -> 0x008f, all -> 0x0091
        L_0x005a:
            int r4 = r1.length()     // Catch: Exception -> 0x008f, all -> 0x0091
            int r3 = r3 - r4
            if (r3 <= 0) goto L_0x0077
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Exception -> 0x008f, all -> 0x0091
            r4.<init>()     // Catch: Exception -> 0x008f, all -> 0x0091
        L_0x0066:
            if (r3 <= 0) goto L_0x0070
            r5 = 70
            r4.append(r5)     // Catch: Exception -> 0x008f, all -> 0x0091
            int r3 = r3 + (-1)
            goto L_0x0066
        L_0x0070:
            r4.append(r1)     // Catch: Exception -> 0x008f, all -> 0x0091
            java.lang.String r1 = r4.toString()     // Catch: Exception -> 0x008f, all -> 0x0091
        L_0x0077:
            if (r7 == 0) goto L_0x0086
            java.lang.String r7 = "openudid.dat"
            java.lang.String r7 = a(r7, r1)     // Catch: Exception -> 0x008f, all -> 0x0091
            boolean r3 = a(r7)     // Catch: Exception -> 0x008f, all -> 0x0091
            if (r3 == 0) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r7 = r1
        L_0x0087:
            java.lang.String r1 = "openudid"
            r6.a(r1, r7)     // Catch: Exception -> 0x008f, all -> 0x0091
            r2 = r7
            goto L_0x008f
        L_0x008e:
            r2 = r1
        L_0x008f:
            monitor-exit(r0)
            return r2
        L_0x0091:
            r6 = move-exception
            monitor-exit(r0)
            goto L_0x0095
        L_0x0094:
            throw r6
        L_0x0095:
            goto L_0x0094
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.i.a(android.content.Context, boolean):java.lang.String");
    }

    private static String a(String str, String str2) {
        RandomAccessFile randomAccessFile;
        Throwable th;
        byte[] bArr;
        int read;
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return str2;
        }
        String str3 = Environment.getExternalStorageDirectory().getPath() + "/Android/data/com.snssdk.api/cache";
        String str4 = str3 + e.separator + str;
        FileLock fileLock = null;
        try {
            File file = new File(str3);
            if (!file.exists() && !file.mkdirs()) {
                return str2;
            }
            File file2 = new File(str4);
            randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                fileLock = randomAccessFile.getChannel().lock();
                if (file2.isFile() && (read = randomAccessFile.read((bArr = new byte[129]), 0, 129)) > 0 && read < 129) {
                    String str5 = new String(bArr, 0, read, "UTF-8");
                    if (a(str5)) {
                        if (fileLock != null) {
                            try {
                                fileLock.release();
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused2) {
                        }
                        return str5;
                    }
                }
                byte[] bytes = str2.getBytes("UTF-8");
                randomAccessFile.setLength(0L);
                randomAccessFile.write(bytes);
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (Exception unused3) {
                    }
                }
                try {
                    randomAccessFile.close();
                } catch (Exception unused4) {
                }
                return str2;
            } catch (Exception unused5) {
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (Exception unused6) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused7) {
                    }
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (Exception unused8) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused9) {
                    }
                }
                throw th;
            }
        } catch (Exception unused10) {
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    private static boolean a(String str) {
        int length;
        if (str == null || (length = str.length()) < 13 || length > 128) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'f') && ((charAt < 'A' || charAt > 'F') && charAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    private static String a() {
        StringBuilder sb = new StringBuilder();
        try {
            if (aa.e()) {
                sb.append("MIUI-");
            } else if (aa.b()) {
                sb.append("FLYME-");
            } else {
                String n = aa.n();
                if (aa.a(n)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(n)) {
                    sb.append(n);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return sb.toString();
    }
}
