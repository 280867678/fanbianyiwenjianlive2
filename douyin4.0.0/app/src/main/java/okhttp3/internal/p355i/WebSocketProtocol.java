package okhttp3.internal.p355i;

import okio.ByteString;
import okio.C7593c;

/* renamed from: okhttp3.internal.i.b */
/* loaded from: classes2.dex */
public final class WebSocketProtocol {

    /* renamed from: a */
    static final String f37181a = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    /* renamed from: b */
    static final int f37182b = 128;

    /* renamed from: c */
    static final int f37183c = 64;

    /* renamed from: d */
    static final int f37184d = 32;

    /* renamed from: e */
    static final int f37185e = 16;

    /* renamed from: f */
    static final int f37186f = 15;

    /* renamed from: g */
    static final int f37187g = 8;

    /* renamed from: h */
    static final int f37188h = 128;

    /* renamed from: i */
    static final int f37189i = 127;

    /* renamed from: j */
    static final int f37190j = 0;

    /* renamed from: k */
    static final int f37191k = 1;

    /* renamed from: l */
    static final int f37192l = 2;

    /* renamed from: m */
    static final int f37193m = 8;

    /* renamed from: n */
    static final int f37194n = 9;

    /* renamed from: o */
    static final int f37195o = 10;

    /* renamed from: p */
    static final long f37196p = 125;

    /* renamed from: q */
    static final long f37197q = 123;

    /* renamed from: r */
    static final int f37198r = 126;

    /* renamed from: s */
    static final long f37199s = 65535;

    /* renamed from: t */
    static final int f37200t = 127;

    /* renamed from: u */
    static final int f37201u = 1001;

    /* renamed from: v */
    static final int f37202v = 1005;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m1211a(C7593c.C7596a aVar, byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = aVar.f37449d;
            int i2 = aVar.f37450e;
            int i3 = aVar.f37451f;
            while (i2 < i3) {
                int i4 = i % length;
                bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                i2++;
                i = i4 + 1;
            }
        } while (aVar.m751a() != -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m1213a(int i) {
        if (i < 1000 || i >= 5000) {
            return "Code must be in range [1000,5000): " + i;
        } else if ((i < 1004 || i > 1006) && (i < 1012 || i > 2999)) {
            return null;
        } else {
            return "Code " + i + " is reserved and may not be used.";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m1210b(int i) {
        String a = m1213a(i);
        if (a != null) {
            throw new IllegalArgumentException(a);
        }
    }

    /* renamed from: a */
    public static String m1212a(String str) {
        return ByteString.encodeUtf8(str + f37181a).sha1().base64();
    }

    private WebSocketProtocol() {
        throw new AssertionError("No instances.");
    }
}
