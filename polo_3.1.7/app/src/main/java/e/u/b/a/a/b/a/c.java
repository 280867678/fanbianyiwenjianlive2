package e.u.b.a.a.b.a;

import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import okhttp3.internal.ws.RealWebSocket;

/* compiled from: Prelude.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final int f14124a;

    /* renamed from: b  reason: collision with root package name */
    public final long f14125b;

    public c(int i2, long j) {
        this.f14124a = i2;
        this.f14125b = j;
    }

    public static int a(long j) {
        int i2 = (int) j;
        if (i2 == j) {
            return i2;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static long a(int i2) {
        return i2 & 4294967295L;
    }

    public static c b(ByteBuffer byteBuffer) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        long a2 = a(duplicate);
        long a3 = a(duplicate.getInt());
        long a4 = a(duplicate.getInt());
        long a5 = a(duplicate.getInt());
        if (a2 != a5) {
            throw new IllegalArgumentException(String.format("Prelude checksum failure: expected 0x%x, computed 0x%x", Long.valueOf(a5), Long.valueOf(a2)));
        } else if (a4 < 0 || a4 > 131072) {
            throw new IllegalArgumentException("Illegal headers_length value: " + a4);
        } else {
            long j = (a3 - a4) - 16;
            if (j >= 0 && j <= RealWebSocket.MAX_QUEUE_SIZE) {
                return new c(a(a3), a4);
            }
            throw new IllegalArgumentException("Illegal payload size: " + j);
        }
    }

    public static long a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[8];
        byteBuffer.duplicate().get(bArr);
        CRC32 crc32 = new CRC32();
        crc32.update(bArr, 0, bArr.length);
        return crc32.getValue();
    }

    public long a() {
        return this.f14125b;
    }

    public int b() {
        return this.f14124a;
    }
}
