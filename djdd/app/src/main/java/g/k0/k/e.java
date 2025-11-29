package g.k0.k;

import g.k0.c;
import h.f;
import java.io.IOException;

/* compiled from: Http2.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b  reason: collision with root package name */
    static final int f12099b = 16384;

    /* renamed from: c  reason: collision with root package name */
    static final byte f12100c = 0;

    /* renamed from: d  reason: collision with root package name */
    static final byte f12101d = 1;

    /* renamed from: e  reason: collision with root package name */
    static final byte f12102e = 2;

    /* renamed from: f  reason: collision with root package name */
    static final byte f12103f = 3;

    /* renamed from: g  reason: collision with root package name */
    static final byte f12104g = 4;

    /* renamed from: h  reason: collision with root package name */
    static final byte f12105h = 5;

    /* renamed from: i  reason: collision with root package name */
    static final byte f12106i = 6;

    /* renamed from: j  reason: collision with root package name */
    static final byte f12107j = 7;

    /* renamed from: k  reason: collision with root package name */
    static final byte f12108k = 8;
    static final byte l = 9;
    static final byte m = 0;
    static final byte n = 1;
    static final byte o = 1;
    static final byte p = 4;
    static final byte q = 4;
    static final byte r = 8;
    static final byte s = 32;
    static final byte t = 32;

    /* renamed from: a  reason: collision with root package name */
    static final f f12098a = f.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    private static final String[] u = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    static final String[] v = new String[64];
    static final String[] w = new String[256];

    static {
        int[] iArr;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr = w;
            if (i3 >= strArr.length) {
                break;
            }
            strArr[i3] = c.a("%8s", Integer.toBinaryString(i3)).replace(' ', '0');
            i3++;
        }
        String[] strArr2 = v;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr2 = {1};
        strArr2[8] = "PADDED";
        for (int i4 : iArr2) {
            v[i4 | 8] = v[i4] + "|PADDED";
        }
        String[] strArr3 = v;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        for (int i5 : new int[]{4, 32, 36}) {
            for (int i6 : iArr2) {
                int i7 = i6 | i5;
                v[i7] = v[i6] + '|' + v[i5];
                v[i7 | 8] = v[i6] + '|' + v[i5] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr4 = v;
            if (i2 < strArr4.length) {
                if (strArr4[i2] == null) {
                    strArr4[i2] = w[i2];
                }
                i2++;
            } else {
                return;
            }
        }
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IllegalArgumentException a(String str, Object... objArr) {
        throw new IllegalArgumentException(c.a(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IOException b(String str, Object... objArr) throws IOException {
        throw new IOException(c.a(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(boolean z, int i2, int i3, byte b2, byte b3) {
        String[] strArr = u;
        String a2 = b2 < strArr.length ? strArr[b2] : c.a("0x%02x", Byte.valueOf(b2));
        String a3 = a(b2, b3);
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i2);
        objArr[2] = Integer.valueOf(i3);
        objArr[3] = a2;
        objArr[4] = a3;
        return c.a("%s 0x%08x %5d %-13s %s", objArr);
    }

    static String a(byte b2, byte b3) {
        if (b3 == 0) {
            return "";
        }
        if (!(b2 == 2 || b2 == 3)) {
            if (b2 == 4 || b2 == 6) {
                return b3 == 1 ? "ACK" : w[b3];
            }
            if (!(b2 == 7 || b2 == 8)) {
                String[] strArr = v;
                String str = b3 < strArr.length ? strArr[b3] : w[b3];
                if (b2 != 5 || (b3 & 4) == 0) {
                    return (b2 != 0 || (b3 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return w[b3];
    }
}
