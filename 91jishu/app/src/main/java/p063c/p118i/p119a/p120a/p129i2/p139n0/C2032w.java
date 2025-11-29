package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.n0.w */
/* loaded from: classes.dex */
final class C2032w {

    /* renamed from: a */
    private final int f8934a;

    /* renamed from: b */
    private boolean f8935b;

    /* renamed from: c */
    private boolean f8936c;

    /* renamed from: d */
    public byte[] f8937d;

    /* renamed from: e */
    public int f8938e;

    public C2032w(int i, int i2) {
        this.f8934a = i;
        byte[] bArr = new byte[i2 + 3];
        this.f8937d = bArr;
        bArr[2] = 1;
    }

    /* renamed from: a */
    public void m18970a(byte[] bArr, int i, int i2) {
        if (!this.f8935b) {
            return;
        }
        int i3 = i2 - i;
        byte[] bArr2 = this.f8937d;
        int length = bArr2.length;
        int i4 = this.f8938e;
        if (length < i4 + i3) {
            this.f8937d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
        }
        System.arraycopy(bArr, i, this.f8937d, this.f8938e, i3);
        this.f8938e += i3;
    }

    /* renamed from: b */
    public boolean m18969b(int i) {
        if (!this.f8935b) {
            return false;
        }
        this.f8938e -= i;
        this.f8935b = false;
        this.f8936c = true;
        return true;
    }

    /* renamed from: c */
    public boolean m18968c() {
        return this.f8936c;
    }

    /* renamed from: d */
    public void m18967d() {
        this.f8935b = false;
        this.f8936c = false;
    }

    /* renamed from: e */
    public void m18966e(int i) {
        boolean z = true;
        C2445f.m17559f(!this.f8935b);
        if (i != this.f8934a) {
            z = false;
        }
        this.f8935b = z;
        if (z) {
            this.f8938e = 3;
            this.f8936c = false;
        }
    }
}
