package tencent.p704vt;

import java.nio.charset.Charset;

/* compiled from: Util.java */
/* renamed from: tencent.vt.a0 */
/* loaded from: classes.dex */
public final class C5965a0 {

    /* renamed from: a */
    public static final Charset f22780a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static boolean m2143a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static void m2142b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }
}
