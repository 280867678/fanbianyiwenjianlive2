package cn.jiguang.p095ba;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import cn.jiguang.p093az.C1001b;
import com.p416ut.device.AidConstants;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;

/* renamed from: cn.jiguang.ba.a */
/* loaded from: classes.dex */
public class C1014a {

    /* renamed from: a */
    private static String f5531a = "";

    /* renamed from: b */
    private static String f5532b = "";

    /* renamed from: c */
    private static final FileFilter f5533c = new FileFilter() { // from class: cn.jiguang.ba.a.1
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
    private static int m20477a(String str, FileInputStream fileInputStream) {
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
                            return m20476a(bArr, i2);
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
    private static int m20476a(byte[] bArr, int i) {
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
    private static long m20478a(String str) {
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

    /* renamed from: a */
    public static String m20480a() {
        if (!TextUtils.isEmpty(f5531a)) {
            return f5531a;
        }
        m20469e();
        return f5531a;
    }

    /* renamed from: a */
    public static JSONObject m20479a(Context context) {
        StringBuilder sb;
        String str;
        String str2;
        StringBuilder sb2;
        if (context == null) {
            C1001b.m20544e("JDeviceHelper", "when getDInfo, context can't be null");
            return null;
        }
        try {
            String a = m20480a();
            String b = m20474b(context);
            String format = String.format(Locale.ENGLISH, "%.1f", Double.valueOf(m20472c(context)));
            String format2 = String.format(Locale.ENGLISH, Build.VERSION.RELEASE, new Object[0]);
            String format3 = String.format(Locale.ENGLISH, Build.MODEL, new Object[0]);
            String format4 = String.format(Locale.ENGLISH, Build.BRAND, new Object[0]);
            String format5 = String.format(Locale.ENGLISH, Build.PRODUCT, new Object[0]);
            String locale = context.getResources().getConfiguration().locale.toString();
            String format6 = String.format(Locale.ENGLISH, Build.MANUFACTURER, new Object[0]);
            long rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
            int i = (rawOffset > 0L ? 1 : (rawOffset == 0L ? 0 : -1));
            if (i > 0) {
                sb2 = new StringBuilder();
                sb2.append(Marker.ANY_NON_NULL_MARKER);
                sb2.append(rawOffset);
            } else if (i < 0) {
                sb2 = new StringBuilder();
                sb2.append("-");
                sb2.append(rawOffset);
            } else {
                sb2 = new StringBuilder();
                sb2.append("");
                sb2.append(rawOffset);
            }
            String sb3 = sb2.toString();
            long d = m20470d(context);
            long e = m20468e(context);
            int c = m20473c();
            String b2 = m20475b();
            int d2 = m20471d();
            JSONObject jSONObject = new JSONObject();
            if (TextUtils.isEmpty(a)) {
                a = "";
            }
            jSONObject.put("cpu_info", a);
            jSONObject.put("cpu_count", c);
            jSONObject.put("cpu_max_freq", d2);
            jSONObject.put("cpu_hardware", b2);
            jSONObject.put("ram", d);
            jSONObject.put("rom", e);
            if (TextUtils.isEmpty(b)) {
                b = "";
            }
            jSONObject.put("resolution", b);
            if (TextUtils.isEmpty(format)) {
                format = "";
            }
            jSONObject.put("screensize", format);
            if (TextUtils.isEmpty(format2)) {
                format2 = "";
            }
            jSONObject.put("os_version", format2);
            if (TextUtils.isEmpty(format3)) {
                format3 = "";
            }
            jSONObject.put("model", format3);
            if (TextUtils.isEmpty(format4)) {
                format4 = "";
            }
            jSONObject.put("brand", format4);
            if (TextUtils.isEmpty(format5)) {
                format5 = "";
            }
            jSONObject.put("product", format5);
            jSONObject.put("language", TextUtils.isEmpty(locale) ? "" : locale);
            jSONObject.put("manufacturer", TextUtils.isEmpty(format6) ? "" : format6);
            jSONObject.put("timezone", TextUtils.isEmpty(sb3) ? "" : sb3);
            return jSONObject;
        } catch (JSONException e2) {
            str = "JDeviceHelper";
            sb = new StringBuilder();
            sb.append("package json exception: ");
            str2 = e2.getMessage();
            sb.append(str2);
            C1001b.m20544e(str, sb.toString());
            return null;
        } catch (Throwable th) {
            str = "JDeviceHelper";
            sb = new StringBuilder();
            sb.append("getDInfo exception: ");
            str2 = th.getMessage();
            sb.append(str2);
            C1001b.m20544e(str, sb.toString());
            return null;
        }
    }

    /* renamed from: b */
    public static String m20475b() {
        if (!TextUtils.isEmpty(f5532b)) {
            return f5532b;
        }
        m20469e();
        return f5532b;
    }

    /* renamed from: b */
    public static String m20474b(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return "0*0";
        }
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        return i + Marker.ANY_MARKER + i2;
    }

    /* renamed from: c */
    public static double m20472c(Context context) {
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

    /* renamed from: c */
    public static int m20473c() {
        if (Build.VERSION.SDK_INT <= 10) {
            return 1;
        }
        try {
            return new File("/sys/devices/system/cpu/").listFiles(f5533c).length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: d */
    public static int m20471d() {
        int i = -1;
        for (int i2 = 0; i2 < m20473c(); i2++) {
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
        int a = m20477a("cpu MHz", fileInputStream2) * AidConstants.EVENT_REQUEST_STARTED;
        if (a <= i) {
            a = i;
        }
        fileInputStream2.close();
        return a;
    }

    /* renamed from: d */
    public static long m20470d(Context context) {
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
        return m20478a("MemTotal");
    }

    /* renamed from: e */
    public static long m20468e(Context context) {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (statFs.getBlockCount() * statFs.getBlockSize()) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* renamed from: e */
    private static void m20469e() {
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
                                f5532b = trim;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                bufferedReader.close();
            }
        } catch (Throwable unused2) {
        }
        f5531a = stringBuffer.toString();
    }
}
