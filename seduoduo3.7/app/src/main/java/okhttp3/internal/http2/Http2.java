package okhttp3.internal.http2;

import java.io.IOException;
import okhttp3.internal.Util;
import okio.ByteString;

/* loaded from: classes3.dex */
public final class Http2 {

    /* renamed from: a */
    public static final ByteString f41944a = ByteString.m2521d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b */
    public static final String[] f41945b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c */
    public static final String[] f41946c = new String[64];

    /* renamed from: d */
    public static final String[] f41947d = new String[256];

    static {
        int[] iArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = f41947d;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = Util.m3060a("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = f41946c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr2 = {1};
        strArr2[8] = "PADDED";
        for (int i3 : iArr2) {
            f41946c[i3 | 8] = f41946c[i3] + "|PADDED";
        }
        String[] strArr3 = f41946c;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        for (int i4 : new int[]{4, 32, 36}) {
            for (int i5 : iArr2) {
                int i6 = i5 | i4;
                f41946c[i6] = f41946c[i5] + '|' + f41946c[i4];
                f41946c[i6 | 8] = f41946c[i5] + '|' + f41946c[i4] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr4 = f41946c;
            if (i < strArr4.length) {
                if (strArr4[i] == null) {
                    strArr4[i] = f41947d[i];
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static IllegalArgumentException m2795a(String str, Object... objArr) {
        throw new IllegalArgumentException(Util.m3060a(str, objArr));
    }

    /* renamed from: b */
    public static IOException m2793b(String str, Object... objArr) throws IOException {
        throw new IOException(Util.m3060a(str, objArr));
    }

    /* renamed from: a */
    public static String m2794a(boolean z, int i, int i2, byte b, byte b2) {
        String[] strArr = f41945b;
        String a = b < strArr.length ? strArr[b] : Util.m3060a("0x%02x", Byte.valueOf(b));
        String a2 = m2796a(b, b2);
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = a;
        objArr[4] = a2;
        return Util.m3060a("%s 0x%08x %5d %-13s %s", objArr);
    }

    /* renamed from: a */
    public static String m2796a(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        if (!(b == 2 || b == 3)) {
            if (b == 4 || b == 6) {
                return b2 == 1 ? "ACK" : f41947d[b2];
            }
            if (!(b == 7 || b == 8)) {
                String[] strArr = f41946c;
                String str = b2 < strArr.length ? strArr[b2] : f41947d[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return f41947d[b2];
    }
}
