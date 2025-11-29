package p063c.p254o.p261b.p262a.p263a;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;
import p063c.p254o.p255a.p257c.C3185d;

/* renamed from: c.o.b.a.a.e */
/* loaded from: classes.dex */
public class C3213e {
    /* renamed from: a */
    public static String m14800a(Context context) {
        TelephonyManager telephonyManager;
        String str = null;
        if (!C3211c.m14802a() && context != null) {
            try {
                if (C3185d.m14873c(context) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (C3214f.m14793c(str)) {
            str = m14797d();
        }
        if (C3214f.m14793c(str)) {
            str = m14799b(context);
        }
        return C3214f.m14793c(str) ? m14798c() : str;
    }

    /* renamed from: b */
    private static String m14799b(Context context) {
        String str = "";
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            try {
                if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase("a5f5faddde9e9f02") && !string.equalsIgnoreCase("8e17f7422b35fbea") && !string.equalsIgnoreCase("ece1e988e8bf71f2") && !string.equalsIgnoreCase("9e3ecdf2be3b9a69")) {
                    if (!string.equalsIgnoreCase("0000000000000000")) {
                        return string;
                    }
                }
                return str;
            } catch (Throwable unused) {
                str = string;
                return str;
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: c */
    public static String m14798c() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] m14801a = C3212d.m14801a(currentTimeMillis);
        byte[] m14801a2 = C3212d.m14801a(nanoTime);
        byte[] m14801a3 = C3212d.m14801a(nextInt);
        byte[] m14801a4 = C3212d.m14801a(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(m14801a, 0, bArr, 0, 4);
        System.arraycopy(m14801a2, 0, bArr, 4, 4);
        System.arraycopy(m14801a3, 0, bArr, 8, 4);
        System.arraycopy(m14801a4, 0, bArr, 12, 4);
        return C3207b.m14805f(bArr, 2);
    }

    /* renamed from: d */
    private static String m14797d() {
        String m14790a = C3216g.m14790a("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(m14790a)) {
            m14790a = C3216g.m14790a("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(m14790a) ? m14796e() : m14790a;
    }

    /* renamed from: e */
    private static String m14796e() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }
}
