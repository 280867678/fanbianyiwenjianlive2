package com.google.zxing.pdf417.encoder;

import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class PDF417HighLevelEncoder {

    /* renamed from: a */
    public static final byte[] f28444a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* renamed from: b */
    public static final byte[] f28445b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* renamed from: c */
    public static final byte[] f28446c = new byte[128];

    /* renamed from: d */
    public static final byte[] f28447d = new byte[128];

    /* renamed from: e */
    public static final Charset f28448e = Charset.forName("ISO-8859-1");

    static {
        Arrays.fill(f28446c, (byte) -1);
        byte b = 0;
        byte b2 = 0;
        while (true) {
            byte[] bArr = f28444a;
            if (b2 >= bArr.length) {
                break;
            }
            byte b3 = bArr[b2];
            if (b3 > 0) {
                f28446c[b3] = b2;
            }
            b2 = (byte) (b2 + 1);
        }
        Arrays.fill(f28447d, (byte) -1);
        while (true) {
            byte[] bArr2 = f28445b;
            if (b < bArr2.length) {
                byte b4 = bArr2[b];
                if (b4 > 0) {
                    f28447d[b4] = b;
                }
                b = (byte) (b + 1);
            } else {
                return;
            }
        }
    }
}
