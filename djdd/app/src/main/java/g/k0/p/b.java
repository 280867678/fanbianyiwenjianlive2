package g.k0.p;

import h.c;
import h.f;

/* compiled from: WebSocketProtocol.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    static final String f12301a = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";

    /* renamed from: b  reason: collision with root package name */
    static final int f12302b = 128;

    /* renamed from: c  reason: collision with root package name */
    static final int f12303c = 64;

    /* renamed from: d  reason: collision with root package name */
    static final int f12304d = 32;

    /* renamed from: e  reason: collision with root package name */
    static final int f12305e = 16;

    /* renamed from: f  reason: collision with root package name */
    static final int f12306f = 15;

    /* renamed from: g  reason: collision with root package name */
    static final int f12307g = 8;

    /* renamed from: h  reason: collision with root package name */
    static final int f12308h = 128;

    /* renamed from: i  reason: collision with root package name */
    static final int f12309i = 127;

    /* renamed from: j  reason: collision with root package name */
    static final int f12310j = 0;

    /* renamed from: k  reason: collision with root package name */
    static final int f12311k = 1;
    static final int l = 2;
    static final int m = 8;
    static final int n = 9;
    static final int o = 10;
    static final long p = 125;
    static final long q = 123;
    static final int r = 126;
    static final long s = 65535;
    static final int t = 127;
    static final int u = 1001;
    static final int v = 1005;

    private b() {
        throw new AssertionError("No instances.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(c.C0340c cVar, byte[] bArr) {
        int length = bArr.length;
        int i2 = 0;
        do {
            byte[] bArr2 = cVar.f12475e;
            int i3 = cVar.f12476f;
            int i4 = cVar.f12477g;
            while (i3 < i4) {
                int i5 = i2 % length;
                bArr2[i3] = (byte) (bArr2[i3] ^ bArr[i5]);
                i3++;
                i2 = i5 + 1;
            }
        } while (cVar.z() != -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(int i2) {
        String a2 = a(i2);
        if (a2 != null) {
            throw new IllegalArgumentException(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(int i2) {
        if (i2 < 1000 || i2 >= 5000) {
            return "Code must be in range [1000,5000): " + i2;
        } else if ((i2 < 1004 || i2 > 1006) && (i2 < 1012 || i2 > 2999)) {
            return null;
        } else {
            return "Code " + i2 + " is reserved and may not be used.";
        }
    }

    public static String a(String str) {
        return f.d(str + f12301a).g().b();
    }
}
