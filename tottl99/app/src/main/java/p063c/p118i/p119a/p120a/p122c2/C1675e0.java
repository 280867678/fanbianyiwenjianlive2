package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: c.i.a.a.c2.e0 */
/* loaded from: classes.dex */
public class C1675e0 {
    /* renamed from: a */
    public static List<byte[]> m8056a(byte[] bArr) {
        long m8060e = m8060e(m8059d(bArr));
        long m8060e2 = m8060e(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m8057b(m8060e));
        arrayList.add(m8057b(m8060e2));
        return arrayList;
    }

    /* renamed from: b */
    private static byte[] m8057b(long j) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array();
    }

    /* renamed from: c */
    public static int m8058c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* renamed from: d */
    private static int m8059d(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* renamed from: e */
    private static long m8060e(long j) {
        return (j * 1000000000) / 48000;
    }
}
