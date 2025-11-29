package cn.jiguang.p135y;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p108bn.C1130a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p134x.C1274c;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.p416ut.device.AidConstants;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: cn.jiguang.y.b */
/* loaded from: classes.dex */
public class C1282b {

    /* renamed from: a */
    private static String f6428a = "";

    /* renamed from: b */
    private static String f6429b = "";

    /* renamed from: c */
    private static final FileFilter f6430c = new FileFilter() { // from class: cn.jiguang.y.b.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (name.charAt(i) < '0' || name.charAt(i) > '9') {
                    return false;
                }
            }
            return true;
        }
    };

    /* renamed from: a */
    public static int m18902a(String str) {
        if (C1189g.m19424a(str)) {
            return -1;
        }
        if (str.equalsIgnoreCase("ChinaTelecom")) {
            return 2;
        }
        if (str.equalsIgnoreCase("ChinaMobile")) {
            return 0;
        }
        return str.equalsIgnoreCase("ChinaUnicom") ? 1 : -1;
    }

    /* renamed from: a */
    private static int m18901a(String str, FileInputStream fileInputStream) {
        byte[] bArr = new byte[1024];
        try {
            int read = fileInputStream.read(bArr);
            int i = 0;
            while (i < read) {
                if (bArr[i] == 10 || i == 0) {
                    if (bArr[i] == 10) {
                        i++;
                    }
                    for (int i2 = i; i2 < read; i2++) {
                        int i3 = i2 - i;
                        if (bArr[i2] != str.charAt(i3)) {
                            break;
                        } else if (i3 == str.length() - 1) {
                            return m18900a(bArr, i2);
                        }
                    }
                    continue;
                }
                i++;
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: a */
    private static int m18900a(byte[] bArr, int i) {
        while (i < bArr.length && bArr[i] != 10) {
            if (bArr[i] < 48 || bArr[i] > 57) {
                i++;
            } else {
                int i2 = i + 1;
                while (i2 < bArr.length && bArr[i2] >= 48 && bArr[i2] <= 57) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String m18906a() {
        if (!TextUtils.isEmpty(f6428a)) {
            return f6428a;
        }
        m18891e();
        return f6428a;
    }

    /* renamed from: a */
    public static String m18905a(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return "0*0";
        }
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        return i + Marker.ANY_MARKER + i2;
    }

    /* renamed from: a */
    public static String m18904a(Context context, int i) {
        if (i != 53) {
            return null;
        }
        try {
            String g = m18888g(context);
            if (TextUtils.isEmpty(g)) {
                g = m18889f(context);
            }
            JSONObject jSONObject = new JSONObject(g);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("rom_type", (int) C1232d.m19079o(context));
            jSONObject2.put("regid", C1232d.m19078p(context));
            jSONObject.put("rom_info", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("cmd", 53);
            jSONObject3.put("content", jSONObject);
            return jSONObject3.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m18903a(Context context, String str) {
        C1193b.m19321a(context, new C1192a("cn.jpush.preferences.v2", "n_udp_report_device_info", "").m19365a((C1192a) Base64.encodeToString(str.getBytes(), 2)));
        C0972a.m20678b("JDeviceHelper", "save device info:" + str);
    }

    /* renamed from: b */
    public static double m18898b(Context context) {
        double d;
        int i;
        Point point = new Point();
        boolean z = context instanceof Activity;
        if (z) {
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
            } else if (Build.VERSION.SDK_INT >= 13) {
                defaultDisplay.getSize(point);
            } else {
                point.x = defaultDisplay.getWidth();
                point.y = defaultDisplay.getHeight();
            }
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z) {
            d = Math.pow(point.x / displayMetrics.xdpi, 2.0d);
            i = point.y;
        } else {
            d = Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d);
            i = displayMetrics.heightPixels;
        }
        return Math.sqrt(d + Math.pow(i / displayMetrics.ydpi, 2.0d));
    }

    /* renamed from: b */
    private static long m18897b(String str) {
        String readLine;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 4096);
            do {
                readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
            } while (!readLine.contains(str));
            bufferedReader.close();
            return Integer.valueOf(readLine.split("\\s+")[1]).intValue();
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* renamed from: b */
    public static String m18899b() {
        if (!TextUtils.isEmpty(f6429b)) {
            return f6429b;
        }
        m18891e();
        return f6429b;
    }

    /* renamed from: c */
    public static int m18896c() {
        if (Build.VERSION.SDK_INT <= 10) {
            return 1;
        }
        try {
            return new File("/sys/devices/system/cpu/").listFiles(f6430c).length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: c */
    public static long m18895c(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 16) {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                activityManager.getProcessMemoryInfo(new int[]{0});
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo.totalMem / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
            }
        } catch (Throwable unused) {
        }
        return m18897b("MemTotal");
    }

    /* renamed from: c */
    private static JSONArray m18894c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONArray(C1232d.m19086h(str));
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceHelper", "parseCacheSiminfo error:" + th);
            return null;
        }
    }

    /* renamed from: d */
    public static int m18893d() {
        int i = -1;
        for (int i2 = 0; i2 < m18896c(); i2++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i2 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists()) {
                    byte[] bArr = new byte[128];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read(bArr);
                        int i3 = 0;
                        while (bArr[i3] >= 48 && bArr[i3] <= 57 && i3 < bArr.length) {
                            i3++;
                        }
                        Integer valueOf = Integer.valueOf(Integer.parseInt(new String(bArr, 0, i3)));
                        if (valueOf.intValue() > i) {
                            i = valueOf.intValue();
                        }
                    } catch (Throwable th) {
                        fileInputStream.close();
                        throw th;
                    }
                    fileInputStream.close();
                }
            } catch (Throwable unused) {
                return -1;
            }
        }
        if (i != -1) {
            return i;
        }
        FileInputStream fileInputStream2 = new FileInputStream("/proc/cpuinfo");
        int a = m18901a("cpu MHz", fileInputStream2) * AidConstants.EVENT_REQUEST_STARTED;
        if (a <= i) {
            a = i;
        }
        fileInputStream2.close();
        return a;
    }

    /* renamed from: d */
    public static long m18892d(Context context) {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (statFs.getBlockCount() * statFs.getBlockSize()) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* renamed from: e */
    public static JSONArray m18890e(Context context) {
        JSONObject a;
        if (!C1199a.m19304a().m19303a(1022)) {
            return new JSONArray();
        }
        List<C1274c> b = C1287f.m18850b(context.getApplicationContext());
        if (System.currentTimeMillis() - C1229b.m19142v(context) < JConstants.DAY) {
            return m18894c(C1229b.m19144u(context));
        }
        if (b == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (C1274c cVar : b) {
            if (!(cVar == null || (a = cVar.m18924a()) == null)) {
                jSONArray.put(a);
            }
        }
        try {
            C1229b.m19203D(context, C1232d.m19089g(jSONArray.toString()));
            C1229b.m19178d(context, System.currentTimeMillis());
        } catch (Throwable th) {
            C0972a.m20675e("JDeviceHelper", "save siminfo cache failed: " + th);
        }
        return jSONArray;
    }

    /* renamed from: e */
    private static void m18891e() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            if (new File("/proc/cpuinfo").exists()) {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/cpuinfo")));
                String str = null;
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (readLine.contains("Processor")) {
                        int indexOf = readLine.indexOf(":");
                        if (indexOf >= 0 && indexOf < readLine.length() - 1) {
                            str = readLine.substring(indexOf + 1).trim();
                        }
                        if (str != null && !stringBuffer.toString().contains(str)) {
                            stringBuffer.append(str);
                        }
                    }
                    if (readLine.contains("Hardware")) {
                        try {
                            String trim = readLine.substring(readLine.indexOf(":") + 1).trim();
                            if (!TextUtils.isEmpty(trim)) {
                                f6429b = trim;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                bufferedReader.close();
            }
        } catch (Throwable unused2) {
        }
        f6428a = stringBuffer.toString();
    }

    /* renamed from: f */
    public static String m18889f(Context context) {
        try {
            C1130a a = C1130a.m19827a(context);
            JSONObject jSONObject = new JSONObject();
            if (C1199a.m19304a().m19303a(1022)) {
                jSONObject.put("sim_slots", m18890e(context));
            }
            jSONObject.put("packagename", context.getPackageName());
            jSONObject.put("appkey", C1232d.m19111b(context));
            jSONObject.put("platform", 0);
            jSONObject.put("apkversion", a.f5937a);
            jSONObject.put("systemversion", a.f5938b);
            if (C1199a.m19304a().m19303a(2009)) {
                jSONObject.put("modelnumber", a.f5939c);
            }
            if (C1199a.m19304a().m19303a(2001)) {
                jSONObject.put("basebandversion", a.f5940d);
            }
            jSONObject.put("buildnumber", a.f5941e);
            jSONObject.put("channel", a.f5942f);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("PushSDKVer", C1232d.m19112b(0));
            jSONObject2.put("StatisticSDKVer", C1232d.m19112b(1));
            jSONObject2.put("ShareSDKVer", C1232d.m19112b(2));
            jSONObject2.put("CoreSDKVer", C1232d.m19112b(3));
            jSONObject2.put("SspSDKVer", C1232d.m19112b(4));
            jSONObject2.put("VerificationSDKVer", C1232d.m19112b(5));
            jSONObject.put("sdkver", jSONObject2);
            jSONObject.put("installation", a.f5943g);
            jSONObject.put("business", C1232d.m19091g());
            jSONObject.put("device_id_status", C1232d.m19085i(context));
            jSONObject.put("device_id", C1232d.m19090g(context));
            if (C1199a.m19304a().m19303a(GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP)) {
                jSONObject.put("resolution", a.f5944h);
            }
            if (C1199a.m19304a().m19303a(2000)) {
                jSONObject.put("android_id", a.f5945i);
            }
            if (C1199a.m19304a().m19303a(2007)) {
                jSONObject.put("mac_address", C1232d.m19105c(context, ""));
            }
            if (C1199a.m19304a().m19303a(GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE)) {
                jSONObject.put("serial_number", a.f5946j);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static String m18888g(Context context) {
        String str;
        String str2 = (String) C1193b.m19318b(context, new C1192a("cn.jpush.preferences.v2", "n_udp_report_device_info", ""));
        if (TextUtils.isEmpty(str2)) {
            String str3 = (String) C1193b.m19318b(context, new C1192a("cn.jpush.preferences.v2", "udp_report_device_info", ""));
            if (!TextUtils.isEmpty(str3)) {
                m18903a(context, str3);
            }
            str = str3;
        } else {
            str = new String(Base64.decode(str2, 2));
        }
        C0972a.m20678b("JDeviceHelper", "read deviceinfo:" + str);
        return str;
    }
}
