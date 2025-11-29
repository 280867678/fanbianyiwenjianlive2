package a.f.a;

import a.f.a.g;
import a.f.a.h.c;
import java.util.Arrays;

/* loaded from: classes.dex */
public class e {
    public static int o = 1000;

    /* renamed from: b  reason: collision with root package name */
    public a f622b;

    /* renamed from: e  reason: collision with root package name */
    public b[] f625e;
    public final c k;
    public final a n;

    /* renamed from: a  reason: collision with root package name */
    public int f621a = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f623c = 32;

    /* renamed from: d  reason: collision with root package name */
    public int f624d = 32;

    /* renamed from: f  reason: collision with root package name */
    public boolean f626f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean[] f627g = new boolean[32];
    public int h = 1;
    public int i = 0;
    public int j = 32;
    public g[] l = new g[o];
    public int m = 0;

    /* loaded from: classes.dex */
    public interface a {
        void a(g gVar);
    }

    public e() {
        this.f625e = null;
        this.f625e = new b[32];
        s();
        c cVar = new c();
        this.k = cVar;
        this.f622b = new d(cVar);
        this.n = new b(cVar);
    }

    public final g a(g.a aVar, String str) {
        g a2 = this.k.f619b.a();
        if (a2 == null) {
            a2 = new g(aVar);
        } else {
            a2.c();
        }
        a2.f635f = aVar;
        int i = this.m;
        int i2 = o;
        if (i >= i2) {
            int i3 = i2 * 2;
            o = i3;
            this.l = (g[]) Arrays.copyOf(this.l, i3);
        }
        g[] gVarArr = this.l;
        int i4 = this.m;
        this.m = i4 + 1;
        gVarArr[i4] = a2;
        return a2;
    }

    public void b(g gVar, g gVar2, int i, float f2, g gVar3, g gVar4, int i2, int i3) {
        float f3;
        b m = m();
        if (gVar2 == gVar3) {
            m.f616c.h(gVar, 1.0f);
            m.f616c.h(gVar4, 1.0f);
            m.f616c.h(gVar2, -2.0f);
        } else if (f2 == 0.5f) {
            m.f616c.h(gVar, 1.0f);
            m.f616c.h(gVar2, -1.0f);
            m.f616c.h(gVar3, -1.0f);
            m.f616c.h(gVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                f3 = (-i) + i2;
                m.f615b = f3;
            }
        } else {
            if (f2 <= 0.0f) {
                m.f616c.h(gVar, -1.0f);
                m.f616c.h(gVar2, 1.0f);
                f3 = i;
            } else if (f2 >= 1.0f) {
                m.f616c.h(gVar3, -1.0f);
                m.f616c.h(gVar4, 1.0f);
                f3 = i2;
            } else {
                float f4 = 1.0f - f2;
                m.f616c.h(gVar, f4 * 1.0f);
                m.f616c.h(gVar2, f4 * (-1.0f));
                m.f616c.h(gVar3, (-1.0f) * f2);
                m.f616c.h(gVar4, 1.0f * f2);
                if (i > 0 || i2 > 0) {
                    m.f615b = (i2 * f2) + ((-i) * f4);
                }
            }
            m.f615b = f3;
        }
        if (i3 != 6) {
            m.b(this, i3);
        }
        c(m);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(a.f.a.b r20) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a.f.a.e.c(a.f.a.b):void");
    }

    public b d(g gVar, g gVar2, int i, int i2) {
        b m = m();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            m.f615b = i;
        }
        if (!z) {
            m.f616c.h(gVar, -1.0f);
            m.f616c.h(gVar2, 1.0f);
        } else {
            m.f616c.h(gVar, 1.0f);
            m.f616c.h(gVar2, -1.0f);
        }
        if (i2 != 6) {
            m.b(this, i2);
        }
        c(m);
        return m;
    }

    public void e(g gVar, int i) {
        b bVar;
        a.f.a.a aVar;
        float f2;
        int i2 = gVar.f631b;
        if (i2 != -1) {
            b bVar2 = this.f625e[i2];
            if (!bVar2.f617d) {
                if (bVar2.f616c.f607a == 0) {
                    bVar2.f617d = true;
                } else {
                    bVar = m();
                    if (i < 0) {
                        bVar.f615b = i * (-1);
                        aVar = bVar.f616c;
                        f2 = 1.0f;
                    } else {
                        bVar.f615b = i;
                        aVar = bVar.f616c;
                        f2 = -1.0f;
                    }
                    aVar.h(gVar, f2);
                }
            }
            bVar2.f615b = i;
            return;
        }
        bVar = m();
        bVar.f614a = gVar;
        float f3 = i;
        gVar.f633d = f3;
        bVar.f615b = f3;
        bVar.f617d = true;
        c(bVar);
    }

    public void f(g gVar, g gVar2, int i, int i2) {
        b m = m();
        g n = n();
        n.f632c = 0;
        m.d(gVar, gVar2, n, i);
        if (i2 != 6) {
            m.f616c.h(k(i2, null), (int) (m.f616c.c(n) * (-1.0f)));
        }
        c(m);
    }

    public void g(g gVar, g gVar2, int i, int i2) {
        b m = m();
        g n = n();
        n.f632c = 0;
        m.e(gVar, gVar2, n, i);
        if (i2 != 6) {
            m.f616c.h(k(i2, null), (int) (m.f616c.c(n) * (-1.0f)));
        }
        c(m);
    }

    public void h(g gVar, g gVar2, g gVar3, g gVar4, float f2, int i) {
        b m = m();
        m.c(gVar, gVar2, gVar3, gVar4, f2);
        if (i != 6) {
            m.b(this, i);
        }
        c(m);
    }

    public final void i(b bVar) {
        b[] bVarArr = this.f625e;
        int i = this.i;
        if (bVarArr[i] != null) {
            this.k.f618a.b(bVarArr[i]);
        }
        b[] bVarArr2 = this.f625e;
        int i2 = this.i;
        bVarArr2[i2] = bVar;
        g gVar = bVar.f614a;
        gVar.f631b = i2;
        this.i = i2 + 1;
        gVar.d(bVar);
    }

    public final void j() {
        for (int i = 0; i < this.i; i++) {
            b bVar = this.f625e[i];
            bVar.f614a.f633d = bVar.f615b;
        }
    }

    public g k(int i, String str) {
        if (this.h + 1 >= this.f624d) {
            p();
        }
        g a2 = a(g.a.ERROR, str);
        int i2 = this.f621a + 1;
        this.f621a = i2;
        this.h++;
        a2.f630a = i2;
        a2.f632c = i;
        this.k.f620c[i2] = a2;
        this.f622b.a(a2);
        return a2;
    }

    public g l(Object obj) {
        g gVar = null;
        if (obj == null) {
            return null;
        }
        if (this.h + 1 >= this.f624d) {
            p();
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            gVar = cVar.i;
            if (gVar == null) {
                cVar.e();
                gVar = cVar.i;
            }
            int i = gVar.f630a;
            if (i == -1 || i > this.f621a || this.k.f620c[i] == null) {
                if (i != -1) {
                    gVar.c();
                }
                int i2 = this.f621a + 1;
                this.f621a = i2;
                this.h++;
                gVar.f630a = i2;
                gVar.f635f = g.a.UNRESTRICTED;
                this.k.f620c[i2] = gVar;
            }
        }
        return gVar;
    }

    public b m() {
        b a2 = this.k.f618a.a();
        if (a2 == null) {
            a2 = new b(this.k);
        } else {
            a2.f614a = null;
            a2.f616c.b();
            a2.f615b = 0.0f;
            a2.f617d = false;
        }
        g.j++;
        return a2;
    }

    public g n() {
        if (this.h + 1 >= this.f624d) {
            p();
        }
        g a2 = a(g.a.SLACK, null);
        int i = this.f621a + 1;
        this.f621a = i;
        this.h++;
        a2.f630a = i;
        this.k.f620c[i] = a2;
        return a2;
    }

    public int o(Object obj) {
        g gVar = ((c) obj).i;
        if (gVar != null) {
            return (int) (gVar.f633d + 0.5f);
        }
        return 0;
    }

    public final void p() {
        int i = this.f623c * 2;
        this.f623c = i;
        this.f625e = (b[]) Arrays.copyOf(this.f625e, i);
        c cVar = this.k;
        cVar.f620c = (g[]) Arrays.copyOf(cVar.f620c, this.f623c);
        int i2 = this.f623c;
        this.f627g = new boolean[i2];
        this.f624d = i2;
        this.j = i2;
    }

    public void q(a aVar) {
        float f2;
        int i;
        boolean z;
        u((b) aVar);
        g.a aVar2 = g.a.UNRESTRICTED;
        int i2 = 0;
        while (true) {
            f2 = 0.0f;
            i = 1;
            if (i2 >= this.i) {
                z = false;
                break;
            }
            b[] bVarArr = this.f625e;
            if (bVarArr[i2].f614a.f635f != aVar2 && bVarArr[i2].f615b < 0.0f) {
                z = true;
                break;
            }
            i2++;
        }
        if (z) {
            boolean z2 = false;
            int i3 = 0;
            while (!z2) {
                i3 += i;
                float f3 = Float.MAX_VALUE;
                int i4 = 0;
                int i5 = -1;
                int i6 = -1;
                int i7 = 0;
                while (i4 < this.i) {
                    b bVar = this.f625e[i4];
                    if (bVar.f614a.f635f != aVar2 && !bVar.f617d && bVar.f615b < f2) {
                        int i8 = 1;
                        while (i8 < this.h) {
                            g gVar = this.k.f620c[i8];
                            float c2 = bVar.f616c.c(gVar);
                            if (c2 > f2) {
                                for (int i9 = 0; i9 < 7; i9++) {
                                    float f4 = gVar.f634e[i9] / c2;
                                    if ((f4 < f3 && i9 == i7) || i9 > i7) {
                                        i7 = i9;
                                        f3 = f4;
                                        i5 = i4;
                                        i6 = i8;
                                    }
                                }
                            }
                            i8++;
                            f2 = 0.0f;
                        }
                    }
                    i4++;
                    f2 = 0.0f;
                }
                if (i5 != -1) {
                    b bVar2 = this.f625e[i5];
                    bVar2.f614a.f631b = -1;
                    bVar2.g(this.k.f620c[i6]);
                    g gVar2 = bVar2.f614a;
                    gVar2.f631b = i5;
                    gVar2.d(bVar2);
                } else {
                    z2 = true;
                }
                if (i3 > this.h / 2) {
                    z2 = true;
                }
                f2 = 0.0f;
                i = 1;
            }
        }
        r(aVar);
        j();
    }

    public final int r(a aVar) {
        boolean z;
        for (int i = 0; i < this.h; i++) {
            this.f627g[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 >= this.h * 2) {
                return i2;
            }
            b bVar = (b) aVar;
            g gVar = bVar.f614a;
            if (gVar != null) {
                this.f627g[gVar.f630a] = true;
            }
            g d2 = bVar.f616c.d(this.f627g, null);
            if (d2 != null) {
                boolean[] zArr = this.f627g;
                int i3 = d2.f630a;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (d2 != null) {
                float f2 = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.i; i5++) {
                    b bVar2 = this.f625e[i5];
                    if (bVar2.f614a.f635f != g.a.UNRESTRICTED && !bVar2.f617d) {
                        a.f.a.a aVar2 = bVar2.f616c;
                        int i6 = aVar2.h;
                        if (i6 != -1) {
                            for (int i7 = 0; i6 != -1 && i7 < aVar2.f607a; i7++) {
                                if (aVar2.f611e[i6] == d2.f630a) {
                                    z = true;
                                    break;
                                }
                                i6 = aVar2.f612f[i6];
                            }
                        }
                        z = false;
                        if (z) {
                            float c2 = bVar2.f616c.c(d2);
                            if (c2 < 0.0f) {
                                float f3 = (-bVar2.f615b) / c2;
                                if (f3 < f2) {
                                    i4 = i5;
                                    f2 = f3;
                                }
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    b bVar3 = this.f625e[i4];
                    bVar3.f614a.f631b = -1;
                    bVar3.g(d2);
                    g gVar2 = bVar3.f614a;
                    gVar2.f631b = i4;
                    gVar2.d(bVar3);
                }
            }
            z2 = true;
        }
        return i2;
    }

    public final void s() {
        int i = 0;
        while (true) {
            b[] bVarArr = this.f625e;
            if (i < bVarArr.length) {
                b bVar = bVarArr[i];
                if (bVar != null) {
                    this.k.f618a.b(bVar);
                }
                this.f625e[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public void t() {
        c cVar;
        int i = 0;
        while (true) {
            cVar = this.k;
            g[] gVarArr = cVar.f620c;
            if (i >= gVarArr.length) {
                break;
            }
            g gVar = gVarArr[i];
            if (gVar != null) {
                gVar.c();
            }
            i++;
        }
        f<g> fVar = cVar.f619b;
        g[] gVarArr2 = this.l;
        int i2 = this.m;
        fVar.getClass();
        if (i2 > gVarArr2.length) {
            i2 = gVarArr2.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            g gVar2 = gVarArr2[i3];
            int i4 = fVar.f629b;
            Object[] objArr = fVar.f628a;
            if (i4 < objArr.length) {
                objArr[i4] = gVar2;
                fVar.f629b = i4 + 1;
            }
        }
        this.m = 0;
        Arrays.fill(this.k.f620c, (Object) null);
        this.f621a = 0;
        b bVar = (b) this.f622b;
        bVar.f616c.b();
        bVar.f614a = null;
        bVar.f615b = 0.0f;
        this.h = 1;
        for (int i5 = 0; i5 < this.i; i5++) {
            this.f625e[i5].getClass();
        }
        s();
        this.i = 0;
    }

    public final void u(b bVar) {
        if (this.i > 0) {
            a.f.a.a aVar = bVar.f616c;
            b[] bVarArr = this.f625e;
            loop0: while (true) {
                int i = aVar.h;
                for (int i2 = 0; i != -1 && i2 < aVar.f607a; i2++) {
                    g gVar = aVar.f609c.f620c[aVar.f611e[i]];
                    if (gVar.f631b != -1) {
                        float f2 = aVar.f613g[i];
                        aVar.i(gVar, true);
                        b bVar2 = bVarArr[gVar.f631b];
                        if (!bVar2.f617d) {
                            a.f.a.a aVar2 = bVar2.f616c;
                            int i3 = aVar2.h;
                            for (int i4 = 0; i3 != -1 && i4 < aVar2.f607a; i4++) {
                                aVar.a(aVar.f609c.f620c[aVar2.f611e[i3]], aVar2.f613g[i3] * f2, true);
                                i3 = aVar2.f612f[i3];
                            }
                        }
                        bVar.f615b = (bVar2.f615b * f2) + bVar.f615b;
                        bVar2.f614a.b(bVar);
                    } else {
                        i = aVar.f612f[i];
                    }
                }
            }
            if (bVar.f616c.f607a == 0) {
                bVar.f617d = true;
            }
        }
    }
}
