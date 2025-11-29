package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.util.Arrays;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.n0.w */
/* loaded from: classes.dex */
final class C2014w {

    /* renamed from: a */
    private final int f8928a;

    /* renamed from: b */
    private boolean f8929b;

    /* renamed from: c */
    private boolean f8930c;

    /* renamed from: d */
    public byte[] f8931d;

    /* renamed from: e */
    public int f8932e;

    public C2014w(int i, int i2) {
        this.f8928a = i;
        byte[] bArr = new byte[i2 + 3];
        this.f8931d = bArr;
        bArr[2] = 1;
    }

    /* renamed from: a */
    public void mo7820a(byte[] bArr, int i, int i2) {
        if (!this.f8929b) {
            return;
        }
        int i3 = i2 - i;
        byte[] bArr2 = this.f8931d;
        int length = bArr2.length;
        int i4 = this.f8932e;
        if (length < i4 + i3) {
            this.f8931d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
        }
        System.arraycopy(bArr, i, this.f8931d, this.f8932e, i3);
        this.f8932e += i3;
    }

    /* renamed from: b */
    public boolean mo7821b(int i) {
        if (!this.f8929b) {
            return false;
        }
        this.f8932e -= i;
        this.f8929b = false;
        this.f8930c = true;
        return true;
    }

    /* renamed from: c */
    public boolean mo7822c() {
        return this.f8930c;
    }

    /* renamed from: d */
    public void mo7823d() {
        this.f8929b = false;
        this.f8930c = false;
    }

    /* renamed from: e */
    public void mo7824e(int i) {
        boolean z = true;
        C2427f.m11767f(!this.f8929b);
        if (i != this.f8928a) {
            z = false;
        }
        this.f8929b = z;
        if (z) {
            this.f8932e = 3;
            this.f8930c = false;
        }
    }
}
