package p063c.p120j.p121a.p122a.p124c2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: c.j.a.a.c2.e0 */
/* loaded from: classes.dex */
public class C1717e0 {
    /* renamed from: a */
    public static List<byte[]> m21164a(byte[] bArr) {
        long m21160e = m21160e(m21161d(bArr));
        long m21160e2 = m21160e(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m21163b(m21160e));
        arrayList.add(m21163b(m21160e2));
        return arrayList;
    }

    /* renamed from: b */
    private static byte[] m21163b(long j) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array();
    }

    /* renamed from: c */
    public static int m21162c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* renamed from: d */
    private static int m21161d(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* renamed from: e */
    private static long m21160e(long j) {
        return (j * 1000000000) / 48000;
    }
}
