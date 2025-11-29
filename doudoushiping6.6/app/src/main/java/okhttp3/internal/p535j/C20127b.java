package okhttp3.internal.p535j;

import okio.ByteString;
import okio.C20173c;

/* renamed from: okhttp3.internal.j.b */
/* loaded from: classes.dex */
public final class C20127b {

    /* renamed from: a */
    static final String f62130a = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    /* renamed from: b */
    static final int f62131b = 128;

    /* renamed from: c */
    static final int f62132c = 64;

    /* renamed from: d */
    static final int f62133d = 32;

    /* renamed from: e */
    static final int f62134e = 16;

    /* renamed from: f */
    static final int f62135f = 15;

    /* renamed from: g */
    static final int f62136g = 8;

    /* renamed from: h */
    static final int f62137h = 128;

    /* renamed from: i */
    static final int f62138i = 127;

    /* renamed from: j */
    static final int f62139j = 0;

    /* renamed from: k */
    static final int f62140k = 1;

    /* renamed from: l */
    static final int f62141l = 2;

    /* renamed from: m */
    static final int f62142m = 8;

    /* renamed from: n */
    static final int f62143n = 9;

    /* renamed from: o */
    static final int f62144o = 10;

    /* renamed from: p */
    static final long f62145p = 125;

    /* renamed from: q */
    static final long f62146q = 123;

    /* renamed from: r */
    static final int f62147r = 126;

    /* renamed from: s */
    static final long f62148s = 65535;

    /* renamed from: t */
    static final int f62149t = 127;

    /* renamed from: u */
    static final int f62150u = 1001;

    /* renamed from: v */
    static final int f62151v = 1005;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m7901a(C20173c.C20176a aVar, byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = aVar.f62399d;
            int i2 = aVar.f62400e;
            int i3 = aVar.f62401f;
            while (i2 < i3) {
                int i4 = i % length;
                bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                i2++;
                i = i4 + 1;
            }
        } while (aVar.m7444a() != -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m7903a(int i) {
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
    public static void m7900b(int i) {
        String a = m7903a(i);
        if (a != null) {
            throw new IllegalArgumentException(a);
        }
    }

    /* renamed from: a */
    public static String m7902a(String str) {
        return ByteString.encodeUtf8(str + f62130a).sha1().base64();
    }

    private C20127b() {
        throw new AssertionError("No instances.");
    }
}
