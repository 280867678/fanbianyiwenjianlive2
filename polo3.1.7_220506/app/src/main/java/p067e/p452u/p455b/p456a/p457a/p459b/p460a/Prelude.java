package p067e.p452u.p455b.p456a.p457a.p459b.p460a;

import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import okhttp3.internal.p542ws.RealWebSocket;

/* renamed from: e.u.b.a.a.b.a.c */
/* loaded from: classes2.dex */
public final class Prelude {

    /* renamed from: a */
    public final int f20385a;

    /* renamed from: b */
    public final long f20386b;

    public Prelude(int i, long j) {
        this.f20385a = i;
        this.f20386b = j;
    }

    /* renamed from: a */
    public static int m969a(long j) {
        int i = (int) j;
        if (i == j) {
            return i;
        }
        throw new ArithmeticException("integer overflow");
    }

    /* renamed from: a */
    public static long m970a(int i) {
        return i & 4294967295L;
    }

    /* renamed from: b */
    public static Prelude m966b(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        long a = m968a(duplicate);
        long a2 = m970a(duplicate.getInt());
        long a3 = m970a(duplicate.getInt());
        long a4 = m970a(duplicate.getInt());
        if (a != a4) {
            throw new IllegalArgumentException(String.format("Prelude checksum failure: expected 0x%x, computed 0x%x", Long.valueOf(a4), Long.valueOf(a)));
        } else if (a3 < 0 || a3 > 131072) {
            throw new IllegalArgumentException("Illegal headers_length value: " + a3);
        } else {
            long j = (a2 - a3) - 16;
            if (j >= 0 && j <= RealWebSocket.MAX_QUEUE_SIZE) {
                return new Prelude(m969a(a2), a3);
            }
            throw new IllegalArgumentException("Illegal payload size: " + j);
        }
    }

    /* renamed from: a */
    public static long m968a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[8];
        byteBuffer.duplicate().get(bArr);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, 0, bArr.length);
        return crc32.getValue();
    }

    /* renamed from: a */
    public long m971a() {
        return this.f20386b;
    }

    /* renamed from: b */
    public int m967b() {
        return this.f20385a;
    }
}
