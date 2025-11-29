package com.p100ta.utdid2.p101a.p102a;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;

/* renamed from: com.ta.utdid2.a.a.e */
public class C4546e {
    /* renamed from: a */
    public static String m2195a() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] bytes = C4545d.getBytes(currentTimeMillis);
        byte[] bytes2 = C4545d.getBytes(nanoTime);
        byte[] bytes3 = C4545d.getBytes(nextInt);
        byte[] bytes4 = C4545d.getBytes(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return C4540b.encodeToString(bArr, 2);
    }

    /* renamed from: a */
    public static String m2196a(Context context) {
        String str = null;
        if (!C4544c.m2194a() && context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (C4550g.m2205a(str)) {
            str = m2197b();
        }
        if (C4550g.m2205a(str)) {
            str = m2198b(context);
        }
        return C4550g.m2205a(str) ? m2195a() : str;
    }

    /* renamed from: b */
    private static String m2198b(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            try {
                if (TextUtils.isEmpty(string) || string.equalsIgnoreCase("a5f5faddde9e9f02") || string.equalsIgnoreCase("8e17f7422b35fbea") || string.equalsIgnoreCase("0000000000000000")) {
                    return "";
                }
                return string;
            } catch (Throwable unused) {
                return string;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* renamed from: b */
    private static String m2197b() {
        String str = C4551h.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = C4551h.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? m2199c() : str;
    }

    /* renamed from: c */
    private static String m2199c() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m2200c(Context context) {
        String str = null;
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    str = telephonyManager.getSubscriberId();
                }
            } catch (Exception unused) {
            }
        }
        return C4550g.m2205a(str) ? m2195a() : str;
    }
}
