package org.apache.commons.codec.binary;

import java.nio.charset.Charset;
import org.apache.commons.codec.BinaryDecoder;
import org.apache.commons.codec.BinaryEncoder;
import org.apache.commons.codec.Charsets;

/* loaded from: classes3.dex */
public class Hex implements BinaryEncoder, BinaryDecoder {

    /* renamed from: a */
    public static final Charset f42310a = Charsets.f42264f;

    /* renamed from: b */
    public static final char[] f42311b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: c */
    public static final char[] f42312c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d */
    public final Charset f42313d = f42310a;

    /* renamed from: a */
    public static char[] m2389a(byte[] bArr) {
        return m2388a(bArr, true);
    }

    /* renamed from: b */
    public static String m2386b(byte[] bArr) {
        return new String(m2389a(bArr));
    }

    public String toString() {
        return super.toString() + "[charsetName=" + this.f42313d + "]";
    }

    /* renamed from: a */
    public static char[] m2388a(byte[] bArr, boolean z) {
        return m2387a(bArr, z ? f42311b : f42312c);
    }

    /* renamed from: a */
    public static char[] m2387a(byte[] bArr, char[] cArr) {
        int length = bArr.length;
        char[] cArr2 = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            cArr2[i] = cArr[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr2[i3] = cArr[bArr[i2] & 15];
        }
        return cArr2;
    }
}
