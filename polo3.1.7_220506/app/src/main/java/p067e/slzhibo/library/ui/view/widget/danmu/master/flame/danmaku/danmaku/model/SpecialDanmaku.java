package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model;

import java.lang.reflect.Array;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.q */
/* loaded from: classes2.dex */
public class SpecialDanmaku extends BaseDanmaku {

    /* renamed from: K */
    public float f19371K;

    /* renamed from: L */
    public float f19372L;

    /* renamed from: M */
    public float f19373M;

    /* renamed from: N */
    public float f19374N;

    /* renamed from: O */
    public float f19375O;

    /* renamed from: P */
    public float f19376P;

    /* renamed from: Q */
    public long f19377Q;

    /* renamed from: R */
    public long f19378R;

    /* renamed from: S */
    public C5866c f19379S;

    /* renamed from: T */
    public int f19380T;

    /* renamed from: X */
    public int f19384X;

    /* renamed from: Y */
    public int f19385Y;

    /* renamed from: Z */
    public int f19386Z;

    /* renamed from: a0 */
    public long f19387a0;

    /* renamed from: b0 */
    public float f19388b0;

    /* renamed from: d0 */
    public C5864a[] f19390d0;

    /* renamed from: U */
    public int f19381U = 0;

    /* renamed from: V */
    public int f19382V = 0;

    /* renamed from: W */
    public boolean f19383W = false;

    /* renamed from: c0 */
    public float[] f19389c0 = new float[4];

    /* compiled from: SpecialDanmaku.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.q$b */
    /* loaded from: classes2.dex */
    public class C5865b {

        /* renamed from: a */
        public float f19398a;

        /* renamed from: b */
        public float f19399b;

        public C5865b(SpecialDanmaku qVar, float f, float f2) {
            this.f19398a = f;
            this.f19399b = f2;
        }

        /* renamed from: a */
        public float m2415a(C5865b bVar) {
            float abs = Math.abs(this.f19398a - bVar.f19398a);
            float abs2 = Math.abs(this.f19399b - bVar.f19399b);
            return (float) Math.sqrt((abs * abs) + (abs2 * abs2));
        }
    }

    /* renamed from: a */
    public static final float m2430a(long j, long j2) {
        float f = ((float) j) / ((float) j2);
        return (-1.0f) * f * (f - 2.0f);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: a */
    public void mo2427a(IDisplayer mVar, boolean z) {
        super.mo2427a(mVar, z);
        if (this.f19381U == 0 || this.f19382V == 0) {
            this.f19381U = mVar.getWidth();
            this.f19382V = mVar.getHeight();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: c */
    public float mo2424c() {
        return this.f19389c0[3];
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: f */
    public float mo2423f() {
        return this.f19389c0[0];
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: g */
    public float mo2422g() {
        return this.f19389c0[2];
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: j */
    public float mo2421j() {
        return this.f19389c0[1];
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: k */
    public int mo2420k() {
        return 7;
    }

    /* compiled from: SpecialDanmaku.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.q$a */
    /* loaded from: classes2.dex */
    public class C5864a {

        /* renamed from: a */
        public C5865b f19391a;

        /* renamed from: b */
        public C5865b f19392b;

        /* renamed from: c */
        public long f19393c;

        /* renamed from: d */
        public long f19394d;

        /* renamed from: e */
        public long f19395e;

        /* renamed from: f */
        public float f19396f;

        /* renamed from: g */
        public float f19397g;

        public C5864a(SpecialDanmaku qVar) {
        }

        /* renamed from: a */
        public void m2418a(C5865b bVar, C5865b bVar2) {
            this.f19391a = bVar;
            this.f19392b = bVar2;
            this.f19396f = bVar2.f19398a - bVar.f19398a;
            this.f19397g = bVar2.f19399b - bVar.f19399b;
        }

        /* renamed from: b */
        public float m2417b() {
            return this.f19392b.m2415a(this.f19391a);
        }

        /* renamed from: c */
        public float[] m2416c() {
            C5865b bVar = this.f19392b;
            return new float[]{bVar.f19398a, bVar.f19399b};
        }

        /* renamed from: a */
        public float[] m2419a() {
            C5865b bVar = this.f19391a;
            return new float[]{bVar.f19398a, bVar.f19399b};
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: a */
    public void mo2429a(IDisplayer mVar, float f, float f2) {
        mo2428a(mVar, this.f19315D.f19348a);
    }

    /* compiled from: SpecialDanmaku.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.q$c */
    /* loaded from: classes2.dex */
    public static class C5866c {

        /* renamed from: a */
        public int f19400a = 0;

        /* renamed from: b */
        public float f19401b;

        /* renamed from: c */
        public float f19402c;

        /* renamed from: d */
        public int f19403d;

        /* renamed from: e */
        public int f19404e;

        public C5866c(int i, int i2, float f, float f2) {
            m2414a(i, i2, f, f2);
        }

        /* renamed from: a */
        public void m2414a(int i, int i2, float f, float f2) {
            if (!(Float.compare(this.f19401b, f) == 0 && Float.compare(this.f19402c, f2) == 0)) {
                this.f19400a++;
            }
            this.f19403d = i;
            this.f19404e = i2;
            this.f19401b = f;
            this.f19402c = f2;
        }

        /* renamed from: a */
        public boolean m2413a(int i, int i2, int i3) {
            return (this.f19400a == i || (this.f19403d == i2 && this.f19404e == i3)) ? false : true;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku
    /* renamed from: a */
    public float[] mo2428a(IDisplayer mVar, long j) {
        C5864a aVar;
        int i;
        if (!m2456o()) {
            return null;
        }
        if (this.f19379S.m2413a(this.f19380T, this.f19381U, this.f19382V)) {
            C5866c cVar = this.f19379S;
            float f = cVar.f19401b;
            float f2 = cVar.f19402c;
            m2432a(this.f19371K * f, this.f19372L * f2, this.f19373M * f, this.f19374N * f2, this.f19377Q, this.f19378R);
            C5864a[] aVarArr = this.f19390d0;
            if (aVarArr != null && aVarArr.length > 0) {
                int length = aVarArr.length;
                float[][] fArr = (float[][]) Array.newInstance(float.class, length + 1, 2);
                int i2 = 0;
                while (i2 < length) {
                    fArr[i2] = this.f19390d0[i2].m2419a();
                    int i3 = i2 + 1;
                    fArr[i3] = this.f19390d0[i2].m2416c();
                    i2 = i3;
                }
                for (int i4 = 0; i4 < fArr.length; i4++) {
                    float[] fArr2 = fArr[i4];
                    fArr2[0] = fArr2[0] * f;
                    float[] fArr3 = fArr[i4];
                    fArr3[1] = fArr3[1] * f2;
                }
                m2425a(fArr);
            }
            C5866c cVar2 = this.f19379S;
            this.f19380T = cVar2.f19400a;
            this.f19381U = cVar2.f19403d;
            this.f19382V = cVar2.f19404e;
        }
        long a = j - m2474a();
        long j2 = this.f19387a0;
        if (j2 > 0 && (i = this.f19386Z) != 0) {
            if (a >= j2) {
                this.f19316E = this.f19385Y;
            } else {
                this.f19316E = this.f19384X + ((int) (i * (((float) a) / ((float) j2))));
            }
        }
        float f3 = this.f19371K;
        float f4 = this.f19372L;
        long j3 = a - this.f19378R;
        long j4 = this.f19377Q;
        if (j4 > 0 && j3 >= 0 && j3 <= j4) {
            C5864a[] aVarArr2 = this.f19390d0;
            if (aVarArr2 != null) {
                int length2 = aVarArr2.length;
                f4 = f4;
                f3 = f3;
                int i5 = 0;
                while (true) {
                    if (i5 >= length2) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArr2[i5];
                    if (j3 >= aVar.f19394d && j3 < aVar.f19395e) {
                        break;
                    }
                    C5865b bVar = aVar.f19392b;
                    f3 = bVar.f19398a;
                    f4 = bVar.f19399b;
                    i5++;
                }
                if (aVar != null) {
                    float f5 = aVar.f19396f;
                    float f6 = aVar.f19397g;
                    float f7 = ((float) (a - aVar.f19394d)) / ((float) aVar.f19393c);
                    C5865b bVar2 = aVar.f19391a;
                    float f8 = bVar2.f19398a;
                    float f9 = bVar2.f19399b;
                    if (f5 != 0.0f) {
                        f3 = f8 + (f5 * f7);
                    }
                    if (f6 != 0.0f) {
                        f4 = f9 + (f6 * f7);
                    }
                }
            } else {
                float a2 = this.f19383W ? m2430a(j3, j4) : ((float) j3) / ((float) j4);
                float f10 = this.f19375O;
                if (f10 != 0.0f) {
                    f3 = this.f19371K + (f10 * a2);
                }
                float f11 = this.f19376P;
                if (f11 != 0.0f) {
                    f4 = this.f19372L + (f11 * a2);
                }
            }
        } else if (j3 > this.f19377Q) {
            f3 = this.f19373M;
            f4 = this.f19374N;
        }
        float[] fArr4 = this.f19389c0;
        fArr4[0] = f3;
        fArr4[1] = f4;
        fArr4[2] = f3 + this.f19336o;
        fArr4[3] = f4 + this.f19337p;
        m2469a(!m2454q());
        return this.f19389c0;
    }

    /* renamed from: a */
    public void m2432a(float f, float f2, float f3, float f4, long j, long j2) {
        this.f19371K = f;
        this.f19372L = f2;
        this.f19373M = f3;
        this.f19374N = f4;
        this.f19375O = f3 - f;
        this.f19376P = f4 - f2;
        this.f19377Q = j;
        this.f19378R = j2;
    }

    /* renamed from: a */
    public void m2431a(int i, int i2, long j) {
        this.f19384X = i;
        this.f19385Y = i2;
        this.f19386Z = i2 - i;
        this.f19387a0 = j;
        if (i != AlphaValue.f19310a) {
            this.f19316E = i;
        }
    }

    /* renamed from: a */
    public void m2425a(float[][] fArr) {
        C5864a[] aVarArr;
        if (fArr != null) {
            int length = fArr.length;
            int i = 0;
            this.f19371K = fArr[0][0];
            this.f19372L = fArr[0][1];
            int i2 = length - 1;
            this.f19373M = fArr[i2][0];
            this.f19374N = fArr[i2][1];
            if (fArr.length > 1) {
                this.f19390d0 = new C5864a[fArr.length - 1];
                int i3 = 0;
                while (true) {
                    aVarArr = this.f19390d0;
                    if (i3 >= aVarArr.length) {
                        break;
                    }
                    aVarArr[i3] = new C5864a(this);
                    i3++;
                    this.f19390d0[i3].m2418a(new C5865b(this, fArr[i3][0], fArr[i3][1]), new C5865b(this, fArr[i3][0], fArr[i3][1]));
                }
                float f = 0.0f;
                for (C5864a aVar : aVarArr) {
                    f += aVar.m2417b();
                }
                C5864a aVar2 = null;
                C5864a[] aVarArr2 = this.f19390d0;
                int length2 = aVarArr2.length;
                while (i < length2) {
                    C5864a aVar3 = aVarArr2[i];
                    aVar3.f19393c = (aVar3.m2417b() / f) * ((float) this.f19377Q);
                    aVar3.f19394d = aVar2 == null ? 0L : aVar2.f19395e;
                    aVar3.f19395e = aVar3.f19394d + aVar3.f19393c;
                    i++;
                    aVar2 = aVar3;
                }
            }
        }
    }

    /* renamed from: a */
    public void m2426a(C5866c cVar) {
        this.f19379S = cVar;
        this.f19380T = cVar.f19400a;
    }
}
