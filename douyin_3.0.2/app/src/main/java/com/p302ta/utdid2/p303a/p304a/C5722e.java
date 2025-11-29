package com.p302ta.utdid2.p303a.p304a;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;

/* renamed from: com.ta.utdid2.a.a.e */
/* loaded from: classes2.dex */
public class C5722e {
    /* renamed from: a */
    public static String m4951a() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] bytes = C5721d.getBytes(currentTimeMillis);
        byte[] bytes2 = C5721d.getBytes(nanoTime);
        byte[] bytes3 = C5721d.getBytes(nextInt);
        byte[] bytes4 = C5721d.getBytes(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return C5716b.encodeToString(bArr, 2);
    }

    /* renamed from: a */
    public static String m4950a(Context context) {
        String str = null;
        if (!C5720c.m4952a() && context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (C5726g.m4941a(str)) {
            str = m4949b();
        }
        if (C5726g.m4941a(str)) {
            str = m4948b(context);
        }
        return C5726g.m4941a(str) ? m4951a() : str;
    }

    /* renamed from: b */
    private static String m4948b(Context context) {
        String str = "";
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable unused) {
        }
        return (TextUtils.isEmpty(str) || str.equalsIgnoreCase("a5f5faddde9e9f02") || str.equalsIgnoreCase("8e17f7422b35fbea")) ? "" : str.equalsIgnoreCase("0000000000000000") ? "" : str;
    }

    /* renamed from: b */
    private static String m4949b() {
        String str = C5727h.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = C5727h.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? m4947c() : str;
    }

    /* renamed from: c */
    private static String m4947c() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m4946c(Context context) {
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
        return C5726g.m4941a(str) ? m4951a() : str;
    }
}
