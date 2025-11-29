package com.kuaishou.weapon.p0;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.webkit.WebSettings;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.math.BigDecimal;

/* renamed from: com.kuaishou.weapon.p0.ʻʾ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0066 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static float m1405(DisplayMetrics displayMetrics) {
        if (displayMetrics == null) {
            return 0.0f;
        }
        try {
            return displayMetrics.xdpi;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static int m1406() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1407(Context context) {
        DisplayMetrics m1413 = m1413(context);
        if (m1413 != null) {
            return Integer.toString(m1413.densityDpi);
        }
        return null;
    }

    /* renamed from: ʻʻ  reason: contains not printable characters */
    public static String m1408() {
        File externalStorageDirectory;
        try {
            return (!"mounted".equals(Environment.getExternalStorageState()) || (externalStorageDirectory = Environment.getExternalStorageDirectory()) == null) ? C0224.f690 : BigDecimal.valueOf(((float) (new StatFs(externalStorageDirectory.getPath()).getAvailableBytes() >> 20)) / 1024.0f).setScale(2, 4).toString();
        } catch (Exception unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static float m1409(DisplayMetrics displayMetrics) {
        if (displayMetrics == null) {
            return 0.0f;
        }
        try {
            return displayMetrics.ydpi;
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String m1410() {
        try {
            return C0075.m1487(new File("/system/bin/app_process"));
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String m1411(Context context) {
        Process process;
        InputStream inputStream;
        InputStream inputStream2 = null;
        r7 = null;
        String str = null;
        inputStream2 = null;
        try {
            process = Runtime.getRuntime().exec("cat /proc/version");
            try {
                inputStream = process.getInputStream();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            process = null;
        }
        try {
            byte[] bArr = new byte[1024];
            int read = inputStream.read(bArr);
            if (read <= 0) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                if (process != null) {
                    process.destroy();
                }
                return C0224.f694;
            }
            byte[] bArr2 = new byte[read];
            System.arraycopy(bArr, 0, bArr2, 0, read);
            String str2 = new String(bArr2, "utf-8");
            int indexOf = str2.indexOf("version");
            if (indexOf != -1) {
                String[] split = str2.substring(indexOf).split(" ");
                if (1 < split.length) {
                    str = split[1];
                }
            }
            if (TextUtils.isEmpty(str)) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                if (process != null) {
                    process.destroy();
                }
                return C0224.f694;
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable unused5) {
                }
            }
            if (process != null) {
                process.destroy();
            }
            return str;
        } catch (Throwable unused6) {
            inputStream2 = inputStream;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (Throwable unused7) {
                }
            }
            if (process == null) {
                return C0224.f696;
            }
            process.destroy();
            return C0224.f696;
        }
    }

    /* renamed from: ʼʼ  reason: contains not printable characters */
    public static String m1412() {
        try {
            File file = new File("/system/bin/servicemanager");
            return (!file.exists() || !file.canRead()) ? C0224.f696 : C0075.m1487(file);
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static DisplayMetrics m1413(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            return displayMetrics;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static String m1414() {
        try {
            return BigDecimal.valueOf(((float) (new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes() >> 20)) / 1024.0f).setScale(2, 4).toString();
        } catch (Exception unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʽʽ  reason: contains not printable characters */
    public static String m1415() {
        File externalStorageDirectory;
        try {
            return (!"mounted".equals(Environment.getExternalStorageState()) || (externalStorageDirectory = Environment.getExternalStorageDirectory()) == null) ? C0224.f690 : BigDecimal.valueOf(((float) (new StatFs(externalStorageDirectory.getPath()).getTotalBytes() >> 20)) / 1024.0f).setScale(2, 4).toString();
        } catch (Exception unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public static int m1416(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                return telephonyManager.getPhoneType();
            }
            return -1;
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public static String m1417() {
        try {
            String m2168 = C0204.m2168("persist.service.bdroid.bdaddr");
            return TextUtils.isEmpty(m2168) ? C0224.f694 : m2168;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʾʾ  reason: contains not printable characters */
    public static String m1418() {
        try {
            String str = Build.TAGS;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public static String m1419() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", String.class).invoke(cls, "gsm.version.baseband");
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0097 A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #0 {all -> 0x00aa, blocks: (B:2:0x0000, B:4:0x001b, B:9:0x0084, B:12:0x0097, B:14:0x0031, B:16:0x0037, B:17:0x0044, B:19:0x0048, B:23:0x0052, B:25:0x005c), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0084 A[Catch: all -> 0x00aa, TRY_ENTER, TryCatch #0 {all -> 0x00aa, blocks: (B:2:0x0000, B:4:0x001b, B:9:0x0084, B:12:0x0097, B:14:0x0031, B:16:0x0037, B:17:0x0044, B:19:0x0048, B:23:0x0052, B:25:0x005c), top: B:1:0x0000 }] */
    /* renamed from: ʿ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m1420(Context context) {
        int i;
        int intValue;
        int i2;
        int i3;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            defaultDisplay.getMetrics(new DisplayMetrics());
            int i4 = 0;
            if (Build.VERSION.SDK_INT >= 31) {
                WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
                i2 = maximumWindowMetrics.getBounds().width();
                i3 = maximumWindowMetrics.getBounds().height();
            } else if (Build.VERSION.SDK_INT >= 17) {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                i2 = point.x;
                i3 = point.y;
            } else if (Build.VERSION.SDK_INT >= 17 || Build.VERSION.SDK_INT < 14) {
                i = 0;
                if (i4 > i) {
                    return i + "*" + i4;
                }
                return i4 + "*" + i;
            } else {
                Method method = Display.class.getMethod("getRawHeight", new Class[0]);
                int intValue2 = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
                intValue = ((Integer) method.invoke(defaultDisplay, new Object[0])).intValue();
                i2 = intValue2;
                i = intValue;
                i4 = i2;
                if (i4 > i) {
                }
            }
            intValue = i3;
            i = intValue;
            i4 = i2;
            if (i4 > i) {
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: ʿʿ  reason: contains not printable characters */
    public static String m1421() {
        try {
            String property = System.getProperty("http.agent");
            return TextUtils.isEmpty(property) ? C0224.f694 : property;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public static int m1422(Context context) {
        try {
            return ((AudioManager) context.getSystemService("audio")).getRingerMode();
        } catch (Exception unused) {
            return -2;
        }
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public static String m1423() {
        try {
            String str = Build.BOARD;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˆˆ  reason: contains not printable characters */
    public static String m1424() {
        try {
            String str = Build.TYPE;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public static int m1425(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_off_timeout");
        } catch (Exception unused) {
            return -2;
        }
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public static String m1426() {
        try {
            String str = Build.BOOTLOADER;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˈˈ  reason: contains not printable characters */
    public static String m1427() {
        Process process;
        InputStream inputStream;
        BufferedReader bufferedReader = null;
        try {
            process = Runtime.getRuntime().exec("uname -a");
            try {
                inputStream = process.waitFor() == 0 ? process.getInputStream() : process.getErrorStream();
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream), 512);
                    try {
                        String readLine = bufferedReader2.readLine();
                        try {
                            bufferedReader2.close();
                        } catch (Throwable unused) {
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (process != null) {
                            process.destroy();
                        }
                        return readLine;
                    } catch (Throwable unused3) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused4) {
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused5) {
                            }
                        }
                        if (process == null) {
                            return C0224.f696;
                        }
                        process.destroy();
                        return C0224.f696;
                    }
                } catch (Throwable unused6) {
                }
            } catch (Throwable unused7) {
                inputStream = null;
            }
        } catch (Throwable unused8) {
            process = null;
            inputStream = null;
        }
    }

    /* renamed from: ˉ  reason: contains not printable characters */
    public static String m1428() {
        try {
            String str = Build.BRAND;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b8 A[Catch: all -> 0x00e4, TRY_ENTER, TryCatch #0 {all -> 0x00e4, blocks: (B:3:0x0002, B:5:0x001d, B:8:0x0082, B:12:0x009b, B:15:0x00b8, B:18:0x00ce, B:21:0x0033, B:23:0x0039, B:24:0x0046, B:26:0x004a, B:30:0x0054, B:32:0x005e), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ce A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #0 {all -> 0x00e4, blocks: (B:3:0x0002, B:5:0x001d, B:8:0x0082, B:12:0x009b, B:15:0x00b8, B:18:0x00ce, B:21:0x0033, B:23:0x0039, B:24:0x0046, B:26:0x004a, B:30:0x0054, B:32:0x005e), top: B:2:0x0002 }] */
    /* renamed from: ˉ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m1429(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        int i;
        int i2;
        int intValue;
        int i3;
        int i4;
        float m1405;
        float m1409;
        int round;
        int round2;
        try {
            windowManager = (WindowManager) context.getSystemService("window");
            defaultDisplay = windowManager.getDefaultDisplay();
            defaultDisplay.getMetrics(new DisplayMetrics());
            i = 0;
        } catch (Throwable unused) {
        }
        if (Build.VERSION.SDK_INT >= 31) {
            WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
            i3 = maximumWindowMetrics.getBounds().width();
            i4 = maximumWindowMetrics.getBounds().height();
        } else if (Build.VERSION.SDK_INT < 17) {
            if (Build.VERSION.SDK_INT < 17 && Build.VERSION.SDK_INT >= 14) {
                Method method = Display.class.getMethod("getRawHeight", new Class[0]);
                int intValue2 = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
                intValue = ((Integer) method.invoke(defaultDisplay, new Object[0])).intValue();
                i3 = intValue2;
                i2 = intValue;
                i = i3;
                m1405 = m1405(m1413(context));
                m1409 = m1409(m1413(context));
                if (m1405 != 0.0f) {
                    round = Math.round((i / m1405) * 2.54f) * 10;
                    round2 = Math.round((i2 / m1409) * 2.54f) * 10;
                    if (round <= round2) {
                    }
                }
                return "";
            }
            i2 = 0;
            m1405 = m1405(m1413(context));
            m1409 = m1409(m1413(context));
            if (m1405 != 0.0f && m1409 != 0.0f) {
                round = Math.round((i / m1405) * 2.54f) * 10;
                round2 = Math.round((i2 / m1409) * 2.54f) * 10;
                if (round <= round2) {
                    return round2 + "mm * " + round + "mm";
                }
                return round + "mm * " + round2 + "mm";
            }
            return "";
        } else {
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            i3 = point.x;
            i4 = point.y;
        }
        intValue = i4;
        i2 = intValue;
        i = i3;
        m1405 = m1405(m1413(context));
        m1409 = m1409(m1413(context));
        if (m1405 != 0.0f) {
        }
        return "";
    }

    /* renamed from: ˉˉ  reason: contains not printable characters */
    public static String m1430() {
        try {
            String str = Build.USER;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˊ  reason: contains not printable characters */
    public static String m1431() {
        try {
            String str = Build.ID;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017 A[ORIG_RETURN, RETURN] */
    /* renamed from: ˊ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m1432(Context context) {
        String defaultUserAgent;
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                try {
                    defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                } catch (Throwable unused) {
                }
                return !TextUtils.isEmpty(defaultUserAgent) ? C0224.f694 : defaultUserAgent;
            }
            defaultUserAgent = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(defaultUserAgent)) {
            }
        } catch (Throwable unused2) {
            return C0224.f696;
        }
    }

    /* renamed from: ˋ  reason: contains not printable characters */
    public static int m1433(Context context) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return !((Boolean) declaredMethod.invoke((ConnectivityManager) context.getSystemService("connectivity"), new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return -2;
        }
    }

    /* renamed from: ˋ  reason: contains not printable characters */
    public static String m1434() {
        try {
            String str = Build.VERSION.CODENAME;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˋˋ  reason: contains not printable characters */
    public static String m1435() {
        try {
            String str = Build.VERSION.RELEASE;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˎ  reason: contains not printable characters */
    public static String m1436() {
        try {
            String m2168 = C0204.m2168("ro.build.description");
            return TextUtils.isEmpty(m2168) ? C0224.f694 : m2168;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˏ  reason: contains not printable characters */
    public static String m1437() {
        try {
            String str = Build.DEVICE;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ˑ  reason: contains not printable characters */
    public static String m1438() {
        try {
            String str = Build.DISPLAY;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: י  reason: contains not printable characters */
    public static String m1439() {
        try {
            String str = Build.FINGERPRINT;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ـ  reason: contains not printable characters */
    public static String m1440() {
        try {
            File file = new File("/system/framework/framework.jar");
            return (!file.exists() || !file.canRead()) ? C0224.f696 : C0075.m1487(file);
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ــ  reason: contains not printable characters */
    public static String m1441() {
        try {
            return BigDecimal.valueOf(((float) (new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes() >> 20)) / 1024.0f).setScale(2, 4).toString();
        } catch (Exception unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ٴ  reason: contains not printable characters */
    public static String m1442() {
        try {
            String str = Build.HARDWARE;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᐧ  reason: contains not printable characters */
    public static String m1443() {
        try {
            String m2168 = C0204.m2168("dalvik.vm.heapgrowthlimit");
            return TextUtils.isEmpty(m2168) ? C0224.f694 : m2168;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᐧᐧ  reason: contains not printable characters */
    public static String m1444() {
        if (Build.VERSION.SDK_INT >= 14) {
            return Build.getRadioVersion();
        }
        return null;
    }

    /* renamed from: ᴵ  reason: contains not printable characters */
    public static String m1445() {
        try {
            String str = Build.HOST;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᴵᴵ  reason: contains not printable characters */
    public static long m1446() {
        BufferedReader bufferedReader;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        do {
            try {
                try {
                    readLine = bufferedReader.readLine();
                    if (readLine != null) {
                    }
                } catch (Exception unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 == null) {
                        return 0L;
                    }
                    bufferedReader = bufferedReader2;
                    bufferedReader.close();
                    return 0L;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
                bufferedReader.close();
                return 0L;
            } catch (IOException unused4) {
                return 0L;
            }
        } while (!readLine.contains("MemTotal"));
        long longValue = Long.valueOf(readLine.split("\\s+")[1]).longValue();
        try {
            bufferedReader.close();
        } catch (IOException unused5) {
        }
        return longValue;
    }

    /* renamed from: ᵎ  reason: contains not printable characters */
    public static String m1447() {
        try {
            String str = Build.VERSION.INCREMENTAL;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᵔ  reason: contains not printable characters */
    public static String m1448() {
        try {
            String m2168 = C0204.m2168("rild.libpath");
            return TextUtils.isEmpty(m2168) ? C0224.f694 : m2168;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ᵢ  reason: contains not printable characters */
    public static String m1449() {
        try {
            String str = Build.MANUFACTURER;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ⁱ  reason: contains not printable characters */
    public static String m1450() {
        try {
            String str = Build.MODEL;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ﹳ  reason: contains not printable characters */
    public static String m1451() {
        try {
            String m2168 = C0204.m2168("ro.product.name");
            return TextUtils.isEmpty(m2168) ? C0224.f694 : m2168;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ﹶ  reason: contains not printable characters */
    public static String m1452() {
        try {
            int numberOfCameras = Camera.getNumberOfCameras();
            StringBuilder sb = new StringBuilder();
            sb.append(numberOfCameras);
            return sb.toString();
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ﾞ  reason: contains not printable characters */
    public static String m1453() {
        try {
            String str = Build.PRODUCT;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ﾞﾞ  reason: contains not printable characters */
    public static String m1454() {
        try {
            String str = Build.RADIO;
            return TextUtils.isEmpty(str) ? C0224.f694 : str;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }
}
