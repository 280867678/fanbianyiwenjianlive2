package p063c.p254o.p261b.p262a.p263a;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;
import p063c.p254o.p255a.p257c.C3167d;

/* renamed from: c.o.b.a.a.e */
/* loaded from: classes.dex */
public class C3195e {
    /* renamed from: a */
    public static String m14980a(Context context) {
        TelephonyManager telephonyManager;
        String str = null;
        if (!C3193c.m14978a() && context != null) {
            try {
                if (C3167d.m14907c(context) && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (C3196f.m14987c(str)) {
            str = m14983d();
        }
        if (C3196f.m14987c(str)) {
            str = m14981b(context);
        }
        return C3196f.m14987c(str) ? m14982c() : str;
    }

    /* renamed from: b */
    private static String m14981b(Context context) {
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
    public static String m14982c() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] m14979a = C3194d.m14979a(currentTimeMillis);
        byte[] m14979a2 = C3194d.m14979a(nanoTime);
        byte[] m14979a3 = C3194d.m14979a(nextInt);
        byte[] m14979a4 = C3194d.m14979a(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(m14979a, 0, bArr, 0, 4);
        System.arraycopy(m14979a2, 0, bArr, 4, 4);
        System.arraycopy(m14979a3, 0, bArr, 8, 4);
        System.arraycopy(m14979a4, 0, bArr, 12, 4);
        return C3189b.m14975f(bArr, 2);
    }

    /* renamed from: d */
    private static String m14983d() {
        String m14990a = C3198g.m14990a("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(m14990a)) {
            m14990a = C3198g.m14990a("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(m14990a) ? m14984e() : m14990a;
    }

    /* renamed from: e */
    private static String m14984e() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }
}
