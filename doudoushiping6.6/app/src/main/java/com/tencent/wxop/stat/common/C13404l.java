package com.tencent.wxop.stat.common;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import co.tinode.tinodesdk.model.VCard;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.wxop.stat.StatConfig;
import com.tencent.wxop.stat.StatSpecifyReportedInfo;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileReader;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.zip.GZIPInputStream;
import org.apache.http.HttpHost;
import org.json.JSONObject;

/* renamed from: com.tencent.wxop.stat.common.l */
/* loaded from: classes5.dex */
public class C13404l {

    /* renamed from: a */
    private static String f46902a = null;

    /* renamed from: b */
    private static String f46903b = null;

    /* renamed from: c */
    private static String f46904c = null;

    /* renamed from: d */
    private static String f46905d = null;

    /* renamed from: e */
    private static Random f46906e = null;

    /* renamed from: f */
    private static DisplayMetrics f46907f = null;

    /* renamed from: g */
    private static String f46908g = null;

    /* renamed from: h */
    private static String f46909h = "";

    /* renamed from: i */
    private static String f46910i = "";

    /* renamed from: j */
    private static int f46911j = -1;

    /* renamed from: k */
    private static StatLogger f46912k = null;

    /* renamed from: l */
    private static String f46913l = null;

    /* renamed from: m */
    private static String f46914m = null;

    /* renamed from: n */
    private static volatile int f46915n = -1;

    /* renamed from: o */
    private static String f46916o = null;

    /* renamed from: p */
    private static String f46917p = null;

    /* renamed from: q */
    private static long f46918q = -1;

    /* renamed from: r */
    private static String f46919r = "";

    /* renamed from: s */
    private static C13407o f46920s = null;

    /* renamed from: t */
    private static String f46921t = "__MTA_FIRST_ACTIVATE__";

    /* renamed from: u */
    private static int f46922u = -1;

    /* renamed from: v */
    private static long f46923v = -1;

    /* renamed from: w */
    private static int f46924w = 0;

    /* renamed from: x */
    private static String f46925x = "";

    /* renamed from: A */
    public static String m26258A(Context context) {
        if (context == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        if (resolveActivity.activityInfo != null && !resolveActivity.activityInfo.packageName.equals("android")) {
            return resolveActivity.activityInfo.packageName;
        }
        return null;
    }

    /* renamed from: B */
    private static long m26257B(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* renamed from: a */
    public static int m26256a() {
        return m26233g().nextInt(Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static int m26250a(Context context, boolean z) {
        if (z) {
            f46924w = m26213y(context);
        }
        return f46924w;
    }

    /* renamed from: a */
    public static Long m26247a(String str, String str2, int i, int i2, Long l) {
        if (!(str == null || str2 == null)) {
            if (str2.equalsIgnoreCase(".") || str2.equalsIgnoreCase("|")) {
                str2 = "\\" + str2;
            }
            String[] split = str.split(str2);
            if (split.length == i2) {
                try {
                    Long l2 = 0L;
                    for (String str3 : split) {
                        l2 = Long.valueOf(i * (l2.longValue() + Long.valueOf(str3).longValue()));
                    }
                    return l2;
                } catch (NumberFormatException unused) {
                }
            }
        }
        return l;
    }

    /* renamed from: a */
    public static String m26255a(int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.roll(6, i);
        return new SimpleDateFormat("yyyyMMdd").format(calendar.getTime());
    }

    /* renamed from: a */
    public static String m26254a(long j) {
        return new SimpleDateFormat("yyyyMMdd").format(new Date(j));
    }

    /* renamed from: a */
    public static String m26251a(Context context, String str) {
        if (StatConfig.isEnableConcurrentProcess()) {
            if (f46914m == null) {
                f46914m = m26223o(context);
            }
            if (f46914m != null) {
                return str + AbstractC17582d.f55805a + f46914m;
            }
        }
        return str;
    }

    /* renamed from: a */
    public static String m26248a(String str) {
        if (str == null) {
            return "0";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] digest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i));
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            return "0";
        }
    }

    /* renamed from: a */
    public static HttpHost m26253a(Context context) {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        if (context == null) {
            return null;
        }
        try {
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0 || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return null;
        }
        if ((activeNetworkInfo.getTypeName() != null && activeNetworkInfo.getTypeName().equalsIgnoreCase("WIFI")) || (extraInfo = activeNetworkInfo.getExtraInfo()) == null) {
            return null;
        }
        if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap") && !extraInfo.equals("uniwap")) {
            if (extraInfo.equals("ctwap")) {
                return new HttpHost("10.0.0.200", 80);
            }
            String defaultHost = Proxy.getDefaultHost();
            if (defaultHost != null && defaultHost.trim().length() > 0) {
                return new HttpHost(defaultHost, Proxy.getDefaultPort());
            }
            return null;
        }
        return new HttpHost("10.0.0.172", 80);
    }

    /* renamed from: a */
    public static void m26252a(Context context, int i) {
        f46924w = i;
        C13409q.m26202b(context, "mta.qq.com.difftime", i);
    }

    /* renamed from: a */
    public static boolean m26249a(StatSpecifyReportedInfo statSpecifyReportedInfo) {
        if (statSpecifyReportedInfo == null) {
            return false;
        }
        return m26240c(statSpecifyReportedInfo.getAppKey());
    }

    /* renamed from: a */
    public static byte[] m26246a(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[4096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length * 2);
        while (true) {
            int read = gZIPInputStream.read(bArr2);
            if (read != -1) {
                byteArrayOutputStream.write(bArr2, 0, read);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayInputStream.close();
                gZIPInputStream.close();
                byteArrayOutputStream.close();
                return byteArray;
            }
        }
    }

    /* renamed from: b */
    public static long m26243b(String str) {
        return m26247a(str, ".", 100, 3, 0L).longValue();
    }

    /* renamed from: b */
    public static synchronized StatLogger m26245b() {
        StatLogger statLogger;
        synchronized (C13404l.class) {
            if (f46912k == null) {
                StatLogger statLogger2 = new StatLogger(StatConstants.LOG_TAG);
                f46912k = statLogger2;
                statLogger2.setDebugEnable(false);
            }
            statLogger = f46912k;
        }
        return statLogger;
    }

    /* renamed from: b */
    public static synchronized String m26244b(Context context) {
        synchronized (C13404l.class) {
            if (f46902a == null || f46902a.trim().length() == 0) {
                String a = C13410r.m26199a(context);
                f46902a = a;
                if (a == null || f46902a.trim().length() == 0) {
                    f46902a = Integer.toString(m26233g().nextInt(Integer.MAX_VALUE));
                }
                return f46902a;
            }
            return f46902a;
        }
    }

    /* renamed from: c */
    public static long m26242c() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            return calendar.getTimeInMillis() + 86400000;
        } catch (Throwable th) {
            f46912k.m26286e(th);
            return System.currentTimeMillis() + 86400000;
        }
    }

    /* renamed from: c */
    public static synchronized String m26241c(Context context) {
        String str;
        synchronized (C13404l.class) {
            if (f46904c == null || f46904c.trim().length() == 0) {
                f46904c = C13410r.m26194b(context);
            }
            str = f46904c;
        }
        return str;
    }

    /* renamed from: c */
    public static boolean m26240c(String str) {
        return (str == null || str.trim().length() == 0) ? false : true;
    }

    /* renamed from: d */
    public static DisplayMetrics m26238d(Context context) {
        if (f46907f == null) {
            f46907f = new DisplayMetrics();
            ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(f46907f);
        }
        return f46907f;
    }

    /* renamed from: d */
    public static String m26239d() {
        if (m26240c(f46917p)) {
            return f46917p;
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        String str = String.valueOf((statFs.getBlockSize() * statFs.getAvailableBlocks()) / 1000000) + "/" + String.valueOf(m26237e() / 1000000);
        f46917p = str;
        return str;
    }

    /* renamed from: e */
    public static long m26237e() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCount() * statFs.getBlockSize();
    }

    /* renamed from: e */
    public static boolean m26236e(Context context) {
        NetworkInfo[] allNetworkInfo;
        try {
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        if (C13410r.m26197a(context, "android.permission.ACCESS_WIFI_STATE")) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (!(connectivityManager == null || (allNetworkInfo = connectivityManager.getAllNetworkInfo()) == null)) {
                for (int i = 0; i < allNetworkInfo.length; i++) {
                    if (allNetworkInfo[i].getTypeName().equalsIgnoreCase("WIFI") && allNetworkInfo[i].isConnected()) {
                        return true;
                    }
                }
            }
            return false;
        }
        f46912k.warn("can not get the permission of android.permission.ACCESS_WIFI_STATE");
        return false;
    }

    /* renamed from: f */
    public static String m26234f(Context context) {
        if (context == null) {
            return null;
        }
        return context.getClass().getName();
    }

    /* renamed from: g */
    public static String m26232g(Context context) {
        TelephonyManager telephonyManager;
        String str = f46908g;
        if (str != null) {
            return str;
        }
        try {
            if (!C13410r.m26197a(context, "android.permission.READ_PHONE_STATE")) {
                f46912k.m26287e("Could not get permission of android.permission.READ_PHONE_STATE");
            } else if (m26229i(context) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                f46908g = telephonyManager.getSimOperator();
            }
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        return f46908g;
    }

    /* renamed from: g */
    private static synchronized Random m26233g() {
        Random random;
        synchronized (C13404l.class) {
            if (f46906e == null) {
                f46906e = new Random();
            }
            random = f46906e;
        }
        return random;
    }

    /* renamed from: h */
    private static long m26231h() {
        long j = f46918q;
        if (j > 0) {
            return j;
        }
        long j2 = 1;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            j2 = Integer.valueOf(bufferedReader.readLine().split("\\s+")[1]).intValue() * 1024;
            bufferedReader.close();
        } catch (Exception unused) {
        }
        f46918q = j2;
        return j2;
    }

    /* renamed from: h */
    public static String m26230h(Context context) {
        if (m26240c(f46909h)) {
            return f46909h;
        }
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            f46909h = str;
            if (str == null) {
                return "";
            }
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        return f46909h;
    }

    /* renamed from: i */
    public static boolean m26229i(Context context) {
        return context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", context.getPackageName()) == 0;
    }

    /* renamed from: j */
    public static String m26228j(Context context) {
        try {
            if (!C13410r.m26197a(context, "android.permission.INTERNET") || !C13410r.m26197a(context, "android.permission.ACCESS_NETWORK_STATE")) {
                f46912k.m26287e("can not get the permission of android.permission.ACCESS_WIFI_STATE");
            } else {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    String typeName = activeNetworkInfo.getTypeName();
                    String extraInfo = activeNetworkInfo.getExtraInfo();
                    if (typeName != null) {
                        if (typeName.equalsIgnoreCase("WIFI")) {
                            return "WIFI";
                        }
                        if (typeName.equalsIgnoreCase(VCard.TYPE_MOBILE)) {
                            if (extraInfo == null) {
                                return VCard.TYPE_MOBILE;
                            }
                        } else if (extraInfo == null) {
                            return typeName;
                        }
                        return extraInfo;
                    }
                }
            }
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        return "";
    }

    /* renamed from: k */
    public static Integer m26227k(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                return Integer.valueOf(telephonyManager.getNetworkType());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static String m26226l(Context context) {
        String str;
        if (m26240c(f46910i)) {
            return f46910i;
        }
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            f46910i = str;
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        if (str == null) {
            return "unknown";
        }
        if (f46910i.length() == 0) {
            return "unknown";
        }
        return f46910i;
    }

    /* renamed from: m */
    public static int m26225m(Context context) {
        int i = f46911j;
        if (i != -1) {
            return i;
        }
        try {
            if (C13408p.m26207a()) {
                f46911j = 1;
            }
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        f46911j = 0;
        return 0;
    }

    /* renamed from: n */
    public static String m26224n(Context context) {
        String path;
        if (m26240c(f46913l)) {
            return f46913l;
        }
        try {
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        if (C13410r.m26197a(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            String externalStorageState = Environment.getExternalStorageState();
            if (!(externalStorageState == null || !externalStorageState.equals("mounted") || (path = Environment.getExternalStorageDirectory().getPath()) == null)) {
                StatFs statFs = new StatFs(path);
                String str = String.valueOf((statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1000000) + "/" + String.valueOf((statFs.getBlockCount() * statFs.getBlockSize()) / 1000000);
                f46913l = str;
                return str;
            }
            return null;
        }
        f46912k.warn("can not get the permission of android.permission.WRITE_EXTERNAL_STORAGE");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public static String m26223o(Context context) {
        if (f46914m != null) {
            return f46914m;
        }
        int myPid = Process.myPid();
        Iterator<ActivityManager.RunningAppProcessInfo> it2 = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it2.next();
            if (next.pid == myPid) {
                f46914m = next.processName;
                break;
            }
        }
        return f46914m;
    }

    /* renamed from: p */
    public static String m26222p(Context context) {
        return m26251a(context, StatConstants.DATABASE_NAME);
    }

    /* renamed from: q */
    public static synchronized Integer m26221q(Context context) {
        Integer valueOf;
        synchronized (C13404l.class) {
            if (f46915n <= 0) {
                f46915n = C13409q.m26205a(context, "MTA_EVENT_INDEX", 0);
                C13409q.m26202b(context, "MTA_EVENT_INDEX", f46915n + 1000);
            } else if (f46915n % 1000 == 0) {
                int i = f46915n + 1000;
                if (f46915n >= 2147383647) {
                    i = 0;
                }
                C13409q.m26202b(context, "MTA_EVENT_INDEX", i);
            }
            int i2 = f46915n + 1;
            f46915n = i2;
            valueOf = Integer.valueOf(i2);
        }
        return valueOf;
    }

    /* renamed from: r */
    public static String m26220r(Context context) {
        try {
            return String.valueOf(m26257B(context) / 1000000) + "/" + String.valueOf(m26231h() / 1000000);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: s */
    public static JSONObject m26219s(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("n", C13405m.m26211a());
            String d = C13405m.m26208d();
            if (d != null && d.length() > 0) {
                jSONObject.put("na", d);
            }
            int b = C13405m.m26210b();
            if (b > 0) {
                jSONObject.put("fx", b / 1000000);
            }
            int c = C13405m.m26209c();
            if (c > 0) {
                jSONObject.put("fn", c / 1000000);
            }
        } catch (Throwable th) {
            Log.w(StatConstants.LOG_TAG, "get cpu error", th);
        }
        return jSONObject;
    }

    /* renamed from: t */
    public static String m26218t(Context context) {
        List<Sensor> sensorList;
        if (m26240c(f46919r)) {
            return f46919r;
        }
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService(C16041ao.f49848aa);
            if (!(sensorManager == null || (sensorList = sensorManager.getSensorList(-1)) == null)) {
                StringBuilder sb = new StringBuilder(sensorList.size() * 10);
                for (int i = 0; i < sensorList.size(); i++) {
                    sb.append(sensorList.get(i).getType());
                    if (i != sensorList.size() - 1) {
                        sb.append(C16737c.f52602r);
                    }
                }
                f46919r = sb.toString();
            }
        } catch (Throwable th) {
            f46912k.m26286e(th);
        }
        return f46919r;
    }

    /* renamed from: u */
    public static synchronized int m26217u(Context context) {
        synchronized (C13404l.class) {
            if (f46922u != -1) {
                return f46922u;
            }
            m26216v(context);
            return f46922u;
        }
    }

    /* renamed from: v */
    public static void m26216v(Context context) {
        int a = C13409q.m26205a(context, f46921t, 1);
        f46922u = a;
        if (a == 1) {
            C13409q.m26202b(context, f46921t, 0);
        }
    }

    /* renamed from: w */
    public static boolean m26215w(Context context) {
        if (f46923v < 0) {
            f46923v = C13409q.m26204a(context, "mta.qq.com.checktime", 0L);
        }
        return Math.abs(System.currentTimeMillis() - f46923v) > 86400000;
    }

    /* renamed from: x */
    public static void m26214x(Context context) {
        f46923v = System.currentTimeMillis();
        C13409q.m26201b(context, "mta.qq.com.checktime", f46923v);
    }

    /* renamed from: y */
    public static int m26213y(Context context) {
        return C13409q.m26205a(context, "mta.qq.com.difftime", 0);
    }

    /* renamed from: z */
    public static boolean m26212z(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)) == null) {
            return false;
        }
        String packageName = context.getPackageName();
        Iterator<ActivityManager.RunningAppProcessInfo> it2 = activityManager.getRunningAppProcesses().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it2.next();
            if (next.processName.startsWith(packageName)) {
                if (next.importance == 400) {
                    return true;
                }
            }
        }
        return false;
    }
}
