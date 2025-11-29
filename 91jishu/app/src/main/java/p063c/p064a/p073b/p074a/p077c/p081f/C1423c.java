package p063c.p064a.p073b.p074a.p077c.p081f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.p368ta.utdid2.device.UTDevice;
import com.p380uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Random;

/* renamed from: c.a.b.a.c.f.c */
/* loaded from: classes.dex */
public class C1423c {

    /* renamed from: a */
    private static String f6612a;

    /* renamed from: b */
    private static String f6613b;

    /* renamed from: c */
    private static String[] f6614c = {"Unknown", "Unknown"};

    /* renamed from: d */
    private static String f6615d = null;

    /* renamed from: e */
    private static String f6616e = null;

    /* renamed from: a */
    public static byte[] m20744a(int i) {
        byte[] bArr = {(byte) ((r3 >> 8) % LogType.UNEXP), (byte) (r3 % LogType.UNEXP), (byte) (r3 % LogType.UNEXP), (byte) (i % LogType.UNEXP)};
        int i2 = i >> 8;
        int i3 = i2 >> 8;
        return bArr;
    }

    /* renamed from: b */
    public static String m20743b(Context context) {
        try {
            String str = f6613b;
            if (str != null) {
                return str;
            }
            String networkOperatorName = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
            f6613b = networkOperatorName;
            return networkOperatorName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m20742c() {
        try {
            return Locale.getDefault().getCountry();
        } catch (Exception e) {
            C1425e.m20727c("get country error ", e);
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
    public static String m20741d() {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        String readLine;
        String str = f6612a;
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
        f6612a = str2;
        try {
            fileReader.close();
            bufferedReader.close();
        } catch (Exception unused6) {
        }
        return str2;
    }

    /* renamed from: e */
    public static String m20740e(Context context) {
        String str = f6616e;
        if (str != null) {
            return str;
        }
        String m20734k = m20734k();
        f6616e = m20734k;
        return m20734k;
    }

    /* renamed from: f */
    public static String m20739f(Context context) {
        String str = f6615d;
        if (str != null) {
            return str;
        }
        if (C1430h.m20714d(str)) {
            f6615d = m20734k();
        }
        return f6615d;
    }

    /* renamed from: g */
    public static String m20738g() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e) {
            C1425e.m20727c("get country error ", e);
            return null;
        }
    }

    /* renamed from: h */
    private static String m20737h(int i) {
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
    public static String[] m20736i(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return f6614c;
        }
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0 && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            if (activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    String[] strArr = f6614c;
                    strArr[0] = "Wi-Fi";
                    return strArr;
                } else if (activeNetworkInfo.getType() == 0) {
                    if (m20732m((TelephonyManager) context.getSystemService("phone"))) {
                        f6614c[0] = "5G";
                    } else {
                        f6614c[0] = m20737h(activeNetworkInfo.getSubtype());
                    }
                    f6614c[1] = activeNetworkInfo.getSubtypeName();
                    return f6614c;
                }
            }
            return f6614c;
        }
        return f6614c;
    }

    /* renamed from: j */
    public static String m20735j(Context context) {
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
            C1425e.m20727c("DeviceUtils getResolution: error", e);
            return "Unknown";
        }
    }

    /* renamed from: k */
    public static final String m20734k() {
        try {
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int nanoTime = (int) System.nanoTime();
            int nextInt = new Random().nextInt();
            int nextInt2 = new Random().nextInt();
            byte[] m20744a = m20744a(currentTimeMillis);
            byte[] m20744a2 = m20744a(nanoTime);
            byte[] m20744a3 = m20744a(nextInt);
            byte[] m20744a4 = m20744a(nextInt2);
            byte[] bArr = new byte[16];
            System.arraycopy(m20744a, 0, bArr, 0, 4);
            System.arraycopy(m20744a2, 0, bArr, 4, 4);
            System.arraycopy(m20744a3, 0, bArr, 8, 4);
            System.arraycopy(m20744a4, 0, bArr, 12, 4);
            return C1420a.m20756g(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: l */
    public static String m20733l(Context context) {
        try {
            return UTDevice.getUtdid(context);
        } catch (Exception e) {
            C1425e.m20727c("get utdid error ", e);
            return null;
        }
    }

    /* renamed from: m */
    private static boolean m20732m(TelephonyManager telephonyManager) {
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
