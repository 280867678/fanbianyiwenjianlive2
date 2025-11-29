package tencent.p557r6;

import android.text.Layout;

/* renamed from: tencent.r6.f */
/* loaded from: classes.dex */
public final class TtmlStyle {

    /* renamed from: a */
    public String f18607a;

    /* renamed from: b */
    public int f18608b;

    /* renamed from: c */
    public boolean f18609c;

    /* renamed from: d */
    public int f18610d;

    /* renamed from: e */
    public boolean f18611e;

    /* renamed from: k */
    public float f18617k;

    /* renamed from: l */
    public String f18618l;

    /* renamed from: o */
    public Layout.Alignment f18621o;

    /* renamed from: p */
    public Layout.Alignment f18622p;

    /* renamed from: r */
    public TextEmphasis f18624r;

    /* renamed from: f */
    public int f18612f = -1;

    /* renamed from: g */
    public int f18613g = -1;

    /* renamed from: h */
    public int f18614h = -1;

    /* renamed from: i */
    public int f18615i = -1;

    /* renamed from: j */
    public int f18616j = -1;

    /* renamed from: m */
    public int f18619m = -1;

    /* renamed from: n */
    public int f18620n = -1;

    /* renamed from: q */
    public int f18623q = -1;

    /* renamed from: s */
    public float f18625s = Float.MAX_VALUE;

    /* renamed from: a */
    public TtmlStyle m4387a(TtmlStyle fVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (fVar != null) {
            if (!this.f18609c && fVar.f18609c) {
                this.f18608b = fVar.f18608b;
                this.f18609c = true;
            }
            if (this.f18614h == -1) {
                this.f18614h = fVar.f18614h;
            }
            if (this.f18615i == -1) {
                this.f18615i = fVar.f18615i;
            }
            if (this.f18607a == null && (str = fVar.f18607a) != null) {
                this.f18607a = str;
            }
            if (this.f18612f == -1) {
                this.f18612f = fVar.f18612f;
            }
            if (this.f18613g == -1) {
                this.f18613g = fVar.f18613g;
            }
            if (this.f18620n == -1) {
                this.f18620n = fVar.f18620n;
            }
            if (this.f18621o == null && (alignment2 = fVar.f18621o) != null) {
                this.f18621o = alignment2;
            }
            if (this.f18622p == null && (alignment = fVar.f18622p) != null) {
                this.f18622p = alignment;
            }
            if (this.f18623q == -1) {
                this.f18623q = fVar.f18623q;
            }
            if (this.f18616j == -1) {
                this.f18616j = fVar.f18616j;
                this.f18617k = fVar.f18617k;
            }
            if (this.f18624r == null) {
                this.f18624r = fVar.f18624r;
            }
            if (this.f18625s == Float.MAX_VALUE) {
                this.f18625s = fVar.f18625s;
            }
            if (!this.f18611e && fVar.f18611e) {
                this.f18610d = fVar.f18610d;
                this.f18611e = true;
            }
            if (this.f18619m == -1 && (i = fVar.f18619m) != -1) {
                this.f18619m = i;
            }
        }
        return this;
    }

    /* renamed from: b */
    public int m4386b() {
        int i = this.f18614h;
        if (i == -1 && this.f18615i == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.f18615i == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }
}
