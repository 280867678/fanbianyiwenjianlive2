package p067e.p170j.p171a.p172a.p205s0.p211q;

import android.text.Layout;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.s0.q.e */
/* loaded from: classes.dex */
public final class TtmlStyle {

    /* renamed from: a */
    public String f15966a;

    /* renamed from: b */
    public int f15967b;

    /* renamed from: c */
    public boolean f15968c;

    /* renamed from: d */
    public int f15969d;

    /* renamed from: e */
    public boolean f15970e;

    /* renamed from: f */
    public int f15971f = -1;

    /* renamed from: g */
    public int f15972g = -1;

    /* renamed from: h */
    public int f15973h = -1;

    /* renamed from: i */
    public int f15974i = -1;

    /* renamed from: j */
    public int f15975j = -1;

    /* renamed from: k */
    public float f15976k;

    /* renamed from: l */
    public String f15977l;

    /* renamed from: m */
    public TtmlStyle f15978m;

    /* renamed from: n */
    public Layout.Alignment f15979n;

    /* renamed from: a */
    public TtmlStyle m6790a(boolean z) {
        Assertions.m6341b(this.f15978m == null);
        this.f15973h = z ? 1 : 0;
        return this;
    }

    /* renamed from: b */
    public TtmlStyle m6786b(boolean z) {
        Assertions.m6341b(this.f15978m == null);
        this.f15974i = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public TtmlStyle m6783c(boolean z) {
        Assertions.m6341b(this.f15978m == null);
        this.f15971f = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public TtmlStyle m6781d(boolean z) {
        Assertions.m6341b(this.f15978m == null);
        this.f15972g = z ? 1 : 0;
        return this;
    }

    /* renamed from: e */
    public int m6780e() {
        return this.f15975j;
    }

    /* renamed from: f */
    public String m6779f() {
        return this.f15977l;
    }

    /* renamed from: g */
    public int m6778g() {
        if (this.f15973h == -1 && this.f15974i == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f15973h == 1 ? 1 : 0;
        if (this.f15974i == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: h */
    public Layout.Alignment m6777h() {
        return this.f15979n;
    }

    /* renamed from: i */
    public boolean m6776i() {
        return this.f15970e;
    }

    /* renamed from: j */
    public boolean m6775j() {
        return this.f15968c;
    }

    /* renamed from: k */
    public boolean m6774k() {
        return this.f15971f == 1;
    }

    /* renamed from: l */
    public boolean m6773l() {
        return this.f15972g == 1;
    }

    /* renamed from: a */
    public TtmlStyle m6791a(String str) {
        Assertions.m6341b(this.f15978m == null);
        this.f15966a = str;
        return this;
    }

    /* renamed from: b */
    public int m6789b() {
        if (this.f15968c) {
            return this.f15967b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* renamed from: c */
    public String m6785c() {
        return this.f15966a;
    }

    /* renamed from: d */
    public float m6782d() {
        return this.f15976k;
    }

    /* renamed from: c */
    public TtmlStyle m6784c(int i) {
        this.f15975j = i;
        return this;
    }

    /* renamed from: a */
    public int m6797a() {
        if (this.f15970e) {
            return this.f15969d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: b */
    public TtmlStyle m6788b(int i) {
        Assertions.m6341b(this.f15978m == null);
        this.f15967b = i;
        this.f15968c = true;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m6795a(int i) {
        this.f15969d = i;
        this.f15970e = true;
        return this;
    }

    /* renamed from: b */
    public TtmlStyle m6787b(String str) {
        this.f15977l = str;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m6793a(TtmlStyle eVar) {
        m6792a(eVar, true);
        return this;
    }

    /* renamed from: a */
    public final TtmlStyle m6792a(TtmlStyle eVar, boolean z) {
        if (eVar != null) {
            if (!this.f15968c && eVar.f15968c) {
                m6788b(eVar.f15967b);
            }
            if (this.f15973h == -1) {
                this.f15973h = eVar.f15973h;
            }
            if (this.f15974i == -1) {
                this.f15974i = eVar.f15974i;
            }
            if (this.f15966a == null) {
                this.f15966a = eVar.f15966a;
            }
            if (this.f15971f == -1) {
                this.f15971f = eVar.f15971f;
            }
            if (this.f15972g == -1) {
                this.f15972g = eVar.f15972g;
            }
            if (this.f15979n == null) {
                this.f15979n = eVar.f15979n;
            }
            if (this.f15975j == -1) {
                this.f15975j = eVar.f15975j;
                this.f15976k = eVar.f15976k;
            }
            if (z && !this.f15970e && eVar.f15970e) {
                m6795a(eVar.f15969d);
            }
        }
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m6794a(Layout.Alignment alignment) {
        this.f15979n = alignment;
        return this;
    }

    /* renamed from: a */
    public TtmlStyle m6796a(float f) {
        this.f15976k = f;
        return this;
    }
}
