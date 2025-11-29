package com.tencent.liteav.g;

import android.content.Context;
import com.tencent.liteav.beauty.d;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.f.l;

/* compiled from: VideoJoinPreprocessChain.java */
/* loaded from: classes3.dex */
public class q {

    /* renamed from: a  reason: collision with root package name */
    private Context f1177a;

    /* renamed from: b  reason: collision with root package name */
    private d f1178b;
    private l c;
    private l d;
    private com.tencent.liteav.e.l e;
    private g f;

    public q(Context context) {
        this.f1177a = context;
    }

    public void a() {
        this.f1178b = new d(this.f1177a, true);
    }

    public void b() {
        this.c = new l(false);
        this.c.a();
        this.d = new l(true);
        this.d.a();
    }

    public void c() {
        l lVar = this.c;
        if (lVar != null) {
            lVar.b();
            this.c = null;
        }
        l lVar2 = this.d;
        if (lVar2 != null) {
            lVar2.b();
            this.d = null;
        }
    }

    public void d() {
        d dVar = this.f1178b;
        if (dVar != null) {
            dVar.a();
            this.f1178b = null;
        }
    }

    public void a(com.tencent.liteav.e.l lVar) {
        this.e = lVar;
    }

    public void a(g gVar) {
        this.f = gVar;
    }

    public void a(float[] fArr) {
        d dVar = this.f1178b;
        if (dVar != null) {
            dVar.a(fArr);
        }
    }

    public void a(int i, e eVar) {
        if (this.f1178b != null && eVar != null) {
            int c = c(i, eVar);
            e a2 = a(eVar);
            this.f1178b.a(0);
            int a3 = this.f1178b.a(c, a2.m(), a2.n(), 0, 0, 0);
            com.tencent.liteav.e.l lVar = this.e;
            if (lVar != null) {
                a3 = lVar.b(a3, a2);
            }
            int b2 = b(a3, a2);
            com.tencent.liteav.e.l lVar2 = this.e;
            if (lVar2 != null) {
                lVar2.a(b2, a2);
            }
        }
    }

    private e a(e eVar) {
        int h = 360 - eVar.h();
        if (h == 90 || h == 270) {
            int n = eVar.n();
            eVar.k(eVar.m());
            eVar.j(n);
        }
        return eVar;
    }

    private int b(int i, e eVar) {
        if (this.c == null || eVar.m() == 0 || eVar.n() == 0) {
            return i;
        }
        this.c.a(s.r().t);
        this.c.b(eVar.m(), eVar.n());
        l lVar = this.c;
        g gVar = this.f;
        lVar.a(gVar.f1001a, gVar.f1002b);
        return this.c.d(i);
    }

    private int c(int i, e eVar) {
        if (this.d == null || eVar.m() == 0 || eVar.n() == 0) {
            return i;
        }
        this.d.a(s.r().t);
        int h = 360 - eVar.h();
        this.d.b(h);
        this.d.b(eVar.m(), eVar.n());
        if (h == 90 || h == 270) {
            this.d.a(eVar.n(), eVar.m());
        } else {
            this.d.a(eVar.m(), eVar.n());
        }
        return this.d.d(i);
    }
}
