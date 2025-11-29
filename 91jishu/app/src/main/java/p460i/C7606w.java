package p460i;

import p421f.p425s.C7163g;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.w */
/* loaded from: classes2.dex */
public final class C7606w {

    /* renamed from: a */
    public static final C7607a f30284a = new C7607a(null);

    /* renamed from: b */
    public final byte[] f30285b;

    /* renamed from: c */
    public int f30286c;

    /* renamed from: d */
    public int f30287d;

    /* renamed from: e */
    public boolean f30288e;

    /* renamed from: f */
    public boolean f30289f;

    /* renamed from: g */
    public C7606w f30290g;

    /* renamed from: h */
    public C7606w f30291h;

    /* renamed from: i.w$a */
    /* loaded from: classes2.dex */
    public static final class C7607a {
        private C7607a() {
        }

        public /* synthetic */ C7607a(C7256g c7256g) {
            this();
        }
    }

    public C7606w() {
        this.f30285b = new byte[8192];
        this.f30289f = true;
        this.f30288e = false;
    }

    public C7606w(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        C7261l.m1863e(bArr, "data");
        this.f30285b = bArr;
        this.f30286c = i;
        this.f30287d = i2;
        this.f30288e = z;
        this.f30289f = z2;
    }

    /* renamed from: a */
    public final void m508a() {
        C7606w c7606w = this.f30291h;
        int i = 0;
        if (c7606w != this) {
            C7261l.m1865c(c7606w);
            if (!c7606w.f30289f) {
                return;
            }
            int i2 = this.f30287d - this.f30286c;
            C7606w c7606w2 = this.f30291h;
            C7261l.m1865c(c7606w2);
            int i3 = 8192 - c7606w2.f30287d;
            C7606w c7606w3 = this.f30291h;
            C7261l.m1865c(c7606w3);
            if (!c7606w3.f30288e) {
                C7606w c7606w4 = this.f30291h;
                C7261l.m1865c(c7606w4);
                i = c7606w4.f30286c;
            }
            if (i2 > i3 + i) {
                return;
            }
            C7606w c7606w5 = this.f30291h;
            C7261l.m1865c(c7606w5);
            m503f(c7606w5, i2);
            m507b();
            C7608x.m501b(this);
            return;
        }
        throw new IllegalStateException("cannot compact".toString());
    }

    /* renamed from: b */
    public final C7606w m507b() {
        C7606w c7606w = this.f30290g;
        if (c7606w == this) {
            c7606w = null;
        }
        C7606w c7606w2 = this.f30291h;
        C7261l.m1865c(c7606w2);
        c7606w2.f30290g = this.f30290g;
        C7606w c7606w3 = this.f30290g;
        C7261l.m1865c(c7606w3);
        c7606w3.f30291h = this.f30291h;
        this.f30290g = null;
        this.f30291h = null;
        return c7606w;
    }

    /* renamed from: c */
    public final C7606w m506c(C7606w c7606w) {
        C7261l.m1863e(c7606w, "segment");
        c7606w.f30291h = this;
        c7606w.f30290g = this.f30290g;
        C7606w c7606w2 = this.f30290g;
        C7261l.m1865c(c7606w2);
        c7606w2.f30291h = c7606w;
        this.f30290g = c7606w;
        return c7606w;
    }

    /* renamed from: d */
    public final C7606w m505d() {
        this.f30288e = true;
        return new C7606w(this.f30285b, this.f30286c, this.f30287d, true, false);
    }

    /* renamed from: e */
    public final C7606w m504e(int i) {
        C7606w m500c;
        if (i > 0 && i <= this.f30287d - this.f30286c) {
            if (i >= 1024) {
                m500c = m505d();
            } else {
                m500c = C7608x.m500c();
                byte[] bArr = this.f30285b;
                byte[] bArr2 = m500c.f30285b;
                int i2 = this.f30286c;
                C7163g.m2032d(bArr, bArr2, 0, i2, i2 + i, 2, null);
            }
            m500c.f30287d = m500c.f30286c + i;
            this.f30286c += i;
            C7606w c7606w = this.f30291h;
            C7261l.m1865c(c7606w);
            c7606w.m506c(m500c);
            return m500c;
        }
        throw new IllegalArgumentException("byteCount out of range".toString());
    }

    /* renamed from: f */
    public final void m503f(C7606w c7606w, int i) {
        C7261l.m1863e(c7606w, "sink");
        if (c7606w.f30289f) {
            int i2 = c7606w.f30287d;
            if (i2 + i > 8192) {
                if (c7606w.f30288e) {
                    throw new IllegalArgumentException();
                }
                int i3 = c7606w.f30286c;
                if ((i2 + i) - i3 > 8192) {
                    throw new IllegalArgumentException();
                }
                byte[] bArr = c7606w.f30285b;
                C7163g.m2032d(bArr, bArr, 0, i3, i2, 2, null);
                c7606w.f30287d -= c7606w.f30286c;
                c7606w.f30286c = 0;
            }
            byte[] bArr2 = this.f30285b;
            byte[] bArr3 = c7606w.f30285b;
            int i4 = c7606w.f30287d;
            int i5 = this.f30286c;
            C7163g.m2033c(bArr2, bArr3, i4, i5, i5 + i);
            c7606w.f30287d += i;
            this.f30286c += i;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }
}
