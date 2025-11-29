package master.flame.danmaku.danmaku.model;

import java.lang.reflect.Array;

/* renamed from: master.flame.danmaku.danmaku.model.r */
/* loaded from: classes.dex */
public class C19914r extends AbstractC19894d {

    /* renamed from: U */
    public float f60939U;

    /* renamed from: V */
    public float f60940V;

    /* renamed from: W */
    public float f60941W;

    /* renamed from: X */
    public float f60942X;

    /* renamed from: Y */
    public float f60943Y;

    /* renamed from: Z */
    public float f60944Z;

    /* renamed from: aa */
    public long f60945aa;

    /* renamed from: ab */
    public long f60946ab;

    /* renamed from: ad */
    public int f60948ad;

    /* renamed from: ae */
    public int f60949ae;

    /* renamed from: af */
    public int f60950af;

    /* renamed from: ag */
    public long f60951ag;

    /* renamed from: ah */
    public float f60952ah;

    /* renamed from: ai */
    public float f60953ai;

    /* renamed from: aj */
    public float f60954aj;

    /* renamed from: ak */
    public float f60955ak;

    /* renamed from: al */
    public C19915a[] f60956al;

    /* renamed from: am */
    private C19917c f60957am;

    /* renamed from: an */
    private int f60958an;

    /* renamed from: ao */
    private int f60959ao = 0;

    /* renamed from: ap */
    private int f60960ap = 0;

    /* renamed from: ac */
    public boolean f60947ac = false;

    /* renamed from: aq */
    private float[] f60961aq = new float[4];

    /* renamed from: a */
    private static final float m8822a(long j, long j2) {
        float f = ((float) j) / ((float) j2);
        return (-1.0f) * f * (f - 2.0f);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: o */
    public int mo8812o() {
        return 7;
    }

    /* renamed from: master.flame.danmaku.danmaku.model.r$c */
    /* loaded from: classes.dex */
    public static class C19917c {

        /* renamed from: a */
        int f60973a = 0;

        /* renamed from: b */
        float f60974b;

        /* renamed from: c */
        float f60975c;

        /* renamed from: d */
        int f60976d;

        /* renamed from: e */
        int f60977e;

        public C19917c(int i, int i2, float f, float f2) {
            m8806a(i, i2, f, f2);
        }

        /* renamed from: a */
        public void m8806a(int i, int i2, float f, float f2) {
            if (!(Float.compare(this.f60974b, f) == 0 && Float.compare(this.f60975c, f2) == 0)) {
                this.f60973a++;
            }
            this.f60976d = i;
            this.f60977e = i2;
            this.f60974b = f;
            this.f60975c = f2;
        }

        /* renamed from: a */
        public boolean m8805a(int i, int i2, int i3) {
            return (this.f60973a == i || (this.f60976d == i2 && this.f60977e == i3)) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: master.flame.danmaku.danmaku.model.r$b */
    /* loaded from: classes.dex */
    public class C19916b {

        /* renamed from: a */
        float f60970a;

        /* renamed from: b */
        float f60971b;

        public C19916b(float f, float f2) {
            this.f60970a = f;
            this.f60971b = f2;
        }

        /* renamed from: a */
        public float m8807a(C19916b bVar) {
            float abs = Math.abs(this.f60970a - bVar.f60970a);
            float abs2 = Math.abs(this.f60971b - bVar.f60971b);
            return (float) Math.sqrt((abs * abs) + (abs2 * abs2));
        }
    }

    /* renamed from: master.flame.danmaku.danmaku.model.r$a */
    /* loaded from: classes.dex */
    public class C19915a {

        /* renamed from: a */
        C19916b f60962a;

        /* renamed from: b */
        C19916b f60963b;

        /* renamed from: c */
        public long f60964c;

        /* renamed from: d */
        public long f60965d;

        /* renamed from: e */
        public long f60966e;

        /* renamed from: f */
        float f60967f;

        /* renamed from: g */
        float f60968g;

        public C19915a() {
        }

        /* renamed from: a */
        public void m8810a(C19916b bVar, C19916b bVar2) {
            this.f60962a = bVar;
            this.f60963b = bVar2;
            this.f60967f = bVar2.f60970a - bVar.f60970a;
            this.f60968g = bVar2.f60971b - bVar.f60971b;
        }

        /* renamed from: a */
        public float m8811a() {
            return this.f60963b.m8807a(this.f60962a);
        }

        /* renamed from: b */
        public float[] m8809b() {
            return new float[]{this.f60962a.f60970a, this.f60962a.f60971b};
        }

        /* renamed from: c */
        public float[] m8808c() {
            return new float[]{this.f60963b.f60970a, this.f60963b.f60971b};
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public void mo8819a(AbstractC19910n nVar, boolean z) {
        super.mo8819a(nVar, z);
        if (this.f60959ao == 0 || this.f60960ap == 0) {
            this.f60959ao = nVar.mo8846e();
            this.f60960ap = nVar.mo8845f();
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public void mo8821a(AbstractC19910n nVar, float f, float f2) {
        mo8820a(nVar, this.f60875N.f60900a);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: a */
    public float[] mo8820a(AbstractC19910n nVar, long j) {
        C19915a aVar;
        int i;
        if (!m8916b()) {
            return null;
        }
        if (this.f60957am.m8805a(this.f60958an, this.f60959ao, this.f60960ap)) {
            float f = this.f60957am.f60974b;
            float f2 = this.f60957am.f60975c;
            m8824a(this.f60939U * f, this.f60940V * f2, this.f60941W * f, this.f60942X * f2, this.f60945aa, this.f60946ab);
            C19915a[] aVarArr = this.f60956al;
            if (aVarArr != null && aVarArr.length > 0) {
                int length = aVarArr.length;
                float[][] fArr = (float[][]) Array.newInstance(float.class, length + 1, 2);
                int i2 = 0;
                while (i2 < length) {
                    fArr[i2] = this.f60956al[i2].m8809b();
                    int i3 = i2 + 1;
                    fArr[i3] = this.f60956al[i2].m8808c();
                    i2 = i3;
                }
                for (int i4 = 0; i4 < fArr.length; i4++) {
                    float[] fArr2 = fArr[i4];
                    fArr2[0] = fArr2[0] * f;
                    float[] fArr3 = fArr[i4];
                    fArr3[1] = fArr3[1] * f2;
                }
                m8817a(fArr);
            }
            this.f60958an = this.f60957am.f60973a;
            this.f60959ao = this.f60957am.f60976d;
            this.f60960ap = this.f60957am.f60977e;
        }
        long s = j - m8900s();
        long j2 = this.f60951ag;
        if (j2 > 0 && (i = this.f60950af) != 0) {
            if (s >= j2) {
                this.f60876O = this.f60949ae;
            } else {
                this.f60876O = this.f60948ad + ((int) (i * (((float) s) / ((float) j2))));
            }
        }
        float f3 = this.f60939U;
        float f4 = this.f60940V;
        long j3 = s - this.f60946ab;
        long j4 = this.f60945aa;
        if (j4 > 0 && j3 >= 0 && j3 <= j4) {
            C19915a[] aVarArr2 = this.f60956al;
            if (aVarArr2 != null) {
                int length2 = aVarArr2.length;
                float f5 = f4;
                float f6 = f3;
                int i5 = 0;
                while (true) {
                    if (i5 >= length2) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArr2[i5];
                    if (j3 >= aVar.f60965d && j3 < aVar.f60966e) {
                        break;
                    }
                    f6 = aVar.f60963b.f60970a;
                    f5 = aVar.f60963b.f60971b;
                    i5++;
                }
                if (aVar != null) {
                    float f7 = aVar.f60967f;
                    float f8 = aVar.f60968g;
                    float f9 = ((float) (s - aVar.f60965d)) / ((float) aVar.f60964c);
                    float f10 = aVar.f60962a.f60970a;
                    float f11 = aVar.f60962a.f60971b;
                    if (f7 != 0.0f) {
                        f6 = f10 + (f7 * f9);
                    }
                    if (f8 != 0.0f) {
                        f5 = f11 + (f8 * f9);
                    }
                }
                f3 = f6;
                f4 = f5;
            } else {
                float a = this.f60947ac ? m8822a(j3, j4) : ((float) j3) / ((float) j4);
                float f12 = this.f60943Y;
                if (f12 != 0.0f) {
                    f3 = this.f60939U + (f12 * a);
                }
                float f13 = this.f60944Z;
                if (f13 != 0.0f) {
                    f4 = this.f60940V + (f13 * a);
                }
            }
        } else if (j3 > this.f60945aa) {
            f3 = this.f60941W;
            f4 = this.f60942X;
        }
        float[] fArr4 = this.f60961aq;
        fArr4[0] = f3;
        fArr4[1] = f4;
        fArr4[2] = f3 + this.f60899z;
        this.f60961aq[3] = f4 + this.f60862A;
        m8917a(!m8907g());
        return this.f60961aq;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: k */
    public float mo8816k() {
        return this.f60961aq[0];
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: l */
    public float mo8815l() {
        return this.f60961aq[1];
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: m */
    public float mo8814m() {
        return this.f60961aq[2];
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19894d
    /* renamed from: n */
    public float mo8813n() {
        return this.f60961aq[3];
    }

    /* renamed from: a */
    public void m8824a(float f, float f2, float f3, float f4, long j, long j2) {
        this.f60939U = f;
        this.f60940V = f2;
        this.f60941W = f3;
        this.f60942X = f4;
        this.f60943Y = f3 - f;
        this.f60944Z = f4 - f2;
        this.f60945aa = j;
        this.f60946ab = j2;
    }

    /* renamed from: a */
    public void m8823a(int i, int i2, long j) {
        this.f60948ad = i;
        this.f60949ae = i2;
        this.f60950af = i2 - i;
        this.f60951ag = j;
        if (i != C19893c.f60849a) {
            this.f60876O = i;
        }
    }

    /* renamed from: a */
    public void m8817a(float[][] fArr) {
        C19915a[] aVarArr;
        if (fArr != null) {
            int length = fArr.length;
            int i = 0;
            this.f60939U = fArr[0][0];
            this.f60940V = fArr[0][1];
            int i2 = length - 1;
            this.f60941W = fArr[i2][0];
            this.f60942X = fArr[i2][1];
            if (fArr.length > 1) {
                this.f60956al = new C19915a[fArr.length - 1];
                int i3 = 0;
                while (true) {
                    aVarArr = this.f60956al;
                    if (i3 >= aVarArr.length) {
                        break;
                    }
                    aVarArr[i3] = new C19915a();
                    i3++;
                    this.f60956al[i3].m8810a(new C19916b(fArr[i3][0], fArr[i3][1]), new C19916b(fArr[i3][0], fArr[i3][1]));
                }
                float f = 0.0f;
                for (C19915a aVar : aVarArr) {
                    f += aVar.m8811a();
                }
                C19915a aVar2 = null;
                C19915a[] aVarArr2 = this.f60956al;
                int length2 = aVarArr2.length;
                while (i < length2) {
                    C19915a aVar3 = aVarArr2[i];
                    aVar3.f60964c = (aVar3.m8811a() / f) * ((float) this.f60945aa);
                    aVar3.f60965d = aVar2 == null ? 0L : aVar2.f60966e;
                    aVar3.f60966e = aVar3.f60965d + aVar3.f60964c;
                    i++;
                    aVar2 = aVar3;
                }
            }
        }
    }

    /* renamed from: a */
    public void m8818a(C19917c cVar) {
        this.f60957am = cVar;
        this.f60958an = cVar.f60973a;
    }
}
