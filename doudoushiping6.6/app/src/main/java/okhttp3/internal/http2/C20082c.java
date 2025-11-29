package okhttp3.internal.http2;

import java.io.IOException;
import okhttp3.internal.C20026c;
import okio.ByteString;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: okhttp3.internal.http2.c */
/* loaded from: classes.dex */
public final class C20082c {

    /* renamed from: b */
    static final int f61910b = 16384;

    /* renamed from: c */
    static final byte f61911c = 0;

    /* renamed from: d */
    static final byte f61912d = 1;

    /* renamed from: e */
    static final byte f61913e = 2;

    /* renamed from: f */
    static final byte f61914f = 3;

    /* renamed from: g */
    static final byte f61915g = 4;

    /* renamed from: h */
    static final byte f61916h = 5;

    /* renamed from: i */
    static final byte f61917i = 6;

    /* renamed from: j */
    static final byte f61918j = 7;

    /* renamed from: k */
    static final byte f61919k = 8;

    /* renamed from: l */
    static final byte f61920l = 9;

    /* renamed from: m */
    static final byte f61921m = 0;

    /* renamed from: n */
    static final byte f61922n = 1;

    /* renamed from: o */
    static final byte f61923o = 1;

    /* renamed from: p */
    static final byte f61924p = 4;

    /* renamed from: q */
    static final byte f61925q = 4;

    /* renamed from: r */
    static final byte f61926r = 8;

    /* renamed from: s */
    static final byte f61927s = 32;

    /* renamed from: t */
    static final byte f61928t = 32;

    /* renamed from: a */
    static final ByteString f61909a = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: w */
    private static final String[] f61931w = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: u */
    static final String[] f61929u = new String[64];

    /* renamed from: v */
    static final String[] f61930v = new String[256];

    static {
        int[] iArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = f61930v;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = C20026c.m8325a("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = f61929u;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr2 = {1};
        strArr2[8] = "PADDED";
        for (int i3 : iArr2) {
            f61929u[i3 | 8] = f61929u[i3] + "|PADDED";
        }
        String[] strArr3 = f61929u;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        for (int i4 : new int[]{4, 32, 36}) {
            for (int i5 : iArr2) {
                int i6 = i5 | i4;
                f61929u[i6] = f61929u[i5] + '|' + f61929u[i4];
                f61929u[i6 | 8] = f61929u[i5] + '|' + f61929u[i4] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr4 = f61929u;
            if (i < strArr4.length) {
                if (strArr4[i] == null) {
                    strArr4[i] = f61930v[i];
                }
                i++;
            } else {
                return;
            }
        }
    }

    private C20082c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static IllegalArgumentException m8100a(String str, Object... objArr) {
        throw new IllegalArgumentException(C20026c.m8325a(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static IOException m8098b(String str, Object... objArr) throws IOException {
        throw new IOException(C20026c.m8325a(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m8099a(boolean z, int i, int i2, byte b, byte b2) {
        String[] strArr = f61931w;
        String a = b < strArr.length ? strArr[b] : C20026c.m8325a("0x%02x", Byte.valueOf(b));
        String a2 = m8101a(b, b2);
        Object[] objArr = new Object[5];
        objArr[0] = z ? "<<" : ">>";
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = a;
        objArr[4] = a2;
        return C20026c.m8325a("%s 0x%08x %5d %-13s %s", objArr);
    }

    /* renamed from: a */
    static String m8101a(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        if (!(b == 2 || b == 3)) {
            if (b == 4 || b == 6) {
                return b2 == 1 ? "ACK" : f61930v[b2];
            }
            if (!(b == 7 || b == 8)) {
                String[] strArr = f61929u;
                String str = b2 < strArr.length ? strArr[b2] : f61930v[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & AbstractC20557o.f63715b) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return f61930v[b2];
    }
}
