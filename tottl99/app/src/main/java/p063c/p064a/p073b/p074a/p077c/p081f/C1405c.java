package p063c.p064a.p073b.p074a.p077c.p081f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.p369ta.utdid2.device.UTDevice;
import com.p381uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Random;

/* renamed from: c.a.b.a.c.f.c */
/* loaded from: classes.dex */
public class C1405c {

    /* renamed from: a */
    private static String f6606a;

    /* renamed from: b */
    private static String f6607b;

    /* renamed from: c */
    private static String[] f6608c = {"Unknown", "Unknown"};

    /* renamed from: d */
    private static String f6609d = null;

    /* renamed from: e */
    private static String f6610e = null;

    /* renamed from: a */
    public static byte[] m7290a(int i) {
        byte[] bArr = {(byte) ((r3 >> 8) % LogType.UNEXP), (byte) (r3 % LogType.UNEXP), (byte) (r3 % LogType.UNEXP), (byte) (i % LogType.UNEXP)};
        int i2 = i >> 8;
        int i3 = i2 >> 8;
        return bArr;
    }

    /* renamed from: b */
    public static String m7291b(Context context) {
        try {
            String str = f6607b;
            if (str != null) {
                return str;
            }
            String networkOperatorName = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
            f6607b = networkOperatorName;
            return networkOperatorName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m7292c() {
        try {
            return Locale.getDefault().getCountry();
        } catch (Exception e) {
            C1407e.m7307c("get country error ", e);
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
    public static String m7293d() {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        String readLine;
        String str = f6606a;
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
        f6606a = str2;
        try {
            fileReader.close();
            bufferedReader.close();
        } catch (Exception unused6) {
        }
        return str2;
    }

    /* renamed from: e */
    public static String m7294e(Context context) {
        String str = f6610e;
        if (str != null) {
            return str;
        }
        String m7300k = m7300k();
        f6610e = m7300k;
        return m7300k;
    }

    /* renamed from: f */
    public static String m7295f(Context context) {
        String str = f6609d;
        if (str != null) {
            return str;
        }
        if (C1412h.m7320d(str)) {
            f6609d = m7300k();
        }
        return f6609d;
    }

    /* renamed from: g */
    public static String m7296g() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e) {
            C1407e.m7307c("get country error ", e);
            return null;
        }
    }

    /* renamed from: h */
    private static String m7297h(int i) {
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
    public static String[] m7298i(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return f6608c;
        }
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0 && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            if (activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    String[] strArr = f6608c;
                    strArr[0] = "Wi-Fi";
                    return strArr;
                } else if (activeNetworkInfo.getType() == 0) {
                    if (m7302m((TelephonyManager) context.getSystemService("phone"))) {
                        f6608c[0] = "5G";
                    } else {
                        f6608c[0] = m7297h(activeNetworkInfo.getSubtype());
                    }
                    f6608c[1] = activeNetworkInfo.getSubtypeName();
                    return f6608c;
                }
            }
            return f6608c;
        }
        return f6608c;
    }

    /* renamed from: j */
    public static String m7299j(Context context) {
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
            C1407e.m7307c("DeviceUtils getResolution: error", e);
            return "Unknown";
        }
    }

    /* renamed from: k */
    public static final String m7300k() {
        try {
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int nanoTime = (int) System.nanoTime();
            int nextInt = new Random().nextInt();
            int nextInt2 = new Random().nextInt();
            byte[] m7290a = m7290a(currentTimeMillis);
            byte[] m7290a2 = m7290a(nanoTime);
            byte[] m7290a3 = m7290a(nextInt);
            byte[] m7290a4 = m7290a(nextInt2);
            byte[] bArr = new byte[16];
            System.arraycopy(m7290a, 0, bArr, 0, 4);
            System.arraycopy(m7290a2, 0, bArr, 4, 4);
            System.arraycopy(m7290a3, 0, bArr, 8, 4);
            System.arraycopy(m7290a4, 0, bArr, 12, 4);
            return C1402a.m7278g(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static String m7301l(Context context) {
        try {
            return UTDevice.getUtdid(context);
        } catch (Exception e) {
            C1407e.m7307c("get utdid error ", e);
            return null;
        }
    }

    /* renamed from: m */
    private static boolean m7302m(TelephonyManager telephonyManager) {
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
