package okio;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public final class Util {

    /* renamed from: a */
    public static final Charset f42258a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static int m2417a(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    /* renamed from: a */
    public static short m2414a(short s) {
        int i = s & ISelectionInterface.HELD_NOTHING;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    /* renamed from: a */
    public static void m2416a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    /* renamed from: b */
    public static <T extends Throwable> void m2412b(Throwable th) throws Throwable {
        throw th;
    }

    /* renamed from: a */
    public static void m2415a(Throwable th) {
        m2412b(th);
        throw null;
    }

    /* renamed from: a */
    public static boolean m2413a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }
}
