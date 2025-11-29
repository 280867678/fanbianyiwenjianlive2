package master.flame.danmaku.danmaku.model.android;

import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.C19897g;
import master.flame.danmaku.danmaku.model.C19898h;
import master.flame.danmaku.danmaku.model.C19899i;
import master.flame.danmaku.danmaku.model.C19912p;
import master.flame.danmaku.danmaku.model.C19913q;
import master.flame.danmaku.danmaku.model.C19914r;

/* renamed from: master.flame.danmaku.danmaku.model.android.d */
/* loaded from: classes.dex */
public class C19883d {

    /* renamed from: a */
    public static final float f60805a = 539.0f;

    /* renamed from: b */
    public static final float f60806b = 682.0f;

    /* renamed from: c */
    public static final float f60807c = 385.0f;

    /* renamed from: d */
    public static final float f60808d = 438.0f;

    /* renamed from: e */
    public static final long f60809e = 3800;

    /* renamed from: f */
    public static final int f60810f = 25;

    /* renamed from: g */
    public static final long f60811g = 4000;

    /* renamed from: h */
    public static final long f60812h = 9000;

    /* renamed from: m */
    public C19897g f60817m;

    /* renamed from: n */
    public C19897g f60818n;

    /* renamed from: o */
    public C19897g f60819o;

    /* renamed from: p */
    public AbstractC19910n f60820p;

    /* renamed from: s */
    private DanmakuContext f60823s;

    /* renamed from: i */
    public int f60813i = 0;

    /* renamed from: j */
    public int f60814j = 0;

    /* renamed from: q */
    private C19914r.C19917c f60821q = null;

    /* renamed from: r */
    private float f60822r = 1.0f;

    /* renamed from: k */
    public long f60815k = f60809e;

    /* renamed from: l */
    public long f60816l = f60811g;

    /* renamed from: a */
    public static C19883d m8981a() {
        return new C19883d();
    }

    protected C19883d() {
    }

    /* renamed from: b */
    public void m8967b() {
        this.f60820p = null;
        this.f60814j = 0;
        this.f60813i = 0;
        this.f60817m = null;
        this.f60818n = null;
        this.f60819o = null;
        this.f60816l = f60811g;
    }

    /* renamed from: a */
    public void m8972a(DanmakuContext danmakuContext) {
        this.f60823s = danmakuContext;
        this.f60820p = danmakuContext.m9050c();
        m8974a(1, danmakuContext);
    }

    /* renamed from: a */
    public AbstractC19894d m8978a(int i) {
        return m8974a(i, this.f60823s);
    }

    /* renamed from: a */
    public AbstractC19894d m8974a(int i, DanmakuContext danmakuContext) {
        if (danmakuContext == null) {
            return null;
        }
        this.f60823s = danmakuContext;
        this.f60820p = danmakuContext.m9050c();
        return m8975a(i, this.f60820p.mo8846e(), this.f60820p.mo8845f(), this.f60822r, danmakuContext.f60732l);
    }

    /* renamed from: a */
    public AbstractC19894d m8973a(int i, AbstractC19910n nVar, float f, float f2) {
        if (nVar == null) {
            return null;
        }
        this.f60820p = nVar;
        return m8975a(i, nVar.mo8846e(), nVar.mo8845f(), f, f2);
    }

    /* renamed from: a */
    public AbstractC19894d m8975a(int i, int i2, int i3, float f, float f2) {
        return m8977a(i, i2, i3, f, f2);
    }

    /* renamed from: a */
    public AbstractC19894d m8977a(int i, float f, float f2, float f3, float f4) {
        float f5;
        int i2 = this.f60813i;
        int i3 = this.f60814j;
        boolean a = m8979a(f, f2, f3);
        C19897g gVar = this.f60817m;
        if (gVar == null) {
            this.f60817m = new C19897g(this.f60815k);
            this.f60817m.m8894a(f4);
        } else if (a) {
            gVar.m8893a(this.f60815k);
        }
        if (this.f60818n == null) {
            this.f60818n = new C19897g(f60809e);
        }
        float f6 = 1.0f;
        if (!a || f <= 0.0f) {
            f5 = 1.0f;
        } else {
            m8965c();
            if (i2 <= 0 || i3 <= 0) {
                f5 = 1.0f;
            } else {
                f6 = f / i2;
                f5 = f2 / i3;
            }
            int i4 = (int) f;
            int i5 = (int) f2;
            m8976a(i4, i5, f6, f5);
            if (f2 > 0.0f) {
                m8966b(i4, i5, f6, f5);
            }
        }
        if (i == 1) {
            return new C19913q(this.f60817m);
        }
        if (i == 4) {
            return new C19898h(this.f60818n);
        }
        if (i == 5) {
            return new C19899i(this.f60818n);
        }
        if (i == 6) {
            return new C19912p(this.f60817m);
        }
        if (i != 7) {
            return null;
        }
        C19914r rVar = new C19914r();
        m8976a((int) f, (int) f2, f6, f5);
        rVar.m8818a(this.f60821q);
        return rVar;
    }

    /* renamed from: a */
    private void m8976a(int i, int i2, float f, float f2) {
        if (this.f60821q == null) {
            this.f60821q = new C19914r.C19917c(i, i2, f, f2);
        }
        this.f60821q.m8806a(i, i2, f, f2);
    }

    /* renamed from: a */
    public boolean m8979a(float f, float f2, float f3) {
        int i = (int) f;
        if (this.f60813i == i && this.f60814j == ((int) f2) && this.f60822r == f3) {
            return false;
        }
        this.f60815k = ((f * f3) / 682.0f) * 3800.0f;
        this.f60815k = Math.min((long) f60812h, this.f60815k);
        this.f60815k = Math.max((long) f60811g, this.f60815k);
        this.f60813i = i;
        this.f60814j = (int) f2;
        this.f60822r = f3;
        return true;
    }

    /* renamed from: b */
    private synchronized void m8966b(int i, int i2, float f, float f2) {
        if (this.f60821q != null) {
            this.f60821q.m8806a(i, i2, f, f2);
        }
    }

    /* renamed from: c */
    public void m8965c() {
        C19897g gVar = this.f60817m;
        long j = 0;
        long j2 = gVar == null ? 0L : gVar.f60902a;
        C19897g gVar2 = this.f60818n;
        long j3 = gVar2 == null ? 0L : gVar2.f60902a;
        C19897g gVar3 = this.f60819o;
        if (gVar3 != null) {
            j = gVar3.f60902a;
        }
        this.f60816l = Math.max(j2, j3);
        this.f60816l = Math.max(this.f60816l, j);
        this.f60816l = Math.max((long) f60809e, this.f60816l);
        this.f60816l = Math.max(this.f60815k, this.f60816l);
    }

    /* renamed from: a */
    public void m8980a(float f) {
        C19897g gVar = this.f60817m;
        if (gVar != null && this.f60818n != null) {
            gVar.m8894a(f);
            m8965c();
        }
    }

    /* renamed from: a */
    public void m8970a(AbstractC19894d dVar, float f, float f2, float f3, float f4, long j, long j2, float f5, float f6) {
        if (dVar.mo8812o() == 7) {
            ((C19914r) dVar).m8824a(f * f5, f2 * f6, f3 * f5, f4 * f6, j, j2);
            m8971a(dVar);
        }
    }

    /* renamed from: a */
    public static void m8968a(AbstractC19894d dVar, float[][] fArr, float f, float f2) {
        if (dVar.mo8812o() == 7 && fArr.length != 0 && fArr[0].length == 2) {
            for (int i = 0; i < fArr.length; i++) {
                float[] fArr2 = fArr[i];
                fArr2[0] = fArr2[0] * f;
                float[] fArr3 = fArr[i];
                fArr3[1] = fArr3[1] * f2;
            }
            ((C19914r) dVar).m8817a(fArr);
        }
    }

    /* renamed from: a */
    public void m8969a(AbstractC19894d dVar, int i, int i2, long j) {
        if (dVar.mo8812o() == 7) {
            ((C19914r) dVar).m8823a(i, i2, j);
            m8971a(dVar);
        }
    }

    /* renamed from: a */
    private void m8971a(AbstractC19894d dVar) {
        if (this.f60819o == null || (dVar.f60863B != null && dVar.f60863B.f60902a > this.f60819o.f60902a)) {
            this.f60819o = dVar.f60863B;
            m8965c();
        }
    }
}
