package com.p339ta.utdid2.p340a.p341a;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.umeng.socialize.net.utils.C16443b;
import java.util.Random;

/* renamed from: com.ta.utdid2.a.a.e */
/* loaded from: classes5.dex */
public class C12083e {
    /* renamed from: a */
    public static String m31463a() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] bytes = C12082d.getBytes(currentTimeMillis);
        byte[] bytes2 = C12082d.getBytes(nanoTime);
        byte[] bytes3 = C12082d.getBytes(nextInt);
        byte[] bytes4 = C12082d.getBytes(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return C12077b.encodeToString(bArr, 2);
    }

    /* renamed from: a */
    public static String m31462a(Context context) {
        String str = null;
        if (!C12081c.m31464a() && context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (C12087g.m31453a(str)) {
            str = m31461b();
        }
        if (C12087g.m31453a(str)) {
            str = m31460b(context);
        }
        return C12087g.m31453a(str) ? m31463a() : str;
    }

    /* renamed from: b */
    private static String m31460b(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            try {
                if (!TextUtils.isEmpty(string) && !string.equalsIgnoreCase("a5f5faddde9e9f02") && !string.equalsIgnoreCase("8e17f7422b35fbea")) {
                    if (!string.equalsIgnoreCase("0000000000000000")) {
                        return string;
                    }
                }
                return "";
            } catch (Throwable unused) {
                return string;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* renamed from: b */
    private static String m31461b() {
        String str = C12088h.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = C12088h.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? m31459c() : str;
    }

    /* renamed from: c */
    private static String m31459c() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m31458c(Context context) {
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
        return C12087g.m31453a(str) ? m31463a() : str;
    }
}
