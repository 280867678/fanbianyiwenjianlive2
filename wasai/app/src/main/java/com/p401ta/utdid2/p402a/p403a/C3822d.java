package com.p401ta.utdid2.p402a.p403a;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;

/* renamed from: com.ta.utdid2.a.a.d */
/* loaded from: classes.dex */
public class C3822d {
    public static String getUniqueID() {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nanoTime = (int) System.nanoTime();
        int nextInt = new Random().nextInt();
        int nextInt2 = new Random().nextInt();
        byte[] bytes = C3821c.getBytes(currentTimeMillis);
        byte[] bytes2 = C3821c.getBytes(nanoTime);
        byte[] bytes3 = C3821c.getBytes(nextInt);
        byte[] bytes4 = C3821c.getBytes(nextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return C3817b.encodeToString(bArr, 2);
    }

    public static String getImei(Context context) {
        String str = null;
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    str = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (C3826f.isEmpty(str)) {
            str = m6403a();
        }
        return C3826f.isEmpty(str) ? getUniqueID() : str;
    }

    /* renamed from: a */
    private static String m6403a() {
        String str = C3827g.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = C3827g.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? m6402b() : str;
    }

    /* renamed from: b */
    private static String m6402b() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getImsi(Context context) {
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
        return C3826f.isEmpty(str) ? getUniqueID() : str;
    }
}
