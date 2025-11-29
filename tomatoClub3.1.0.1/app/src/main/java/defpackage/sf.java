package defpackage;

import android.text.Layout;
import com.google.android.exoplayer2.util.a;

/* compiled from: TtmlStyle.java */
/* renamed from: sf  reason: default package */
/* loaded from: classes.dex */
final class sf {
    private String a;
    private int b;
    private boolean c;
    private int d;
    private boolean e;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private int j = -1;
    private float k;
    private String l;
    private sf m;
    private Layout.Alignment n;

    public sf a(boolean z) {
        a.b(this.m == null);
        this.h = z ? 1 : 0;
        return this;
    }

    public sf b(boolean z) {
        a.b(this.m == null);
        this.i = z ? 1 : 0;
        return this;
    }

    public sf c(boolean z) {
        a.b(this.m == null);
        this.f = z ? 1 : 0;
        return this;
    }

    public sf d(boolean z) {
        a.b(this.m == null);
        this.g = z ? 1 : 0;
        return this;
    }

    public int e() {
        return this.j;
    }

    public String f() {
        return this.l;
    }

    public int g() {
        if (this.h == -1 && this.i == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.h == 1 ? 1 : 0;
        if (this.i == 1) {
            i = 2;
        }
        return i2 | i;
    }

    public Layout.Alignment h() {
        return this.n;
    }

    public boolean i() {
        return this.e;
    }

    public boolean j() {
        return this.c;
    }

    public boolean k() {
        return this.f == 1;
    }

    public boolean l() {
        return this.g == 1;
    }

    public sf a(String str) {
        a.b(this.m == null);
        this.a = str;
        return this;
    }

    public int b() {
        if (this.c) {
            return this.b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String c() {
        return this.a;
    }

    public float d() {
        return this.k;
    }

    public sf c(int i) {
        this.j = i;
        return this;
    }

    public int a() {
        if (this.e) {
            return this.d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public sf b(int i) {
        a.b(this.m == null);
        this.b = i;
        this.c = true;
        return this;
    }

    public sf a(int i) {
        this.d = i;
        this.e = true;
        return this;
    }

    public sf b(String str) {
        this.l = str;
        return this;
    }

    public sf a(sf sfVar) {
        a(sfVar, true);
        return this;
    }

    private sf a(sf sfVar, boolean z) {
        if (sfVar != null) {
            if (!this.c && sfVar.c) {
                b(sfVar.b);
            }
            if (this.h == -1) {
                this.h = sfVar.h;
            }
            if (this.i == -1) {
                this.i = sfVar.i;
            }
            if (this.a == null) {
                this.a = sfVar.a;
            }
            if (this.f == -1) {
                this.f = sfVar.f;
            }
            if (this.g == -1) {
                this.g = sfVar.g;
            }
            if (this.n == null) {
                this.n = sfVar.n;
            }
            if (this.j == -1) {
                this.j = sfVar.j;
                this.k = sfVar.k;
            }
            if (z && !this.e && sfVar.e) {
                a(sfVar.d);
            }
        }
        return this;
    }

    public sf a(Layout.Alignment alignment) {
        this.n = alignment;
        return this;
    }

    public sf a(float f) {
        this.k = f;
        return this;
    }
}
