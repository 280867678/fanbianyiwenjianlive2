package com.tencent.liteav.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.liteav.beauty.d;
import com.tencent.liteav.c.h;
import com.tencent.liteav.c.i;
import com.tencent.liteav.c.j;
import com.tencent.liteav.d.c;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.e.l;
import com.tencent.liteav.e.s;
import com.tencent.liteav.i.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: VideoPreprocessChain.java */
/* loaded from: classes3.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private Context f1110a;

    /* renamed from: b  reason: collision with root package name */
    private j f1111b;
    private d c;
    private s d;
    private l e;
    private g f;
    private i g;
    private l h;
    private e i;
    private h j;
    private f k;
    private a l;
    private j m;
    private ArrayList<d.C0077d> n;
    private e o;
    private boolean p;
    private int q;
    private l r;
    private boolean s = false;

    public k(Context context) {
        this.f1110a = context;
    }

    public void a() {
        this.f1111b = j.a();
        this.c = new d(this.f1110a, true);
        this.i = new e(this.f1110a);
        this.j = h.a();
        this.k = f.a();
        this.l = a.a();
        this.m = j.a();
    }

    public void b() {
        if (!h.a().e()) {
            this.g = new i(false);
            this.g.a();
        }
        this.h = new l(false);
        this.h.a();
        this.r = new l(true);
        this.r.a();
    }

    public void c() {
        i iVar = this.g;
        if (iVar != null) {
            iVar.b();
            this.g = null;
        }
        l lVar = this.h;
        if (lVar != null) {
            lVar.b();
            this.h = null;
        }
        l lVar2 = this.r;
        if (lVar2 != null) {
            lVar2.b();
            this.r = null;
        }
    }

    public void d() {
        e eVar = this.i;
        if (eVar != null) {
            eVar.a();
        }
        d dVar = this.c;
        if (dVar != null) {
            dVar.a();
            this.c = null;
        }
        ArrayList<d.C0077d> arrayList = this.n;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.o = null;
    }

    public void a(g gVar) {
        this.f = gVar;
    }

    public void a(l lVar) {
        this.e = lVar;
    }

    public void a(s sVar) {
        this.d = sVar;
    }

    public void a(float[] fArr) {
        d dVar = this.c;
        if (dVar != null) {
            dVar.a(fArr);
        }
    }

    public void a(boolean z) {
        this.p = z;
        if (z) {
            a(this.q, this.o);
        }
    }

    public void a(int i, e eVar) {
        int i2;
        if (this.c != null && eVar != null) {
            if (this.s) {
                int c = c(i, eVar);
                e b2 = b(eVar);
                e(c, b2);
                this.o = b2;
                this.q = i;
                return;
            }
            this.n = new ArrayList<>();
            if (com.tencent.liteav.c.k.a().d() == 1) {
                int c2 = c(i, eVar);
                eVar = b(eVar);
                i2 = c2;
            } else {
                i2 = i;
            }
            this.l.c(eVar);
            this.k.c(eVar);
            this.j.c(eVar);
            e();
            g();
            f();
            if (!this.p) {
                e(eVar);
                d(eVar);
                c(eVar);
            }
            a(eVar);
            this.c.a(0);
            this.c.a(this.n);
            this.c.b(eVar.s());
            int d = d(this.c.a(i2, eVar.m(), eVar.n(), 0, 0, 0), eVar);
            l lVar = this.e;
            if (lVar != null) {
                d = lVar.b(d, eVar);
            }
            int b3 = b(d, eVar);
            l lVar2 = this.e;
            if (lVar2 != null) {
                lVar2.a(b3, eVar);
            }
            f(b3, eVar);
            this.o = eVar;
            this.q = i;
        }
    }

    private void a(e eVar) {
        List<a.j> h;
        if (!(!this.m.b() || (h = this.m.h()) == null || h.size() == 0)) {
            long a2 = com.tencent.liteav.j.e.a(eVar) / 1000;
            for (a.j jVar : h) {
                long j = jVar.c;
                if (a2 <= j) {
                    return;
                }
                if (a2 > j && a2 <= jVar.d) {
                    this.n.add(a(jVar.f1219a, jVar.f1220b));
                }
            }
        }
    }

    private e b(e eVar) {
        int h = (360 - eVar.h()) - j.a().e();
        if (h == 90 || h == 270) {
            int n = eVar.n();
            eVar.k(eVar.m());
            eVar.j(n);
            eVar.e(0);
        }
        return eVar;
    }

    private int b(int i, e eVar) {
        if (this.h == null || eVar.m() == 0 || eVar.n() == 0) {
            return i;
        }
        this.h.a(i.a().s);
        this.h.b(eVar.m(), eVar.n());
        l lVar = this.h;
        g gVar = this.f;
        lVar.a(gVar.f1001a, gVar.f1002b);
        return this.h.d(i);
    }

    private int c(int i, e eVar) {
        if (this.r == null || eVar.m() == 0 || eVar.n() == 0) {
            return i;
        }
        this.r.a(i.a().s);
        int h = (360 - eVar.h()) - j.a().e();
        this.r.b(h);
        this.r.b(eVar.m(), eVar.n());
        if (h == 90 || h == 270) {
            this.r.a(eVar.n(), eVar.m());
        } else {
            this.r.a(eVar.m(), eVar.n());
        }
        return this.r.d(i);
    }

    private int d(int i, e eVar) {
        e eVar2 = this.i;
        if (eVar2 == null) {
            return i;
        }
        eVar2.a(eVar);
        return this.i.a(eVar, i);
    }

    private void c(e eVar) {
        Bitmap decodeFile;
        List<com.tencent.liteav.d.a> b2 = this.l.b();
        if (b2 == null || b2.size() == 0) {
            this.l.a(this.f);
            this.l.a(eVar);
            b2 = this.l.b();
        }
        for (com.tencent.liteav.d.a aVar : b2) {
            long e = eVar.e() / 1000;
            if (e > aVar.c && e <= aVar.d && (decodeFile = BitmapFactory.decodeFile(aVar.f991a)) != null) {
                float f = aVar.e;
                if (f == 0.0f) {
                    this.n.add(a(decodeFile, aVar.f992b));
                } else {
                    this.n.add(a(com.tencent.liteav.j.a.a(f, decodeFile), aVar.f992b));
                }
            }
        }
    }

    private void d(e eVar) {
        List<a.e> b2 = this.k.b();
        if (b2 == null || b2.size() == 0) {
            this.k.a(this.f);
            this.k.a(eVar);
            b2 = this.k.b();
        }
        for (a.e eVar2 : b2) {
            long e = eVar.e() / 1000;
            if (e >= eVar2.c && e <= eVar2.d) {
                this.n.add(a(eVar2.f1209a, eVar2.f1210b));
            }
        }
    }

    private void e(e eVar) {
        List<a.j> b2 = this.j.b();
        if (b2 == null || b2.size() == 0) {
            this.j.a(this.f);
            this.j.a(eVar);
            b2 = this.j.b();
        }
        for (a.j jVar : b2) {
            long e = eVar.e() / 1000;
            if (e >= jVar.c && e <= jVar.d) {
                this.n.add(a(jVar.f1219a, jVar.f1220b));
            }
        }
    }

    private void e(int i, e eVar) {
        if (this.d != null) {
            h a2 = h.a();
            if (!a2.e()) {
                if (eVar.p()) {
                    do {
                        int h = a2.h();
                        e eVar2 = this.o;
                        if (eVar2 != null) {
                            long e = eVar2.e();
                            g d = a2.d();
                            i iVar = this.g;
                            if (iVar != null) {
                                iVar.b(this.o.m(), this.o.n());
                                this.g.a(d.f1001a, d.f1002b);
                                Bitmap a3 = com.tencent.liteav.j.d.a(this.g.b(i), d.f1001a, d.f1002b);
                                s sVar = this.d;
                                if (sVar != null) {
                                    sVar.a(h, e, a3);
                                }
                            }
                        }
                    } while (!a2.e());
                    return;
                }
                int h2 = a2.h();
                long g = a2.g();
                g d2 = a2.d();
                i iVar2 = this.g;
                if (iVar2 != null) {
                    iVar2.b(eVar.m(), eVar.n());
                    this.g.a(d2.f1001a, d2.f1002b);
                    this.d.a(h2, g, com.tencent.liteav.j.d.a(this.g.b(i), d2.f1001a, d2.f1002b));
                }
            }
        }
    }

    private void f(int i, e eVar) {
        if (this.d != null) {
            h a2 = h.a();
            if (!a2.e()) {
                if (eVar.p()) {
                    do {
                        int h = a2.h();
                        a2.g();
                        e eVar2 = this.o;
                        if (eVar2 != null) {
                            long e = eVar2.e();
                            g d = a2.d();
                            i iVar = this.g;
                            if (iVar != null) {
                                iVar.b(this.o.m(), this.o.n());
                                this.g.a(d.f1001a, d.f1002b);
                                Bitmap a3 = com.tencent.liteav.j.d.a(this.g.b(i), d.f1001a, d.f1002b);
                                s sVar = this.d;
                                if (sVar != null) {
                                    sVar.a(h, e, a3);
                                }
                            }
                        }
                    } while (!a2.e());
                    return;
                }
                long e2 = eVar.e();
                if (i.a().r || a2.k() || e2 >= a2.f()) {
                    int h2 = a2.h();
                    long g = a2.g();
                    g d2 = a2.d();
                    i iVar2 = this.g;
                    if (iVar2 != null) {
                        iVar2.b(eVar.m(), eVar.n());
                        this.g.a(d2.f1001a, d2.f1002b);
                        this.d.a(h2, g, com.tencent.liteav.j.d.a(this.g.b(i), d2.f1001a, d2.f1002b));
                    }
                }
            }
        }
    }

    private void e() {
        c c = this.f1111b.c();
        if (c != null && c.a()) {
            this.c.c(c.f995a);
            this.c.d(c.f996b);
        }
    }

    private void f() {
        com.tencent.liteav.d.d d = this.f1111b.d();
        if (d != null) {
            float d2 = d.d();
            Bitmap e = d.e();
            Bitmap f = d.f();
            this.c.a(d2, e, d.b(), f, d.c());
        }
    }

    private void g() {
        com.tencent.liteav.d.j b2 = this.f1111b.b();
        if (b2 != null) {
            this.n.add(a(b2.c(), b2.d()));
        }
    }

    private d.C0077d a(Bitmap bitmap, a.g gVar) {
        d.C0077d dVar = new d.C0077d();
        dVar.f935a = bitmap;
        dVar.f936b = gVar.f1213a;
        dVar.c = gVar.f1214b;
        dVar.d = gVar.c;
        return dVar;
    }

    public void b(boolean z) {
        this.s = z;
    }
}
