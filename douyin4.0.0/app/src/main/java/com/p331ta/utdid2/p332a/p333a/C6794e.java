package com.p331ta.utdid2.p332a.p333a;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;

/* renamed from: com.ta.utdid2.a.a.e */
/* loaded from: classes2.dex */
public class C6794e {
    /* renamed from: a */
    public static String m4867a() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] bytes = C6793d.getBytes(currentTimeMillis);
        byte[] bytes2 = C6793d.getBytes(nanoTime);
        byte[] bytes3 = C6793d.getBytes(nextInt);
        byte[] bytes4 = C6793d.getBytes(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return C6788b.encodeToString(bArr, 2);
    }

    /* renamed from: a */
    public static String m4866a(Context context) {
        String str = null;
        if (!C6792c.m4868a() && context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (C6798g.m4857a(str)) {
            str = m4865b();
        }
        if (C6798g.m4857a(str)) {
            str = m4864b(context);
        }
        return C6798g.m4857a(str) ? m4867a() : str;
    }

    /* renamed from: b */
    private static String m4864b(Context context) {
        String str = "";
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable unused) {
        }
        return (TextUtils.isEmpty(str) || str.equalsIgnoreCase("a5f5faddde9e9f02") || str.equalsIgnoreCase("8e17f7422b35fbea")) ? "" : str.equalsIgnoreCase("0000000000000000") ? "" : str;
    }

    /* renamed from: b */
    private static String m4865b() {
        String str = C6799h.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = C6799h.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? m4863c() : str;
    }

    /* renamed from: c */
    private static String m4863c() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m4862c(Context context) {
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
        return C6798g.m4857a(str) ? m4867a() : str;
    }
}
