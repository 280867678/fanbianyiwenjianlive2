package d.l.c;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.yanzhenjie.permission.n.e;
import d.l.a.a.a.c;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public class i7 {

    /* renamed from: a  reason: collision with root package name */
    private static String f10362a = null;

    /* renamed from: b  reason: collision with root package name */
    private static String f10363b = "";

    /* renamed from: c  reason: collision with root package name */
    private static String f10364c;

    /* renamed from: d  reason: collision with root package name */
    private static String f10365d;

    /* renamed from: e  reason: collision with root package name */
    private static String f10366e;

    /* renamed from: f  reason: collision with root package name */
    private static volatile boolean f10367f;

    @TargetApi(17)
    public static int a() {
        Object a2;
        if (Build.VERSION.SDK_INT >= 17 && (a2 = u.a("android.os.UserHandle", "myUserId", new Object[0])) != null) {
            return ((Integer) Integer.class.cast(a2)).intValue();
        }
        return -1;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static String m5744a() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 8 && i2 < 26) {
            return Build.SERIAL;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return (String) u.a("android.os.Build", "getSerial", (Object[]) null);
        }
        return null;
    }

    public static String a(Context context) {
        String e2 = e(context);
        return "a-" + z.b(((String) null) + e2 + ((String) null));
    }

    public static String a(Context context, boolean z) {
        if (f10364c == null) {
            String f2 = !z8.d() ? z ? f(context) : o(context) : "";
            String e2 = e(context);
            String a2 = m5744a();
            StringBuilder sb = new StringBuilder();
            sb.append("a-");
            sb.append(z.b(f2 + e2 + a2));
            f10364c = sb.toString();
        }
        return f10364c;
    }

    public static void a(Context context, String str) {
        c.c("update vdevid = " + str);
        if (!TextUtils.isEmpty(str)) {
            f10366e = str;
            i9 i9Var = null;
            try {
                try {
                    if (m5745a(context)) {
                        File file = new File(Environment.getExternalStorageDirectory(), "/Xiaomi/");
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                        File file2 = new File(file, ".vdevid");
                        i9Var = i9.a(context, file2);
                        m9.m5856a(file2);
                        m9.a(file2, f10366e);
                    }
                    m9.a(new File(context.getFilesDir(), ".vdevid"), f10366e);
                    if (i9Var == null) {
                        return;
                    }
                } catch (IOException e2) {
                    c.m5604a("update vdevid failure :" + e2.getMessage());
                    if (i9Var == null) {
                        return;
                    }
                }
                i9Var.a();
            } catch (Throwable th) {
                if (i9Var != null) {
                    i9Var.a();
                }
                throw th;
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    private static boolean m5745a(Context context) {
        boolean z = false;
        if (!a9.a(context, e.WRITE_EXTERNAL_STORAGE) || z8.m6018a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            z = true;
        }
        return !z ? h9.m5734a(context) : z;
    }

    private static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.length() <= 15 && str.length() >= 14 && z.m6001b(str) && !z.c(str);
    }

    public static String b(Context context) {
        try {
            return j8.a(context).a();
        } catch (Exception e2) {
            c.m5604a("failure to get gaid:" + e2.getMessage());
            return null;
        }
    }

    /* renamed from: b  reason: collision with other method in class */
    private static boolean m5746b(Context context) {
        return context.getPackageManager().checkPermission(e.READ_PHONE_STATE, context.getPackageName()) == 0;
    }

    public static String c(Context context) {
        i9 i9Var = null;
        if (!m5745a(context)) {
            return null;
        }
        if (!TextUtils.isEmpty(f10366e)) {
            return f10366e;
        }
        f10366e = m9.a(new File(context.getFilesDir(), ".vdevid"));
        if (!TextUtils.isEmpty(f10366e)) {
            return f10366e;
        }
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/Xiaomi/"), ".vdevid");
                i9Var = i9.a(context, file);
                f10366e = "";
                String a2 = m9.a(file);
                if (a2 != null) {
                    f10366e = a2;
                }
                String str = f10366e;
                if (i9Var != null) {
                    i9Var.a();
                }
                return str;
            } catch (IOException e2) {
                c.m5604a("getVDevID failure :" + e2.getMessage());
                if (i9Var != null) {
                    i9Var.a();
                }
                return f10366e;
            }
        } catch (Throwable th) {
            if (i9Var != null) {
                i9Var.a();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d(android.content.Context r6) {
        /*
            boolean r0 = m5745a(r6)
            r1 = 0
            if (r0 == 0) goto L_0x00cb
            boolean r0 = d.l.c.i7.f10367f
            if (r0 == 0) goto L_0x000d
            goto L_0x00cb
        L_0x000d:
            r0 = 1
            d.l.c.i7.f10367f = r0
            java.io.File r0 = new java.io.File
            java.io.File r2 = r6.getFilesDir()
            java.lang.String r3 = ".vdevid"
            r0.<init>(r2, r3)
            java.lang.String r0 = d.l.c.m9.a(r0)
            java.io.File r2 = new java.io.File     // Catch: all -> 0x003f, IOException -> 0x0043
            java.io.File r4 = android.os.Environment.getExternalStorageDirectory()     // Catch: all -> 0x003f, IOException -> 0x0043
            java.lang.String r5 = "/Xiaomi/"
            r2.<init>(r4, r5)     // Catch: all -> 0x003f, IOException -> 0x0043
            java.io.File r4 = new java.io.File     // Catch: all -> 0x003f, IOException -> 0x0043
            r4.<init>(r2, r3)     // Catch: all -> 0x003f, IOException -> 0x0043
            d.l.c.i9 r2 = d.l.c.i9.a(r6, r4)     // Catch: all -> 0x003f, IOException -> 0x0043
            java.lang.String r3 = d.l.c.m9.a(r4)     // Catch: IOException -> 0x003d, all -> 0x00c4
            if (r2 == 0) goto L_0x0063
            r2.a()
            goto L_0x0063
        L_0x003d:
            r3 = move-exception
            goto L_0x0045
        L_0x003f:
            r6 = move-exception
            r2 = r1
            goto L_0x00c5
        L_0x0043:
            r3 = move-exception
            r2 = r1
        L_0x0045:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x00c4
            r4.<init>()     // Catch: all -> 0x00c4
            java.lang.String r5 = "check id failure :"
            r4.append(r5)     // Catch: all -> 0x00c4
            java.lang.String r3 = r3.getMessage()     // Catch: all -> 0x00c4
            r4.append(r3)     // Catch: all -> 0x00c4
            java.lang.String r3 = r4.toString()     // Catch: all -> 0x00c4
            d.l.a.a.a.c.m5604a(r3)     // Catch: all -> 0x00c4
            if (r2 == 0) goto L_0x0062
            r2.a()
        L_0x0062:
            r3 = r1
        L_0x0063:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L_0x00bc
            d.l.c.i7.f10366e = r0
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L_0x0086
            int r2 = r3.length()
            r4 = 128(0x80, float:1.794E-43)
            if (r2 <= r4) goto L_0x007a
            goto L_0x0086
        L_0x007a:
            boolean r6 = android.text.TextUtils.equals(r0, r3)
            if (r6 != 0) goto L_0x009d
            java.lang.String r6 = "vid changed, need sync"
            d.l.a.a.a.c.m5604a(r6)
            return r3
        L_0x0086:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "recover vid :"
            r2.append(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            d.l.a.a.a.c.m5604a(r2)
            a(r6, r0)
        L_0x009d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "vdevid = "
            r6.append(r0)
            java.lang.String r0 = d.l.c.i7.f10366e
            r6.append(r0)
            java.lang.String r0 = " "
            r6.append(r0)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            d.l.a.a.a.c.c(r6)
            return r1
        L_0x00bc:
            java.lang.String r6 = "empty local vid"
            d.l.a.a.a.c.m5604a(r6)
            java.lang.String r6 = "F*"
            return r6
        L_0x00c4:
            r6 = move-exception
        L_0x00c5:
            if (r2 == 0) goto L_0x00ca
            r2.a()
        L_0x00ca:
            throw r6
        L_0x00cb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.i7.d(android.content.Context):java.lang.String");
    }

    public static String e(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            c.a(th);
            return null;
        }
    }

    public static String f(Context context) {
        String g2 = g(context);
        int i2 = 10;
        while (g2 == null) {
            i2--;
            if (i2 <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            g2 = g(context);
        }
        return g2;
    }

    public static String g(Context context) {
        Object a2;
        Object a3;
        Object a4;
        if (z8.d()) {
            return "";
        }
        String str = f10362a;
        if (str != null) {
            return str;
        }
        try {
            String str2 = (!z8.m6018a() || (a3 = u.a("miui.telephony.TelephonyManager", "getDefault", new Object[0])) == null || (a4 = u.a(a3, "getMiuiDeviceId", new Object[0])) == null || !(a4 instanceof String)) ? null : (String) String.class.cast(a4);
            if (str2 == null && m5746b(context)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (Build.VERSION.SDK_INT < 26) {
                    str2 = telephonyManager.getDeviceId();
                } else {
                    if (1 == telephonyManager.getPhoneType()) {
                        a2 = u.a(telephonyManager, "getImei", (Object[]) null);
                    } else if (2 == telephonyManager.getPhoneType()) {
                        a2 = u.a(telephonyManager, "getMeid", (Object[]) null);
                    }
                    str2 = (String) a2;
                }
            }
            if (!a(str2)) {
                return "";
            }
            f10362a = str2;
            return str2;
        } catch (Throwable th) {
            c.a(th);
            return null;
        }
    }

    public static String h(Context context) {
        String j2 = j(context);
        int i2 = 10;
        while (j2 == null) {
            i2--;
            if (i2 <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            j2 = j(context);
        }
        return j2;
    }

    public static String i(Context context) {
        Object a2;
        if (z8.d() || Build.VERSION.SDK_INT < 22) {
            return "";
        }
        if (!TextUtils.isEmpty(f10363b)) {
            return f10363b;
        }
        if (!m5746b(context)) {
            return "";
        }
        g(context);
        if (TextUtils.isEmpty(f10362a)) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            Integer num = (Integer) u.a(telephonyManager, "getPhoneCount", new Object[0]);
            if (num == null || num.intValue() <= 1) {
                return "";
            }
            String str = null;
            for (int i2 = 0; i2 < num.intValue(); i2++) {
                if (Build.VERSION.SDK_INT < 26) {
                    a2 = u.a(telephonyManager, "getDeviceId", Integer.valueOf(i2));
                } else if (1 == telephonyManager.getPhoneType()) {
                    a2 = u.a(telephonyManager, "getImei", Integer.valueOf(i2));
                } else {
                    if (2 == telephonyManager.getPhoneType()) {
                        a2 = u.a(telephonyManager, "getMeid", Integer.valueOf(i2));
                    }
                    if (!TextUtils.isEmpty(str) && !TextUtils.equals(f10362a, str) && a(str)) {
                        f10363b += str + ",";
                    }
                }
                str = (String) a2;
                if (!TextUtils.isEmpty(str)) {
                    f10363b += str + ",";
                }
            }
            int length = f10363b.length();
            if (length > 0) {
                f10363b = f10363b.substring(0, length - 1);
            }
            return f10363b;
        } catch (Exception e2) {
            c.d(e2.toString());
            return "";
        }
    }

    public static String j(Context context) {
        i(context);
        if (TextUtils.isEmpty(f10363b)) {
            return "";
        }
        String str = "";
        for (String str2 : f10363b.split(",")) {
            if (a(str2)) {
                str = str + z.a(str2) + ",";
            }
        }
        int length = str.length();
        return length > 0 ? str.substring(0, length - 1) : str;
    }

    public static synchronized String k(Context context) {
        synchronized (i7.class) {
            if (f10365d != null) {
                return f10365d;
            }
            String e2 = e(context);
            String a2 = m5744a();
            f10365d = z.b(e2 + a2);
            return f10365d;
        }
    }

    public static synchronized String l(Context context) {
        String b2;
        synchronized (i7.class) {
            String e2 = e(context);
            b2 = z.b(e2 + ((String) null));
        }
        return b2;
    }

    public static String m(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    public static String n(Context context) {
        return "";
    }

    private static String o(Context context) {
        String g2 = g(context);
        int i2 = 10;
        while (TextUtils.isEmpty(g2)) {
            i2--;
            if (i2 <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            g2 = g(context);
        }
        return g2;
    }
}
