package a.d.a;

import a.d.a.h;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: LinearSystem.java */
/* loaded from: classes.dex */
public class e {
    public static int p = 1000;
    public static f q;
    public int e;
    public b[] f;
    public boolean[] h;
    public int k;

    /* renamed from: a */
    public int f797a = 0;

    /* renamed from: b */
    public HashMap<String, h> f798b = null;
    public int d = 32;
    public boolean g = false;
    public int i = 1;
    public int j = 0;
    public h[] m = new h[p];
    public int n = 0;
    public final c l = new c();
    public a c = new d(this.l);
    public final a o = new b(this.l);

    /* compiled from: LinearSystem.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(h hVar);
    }

    public e() {
        int i = this.d;
        this.e = i;
        this.f = null;
        this.h = new boolean[i];
        this.k = i;
        b[] bVarArr = new b[i];
        this.f = new b[i];
        e();
    }

    public h a(Object obj) {
        h hVar = null;
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.e) {
            d();
        }
        if (obj instanceof a.d.a.i.c) {
            a.d.a.i.c cVar = (a.d.a.i.c) obj;
            hVar = cVar.i;
            if (hVar == null) {
                cVar.f();
                hVar = cVar.i;
            }
            int i = hVar.f802b;
            if (i == -1 || i > this.f797a || this.l.c[i] == null) {
                if (hVar.f802b != -1) {
                    hVar.a();
                }
                this.f797a++;
                this.i++;
                int i2 = this.f797a;
                hVar.f802b = i2;
                hVar.g = h.a.UNRESTRICTED;
                this.l.c[i2] = hVar;
            }
        }
        return hVar;
    }

    public b b() {
        b a2 = this.l.f795a.a();
        if (a2 == null) {
            a2 = new b(this.l);
        } else {
            a2.f793a = null;
            a2.d.a();
            a2.f794b = 0.0f;
            a2.e = false;
        }
        h.k++;
        return a2;
    }

    public h c() {
        if (this.i + 1 >= this.e) {
            d();
        }
        h a2 = a(h.a.SLACK, (String) null);
        this.f797a++;
        this.i++;
        int i = this.f797a;
        a2.f802b = i;
        this.l.c[i] = a2;
        return a2;
    }

    public final void d() {
        this.d *= 2;
        this.f = (b[]) Arrays.copyOf(this.f, this.d);
        c cVar = this.l;
        cVar.c = (h[]) Arrays.copyOf(cVar.c, this.d);
        int i = this.d;
        this.h = new boolean[i];
        this.e = i;
        this.k = i;
    }

    public final void e() {
        int i = 0;
        while (true) {
            b[] bVarArr = this.f;
            if (i < bVarArr.length) {
                b bVar = bVarArr[i];
                if (bVar != null) {
                    this.l.f795a.a(bVar);
                }
                this.f[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public void f() {
        c cVar;
        int i = 0;
        while (true) {
            cVar = this.l;
            h[] hVarArr = cVar.c;
            if (i >= hVarArr.length) {
                break;
            }
            h hVar = hVarArr[i];
            if (hVar != null) {
                hVar.a();
            }
            i++;
        }
        cVar.f796b.a(this.m, this.n);
        this.n = 0;
        Arrays.fill(this.l.c, (Object) null);
        HashMap<String, h> hashMap = this.f798b;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f797a = 0;
        b bVar = (b) this.c;
        bVar.d.a();
        bVar.f793a = null;
        bVar.f794b = 0.0f;
        this.i = 1;
        for (int i2 = 0; i2 < this.j; i2++) {
            this.f[i2].c = false;
        }
        e();
        this.j = 0;
    }

    public int b(Object obj) {
        h hVar = ((a.d.a.i.c) obj).i;
        if (hVar != null) {
            return (int) (hVar.e + 0.5f);
        }
        return 0;
    }

    public final void c(b bVar) {
        if (this.j > 0) {
            a.d.a.a aVar = bVar.d;
            b[] bVarArr = this.f;
            int i = aVar.i;
            loop0: while (true) {
                for (int i2 = 0; i != -1 && i2 < aVar.f791a; i2++) {
                    h hVar = aVar.c.c[aVar.f[i]];
                    if (hVar.c != -1) {
                        float f = aVar.h[i];
                        aVar.a(hVar, true);
                        b bVar2 = bVarArr[hVar.c];
                        if (!bVar2.e) {
                            a.d.a.a aVar2 = bVar2.d;
                            int i3 = aVar2.i;
                            for (int i4 = 0; i3 != -1 && i4 < aVar2.f791a; i4++) {
                                aVar.a(aVar.c.c[aVar2.f[i3]], aVar2.h[i3] * f, true);
                                i3 = aVar2.g[i3];
                            }
                        }
                        bVar.f794b = (bVar2.f794b * f) + bVar.f794b;
                        bVar2.f793a.b(bVar);
                        i = aVar.i;
                    } else {
                        i = aVar.g[i];
                    }
                }
            }
            if (bVar.d.f791a != 0) {
                return;
            }
            bVar.e = true;
        }
    }

    public final void b(b bVar) {
        b[] bVarArr = this.f;
        int i = this.j;
        if (bVarArr[i] != null) {
            this.l.f795a.a(bVarArr[i]);
        }
        b[] bVarArr2 = this.f;
        int i2 = this.j;
        bVarArr2[i2] = bVar;
        h hVar = bVar.f793a;
        hVar.c = i2;
        this.j = i2 + 1;
        hVar.c(bVar);
    }

    public h a(int i, String str) {
        if (this.i + 1 >= this.e) {
            d();
        }
        h a2 = a(h.a.ERROR, str);
        this.f797a++;
        this.i++;
        int i2 = this.f797a;
        a2.f802b = i2;
        a2.d = i;
        this.l.c[i2] = a2;
        this.c.a(a2);
        return a2;
    }

    public final int b(a aVar) {
        boolean z;
        for (int i = 0; i < this.i; i++) {
            this.h[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            i2++;
            if (i2 >= this.i * 2) {
                return i2;
            }
            b bVar = (b) aVar;
            h hVar = bVar.f793a;
            if (hVar != null) {
                this.h[hVar.f802b] = true;
            }
            h a2 = bVar.d.a(this.h, (h) null);
            if (a2 != null) {
                boolean[] zArr = this.h;
                int i3 = a2.f802b;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (a2 != null) {
                int i4 = -1;
                float f = Float.MAX_VALUE;
                for (int i5 = 0; i5 < this.j; i5++) {
                    b bVar2 = this.f[i5];
                    if (bVar2.f793a.g != h.a.UNRESTRICTED && !bVar2.e) {
                        a.d.a.a aVar2 = bVar2.d;
                        int i6 = aVar2.i;
                        if (i6 != -1) {
                            for (int i7 = 0; i6 != -1 && i7 < aVar2.f791a; i7++) {
                                if (aVar2.f[i6] == a2.f802b) {
                                    z = true;
                                    break;
                                }
                                i6 = aVar2.g[i6];
                            }
                        }
                        z = false;
                        if (z) {
                            float a3 = bVar2.d.a(a2);
                            if (a3 < 0.0f) {
                                float f2 = (-bVar2.f794b) / a3;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    b bVar3 = this.f[i4];
                    bVar3.f793a.c = -1;
                    bVar3.b(a2);
                    h hVar2 = bVar3.f793a;
                    hVar2.c = i4;
                    hVar2.c(bVar3);
                }
            }
            z2 = true;
        }
        return i2;
    }

    public final h a(h.a aVar, String str) {
        h a2 = this.l.f796b.a();
        if (a2 == null) {
            a2 = new h(aVar);
            a2.g = aVar;
        } else {
            a2.a();
            a2.g = aVar;
        }
        int i = this.n;
        int i2 = p;
        if (i >= i2) {
            p = i2 * 2;
            this.m = (h[]) Arrays.copyOf(this.m, p);
        }
        h[] hVarArr = this.m;
        int i3 = this.n;
        this.n = i3 + 1;
        hVarArr[i3] = a2;
        return a2;
    }

    public void c(h hVar, h hVar2, int i, int i2) {
        b b2 = b();
        h c = c();
        c.d = 0;
        b2.b(hVar, hVar2, c, i);
        if (i2 != 6) {
            b2.d.a(a(i2, (String) null), (int) (b2.d.a(c) * (-1.0f)));
        }
        a(b2);
    }

    public void a(a aVar) {
        float f;
        boolean z;
        c((b) aVar);
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.j) {
                z = false;
                break;
            }
            b[] bVarArr = this.f;
            if (bVarArr[i].f793a.g != h.a.UNRESTRICTED && bVarArr[i].f794b < 0.0f) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            boolean z2 = false;
            int i2 = 0;
            while (!z2) {
                i2++;
                int i3 = 0;
                int i4 = -1;
                int i5 = -1;
                int i6 = 0;
                float f2 = Float.MAX_VALUE;
                while (i3 < this.j) {
                    b bVar = this.f[i3];
                    if (bVar.f793a.g != h.a.UNRESTRICTED && !bVar.e && bVar.f794b < f) {
                        int i7 = i6;
                        int i8 = i5;
                        int i9 = i4;
                        int i10 = 1;
                        while (i10 < this.i) {
                            h hVar = this.l.c[i10];
                            float a2 = bVar.d.a(hVar);
                            if (a2 > f) {
                                int i11 = i7;
                                float f3 = f2;
                                int i12 = i8;
                                int i13 = i9;
                                for (int i14 = 0; i14 < 7; i14++) {
                                    float f4 = hVar.f[i14] / a2;
                                    if ((f4 < f3 && i14 == i11) || i14 > i11) {
                                        f3 = f4;
                                        i13 = i3;
                                        i12 = i10;
                                        i11 = i14;
                                    }
                                }
                                i9 = i13;
                                i8 = i12;
                                f2 = f3;
                                i7 = i11;
                            }
                            i10++;
                            f = 0.0f;
                        }
                        i4 = i9;
                        i5 = i8;
                        i6 = i7;
                    }
                    i3++;
                    f = 0.0f;
                }
                if (i4 != -1) {
                    b bVar2 = this.f[i4];
                    bVar2.f793a.c = -1;
                    bVar2.b(this.l.c[i5]);
                    h hVar2 = bVar2.f793a;
                    hVar2.c = i4;
                    hVar2.c(bVar2);
                } else {
                    z2 = true;
                }
                if (i2 > this.i / 2) {
                    z2 = true;
                }
                f = 0.0f;
            }
        }
        b(aVar);
        a();
    }

    public void b(h hVar, h hVar2, int i, int i2) {
        b b2 = b();
        h c = c();
        c.d = 0;
        b2.a(hVar, hVar2, c, i);
        if (i2 != 6) {
            b2.d.a(a(i2, (String) null), (int) (b2.d.a(c) * (-1.0f)));
        }
        a(b2);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(b bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        h a2;
        boolean b2;
        boolean b3;
        if (bVar == null) {
            return;
        }
        if (this.j + 1 >= this.k || this.i + 1 >= this.e) {
            d();
        }
        if (!bVar.e) {
            c(bVar);
            if (bVar.f793a == null && bVar.f794b == 0.0f && bVar.d.f791a == 0) {
                return;
            }
            float f = bVar.f794b;
            if (f < 0.0f) {
                bVar.f794b = f * (-1.0f);
                a.d.a.a aVar = bVar.d;
                int i = aVar.i;
                for (int i2 = 0; i != -1 && i2 < aVar.f791a; i2++) {
                    float[] fArr = aVar.h;
                    fArr[i] = fArr[i] * (-1.0f);
                    i = aVar.g[i];
                }
            }
            a.d.a.a aVar2 = bVar.d;
            int i3 = aVar2.i;
            int i4 = 0;
            h hVar = null;
            h hVar2 = null;
            float f2 = 0.0f;
            boolean z4 = false;
            float f3 = 0.0f;
            boolean z5 = false;
            for (int i5 = -1; i3 != i5 && i4 < aVar2.f791a; i5 = -1) {
                float[] fArr2 = aVar2.h;
                float f4 = fArr2[i3];
                h hVar3 = aVar2.c.c[aVar2.f[i3]];
                if (f4 < 0.0f) {
                    if (f4 > -0.001f) {
                        fArr2[i3] = 0.0f;
                        hVar3.b(aVar2.f792b);
                        f4 = 0.0f;
                    }
                    if (f4 != 0.0f) {
                        if (hVar3.g == h.a.UNRESTRICTED) {
                            if (hVar2 == null) {
                                b3 = aVar2.b(hVar3);
                            } else if (f2 > f4) {
                                b3 = aVar2.b(hVar3);
                            } else if (!z4 && aVar2.b(hVar3)) {
                                hVar2 = hVar3;
                                f2 = f4;
                                z4 = true;
                            }
                            z4 = b3;
                            hVar2 = hVar3;
                            f2 = f4;
                        } else if (hVar2 == null && f4 < 0.0f) {
                            if (hVar == null) {
                                b2 = aVar2.b(hVar3);
                            } else if (f3 > f4) {
                                b2 = aVar2.b(hVar3);
                            } else if (!z5 && aVar2.b(hVar3)) {
                                hVar = hVar3;
                                f3 = f4;
                                z5 = true;
                            }
                            z5 = b2;
                            hVar = hVar3;
                            f3 = f4;
                        }
                    }
                    i3 = aVar2.g[i3];
                    i4++;
                } else {
                    if (f4 < 0.001f) {
                        fArr2[i3] = 0.0f;
                        hVar3.b(aVar2.f792b);
                        f4 = 0.0f;
                    }
                    if (f4 != 0.0f) {
                    }
                    i3 = aVar2.g[i3];
                    i4++;
                }
            }
            if (hVar2 != null) {
                hVar = hVar2;
            }
            if (hVar == null) {
                z2 = true;
            } else {
                bVar.b(hVar);
                z2 = false;
            }
            if (bVar.d.f791a == 0) {
                bVar.e = true;
            }
            if (z2) {
                if (this.i + 1 >= this.e) {
                    d();
                }
                h a3 = a(h.a.SLACK, (String) null);
                this.f797a++;
                this.i++;
                int i6 = this.f797a;
                a3.f802b = i6;
                this.l.c[i6] = a3;
                bVar.f793a = a3;
                b(bVar);
                ((b) this.o).a(bVar);
                b(this.o);
                if (a3.c == -1) {
                    if (bVar.f793a == a3 && (a2 = bVar.d.a((boolean[]) null, a3)) != null) {
                        bVar.b(a2);
                    }
                    if (!bVar.e) {
                        bVar.f793a.c(bVar);
                    }
                    this.j--;
                }
                z3 = true;
            } else {
                z3 = false;
            }
            h hVar4 = bVar.f793a;
            if (!(hVar4 != null && (hVar4.g == h.a.UNRESTRICTED || bVar.f794b >= 0.0f))) {
                return;
            }
            z = z3;
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        b(bVar);
    }

    public final void a() {
        for (int i = 0; i < this.j; i++) {
            b bVar = this.f[i];
            bVar.f793a.e = bVar.f794b;
        }
    }

    public void a(h hVar, h hVar2, int i, float f, h hVar3, h hVar4, int i2, int i3) {
        b b2 = b();
        if (hVar2 == hVar3) {
            b2.d.a(hVar, 1.0f);
            b2.d.a(hVar4, 1.0f);
            b2.d.a(hVar2, -2.0f);
        } else if (f == 0.5f) {
            b2.d.a(hVar, 1.0f);
            b2.d.a(hVar2, -1.0f);
            b2.d.a(hVar3, -1.0f);
            b2.d.a(hVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                b2.f794b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            b2.d.a(hVar, -1.0f);
            b2.d.a(hVar2, 1.0f);
            b2.f794b = i;
        } else if (f >= 1.0f) {
            b2.d.a(hVar3, -1.0f);
            b2.d.a(hVar4, 1.0f);
            b2.f794b = i2;
        } else {
            float f2 = 1.0f - f;
            b2.d.a(hVar, f2 * 1.0f);
            b2.d.a(hVar2, f2 * (-1.0f));
            b2.d.a(hVar3, (-1.0f) * f);
            b2.d.a(hVar4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                b2.f794b = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 6) {
            b2.a(this, i3);
        }
        a(b2);
    }

    public void a(h hVar, h hVar2, h hVar3, h hVar4, float f, int i) {
        b b2 = b();
        b2.a(hVar, hVar2, hVar3, hVar4, f);
        if (i != 6) {
            b2.a(this, i);
        }
        a(b2);
    }

    public b a(h hVar, h hVar2, int i, int i2) {
        b b2 = b();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            b2.f794b = i;
        }
        if (!z) {
            b2.d.a(hVar, -1.0f);
            b2.d.a(hVar2, 1.0f);
        } else {
            b2.d.a(hVar, 1.0f);
            b2.d.a(hVar2, -1.0f);
        }
        if (i2 != 6) {
            b2.a(this, i2);
        }
        a(b2);
        return b2;
    }

    public void a(h hVar, int i) {
        int i2 = hVar.c;
        if (i2 != -1) {
            b bVar = this.f[i2];
            if (bVar.e) {
                bVar.f794b = i;
                return;
            } else if (bVar.d.f791a == 0) {
                bVar.e = true;
                bVar.f794b = i;
                return;
            } else {
                b b2 = b();
                if (i < 0) {
                    b2.f794b = i * (-1);
                    b2.d.a(hVar, 1.0f);
                } else {
                    b2.f794b = i;
                    b2.d.a(hVar, -1.0f);
                }
                a(b2);
                return;
            }
        }
        b b3 = b();
        b3.f793a = hVar;
        float f = i;
        hVar.e = f;
        b3.f794b = f;
        b3.e = true;
        a(b3);
    }
}
