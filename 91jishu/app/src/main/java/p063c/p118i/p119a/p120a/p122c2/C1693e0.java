package p063c.p118i.p119a.p120a.p122c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: c.i.a.a.c2.e0 */
/* loaded from: classes.dex */
public class C1693e0 {
    /* renamed from: a */
    public static List<byte[]> m20157a(byte[] bArr) {
        long m20153e = m20153e(m20154d(bArr));
        long m20153e2 = m20153e(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m20156b(m20153e));
        arrayList.add(m20156b(m20153e2));
        return arrayList;
    }

    /* renamed from: b */
    private static byte[] m20156b(long j) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array();
    }

    /* renamed from: c */
    public static int m20155c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* renamed from: d */
    private static int m20154d(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* renamed from: e */
    private static long m20153e(long j) {
        return (j * 1000000000) / 48000;
    }
}
