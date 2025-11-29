package p462i;

import p423f.p427s.C7136g;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.w */
/* loaded from: classes2.dex */
public final class C7579w {

    /* renamed from: a */
    public static final C7580a f27435a = new C7580a(null);

    /* renamed from: b */
    public final byte[] f27436b;

    /* renamed from: c */
    public int f27437c;

    /* renamed from: d */
    public int f27438d;

    /* renamed from: e */
    public boolean f27439e;

    /* renamed from: f */
    public boolean f27440f;

    /* renamed from: g */
    public C7579w f27441g;

    /* renamed from: h */
    public C7579w f27442h;

    /* renamed from: i.w$a */
    /* loaded from: classes2.dex */
    public static final class C7580a {
        private C7580a() {
        }

        public /* synthetic */ C7580a(C7229g c7229g) {
            this();
        }
    }

    public C7579w() {
        this.f27436b = new byte[8192];
        this.f27440f = true;
        this.f27439e = false;
    }

    public C7579w(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        C7234l.m30617e(bArr, "data");
        this.f27436b = bArr;
        this.f27437c = i;
        this.f27438d = i2;
        this.f27439e = z;
        this.f27440f = z2;
    }

    /* renamed from: a */
    public final void mo26116a() {
        C7579w c7579w = this.f27442h;
        int i = 0;
        if (c7579w != this) {
            C7234l.m30615c(c7579w);
            if (!c7579w.f27440f) {
                return;
            }
            int i2 = this.f27438d - this.f27437c;
            C7579w c7579w2 = this.f27442h;
            C7234l.m30615c(c7579w2);
            int i3 = 8192 - c7579w2.f27438d;
            C7579w c7579w3 = this.f27442h;
            C7234l.m30615c(c7579w3);
            if (!c7579w3.f27439e) {
                C7579w c7579w4 = this.f27442h;
                C7234l.m30615c(c7579w4);
                i = c7579w4.f27437c;
            }
            if (i2 > i3 + i) {
                return;
            }
            C7579w c7579w5 = this.f27442h;
            C7234l.m30615c(c7579w5);
            mo26121f(c7579w5, i2);
            mo26117b();
            C7581x.m32267b(this);
            return;
        }
        throw new IllegalStateException("cannot compact".toString());
    }

    /* renamed from: b */
    public final C7579w mo26117b() {
        C7579w c7579w = this.f27441g;
        if (c7579w == this) {
            c7579w = null;
        }
        C7579w c7579w2 = this.f27442h;
        C7234l.m30615c(c7579w2);
        c7579w2.f27441g = this.f27441g;
        C7579w c7579w3 = this.f27441g;
        C7234l.m30615c(c7579w3);
        c7579w3.f27442h = this.f27442h;
        this.f27441g = null;
        this.f27442h = null;
        return c7579w;
    }

    /* renamed from: c */
    public final C7579w mo26118c(C7579w c7579w) {
        C7234l.m30617e(c7579w, "segment");
        c7579w.f27442h = this;
        c7579w.f27441g = this.f27441g;
        C7579w c7579w2 = this.f27441g;
        C7234l.m30615c(c7579w2);
        c7579w2.f27442h = c7579w;
        this.f27441g = c7579w;
        return c7579w;
    }

    /* renamed from: d */
    public final C7579w mo26119d() {
        this.f27439e = true;
        return new C7579w(this.f27436b, this.f27437c, this.f27438d, true, false);
    }

    /* renamed from: e */
    public final C7579w mo26120e(int i) {
        C7579w m32268c;
        if (i > 0 && i <= this.f27438d - this.f27437c) {
            if (i >= 1024) {
                m32268c = mo26119d();
            } else {
                m32268c = C7581x.m32268c();
                byte[] bArr = this.f27436b;
                byte[] bArr2 = m32268c.f27436b;
                int i2 = this.f27437c;
                C7136g.m30434d(bArr, bArr2, 0, i2, i2 + i, 2, null);
            }
            m32268c.f27438d = m32268c.f27437c + i;
            this.f27437c += i;
            C7579w c7579w = this.f27442h;
            C7234l.m30615c(c7579w);
            c7579w.mo26118c(m32268c);
            return m32268c;
        }
        throw new IllegalArgumentException("byteCount out of range".toString());
    }

    /* renamed from: f */
    public final void mo26121f(C7579w c7579w, int i) {
        C7234l.m30617e(c7579w, "sink");
        if (c7579w.f27440f) {
            int i2 = c7579w.f27438d;
            if (i2 + i > 8192) {
                if (c7579w.f27439e) {
                    throw new IllegalArgumentException();
                }
                int i3 = c7579w.f27437c;
                if ((i2 + i) - i3 > 8192) {
                    throw new IllegalArgumentException();
                }
                byte[] bArr = c7579w.f27436b;
                C7136g.m30434d(bArr, bArr, 0, i3, i2, 2, null);
                c7579w.f27438d -= c7579w.f27437c;
                c7579w.f27437c = 0;
            }
            byte[] bArr2 = this.f27436b;
            byte[] bArr3 = c7579w.f27436b;
            int i4 = c7579w.f27438d;
            int i5 = this.f27437c;
            C7136g.m30433c(bArr2, bArr3, i4, i5, i5 + i);
            c7579w.f27438d += i;
            this.f27437c += i;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }
}
