package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import com.xiaomi.push.service.C17219s;

/* renamed from: com.xiaomi.push.cr */
/* loaded from: classes3.dex */
public class C16865cr {
    /* renamed from: a */
    private static void m21099a(byte[] bArr) {
        if (bArr.length >= 2) {
            bArr[0] = 99;
            bArr[1] = 100;
        }
    }

    /* renamed from: a */
    public static boolean m21101a(Context context, String str, long j) {
        if (C17219s.m19098a(context).m19099a(EnumC17027hk.DCJobMutualSwitch.m20262a(), false)) {
            return (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) && !C17086k.m19617a(context, str, j);
        }
        return false;
    }

    /* renamed from: a */
    public static byte[] m21100a(String str, byte[] bArr) {
        byte[] c = C16797ap.m21361c(str);
        try {
            m21099a(c);
            return C16993gi.m20404a(c, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m21098b(String str, byte[] bArr) {
        byte[] c = C16797ap.m21361c(str);
        try {
            m21099a(c);
            return C16993gi.m20403b(c, bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
