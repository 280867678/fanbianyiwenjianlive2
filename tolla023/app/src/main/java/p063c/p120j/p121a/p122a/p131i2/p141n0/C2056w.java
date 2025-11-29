package p063c.p120j.p121a.p122a.p131i2.p141n0;

import java.util.Arrays;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.n0.w */
/* loaded from: classes.dex */
final class C2056w {

    /* renamed from: a */
    private final int f8962a;

    /* renamed from: b */
    private boolean f8963b;

    /* renamed from: c */
    private boolean f8964c;

    /* renamed from: d */
    public byte[] f8965d;

    /* renamed from: e */
    public int f8966e;

    public C2056w(int i, int i2) {
        this.f8962a = i;
        byte[] bArr = new byte[i2 + 3];
        this.f8965d = bArr;
        bArr[2] = 1;
    }

    /* renamed from: a */
    public void m19977a(byte[] bArr, int i, int i2) {
        if (!this.f8963b) {
            return;
        }
        int i3 = i2 - i;
        byte[] bArr2 = this.f8965d;
        int length = bArr2.length;
        int i4 = this.f8966e;
        if (length < i4 + i3) {
            this.f8965d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
        }
        System.arraycopy(bArr, i, this.f8965d, this.f8966e, i3);
        this.f8966e += i3;
    }

    /* renamed from: b */
    public boolean m19976b(int i) {
        if (!this.f8963b) {
            return false;
        }
        this.f8966e -= i;
        this.f8963b = false;
        this.f8964c = true;
        return true;
    }

    /* renamed from: c */
    public boolean m19975c() {
        return this.f8964c;
    }

    /* renamed from: d */
    public void m19974d() {
        this.f8963b = false;
        this.f8964c = false;
    }

    /* renamed from: e */
    public void m19973e(int i) {
        boolean z = true;
        C2469f.m18566f(!this.f8963b);
        if (i != this.f8962a) {
            z = false;
        }
        this.f8963b = z;
        if (z) {
            this.f8966e = 3;
            this.f8964c = false;
        }
    }
}
