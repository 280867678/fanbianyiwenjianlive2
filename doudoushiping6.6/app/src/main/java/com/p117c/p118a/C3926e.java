package com.p117c.p118a;

import com.umeng.commonsdk.proguard.C16075n;
import java.io.ByteArrayOutputStream;

/* renamed from: com.c.a.e */
/* loaded from: classes2.dex */
public class C3926e {

    /* renamed from: a */
    private static final char[] f11583a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static String m57290a(byte[] bArr) {
        return m57289a(bArr, 0);
    }

    /* renamed from: a */
    public static String m57289a(byte[] bArr, int i) {
        int length = bArr.length;
        char[] cArr = new char[(length << 1) + (i > 0 ? length / i : 0)];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (i > 0 && i3 % i == 0 && i2 > 0) {
                i2++;
                cArr[i2] = '-';
            }
            int i4 = i2 + 1;
            char[] cArr2 = f11583a;
            cArr[i2] = cArr2[(bArr[i3] & 240) >>> 4];
            i2 = i4 + 1;
            cArr[i4] = cArr2[bArr[i3] & C16075n.f50006m];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static byte[] m57291a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 2;
            byteArrayOutputStream.write(Integer.parseInt(str.substring(i, i2), 16));
            i = i2;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
