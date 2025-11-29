package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import com.xiaomi.push.service.C6665aq;

/* renamed from: com.xiaomi.push.dl */
/* loaded from: classes2.dex */
public class C6412dl {
    /* renamed from: a */
    private static void m2268a(byte[] bArr) {
        if (bArr.length >= 2) {
            bArr[0] = 99;
            bArr[1] = 100;
        }
    }

    /* renamed from: a */
    public static boolean m2270a(Context context, String str, long j) {
        if (C6665aq.m676a(context).m677a(EnumC6549hk.DCJobMutualSwitch.m1596a(), false)) {
            return (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) && !C6300ag.m2691a(context, str, j);
        }
        return false;
    }

    /* renamed from: a */
    public static byte[] m2269a(String str, byte[] bArr) {
        byte[] a = C6344bj.m2533a(str);
        try {
            m2268a(a);
            return C6537h.m1667a(a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m2267b(String str, byte[] bArr) {
        byte[] a = C6344bj.m2533a(str);
        try {
            m2268a(a);
            return C6537h.m1666b(a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
