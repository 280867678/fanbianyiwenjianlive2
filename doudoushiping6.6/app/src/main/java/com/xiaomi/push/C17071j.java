package com.xiaomi.push;

import android.content.Context;

/* renamed from: com.xiaomi.push.j */
/* loaded from: classes5.dex */
public class C17071j {

    /* renamed from: a */
    static final char[] f54409a = "0123456789ABCDEF".toCharArray();

    /* renamed from: a */
    public static String m19652a(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder(i2 * 2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i + i3] & 255;
            sb.append(f54409a[i4 >> 4]);
            sb.append(f54409a[i4 & 15]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m19653a(Context context) {
        return C17043i.f54039a;
    }
}
