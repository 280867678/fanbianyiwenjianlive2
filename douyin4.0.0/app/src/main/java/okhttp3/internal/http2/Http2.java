package okhttp3.internal.http2;

import java.io.IOException;
import okhttp3.internal.C7516c;
import okio.ByteString;

/* renamed from: okhttp3.internal.http2.c */
/* loaded from: classes2.dex */
public final class Http2 {

    /* renamed from: b */
    static final int f36974b = 16384;

    /* renamed from: c */
    static final byte f36975c = 0;

    /* renamed from: d */
    static final byte f36976d = 1;

    /* renamed from: e */
    static final byte f36977e = 2;

    /* renamed from: f */
    static final byte f36978f = 3;

    /* renamed from: g */
    static final byte f36979g = 4;

    /* renamed from: h */
    static final byte f36980h = 5;

    /* renamed from: i */
    static final byte f36981i = 6;

    /* renamed from: j */
    static final byte f36982j = 7;

    /* renamed from: k */
    static final byte f36983k = 8;

    /* renamed from: l */
    static final byte f36984l = 9;

    /* renamed from: m */
    static final byte f36985m = 0;

    /* renamed from: n */
    static final byte f36986n = 1;

    /* renamed from: o */
    static final byte f36987o = 1;

    /* renamed from: p */
    static final byte f36988p = 4;

    /* renamed from: q */
    static final byte f36989q = 4;

    /* renamed from: r */
    static final byte f36990r = 8;

    /* renamed from: s */
    static final byte f36991s = 32;

    /* renamed from: t */
    static final byte f36992t = 32;

    /* renamed from: a */
    static final ByteString f36973a = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: w */
    private static final String[] f36995w = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: u */
    static final String[] f36993u = new String[64];

    /* renamed from: v */
    static final String[] f36994v = new String[256];

    static {
        int[] iArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = f36994v;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = C7516c.m1630a("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = f36993u;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr2 = {1};
        strArr2[8] = "PADDED";
        for (int i3 : iArr2) {
            f36993u[i3 | 8] = f36993u[i3] + "|PADDED";
        }
        String[] strArr3 = f36993u;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        for (int i4 : new int[]{4, 32, 36}) {
            for (int i5 : iArr2) {
                int i6 = i5 | i4;
                f36993u[i6] = f36993u[i5] + '|' + f36993u[i4];
                f36993u[i6 | 8] = f36993u[i5] + '|' + f36993u[i4] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr4 = f36993u;
            if (i < strArr4.length) {
                if (strArr4[i] == null) {
                    strArr4[i] = f36994v[i];
                }
                i++;
            } else {
                return;
            }
        }
    }

    private Http2() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static IllegalArgumentException m1393a(String str, Object... objArr) {
        throw new IllegalArgumentException(C7516c.m1630a(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static IOException m1391b(String str, Object... objArr) throws IOException {
        throw new IOException(C7516c.m1630a(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m1392a(boolean z, int i, int i2, byte b, byte b2) {
        String[] strArr = f36995w;
        String a = b < strArr.length ? strArr[b] : C7516c.m1630a("0x%02x", Byte.valueOf(b));
        String a2 = m1394a(b, b2);
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = a;
        objArr[4] = a2;
        return C7516c.m1630a("%s 0x%08x %5d %-13s %s", objArr);
    }

    /* renamed from: a */
    static String m1394a(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        switch (b) {
            case 2:
            case 3:
            case 7:
            case 8:
                return f36994v[b2];
            case 4:
            case 6:
                return b2 == 1 ? "ACK" : f36994v[b2];
            case 5:
            default:
                String[] strArr = f36993u;
                String str = b2 < strArr.length ? strArr[b2] : f36994v[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
        }
    }
}
