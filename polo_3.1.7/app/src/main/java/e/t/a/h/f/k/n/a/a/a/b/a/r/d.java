package e.t.a.h.f.k.n.a.a.a.b.a.r;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import e.t.a.h.f.k.n.a.a.a.b.a.g;
import e.t.a.h.f.k.n.a.a.a.b.a.h;
import e.t.a.h.f.k.n.a.a.a.b.a.i;
import e.t.a.h.f.k.n.a.a.a.b.a.m;
import e.t.a.h.f.k.n.a.a.a.b.a.o;
import e.t.a.h.f.k.n.a.a.a.b.a.p;
import e.t.a.h.f.k.n.a.a.a.b.a.q;

/* compiled from: DanmakuFactory.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public int f13414a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f13415b = 0;

    /* renamed from: c  reason: collision with root package name */
    public q.c f13416c = null;

    /* renamed from: d  reason: collision with root package name */
    public float f13417d = 1.0f;

    /* renamed from: e  reason: collision with root package name */
    public long f13418e = 3800;

    /* renamed from: f  reason: collision with root package name */
    public long f13419f = 4000;

    /* renamed from: g  reason: collision with root package name */
    public g f13420g;

    /* renamed from: h  reason: collision with root package name */
    public g f13421h;

    /* renamed from: i  reason: collision with root package name */
    public g f13422i;
    public m j;
    public DanmakuContext k;

    public static d c() {
        return new d();
    }

    public void a() {
        this.j = null;
        this.f13415b = 0;
        this.f13414a = 0;
        this.f13420g = null;
        this.f13421h = null;
        this.f13422i = null;
        this.f13419f = 4000L;
    }

    public final synchronized void b(int i2, int i3, float f2, float f3) {
        if (this.f13416c != null) {
            this.f13416c.a(i2, i3, f2, f3);
        }
    }

    public void b() {
        g gVar = this.f13420g;
        long j = 0;
        long j2 = gVar == null ? 0L : gVar.f13364d;
        g gVar2 = this.f13421h;
        long j3 = gVar2 == null ? 0L : gVar2.f13364d;
        g gVar3 = this.f13422i;
        if (gVar3 != null) {
            j = gVar3.f13364d;
        }
        this.f13419f = Math.max(j2, j3);
        this.f13419f = Math.max(this.f13419f, j);
        this.f13419f = Math.max(3800L, this.f13419f);
        this.f13419f = Math.max(this.f13418e, this.f13419f);
    }

    public void a(DanmakuContext danmakuContext) {
        this.k = danmakuContext;
        this.j = danmakuContext.a();
        a(1, danmakuContext);
    }

    public e.t.a.h.f.k.n.a.a.a.b.a.d a(int i2) {
        return a(i2, this.k);
    }

    public e.t.a.h.f.k.n.a.a.a.b.a.d a(int i2, DanmakuContext danmakuContext) {
        if (danmakuContext == null) {
            return null;
        }
        this.k = danmakuContext;
        this.j = danmakuContext.a();
        return a(i2, this.j.getWidth(), this.j.getHeight(), this.f13417d, danmakuContext.f5085d);
    }

    public e.t.a.h.f.k.n.a.a.a.b.a.d a(int i2, int i3, int i4, float f2, float f3) {
        return a(i2, i3, i4, f2, f3);
    }

    public e.t.a.h.f.k.n.a.a.a.b.a.d a(int i2, float f2, float f3, float f4, float f5) {
        float f6;
        int i3 = this.f13414a;
        int i4 = this.f13415b;
        boolean a2 = a(f2, f3, f4);
        g gVar = this.f13420g;
        if (gVar == null) {
            this.f13420g = new g(this.f13418e);
            this.f13420g.a(f5);
        } else if (a2) {
            gVar.a(this.f13418e);
        }
        if (this.f13421h == null) {
            this.f13421h = new g(3800L);
        }
        float f7 = 1.0f;
        if (!a2 || f2 <= 0.0f) {
            f6 = 1.0f;
        } else {
            b();
            if (i3 <= 0 || i4 <= 0) {
                f6 = 1.0f;
            } else {
                f7 = f2 / i3;
                f6 = f3 / i4;
            }
            int i5 = (int) f2;
            int i6 = (int) f3;
            a(i5, i6, f7, f6);
            if (f3 > 0.0f) {
                b(i5, i6, f7, f6);
            }
        }
        if (i2 == 1) {
            return new p(this.f13420g);
        }
        if (i2 == 4) {
            return new h(this.f13421h);
        }
        if (i2 == 5) {
            return new i(this.f13421h);
        }
        if (i2 == 6) {
            return new o(this.f13420g);
        }
        if (i2 != 7) {
            return null;
        }
        q qVar = new q();
        a((int) f2, (int) f3, f7, f6);
        qVar.a(this.f13416c);
        return qVar;
    }

    public final void a(int i2, int i3, float f2, float f3) {
        if (this.f13416c == null) {
            this.f13416c = new q.c(i2, i3, f2, f3);
        }
        this.f13416c.a(i2, i3, f2, f3);
    }

    public boolean a(float f2, float f3, float f4) {
        int i2 = (int) f2;
        if (this.f13414a == i2 && this.f13415b == ((int) f3) && this.f13417d == f4) {
            return false;
        }
        this.f13418e = ((f2 * f4) / 682.0f) * 3800.0f;
        this.f13418e = Math.min(9000L, this.f13418e);
        this.f13418e = Math.max(4000L, this.f13418e);
        this.f13414a = i2;
        this.f13415b = (int) f3;
        this.f13417d = f4;
        return true;
    }

    public void a(float f2) {
        g gVar = this.f13420g;
        if (gVar != null && this.f13421h != null) {
            gVar.a(f2);
            b();
        }
    }

    public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, float f2, float f3, float f4, float f5, long j, long j2, float f6, float f7) {
        if (dVar.k() == 7) {
            ((q) dVar).a(f2 * f6, f3 * f7, f4 * f6, f5 * f7, j, j2);
            a(dVar);
        }
    }

    public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar, int i2, int i3, long j) {
        if (dVar.k() == 7) {
            ((q) dVar).a(i2, i3, j);
            a(dVar);
        }
    }

    public final void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
        g gVar;
        g gVar2 = this.f13422i;
        if (gVar2 == null || ((gVar = dVar.q) != null && gVar.f13364d > gVar2.f13364d)) {
            this.f13422i = dVar.q;
            b();
        }
    }
}
