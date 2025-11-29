package p466i;

import java.util.Arrays;
import p426f.p430s.C7505g;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.x */
/* loaded from: classes2.dex */
public final class C7973x {

    /* renamed from: a */
    public static final C7974a f31156a = new C7974a(null);

    /* renamed from: b */
    public final byte[] f31157b;

    /* renamed from: c */
    public int f31158c;

    /* renamed from: d */
    public int f31159d;

    /* renamed from: e */
    public boolean f31160e;

    /* renamed from: f */
    public boolean f31161f;

    /* renamed from: g */
    public C7973x f31162g;

    /* renamed from: h */
    public C7973x f31163h;

    /* renamed from: i.x$a */
    /* loaded from: classes2.dex */
    public static final class C7974a {
        private C7974a() {
        }

        public /* synthetic */ C7974a(C7598g c7598g) {
            this();
        }
    }

    public C7973x() {
        this.f31157b = new byte[8192];
        this.f31161f = true;
        this.f31160e = false;
    }

    public C7973x(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        C7603l.m1980e(bArr, "data");
        this.f31157b = bArr;
        this.f31158c = i;
        this.f31159d = i2;
        this.f31160e = z;
        this.f31161f = z2;
    }

    /* renamed from: a */
    public final void m539a() {
        C7973x c7973x = this.f31163h;
        int i = 0;
        if (c7973x != this) {
            C7603l.m1982c(c7973x);
            if (!c7973x.f31161f) {
                return;
            }
            int i2 = this.f31159d - this.f31158c;
            C7973x c7973x2 = this.f31163h;
            C7603l.m1982c(c7973x2);
            int i3 = 8192 - c7973x2.f31159d;
            C7973x c7973x3 = this.f31163h;
            C7603l.m1982c(c7973x3);
            if (!c7973x3.f31160e) {
                C7973x c7973x4 = this.f31163h;
                C7603l.m1982c(c7973x4);
                i = c7973x4.f31158c;
            }
            if (i2 > i3 + i) {
                return;
            }
            C7973x c7973x5 = this.f31163h;
            C7603l.m1982c(c7973x5);
            m533g(c7973x5, i2);
            m538b();
            C7975y.m531b(this);
            return;
        }
        throw new IllegalStateException("cannot compact".toString());
    }

    /* renamed from: b */
    public final C7973x m538b() {
        C7973x c7973x = this.f31162g;
        if (c7973x == this) {
            c7973x = null;
        }
        C7973x c7973x2 = this.f31163h;
        C7603l.m1982c(c7973x2);
        c7973x2.f31162g = this.f31162g;
        C7973x c7973x3 = this.f31162g;
        C7603l.m1982c(c7973x3);
        c7973x3.f31163h = this.f31163h;
        this.f31162g = null;
        this.f31163h = null;
        return c7973x;
    }

    /* renamed from: c */
    public final C7973x m537c(C7973x c7973x) {
        C7603l.m1980e(c7973x, "segment");
        c7973x.f31163h = this;
        c7973x.f31162g = this.f31162g;
        C7973x c7973x2 = this.f31162g;
        C7603l.m1982c(c7973x2);
        c7973x2.f31163h = c7973x;
        this.f31162g = c7973x;
        return c7973x;
    }

    /* renamed from: d */
    public final C7973x m536d() {
        this.f31160e = true;
        return new C7973x(this.f31157b, this.f31158c, this.f31159d, true, false);
    }

    /* renamed from: e */
    public final C7973x m535e(int i) {
        C7973x m530c;
        if (i > 0 && i <= this.f31159d - this.f31158c) {
            if (i >= 1024) {
                m530c = m536d();
            } else {
                m530c = C7975y.m530c();
                byte[] bArr = this.f31157b;
                byte[] bArr2 = m530c.f31157b;
                int i2 = this.f31158c;
                C7505g.m2156d(bArr, bArr2, 0, i2, i2 + i, 2, null);
            }
            m530c.f31159d = m530c.f31158c + i;
            this.f31158c += i;
            C7973x c7973x = this.f31163h;
            C7603l.m1982c(c7973x);
            c7973x.m537c(m530c);
            return m530c;
        }
        throw new IllegalArgumentException("byteCount out of range".toString());
    }

    /* renamed from: f */
    public final C7973x m534f() {
        byte[] bArr = this.f31157b;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        C7603l.m1981d(copyOf, "java.util.Arrays.copyOf(this, size)");
        return new C7973x(copyOf, this.f31158c, this.f31159d, false, true);
    }

    /* renamed from: g */
    public final void m533g(C7973x c7973x, int i) {
        C7603l.m1980e(c7973x, "sink");
        if (c7973x.f31161f) {
            int i2 = c7973x.f31159d;
            if (i2 + i > 8192) {
                if (c7973x.f31160e) {
                    throw new IllegalArgumentException();
                }
                int i3 = c7973x.f31158c;
                if ((i2 + i) - i3 > 8192) {
                    throw new IllegalArgumentException();
                }
                byte[] bArr = c7973x.f31157b;
                C7505g.m2156d(bArr, bArr, 0, i3, i2, 2, null);
                c7973x.f31159d -= c7973x.f31158c;
                c7973x.f31158c = 0;
            }
            byte[] bArr2 = this.f31157b;
            byte[] bArr3 = c7973x.f31157b;
            int i4 = c7973x.f31159d;
            int i5 = this.f31158c;
            C7505g.m2157c(bArr2, bArr3, i4, i5, i5 + i);
            c7973x.f31159d += i;
            this.f31158c += i;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }
}
