package p063c.p258p.p265b.p266a.p267a;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;
import p063c.p258p.p259a.p261c.C3214d;

/* renamed from: c.p.b.a.a.e */
/* loaded from: classes.dex */
public class C3242e {
    /* renamed from: a */
    public static String m15787a(Context context) {
        TelephonyManager telephonyManager;
        String str = null;
        if (!C3240c.m15789a() && context != null) {
            try {
                if (C3214d.m15860c(context) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (C3243f.m15780c(str)) {
            str = m15784d();
        }
        if (C3243f.m15780c(str)) {
            str = m15786b(context);
        }
        return C3243f.m15780c(str) ? m15785c() : str;
    }

    /* renamed from: b */
    private static String m15786b(Context context) {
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
    public static String m15785c() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] m15788a = C3241d.m15788a(currentTimeMillis);
        byte[] m15788a2 = C3241d.m15788a(nanoTime);
        byte[] m15788a3 = C3241d.m15788a(nextInt);
        byte[] m15788a4 = C3241d.m15788a(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(m15788a, 0, bArr, 0, 4);
        System.arraycopy(m15788a2, 0, bArr, 4, 4);
        System.arraycopy(m15788a3, 0, bArr, 8, 4);
        System.arraycopy(m15788a4, 0, bArr, 12, 4);
        return C3236b.m15792f(bArr, 2);
    }

    /* renamed from: d */
    private static String m15784d() {
        String m15777a = C3245g.m15777a("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(m15777a)) {
            m15777a = C3245g.m15777a("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(m15777a) ? m15783e() : m15777a;
    }

    /* renamed from: e */
    private static String m15783e() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }
}
