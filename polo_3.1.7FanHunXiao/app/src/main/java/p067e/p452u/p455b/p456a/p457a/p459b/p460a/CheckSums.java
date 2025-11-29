package p067e.p452u.p455b.p456a.p457a.p459b.p460a;

import java.nio.ByteBuffer;
import java.util.zip.Checksum;

/* renamed from: e.u.b.a.a.b.a.a */
/* loaded from: classes2.dex */
public final class CheckSums {
    /* renamed from: a */
    public static void m977a(Checksum checksum, ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int position = byteBuffer.position();
            int arrayOffset = byteBuffer.arrayOffset();
            int limit = byteBuffer.limit();
            checksum.update(byteBuffer.array(), position + arrayOffset, limit - position);
            byteBuffer.position(limit);
            return;
        }
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr, 0, remaining);
        checksum.update(bArr, 0, remaining);
    }
}
