package com.xiaomi.push;

import android.content.Context;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.xiaomi.push.af */
/* loaded from: classes2.dex */
public class C6299af {

    /* renamed from: a */
    static final char[] f23989a = "0123456789ABCDEF".toCharArray();

    /* renamed from: a */
    public static String m2692a(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder(i2 * 2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i + i3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            sb.append(f23989a[i4 >> 4]);
            sb.append(f23989a[i4 & 15]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m2693a(Context context) {
        return C6298ae.f23988a;
    }
}
