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
import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.umeng.socialize.net.utils.C16443b;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.xiaomi.push.go */
/* loaded from: classes3.dex */
public class C17000go {

    /* renamed from: a */
    private static String f53511a = null;

    /* renamed from: b */
    private static String f53512b = null;

    /* renamed from: c */
    private static String f53513c = "";

    /* renamed from: d */
    private static String f53514d;

    /* renamed from: e */
    private static String f53515e;

    /* renamed from: f */
    private static final String f53516f = String.valueOf((char) 2);

    /* renamed from: g */
    private static final String[] f53517g = {"--", "a-", "u-", "v-", "o-", "g-"};

    /* renamed from: h */
    private static String f53518h = null;

    /* renamed from: i */
    private static volatile boolean f53519i = false;

    /* renamed from: a */
    private static double m20379a(double d) {
        int i = 1;
        while (true) {
            double d2 = i;
            if (d2 >= d) {
                return d2;
            }
            i <<= 1;
        }
    }

    @TargetApi(17)
    /* renamed from: a */
    public static int m20380a() {
        Object a;
        if (Build.VERSION.SDK_INT >= 17 && (a = C16793an.m21380a("android.os.UserHandle", "myUserId", new Object[0])) != null) {
            return ((Integer) Integer.class.cast(a)).intValue();
        }
        return -1;
    }

    /* renamed from: a */
    private static long m20373a(File file) {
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
    private static String m20378a(int i) {
        if (i > 0) {
            String[] strArr = f53517g;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return f53517g[0];
    }

    /* renamed from: a */
    public static String m20377a(Context context) {
        try {
            return C17010gx.m20318a(context).m20317a();
        } catch (Exception e) {
            AbstractC16662c.m22023a("failure to get gaid:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static String m20374a(Context context, boolean z) {
        if (f53514d == null) {
            String e = m20359e(context);
            String f = !C17063it.m19699g() ? z ? m20357f(context) : m20344r(context) : "";
            String d = m20362d(context);
            int i = 1;
            if ((Build.VERSION.SDK_INT < 26) || !m20367b(f) || !m20367b(d)) {
                e = f + e + d;
            } else {
                String b = C16777ac.m21460a(context).mo19054b();
                if (!TextUtils.isEmpty(b)) {
                    e = b + e;
                    i = 2;
                } else {
                    String q = m20345q(context);
                    if (!TextUtils.isEmpty(q)) {
                        e = q;
                        i = 3;
                    } else {
                        String c = C16777ac.m21460a(context).mo19051c();
                        if (!TextUtils.isEmpty(c)) {
                            i = 4;
                            e = c;
                        } else {
                            i = 5;
                        }
                    }
                }
            }
            AbstractC16662c.m22018b("devid rule select:" + i);
            if (i == 3) {
                f53514d = e;
            } else {
                f53514d = m20378a(i) + C16800as.m21347b(e);
            }
            m20368b(context, f53514d);
        }
        return f53514d;
    }

    /* renamed from: a */
    public static void m20376a(Context context, String str) {
        AbstractC16662c.m22015c("update vdevid = " + str);
        if (!TextUtils.isEmpty(str)) {
            f53518h = str;
            C17077jf jfVar = null;
            try {
                try {
                    if (m20346p(context)) {
                        File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                        File file2 = new File(file, ".vdevid");
                        jfVar = C17077jf.m19636a(context, file2);
                        C17083jk.m19625a(file2);
                        C17083jk.m19623a(file2, f53518h);
                    }
                    C17083jk.m19623a(new File(context.getFilesDir(), ".vdevid"), f53518h);
                    if (jfVar == null) {
                        return;
                    }
                } catch (IOException unused) {
                    AbstractC16662c.m22023a("update vdevid failure.");
                    if (jfVar == null) {
                        return;
                    }
                }
                jfVar.m19637a();
            } catch (Throwable th) {
                if (jfVar != null) {
                    jfVar.m19637a();
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    public static void m20375a(Context context, Map<String, String> map) {
        if (map != null && context != null) {
            String q = m20345q(context);
            if (!TextUtils.isEmpty(q)) {
                map.put("local_virt_devid", q);
            }
        }
    }

    /* renamed from: a */
    public static boolean m20372a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            String[] strArr = f53517g;
            if (i >= strArr.length) {
                return false;
            }
            if (str.startsWith(strArr[i])) {
                return true;
            }
            i++;
        }
    }

    /* renamed from: b */
    private static float m20370b(int i) {
        float f = ((((((i + ShareConstants.MD5_FILE_BUF_LENGTH) / 524288) + 1) * 512) * 1024) / 1024.0f) / 1024.0f;
        double d = f;
        return d > 0.5d ? (float) Math.ceil(d) : f;
    }

    /* renamed from: b */
    public static String m20371b() {
        return m20370b(m20366c()) + "GB";
    }

    /* renamed from: b */
    public static String m20369b(Context context) {
        C17077jf jfVar = null;
        if (!m20346p(context)) {
            return null;
        }
        if (!TextUtils.isEmpty(f53518h)) {
            return f53518h;
        }
        f53518h = C17083jk.m19620b(new File(context.getFilesDir(), ".vdevid"));
        if (!TextUtils.isEmpty(f53518h)) {
            return f53518h;
        }
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevid");
                jfVar = C17077jf.m19636a(context, file);
                f53518h = "";
                String b = C17083jk.m19620b(file);
                if (b != null) {
                    f53518h = b;
                }
                String str = f53518h;
                if (jfVar != null) {
                    jfVar.m19637a();
                }
                return str;
            } catch (IOException unused) {
                AbstractC16662c.m22023a("getVDevID failure.");
                if (jfVar != null) {
                    jfVar.m19637a();
                }
                return f53518h;
            }
        } catch (Throwable th) {
            if (jfVar != null) {
                jfVar.m19637a();
            }
            throw th;
        }
    }

    /* renamed from: b */
    private static void m20368b(Context context, String str) {
        AbstractC16662c.m22015c("write lvdd = " + str);
        if (!TextUtils.isEmpty(str)) {
            C17077jf jfVar = null;
            try {
                try {
                    if (m20346p(context)) {
                        File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                        File file2 = new File(file, ".vdevidlocal");
                        if (!file2.exists() || !file2.isFile()) {
                            jfVar = C17077jf.m19636a(context, file2);
                            C17083jk.m19625a(file2);
                            C17083jk.m19623a(file2, f53514d + f53516f + m20364c(f53514d));
                            AbstractC16662c.m22018b("lvdd write succ.");
                        } else {
                            AbstractC16662c.m22018b("vdr exists, not rewrite.");
                            return;
                        }
                    } else {
                        AbstractC16662c.m22023a("not support write lvdd.");
                    }
                    if (jfVar == null) {
                        return;
                    }
                } catch (IOException unused) {
                    AbstractC16662c.m22023a("write lvdd failure.");
                    if (0 == 0) {
                        return;
                    }
                }
                jfVar.m19637a();
            } catch (Throwable th) {
                if (0 != 0) {
                    jfVar.m19637a();
                }
                throw th;
            }
        }
    }

    /* renamed from: b */
    private static boolean m20367b(String str) {
        if (str == null) {
            return true;
        }
        String trim = str.trim();
        return trim.length() == 0 || trim.equalsIgnoreCase(Constants.f8361n) || trim.equalsIgnoreCase("unknown");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
        if (r1 == null) goto L26;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m20366c() {
        /*
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "/proc/meminfo"
            r0.<init>(r1)
            boolean r0 = r0.exists()
            r2 = 0
            if (r0 == 0) goto L57
            r0 = 0
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L53
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L53
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L53
            r4 = 8192(0x2000, float:1.14794E-41)
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L53
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r3 != 0) goto L41
            java.lang.String r3 = "\\s+"
            java.lang.String[] r0 = r0.split(r3)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r0 == 0) goto L41
            int r3 = r0.length     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            r4 = 2
            if (r3 < r4) goto L41
            r3 = 1
            r4 = r0[r3]     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            boolean r4 = android.text.TextUtils.isDigitsOnly(r4)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            if (r4 == 0) goto L41
            r0 = r0[r3]     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            r2 = r0
        L41:
            r1.close()     // Catch: java.io.IOException -> L57
            goto L57
        L45:
            r0 = move-exception
            goto L4d
        L47:
            goto L54
        L49:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L4d:
            if (r1 == 0) goto L52
            r1.close()     // Catch: java.io.IOException -> L52
        L52:
            throw r0
        L53:
            r1 = r0
        L54:
            if (r1 == 0) goto L57
            goto L41
        L57:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C17000go.m20366c():int");
    }

    /* renamed from: c */
    private static int m20364c(String str) {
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

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m20365c(android.content.Context r6) {
        /*
            boolean r0 = m20346p(r6)
            r1 = 0
            if (r0 == 0) goto Lb4
            boolean r0 = com.xiaomi.push.C17000go.f53519i
            if (r0 == 0) goto Ld
            goto Lb4
        Ld:
            r0 = 1
            com.xiaomi.push.C17000go.f53519i = r0
            java.io.File r0 = new java.io.File
            java.io.File r2 = r6.getFilesDir()
            java.lang.String r3 = ".vdevid"
            r0.<init>(r2, r3)
            java.lang.String r0 = com.xiaomi.push.C17083jk.m19620b(r0)
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.io.File r4 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.lang.String r5 = "/.vdevdir/"
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r4.<init>(r2, r3)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            com.xiaomi.push.jf r2 = com.xiaomi.push.C17077jf.m19636a(r6, r4)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.lang.String r3 = com.xiaomi.push.C17083jk.m19620b(r4)     // Catch: java.io.IOException -> L40 java.lang.Throwable -> Lac
            if (r2 == 0) goto L4b
            r2.m19637a()
            goto L4b
        L3d:
            r6 = move-exception
            goto Lae
        L3f:
            r2 = r1
        L40:
            java.lang.String r3 = "check id failure."
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r3)     // Catch: java.lang.Throwable -> Lac
            if (r2 == 0) goto L4a
            r2.m19637a()
        L4a:
            r3 = r1
        L4b:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto La4
            com.xiaomi.push.C17000go.f53518h = r0
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L6e
            int r2 = r3.length()
            r4 = 128(0x80, float:1.794E-43)
            if (r2 <= r4) goto L62
            goto L6e
        L62:
            boolean r6 = android.text.TextUtils.equals(r0, r3)
            if (r6 != 0) goto L85
            java.lang.String r6 = "vid changed, need sync"
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r6)
            return r3
        L6e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "recover vid :"
            r2.append(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r2)
            m20376a(r6, r0)
        L85:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "vdevid = "
            r6.append(r0)
            java.lang.String r0 = com.xiaomi.push.C17000go.f53518h
            r6.append(r0)
            java.lang.String r0 = " "
            r6.append(r0)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22015c(r6)
            return r1
        La4:
            java.lang.String r6 = "empty local vid"
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22023a(r6)
            java.lang.String r6 = "F*"
            return r6
        Lac:
            r6 = move-exception
            r1 = r2
        Lae:
            if (r1 == 0) goto Lb3
            r1.m19637a()
        Lb3:
            throw r6
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C17000go.m20365c(android.content.Context):java.lang.String");
    }

    /* renamed from: d */
    public static String m20363d() {
        double a = m20373a(Environment.getDataDirectory());
        Double.isNaN(a);
        return m20379a(((a / 1024.0d) / 1024.0d) / 1024.0d) + "GB";
    }

    /* renamed from: d */
    public static String m20362d(Context context) {
        if (!m20343s(context)) {
            return null;
        }
        if (Build.VERSION.SDK_INT > 8 && Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return (String) C16793an.m21380a("android.os.Build", "getSerial", (Object[]) null);
        }
        return null;
    }

    /* renamed from: d */
    private static boolean m20361d(String str) {
        return !TextUtils.isEmpty(str) && str.length() <= 15 && str.length() >= 14 && C16800as.m21344e(str) && !C16800as.m21343f(str);
    }

    /* renamed from: e */
    public static String m20360e() {
        return m20366c() + "KB";
    }

    /* renamed from: e */
    public static String m20359e(Context context) {
        String str = f53512b;
        if (str != null) {
            return str;
        }
        try {
            f53512b = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
        } catch (Throwable th) {
            AbstractC16662c.m22023a("failure to get androidId: " + th);
        }
        return f53512b;
    }

    /* renamed from: f */
    public static String m20358f() {
        long a = m20373a(Environment.getDataDirectory());
        return (a / 1024) + "KB";
    }

    /* renamed from: f */
    public static String m20357f(Context context) {
        int g = m20356g();
        String g2 = m20355g(context);
        while (g2 == null) {
            g--;
            if (g <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            g2 = m20355g(context);
        }
        return g2;
    }

    /* renamed from: g */
    private static int m20356g() {
        return Build.VERSION.SDK_INT < 29 ? 10 : 0;
    }

    /* renamed from: g */
    public static String m20355g(Context context) {
        String str;
        Object a;
        Object a2;
        Object a3;
        if (C17063it.m19699g()) {
            return "";
        }
        String str2 = f53511a;
        if (str2 != null) {
            return str2;
        }
        try {
            if (m20343s(context)) {
                String str3 = (!C17063it.m19711a() || (a2 = C16793an.m21380a("miui.telephony.TelephonyManager", "getDefault", new Object[0])) == null || (a3 = C16793an.m21382a(a2, "getMiuiDeviceId", new Object[0])) == null || !(a3 instanceof String)) ? null : (String) String.class.cast(a3);
                if (str3 == null) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (Build.VERSION.SDK_INT < 26) {
                        str = telephonyManager.getDeviceId();
                    } else {
                        if (1 == telephonyManager.getPhoneType()) {
                            a = C16793an.m21382a((Object) telephonyManager, "getImei", (Object[]) null);
                        } else if (2 == telephonyManager.getPhoneType()) {
                            a = C16793an.m21382a((Object) telephonyManager, "getMeid", (Object[]) null);
                        }
                        str = (String) a;
                    }
                }
                str = str3;
            } else {
                str = null;
            }
            if (!m20361d(str)) {
                return "";
            }
            f53511a = str;
            return str;
        } catch (Throwable th) {
            AbstractC16662c.m22023a("failure to get id:" + th);
            return null;
        }
    }

    /* renamed from: h */
    public static String m20354h(Context context) {
        int g = m20356g();
        String j = m20352j(context);
        while (j == null) {
            g--;
            if (g <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            j = m20352j(context);
        }
        return j;
    }

    /* renamed from: i */
    public static String m20353i(Context context) {
        Object a;
        if (C17063it.m19699g() || Build.VERSION.SDK_INT < 22) {
            return "";
        }
        if (!TextUtils.isEmpty(f53513c)) {
            return f53513c;
        }
        m20355g(context);
        if (TextUtils.isEmpty(f53511a)) {
            return "";
        }
        try {
            if (m20343s(context)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                Integer num = (Integer) C16793an.m21382a((Object) telephonyManager, "getPhoneCount", new Object[0]);
                if (num != null && num.intValue() > 1) {
                    String str = null;
                    for (int i = 0; i < num.intValue(); i++) {
                        if (Build.VERSION.SDK_INT < 26) {
                            a = C16793an.m21382a((Object) telephonyManager, "getDeviceId", Integer.valueOf(i));
                        } else if (1 == telephonyManager.getPhoneType()) {
                            a = C16793an.m21382a((Object) telephonyManager, "getImei", Integer.valueOf(i));
                        } else {
                            if (2 == telephonyManager.getPhoneType()) {
                                a = C16793an.m21382a((Object) telephonyManager, "getMeid", Integer.valueOf(i));
                            }
                            if (!TextUtils.isEmpty(str) && !TextUtils.equals(f53511a, str) && m20361d(str)) {
                                f53513c += str + C16737c.f52602r;
                            }
                        }
                        str = (String) a;
                        if (!TextUtils.isEmpty(str)) {
                            f53513c += str + C16737c.f52602r;
                        }
                    }
                    int length = f53513c.length();
                    if (length > 0) {
                        f53513c = f53513c.substring(0, length - 1);
                    }
                    return f53513c;
                }
            }
            return "";
        } catch (Exception e) {
            AbstractC16662c.m22023a("failure to get ids: " + e);
            return "";
        }
    }

    /* renamed from: j */
    public static String m20352j(Context context) {
        m20353i(context);
        if (TextUtils.isEmpty(f53513c)) {
            return "";
        }
        String str = "";
        for (String str2 : f53513c.split(C16737c.f52602r)) {
            if (m20361d(str2)) {
                str = str + C16800as.m21354a(str2) + C16737c.f52602r;
            }
        }
        int length = str.length();
        return length > 0 ? str.substring(0, length - 1) : str;
    }

    /* renamed from: k */
    public static synchronized String m20351k(Context context) {
        synchronized (C17000go.class) {
            if (f53515e != null) {
                return f53515e;
            }
            String e = m20359e(context);
            String d = m20362d(context);
            f53515e = C16800as.m21347b(e + d);
            return f53515e;
        }
    }

    /* renamed from: l */
    public static synchronized String m20350l(Context context) {
        String b;
        synchronized (C17000go.class) {
            String e = m20359e(context);
            b = C16800as.m21347b(e + ((String) null));
        }
        return b;
    }

    /* renamed from: m */
    public static String m20349m(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    /* renamed from: n */
    public static boolean m20348n(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: o */
    public static boolean m20347o(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    /* renamed from: p */
    private static boolean m20346p(Context context) {
        boolean z = false;
        if ((Build.VERSION.SDK_INT >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) || !C17064iu.m19697a(context, "android.permission.WRITE_EXTERNAL_STORAGE") || C17063it.m19711a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            z = true;
        }
        return !z ? C17076je.m19645b(context) : z;
    }

    /* renamed from: q */
    private static String m20345q(Context context) {
        Throwable th;
        String str;
        C17077jf jfVar;
        C17077jf jfVar2 = null;
        r1 = null;
        r1 = null;
        r1 = null;
        r1 = null;
        r1 = null;
        String str2 = null;
        C17077jf jfVar3 = null;
        if (!m20346p(context)) {
            AbstractC16662c.m22023a("not support read lvdd.");
            return null;
        }
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevidlocal");
                if (!file.exists() || !file.isFile()) {
                    AbstractC16662c.m22018b("lvdf not exists");
                    jfVar = null;
                } else {
                    jfVar = C17077jf.m19636a(context, file);
                    try {
                        try {
                            String b = C17083jk.m19620b(file);
                            if (!TextUtils.isEmpty(b)) {
                                String[] split = b.split(f53516f);
                                if (split.length == 2) {
                                    String str3 = split[0];
                                    try {
                                        if (m20364c(str3) == Integer.parseInt(split[1])) {
                                            str2 = str3;
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                C17083jk.m19625a(file);
                                AbstractC16662c.m22018b("lvdd content invalid, remove it.");
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            jfVar3 = jfVar;
                            if (jfVar3 != null) {
                                jfVar3.m19637a();
                            }
                            throw th;
                        }
                    } catch (IOException unused2) {
                        str = str2;
                        jfVar2 = jfVar;
                        AbstractC16662c.m22023a("get lvdd failure.");
                        if (jfVar2 == null) {
                            return str;
                        }
                        jfVar2.m19637a();
                        return str;
                    }
                }
                if (jfVar != null) {
                    jfVar.m19637a();
                }
                return str2;
            } catch (IOException unused3) {
                str = null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: r */
    private static String m20344r(Context context) {
        int g = m20356g();
        String g2 = m20355g(context);
        while (TextUtils.isEmpty(g2)) {
            g--;
            if (g <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            g2 = m20355g(context);
        }
        return g2;
    }

    /* renamed from: s */
    private static boolean m20343s(Context context) {
        String packageName = context.getPackageName();
        return context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", packageName) == 0 || context.getPackageManager().checkPermission("android.permission.READ_PRIVILEGED_PHONE_STATE", packageName) == 0;
    }
}
