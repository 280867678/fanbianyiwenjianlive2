package p063c.p120j.p121a.p122a.p131i2.p138k0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.i2.k0.p */
/* loaded from: classes.dex */
public final class C1983p {

    /* renamed from: a */
    public final boolean f8509a;

    /* renamed from: b */
    public final String f8510b;

    /* renamed from: c */
    public final AbstractC1891b0.C1892a f8511c;

    /* renamed from: d */
    public final int f8512d;

    /* renamed from: e */
    public final byte[] f8513e;

    public C1983p(boolean z, String str, int i, byte[] bArr, int i2, int i3, byte[] bArr2) {
        boolean z2 = true;
        C2469f.m18571a((bArr2 != null ? false : z2) ^ (i == 0));
        this.f8509a = z;
        this.f8510b = str;
        this.f8512d = i;
        this.f8513e = bArr2;
        this.f8511c = new AbstractC1891b0.C1892a(m20206a(str), bArr, i2, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static int m20206a(String str) {
        if (str == null) {
            return 1;
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    c = 0;
                    break;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    c = 1;
                    break;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    c = 2;
                    break;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return 2;
            case 2:
            case 3:
                break;
            default:
                StringBuilder sb = new StringBuilder(str.length() + 68);
                sb.append("Unsupported protection scheme type '");
                sb.append(str);
                sb.append("'. Assuming AES-CTR crypto mode.");
                C2509u.m18303h("TrackEncryptionBox", sb.toString());
                break;
        }
        return 1;
    }
}
