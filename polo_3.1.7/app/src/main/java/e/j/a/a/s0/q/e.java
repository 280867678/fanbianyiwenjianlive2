package e.j.a.a.s0.q;

import android.text.Layout;

/* compiled from: TtmlStyle.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public String f10522a;

    /* renamed from: b  reason: collision with root package name */
    public int f10523b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f10524c;

    /* renamed from: d  reason: collision with root package name */
    public int f10525d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f10526e;

    /* renamed from: f  reason: collision with root package name */
    public int f10527f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f10528g = -1;

    /* renamed from: h  reason: collision with root package name */
    public int f10529h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f10530i = -1;
    public int j = -1;
    public float k;
    public String l;
    public e m;
    public Layout.Alignment n;

    public e a(boolean z) {
        e.j.a.a.w0.e.b(this.m == null);
        this.f10529h = z ? 1 : 0;
        return this;
    }

    public e b(boolean z) {
        e.j.a.a.w0.e.b(this.m == null);
        this.f10530i = z ? 1 : 0;
        return this;
    }

    public e c(boolean z) {
        e.j.a.a.w0.e.b(this.m == null);
        this.f10527f = z ? 1 : 0;
        return this;
    }

    public e d(boolean z) {
        e.j.a.a.w0.e.b(this.m == null);
        this.f10528g = z ? 1 : 0;
        return this;
    }

    public int e() {
        return this.j;
    }

    public String f() {
        return this.l;
    }

    public int g() {
        if (this.f10529h == -1 && this.f10530i == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = this.f10529h == 1 ? 1 : 0;
        if (this.f10530i == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }

    public Layout.Alignment h() {
        return this.n;
    }

    public boolean i() {
        return this.f10526e;
    }

    public boolean j() {
        return this.f10524c;
    }

    public boolean k() {
        return this.f10527f == 1;
    }

    public boolean l() {
        return this.f10528g == 1;
    }

    public e a(String str) {
        e.j.a.a.w0.e.b(this.m == null);
        this.f10522a = str;
        return this;
    }

    public int b() {
        if (this.f10524c) {
            return this.f10523b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String c() {
        return this.f10522a;
    }

    public float d() {
        return this.k;
    }

    public e c(int i2) {
        this.j = i2;
        return this;
    }

    public int a() {
        if (this.f10526e) {
            return this.f10525d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public e b(int i2) {
        e.j.a.a.w0.e.b(this.m == null);
        this.f10523b = i2;
        this.f10524c = true;
        return this;
    }

    public e a(int i2) {
        this.f10525d = i2;
        this.f10526e = true;
        return this;
    }

    public e b(String str) {
        this.l = str;
        return this;
    }

    public e a(e eVar) {
        a(eVar, true);
        return this;
    }

    public final e a(e eVar, boolean z) {
        if (eVar != null) {
            if (!this.f10524c && eVar.f10524c) {
                b(eVar.f10523b);
            }
            if (this.f10529h == -1) {
                this.f10529h = eVar.f10529h;
            }
            if (this.f10530i == -1) {
                this.f10530i = eVar.f10530i;
            }
            if (this.f10522a == null) {
                this.f10522a = eVar.f10522a;
            }
            if (this.f10527f == -1) {
                this.f10527f = eVar.f10527f;
            }
            if (this.f10528g == -1) {
                this.f10528g = eVar.f10528g;
            }
            if (this.n == null) {
                this.n = eVar.n;
            }
            if (this.j == -1) {
                this.j = eVar.j;
                this.k = eVar.k;
            }
            if (z && !this.f10526e && eVar.f10526e) {
                a(eVar.f10525d);
            }
        }
        return this;
    }

    public e a(Layout.Alignment alignment) {
        this.n = alignment;
        return this;
    }

    public e a(float f2) {
        this.k = f2;
        return this;
    }
}
