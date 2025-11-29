package p451h.p452k0.p465n;

import p426f.p440x.p442c.C7603l;
import p466i.C7949f;

/* renamed from: h.k0.n.f */
/* loaded from: classes2.dex */
public final class C7884f {

    /* renamed from: a */
    public static final C7884f f30951a = new C7884f();

    private C7884f() {
    }

    /* renamed from: a */
    public final String m929a(int i) {
        StringBuilder sb;
        if (i < 1000 || i >= 5000) {
            sb = new StringBuilder();
            sb.append("Code must be in range [1000,5000): ");
            sb.append(i);
        } else if ((1004 > i || 1006 < i) && (1015 > i || 2999 < i)) {
            return null;
        } else {
            sb = new StringBuilder();
            sb.append("Code ");
            sb.append(i);
            sb.append(" is reserved and may not be used.");
        }
        return sb.toString();
    }

    /* renamed from: b */
    public final void m928b(C7949f.C7950a c7950a, byte[] bArr) {
        C7603l.m1980e(c7950a, "cursor");
        C7603l.m1980e(bArr, "key");
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = c7950a.f31116e;
            int i2 = c7950a.f31117f;
            int i3 = c7950a.f31118g;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
        } while (c7950a.m648b() != -1);
    }

    /* renamed from: c */
    public final void m927c(int i) {
        String m929a = m929a(i);
        if (m929a == null) {
            return;
        }
        C7603l.m1982c(m929a);
        throw new IllegalArgumentException(m929a.toString());
    }
}
