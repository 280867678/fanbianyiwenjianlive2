package com.huawei.p290a.p291a.p292a.p293a.p296c;

import android.annotation.SuppressLint;
import com.huawei.p290a.p291a.p292a.p293a.p295b.AbstractC3155a;

/* renamed from: com.huawei.a.a.a.a.c.a */
/* loaded from: classes.dex */
public class C3156a {

    /* renamed from: a */
    private static final String f15202a = "a";

    /* renamed from: a */
    private static int m9554a(int i, int i2, int i3) {
        if (i2 < i) {
            i = i2;
        }
        return i3 < i ? i3 : i;
    }

    /* renamed from: a */
    private static boolean m9555a(int i) {
        return i >= 16;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static byte[] m9551a(String str, String str2, String str3, byte[] bArr, boolean z) {
        return m9552a(str, str2, str3, bArr, 16, z);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static byte[] m9552a(String str, String str2, String str3, byte[] bArr, int i, boolean z) {
        byte[] a = C3158c.m9548a(str);
        byte[] a2 = C3158c.m9548a(str2);
        byte[] a3 = C3158c.m9548a(str3);
        int a4 = m9554a(a.length, a2.length, a3.length);
        if (m9553a(a4, bArr)) {
            char[] cArr = new char[a4];
            for (int i2 = 0; i2 < a4; i2++) {
                cArr[i2] = (char) ((a[i2] ^ a2[i2]) ^ a3[i2]);
            }
            if (!z) {
                C3161f.m9538a(f15202a, "exportRootKey: sha1");
                return AbstractC3155a.m9558a(cArr, bArr, 10000, i * 8);
            }
            C3161f.m9538a(f15202a, "exportRootKey: sha256");
            return AbstractC3155a.m9556b(cArr, bArr, 10000, i * 8);
        }
        throw new IllegalArgumentException("key length must be more than 128bit.");
    }

    /* renamed from: a */
    private static boolean m9553a(int i, byte[] bArr) {
        return m9555a(i) & m9550a(bArr);
    }

    /* renamed from: a */
    private static boolean m9550a(byte[] bArr) {
        return bArr.length >= 16;
    }
}
