package p063c.p118i.p119a.p120a.p129i2.p136k0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.i2.k0.p */
/* loaded from: classes.dex */
public final class C1941p {

    /* renamed from: a */
    public final boolean f8475a;

    /* renamed from: b */
    public final String f8476b;

    /* renamed from: c */
    public final AbstractC1849b0.C1850a f8477c;

    /* renamed from: d */
    public final int f8478d;

    /* renamed from: e */
    public final byte[] f8479e;

    public C1941p(boolean z, String str, int i, byte[] bArr, int i2, int i3, byte[] bArr2) {
        boolean z2 = true;
        C2427f.m11762a((bArr2 != null ? false : z2) ^ (i == 0));
        this.f8475a = z;
        this.f8476b = str;
        this.f8478d = i;
        this.f8479e = bArr2;
        this.f8477c = new AbstractC1849b0.C1850a(m9378a(str), bArr, i2, i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static int m9378a(String str) {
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
                C2467u.m12054h("TrackEncryptionBox", sb.toString());
                break;
        }
        return 1;
    }
}
