package p063c.p064a.p073b.p074a.p077c.p081f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.p373ta.utdid2.device.UTDevice;
import com.p385uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Random;

/* renamed from: c.a.b.a.c.f.c */
/* loaded from: classes.dex */
public class C1431c {

    /* renamed from: a */
    private static String f6599a;

    /* renamed from: b */
    private static String f6600b;

    /* renamed from: c */
    private static String[] f6601c = {"Unknown", "Unknown"};

    /* renamed from: d */
    private static String f6602d = null;

    /* renamed from: e */
    private static String f6603e = null;

    /* renamed from: a */
    public static byte[] m21789a(int i) {
        byte[] bArr = {(byte) ((r3 >> 8) % LogType.UNEXP), (byte) (r3 % LogType.UNEXP), (byte) (r3 % LogType.UNEXP), (byte) (i % LogType.UNEXP)};
        int i2 = i >> 8;
        int i3 = i2 >> 8;
        return bArr;
    }

    /* renamed from: b */
    public static String m21788b(Context context) {
        try {
            String str = f6600b;
            if (str != null) {
                return str;
            }
            String networkOperatorName = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
            f6600b = networkOperatorName;
            return networkOperatorName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m21787c() {
        try {
            return Locale.getDefault().getCountry();
        } catch (Exception e) {
            C1433e.m21772c("get country error ", e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
        if (r0 != null) goto L26;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m21786d() {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        String readLine;
        String str = f6599a;
        if (str != null) {
            return str;
        }
        try {
            try {
                fileReader = new FileReader("/proc/cpuinfo");
                try {
                    bufferedReader = new BufferedReader(fileReader);
                } catch (IOException unused) {
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                }
            } catch (Exception unused2) {
            }
        } catch (IOException unused3) {
            bufferedReader = null;
            fileReader = null;
        } catch (Throwable th3) {
            fileReader = null;
            th = th3;
            bufferedReader = null;
        }
        do {
            try {
                readLine = bufferedReader.readLine();
            } catch (IOException unused4) {
                if (fileReader != null) {
                    fileReader.close();
                }
            } catch (Throwable th4) {
                th = th4;
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (Exception unused5) {
                        throw th;
                    }
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                throw th;
            }
            if (readLine == null) {
                fileReader.close();
                bufferedReader.close();
                return null;
            }
        } while (!readLine.contains("Hardware"));
        String str2 = readLine.split(":")[1];
        f6599a = str2;
        try {
            fileReader.close();
            bufferedReader.close();
        } catch (Exception unused6) {
        }
        return str2;
    }

    /* renamed from: e */
    public static String m21785e(Context context) {
        String str = f6603e;
        if (str != null) {
            return str;
        }
        String m21779k = m21779k();
        f6603e = m21779k;
        return m21779k;
    }

    /* renamed from: f */
    public static String m21784f(Context context) {
        String str = f6602d;
        if (str != null) {
            return str;
        }
        if (C1438h.m21759d(str)) {
            f6602d = m21779k();
        }
        return f6602d;
    }

    /* renamed from: g */
    public static String m21783g() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e) {
            C1433e.m21772c("get country error ", e);
            return null;
        }
    }

    /* renamed from: h */
    private static String m21782h(int i) {
        if (i != 20) {
            switch (i) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return "3G";
                case 13:
                    return "4G";
                default:
                    return "Unknown";
            }
        }
        return "5G";
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: i */
    public static String[] m21781i(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return f6601c;
        }
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0 && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            if (activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    String[] strArr = f6601c;
                    strArr[0] = "Wi-Fi";
                    return strArr;
                } else if (activeNetworkInfo.getType() == 0) {
                    if (m21777m((TelephonyManager) context.getSystemService("phone"))) {
                        f6601c[0] = "5G";
                    } else {
                        f6601c[0] = m21782h(activeNetworkInfo.getSubtype());
                    }
                    f6601c[1] = activeNetworkInfo.getSubtypeName();
                    return f6601c;
                }
            }
            return f6601c;
        }
        return f6601c;
    }

    /* renamed from: j */
    public static String m21780j(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            if (i > i2) {
                int i3 = i ^ i2;
                i2 ^= i3;
                i = i3 ^ i2;
            }
            return i2 + "*" + i;
        } catch (Exception e) {
            C1433e.m21772c("DeviceUtils getResolution: error", e);
            return "Unknown";
        }
    }

    /* renamed from: k */
    public static final String m21779k() {
        try {
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int nanoTime = (int) System.nanoTime();
            int nextInt = new Random().nextInt();
            int nextInt2 = new Random().nextInt();
            byte[] m21789a = m21789a(currentTimeMillis);
            byte[] m21789a2 = m21789a(nanoTime);
            byte[] m21789a3 = m21789a(nextInt);
            byte[] m21789a4 = m21789a(nextInt2);
            byte[] bArr = new byte[16];
            System.arraycopy(m21789a, 0, bArr, 0, 4);
            System.arraycopy(m21789a2, 0, bArr, 4, 4);
            System.arraycopy(m21789a3, 0, bArr, 8, 4);
            System.arraycopy(m21789a4, 0, bArr, 12, 4);
            return C1428a.m21801g(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static String m21778l(Context context) {
        try {
            return UTDevice.getUtdid(context);
        } catch (Exception e) {
            C1433e.m21772c("get utdid error ", e);
            return null;
        }
    }

    /* renamed from: m */
    private static boolean m21777m(TelephonyManager telephonyManager) {
        Method[] declaredMethods;
        try {
            Object invoke = Class.forName(telephonyManager.getClass().getName()).getDeclaredMethod("getServiceState", new Class[0]).invoke(telephonyManager, new Object[0]);
            for (Method method : Class.forName(invoke.getClass().getName()).getDeclaredMethods()) {
                if (!method.getName().equals("getNrStatus") && !method.getName().equals("getNrState")) {
                }
                method.setAccessible(true);
                return ((Integer) method.invoke(invoke, new Object[0])).intValue() == 3;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
