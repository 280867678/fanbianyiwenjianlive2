package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* renamed from: com.xiaomi.push.i */
/* loaded from: classes2.dex */
public class C6565i {

    /* renamed from: a */
    private static String f25332a = null;

    /* renamed from: b */
    private static String f25335b = null;

    /* renamed from: c */
    private static String f25336c = "";

    /* renamed from: d */
    private static String f25337d;

    /* renamed from: e */
    private static String f25338e;

    /* renamed from: f */
    private static final String f25339f = String.valueOf((char) 2);

    /* renamed from: a */
    private static final String[] f25334a = {"--", "a-", "u-", "v-", "o-", "g-"};

    /* renamed from: g */
    private static String f25340g = null;

    /* renamed from: a */
    private static volatile boolean f25333a = false;

    /* renamed from: a */
    private static double m1367a(double d) {
        int i = 1;
        while (true) {
            double d2 = i;
            if (d2 >= d) {
                return d2;
            }
            i <<= 1;
        }
    }

    /* renamed from: a */
    private static float m1366a(int i) {
        float f = ((((((i + 102400) / NTLMConstants.FLAG_NEGOTIATE_NTLM2) + 1) * 512) * 1024) / 1024.0f) / 1024.0f;
        double d = f;
        return d > 0.5d ? (float) Math.ceil(d) : f;
    }

    @TargetApi(17)
    /* renamed from: a */
    public static int m1369a() {
        Object a;
        if (Build.VERSION.SDK_INT >= 17 && (a = C6340bh.m2547a("android.os.UserHandle", "myUserId", new Object[0])) != null) {
            return ((Integer) Integer.class.cast(a)).intValue();
        }
        return -1;
    }

    /* renamed from: a */
    private static int m1358a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i = (i * 31) + str.charAt(i2);
        }
        return i;
    }

    /* renamed from: a */
    private static long m1359a(File file) {
        long j;
        long j2;
        StatFs statFs = new StatFs(file.getPath());
        if (Build.VERSION.SDK_INT >= 18) {
            j2 = statFs.getBlockCountLong();
            j = statFs.getBlockSizeLong();
        } else {
            j2 = statFs.getBlockCount();
            j = statFs.getBlockSize();
        }
        return j * j2;
    }

    /* renamed from: a */
    public static String m1368a() {
        return m1366a(m1356b()) + "GB";
    }

    /* renamed from: a */
    private static String m1365a(int i) {
        if (i > 0) {
            String[] strArr = f25334a;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return f25334a[0];
    }

    /* renamed from: a */
    public static String m1364a(Context context) {
        try {
            return C6594j.m989a(context).m988a();
        } catch (Exception e) {
            AbstractC6188c.m3173a("failure to get gaid:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static String m1360a(Context context, boolean z) {
        int i;
        if (f25337d == null) {
            String e = m1342e(context);
            e = "";
            switch (1) {
                case 1:
                    String str = "";
                    if (!C6613l.m925d()) {
                        str = z ? m1341f(context) : m1332o(context);
                    }
                    String d = m1344d(context);
                    if ((Build.VERSION.SDK_INT < 26) || !m1351b(str) || !m1351b(d)) {
                        e = str + e + d;
                        i = 1;
                        break;
                    }
                    break;
                case 2:
                    String a = C6324ax.m2631a(context).mo26295a();
                    if (!TextUtils.isEmpty(a)) {
                        e = a + e;
                        i = 2;
                        break;
                    }
                case 3:
                    String n = m1333n(context);
                    if (!TextUtils.isEmpty(n)) {
                        e = n;
                        i = 3;
                        break;
                    }
                case 4:
                    String b = C6324ax.m2631a(context).mo2584b();
                    if (!TextUtils.isEmpty(b)) {
                        e = b;
                        i = 4;
                        break;
                    }
                case 5:
                    i = 5;
                    break;
                default:
                    i = 1;
                    break;
            }
            AbstractC6188c.m3168b("devid rule select:" + i);
            if (i == 3) {
                f25337d = e;
            } else {
                f25337d = m1365a(i) + C6347bm.m2512b(e);
            }
            m1352b(context, f25337d);
        }
        return f25337d;
    }

    /* renamed from: a */
    public static void m1362a(Context context, String str) {
        AbstractC6188c.m3165c("update vdevid = " + str);
        if (!TextUtils.isEmpty(str)) {
            f25340g = str;
            C6750u uVar = null;
            try {
                try {
                    if (m1347c(context)) {
                        File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                        File file2 = new File(file, ".vdevid");
                        uVar = C6750u.m411a(context, file2);
                        C6754y.m405a(file2);
                        C6754y.m402a(file2, f25340g);
                    }
                    C6754y.m402a(new File(context.getFilesDir(), ".vdevid"), f25340g);
                    if (uVar == null) {
                        return;
                    }
                } catch (IOException unused) {
                    AbstractC6188c.m3173a("update vdevid failure.");
                    if (uVar == null) {
                        return;
                    }
                }
                uVar.m412a();
            } catch (Throwable th) {
                if (uVar != null) {
                    uVar.m412a();
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static void m1361a(Context context, Map<String, String> map) {
        if (map != null && context != null) {
            String n = m1333n(context);
            if (!TextUtils.isEmpty(n)) {
                map.put("local_virt_devid", n);
            }
        }
    }

    /* renamed from: a */
    public static boolean m1363a(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: a */
    public static boolean m1357a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            String[] strArr = f25334a;
            if (i >= strArr.length) {
                return false;
            }
            if (str.startsWith(strArr[i])) {
                return true;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
        if (r0 == null) goto L_0x0057;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m1356b() {
        /*
            java.lang.String r0 = "/proc/meminfo"
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r1 = r1.exists()
            r2 = 0
            if (r1 == 0) goto L_0x0057
            r1 = 0
            java.io.FileReader r3 = new java.io.FileReader     // Catch: all -> 0x0049, Exception -> 0x0053
            r3.<init>(r0)     // Catch: all -> 0x0049, Exception -> 0x0053
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: all -> 0x0049, Exception -> 0x0053
            r4 = 8192(0x2000, float:1.14794E-41)
            r0.<init>(r3, r4)     // Catch: all -> 0x0049, Exception -> 0x0053
            java.lang.String r1 = r0.readLine()     // Catch: all -> 0x0045, Exception -> 0x0047
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x0045, Exception -> 0x0047
            if (r3 != 0) goto L_0x0041
            java.lang.String r3 = "\\s+"
            java.lang.String[] r1 = r1.split(r3)     // Catch: all -> 0x0045, Exception -> 0x0047
            if (r1 == 0) goto L_0x0041
            int r3 = r1.length     // Catch: all -> 0x0045, Exception -> 0x0047
            r4 = 2
            if (r3 < r4) goto L_0x0041
            r3 = 1
            r4 = r1[r3]     // Catch: all -> 0x0045, Exception -> 0x0047
            boolean r4 = android.text.TextUtils.isDigitsOnly(r4)     // Catch: all -> 0x0045, Exception -> 0x0047
            if (r4 == 0) goto L_0x0041
            r1 = r1[r3]     // Catch: all -> 0x0045, Exception -> 0x0047
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: all -> 0x0045, Exception -> 0x0047
            r2 = r1
        L_0x0041:
            r0.close()     // Catch: IOException -> 0x0057
            goto L_0x0057
        L_0x0045:
            r1 = move-exception
            goto L_0x004d
        L_0x0047:
            goto L_0x0054
        L_0x0049:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L_0x004d:
            if (r0 == 0) goto L_0x0052
            r0.close()     // Catch: IOException -> 0x0052
        L_0x0052:
            throw r1
        L_0x0053:
            r0 = r1
        L_0x0054:
            if (r0 == 0) goto L_0x0057
            goto L_0x0041
        L_0x0057:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6565i.m1356b():int");
    }

    /* renamed from: b */
    public static String m1355b() {
        double a = m1367a(((m1359a(Environment.getDataDirectory()) / 1024.0d) / 1024.0d) / 1024.0d);
        return a + "GB";
    }

    /* renamed from: b */
    public static String m1354b(Context context) {
        C6750u uVar = null;
        if (!m1347c(context)) {
            return null;
        }
        if (!TextUtils.isEmpty(f25340g)) {
            return f25340g;
        }
        f25340g = C6754y.m406a(new File(context.getFilesDir(), ".vdevid"));
        try {
            if (!TextUtils.isEmpty(f25340g)) {
                return f25340g;
            }
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevid");
                uVar = C6750u.m411a(context, file);
                f25340g = "";
                String a = C6754y.m406a(file);
                if (a != null) {
                    f25340g = a;
                }
                String str = f25340g;
                if (uVar != null) {
                    uVar.m412a();
                }
                return str;
            } catch (IOException unused) {
                AbstractC6188c.m3173a("getVDevID failure.");
                if (uVar != null) {
                    uVar.m412a();
                }
                return f25340g;
            }
        } catch (Throwable th) {
            if (uVar != null) {
                uVar.m412a();
            }
            throw th;
        }
    }

    /* renamed from: b */
    private static void m1352b(Context context, String str) {
        AbstractC6188c.m3165c("write lvdd = " + str);
        if (!TextUtils.isEmpty(str)) {
            C6750u uVar = null;
            try {
                try {
                    if (m1347c(context)) {
                        File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                        File file2 = new File(file, ".vdevidlocal");
                        if (!file2.exists() || !file2.isFile()) {
                            uVar = C6750u.m411a(context, file2);
                            C6754y.m405a(file2);
                            C6754y.m402a(file2, f25337d + f25339f + m1358a(f25337d));
                            AbstractC6188c.m3168b("lvdd write succ.");
                        } else {
                            AbstractC6188c.m3168b("vdr exists, not rewrite.");
                            return;
                        }
                    } else {
                        AbstractC6188c.m3173a("not support write lvdd.");
                    }
                    if (uVar == null) {
                        return;
                    }
                } catch (IOException unused) {
                    AbstractC6188c.m3173a("write lvdd failure.");
                    if (0 == 0) {
                        return;
                    }
                }
                uVar.m412a();
            } catch (Throwable th) {
                if (0 != 0) {
                    uVar.m412a();
                }
                throw th;
            }
        }
    }

    /* renamed from: b */
    public static boolean m1353b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    /* renamed from: b */
    private static boolean m1351b(String str) {
        if (str == null) {
            return true;
        }
        String trim = str.trim();
        return trim.length() == 0 || trim.equalsIgnoreCase("null") || trim.equalsIgnoreCase("unknown");
    }

    /* renamed from: c */
    private static int m1350c() {
        return Build.VERSION.SDK_INT < 29 ? 10 : 0;
    }

    /* renamed from: c */
    public static String m1349c() {
        return m1356b() + "KB";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m1348c(android.content.Context r5) {
        /*
            boolean r0 = m1347c(r5)
            r1 = 0
            if (r0 == 0) goto L_0x00b6
            boolean r0 = com.xiaomi.push.C6565i.f25333a
            if (r0 == 0) goto L_0x000d
            goto L_0x00b6
        L_0x000d:
            r0 = 1
            com.xiaomi.push.C6565i.f25333a = r0
            java.io.File r0 = new java.io.File
            java.io.File r2 = r5.getFilesDir()
            java.lang.String r3 = ".vdevid"
            r0.<init>(r2, r3)
            java.lang.String r0 = com.xiaomi.push.C6754y.m406a(r0)
            java.io.File r2 = new java.io.File     // Catch: all -> 0x003f, IOException -> 0x0041
            java.io.File r3 = android.os.Environment.getExternalStorageDirectory()     // Catch: all -> 0x003f, IOException -> 0x0041
            java.lang.String r4 = "/.vdevdir/"
            r2.<init>(r3, r4)     // Catch: all -> 0x003f, IOException -> 0x0041
            java.io.File r3 = new java.io.File     // Catch: all -> 0x003f, IOException -> 0x0041
            java.lang.String r4 = ".vdevid"
            r3.<init>(r2, r4)     // Catch: all -> 0x003f, IOException -> 0x0041
            com.xiaomi.push.u r2 = com.xiaomi.push.C6750u.m411a(r5, r3)     // Catch: all -> 0x003f, IOException -> 0x0041
            java.lang.String r3 = com.xiaomi.push.C6754y.m406a(r3)     // Catch: IOException -> 0x0042, all -> 0x00ae
            if (r2 == 0) goto L_0x004d
            r2.m412a()
            goto L_0x004d
        L_0x003f:
            r5 = move-exception
            goto L_0x00b0
        L_0x0041:
            r2 = r1
        L_0x0042:
            java.lang.String r3 = "check id failure."
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r3)     // Catch: all -> 0x00ae
            if (r2 == 0) goto L_0x004c
            r2.m412a()
        L_0x004c:
            r3 = r1
        L_0x004d:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L_0x00a6
            com.xiaomi.push.C6565i.f25340g = r0
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L_0x0070
            int r2 = r3.length()
            r4 = 128(0x80, float:1.794E-43)
            if (r2 <= r4) goto L_0x0064
            goto L_0x0070
        L_0x0064:
            boolean r5 = android.text.TextUtils.equals(r0, r3)
            if (r5 != 0) goto L_0x0087
            java.lang.String r5 = "vid changed, need sync"
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r5)
            return r3
        L_0x0070:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "recover vid :"
            r2.append(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r2)
            m1362a(r5, r0)
        L_0x0087:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "vdevid = "
            r5.append(r0)
            java.lang.String r0 = com.xiaomi.push.C6565i.f25340g
            r5.append(r0)
            java.lang.String r0 = " "
            r5.append(r0)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3165c(r5)
            return r1
        L_0x00a6:
            java.lang.String r5 = "empty local vid"
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r5)
            java.lang.String r5 = "F*"
            return r5
        L_0x00ae:
            r5 = move-exception
            r1 = r2
        L_0x00b0:
            if (r1 == 0) goto L_0x00b5
            r1.m412a()
        L_0x00b5:
            throw r5
        L_0x00b6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6565i.m1348c(android.content.Context):java.lang.String");
    }

    /* renamed from: c */
    private static boolean m1347c(Context context) {
        boolean z = false;
        if ((Build.VERSION.SDK_INT >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) || !C6614m.m924a(context, "android.permission.WRITE_EXTERNAL_STORAGE") || C6613l.m935a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            z = true;
        }
        return !z ? C6749t.m418a(context) : z;
    }

    /* renamed from: c */
    private static boolean m1346c(String str) {
        return !TextUtils.isEmpty(str) && str.length() <= 15 && str.length() >= 14 && C6347bm.m2511b(str) && !C6347bm.m2510c(str);
    }

    /* renamed from: d */
    public static String m1345d() {
        long a = m1359a(Environment.getDataDirectory());
        return (a / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) + "KB";
    }

    /* renamed from: d */
    public static String m1344d(Context context) {
        if (!m1343d(context)) {
            return null;
        }
        if (Build.VERSION.SDK_INT > 8 && Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return (String) C6340bh.m2547a("android.os.Build", "getSerial", (Object[]) null);
        }
        return null;
    }

    /* renamed from: d */
    private static boolean m1343d(Context context) {
        String packageName = context.getPackageName();
        return context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", packageName) == 0 || context.getPackageManager().checkPermission("android.permission.READ_PRIVILEGED_PHONE_STATE", packageName) == 0;
    }

    /* renamed from: e */
    public static String m1342e(Context context) {
        String str = f25335b;
        if (str != null) {
            return str;
        }
        try {
            f25335b = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            AbstractC6188c.m3173a("failure to get androidId: " + th);
        }
        return f25335b;
    }

    /* renamed from: f */
    public static String m1341f(Context context) {
        int c = m1350c();
        String g = m1340g(context);
        while (g == null) {
            c--;
            if (c <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            g = m1340g(context);
        }
        return g;
    }

    /* renamed from: g */
    public static String m1340g(Context context) {
        String str;
        Object a;
        Object a2;
        Object a3;
        if (C6613l.m925d()) {
            return "";
        }
        String str2 = f25332a;
        if (str2 != null) {
            return str2;
        }
        try {
            if (m1343d(context)) {
                String str3 = (!C6613l.m935a() || (a2 = C6340bh.m2547a("miui.telephony.TelephonyManager", "getDefault", new Object[0])) == null || (a3 = C6340bh.m2549a(a2, "getMiuiDeviceId", new Object[0])) == null || !(a3 instanceof String)) ? null : (String) String.class.cast(a3);
                if (str3 == null) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (Build.VERSION.SDK_INT < 26) {
                        str = telephonyManager.getDeviceId();
                    } else {
                        if (1 == telephonyManager.getPhoneType()) {
                            a = C6340bh.m2549a((Object) telephonyManager, "getImei", (Object[]) null);
                        } else if (2 == telephonyManager.getPhoneType()) {
                            a = C6340bh.m2549a((Object) telephonyManager, "getMeid", (Object[]) null);
                        }
                        str = (String) a;
                    }
                }
                str = str3;
            } else {
                str = null;
            }
            if (!m1346c(str)) {
                return "";
            }
            f25332a = str;
            return str;
        } catch (Throwable th) {
            AbstractC6188c.m3173a("failure to get id:" + th);
            return null;
        }
    }

    /* renamed from: h */
    public static String m1339h(Context context) {
        int c = m1350c();
        String j = m1337j(context);
        while (j == null) {
            c--;
            if (c <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            j = m1337j(context);
        }
        return j;
    }

    /* renamed from: i */
    public static String m1338i(Context context) {
        Object a;
        if (C6613l.m925d() || Build.VERSION.SDK_INT < 22) {
            return "";
        }
        if (!TextUtils.isEmpty(f25336c)) {
            return f25336c;
        }
        m1340g(context);
        if (TextUtils.isEmpty(f25332a)) {
            return "";
        }
        try {
            if (!m1343d(context)) {
                return "";
            }
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Integer num = (Integer) C6340bh.m2549a((Object) telephonyManager, "getPhoneCount", new Object[0]);
            if (num == null || num.intValue() <= 1) {
                return "";
            }
            String str = null;
            for (int i = 0; i < num.intValue(); i++) {
                if (Build.VERSION.SDK_INT < 26) {
                    a = C6340bh.m2549a((Object) telephonyManager, "getDeviceId", Integer.valueOf(i));
                } else if (1 == telephonyManager.getPhoneType()) {
                    a = C6340bh.m2549a((Object) telephonyManager, "getImei", Integer.valueOf(i));
                } else {
                    if (2 == telephonyManager.getPhoneType()) {
                        a = C6340bh.m2549a((Object) telephonyManager, "getMeid", Integer.valueOf(i));
                    }
                    if (!TextUtils.isEmpty(str) && !TextUtils.equals(f25332a, str) && m1346c(str)) {
                        f25336c += str + ",";
                    }
                }
                str = (String) a;
                if (!TextUtils.isEmpty(str)) {
                    f25336c += str + ",";
                }
            }
            int length = f25336c.length();
            if (length > 0) {
                f25336c = f25336c.substring(0, length - 1);
            }
            return f25336c;
        } catch (Exception e) {
            AbstractC6188c.m3173a("failure to get ids: " + e);
            return "";
        }
    }

    /* renamed from: j */
    public static String m1337j(Context context) {
        m1338i(context);
        if (TextUtils.isEmpty(f25336c)) {
            return "";
        }
        String str = "";
        for (String str2 : f25336c.split(",")) {
            if (m1346c(str2)) {
                str = str + C6347bm.m2521a(str2) + ",";
            }
        }
        int length = str.length();
        return length > 0 ? str.substring(0, length - 1) : str;
    }

    /* renamed from: k */
    public static synchronized String m1336k(Context context) {
        synchronized (C6565i.class) {
            if (f25338e != null) {
                return f25338e;
            }
            String e = m1342e(context);
            String d = m1344d(context);
            f25338e = C6347bm.m2512b(e + d);
            return f25338e;
        }
    }

    /* renamed from: l */
    public static synchronized String m1335l(Context context) {
        String b;
        synchronized (C6565i.class) {
            String e = m1342e(context);
            b = C6347bm.m2512b(e + ((String) null));
        }
        return b;
    }

    /* renamed from: m */
    public static String m1334m(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    /* renamed from: n */
    private static String m1333n(Context context) {
        Throwable th;
        C6750u uVar;
        C6750u uVar2 = null;
        r1 = null;
        r1 = null;
        r1 = null;
        r1 = null;
        r1 = null;
        String str = null;
        C6750u uVar3 = null;
        if (!m1347c(context)) {
            AbstractC6188c.m3173a("not support read lvdd.");
            return null;
        }
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevidlocal");
                if (!file.exists() || !file.isFile()) {
                    AbstractC6188c.m3168b("lvdf not exists");
                    uVar = null;
                } else {
                    uVar = C6750u.m411a(context, file);
                    try {
                        try {
                            String a = C6754y.m406a(file);
                            if (!TextUtils.isEmpty(a)) {
                                String[] split = a.split(f25339f);
                                if (split.length == 2) {
                                    String str2 = split[0];
                                    try {
                                        if (m1358a(str2) == Integer.parseInt(split[1])) {
                                            str = str2;
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str)) {
                                C6754y.m405a(file);
                                AbstractC6188c.m3168b("lvdd content invalid, remove it.");
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            uVar3 = uVar;
                            if (uVar3 != null) {
                                uVar3.m412a();
                            }
                            throw th;
                        }
                    } catch (IOException unused2) {
                        uVar2 = uVar;
                        AbstractC6188c.m3173a("get lvdd failure.");
                        if (uVar2 == null) {
                            return str;
                        }
                        uVar2.m412a();
                        return str;
                    }
                }
                if (uVar != null) {
                    uVar.m412a();
                }
                return str;
            } catch (IOException unused3) {
                str = null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: o */
    private static String m1332o(Context context) {
        int c = m1350c();
        String g = m1340g(context);
        while (TextUtils.isEmpty(g)) {
            c--;
            if (c <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            g = m1340g(context);
        }
        return g;
    }
}
