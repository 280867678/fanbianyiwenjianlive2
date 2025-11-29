package e.t.a.h.f.k.n.a.a.a.b.a;

import java.lang.reflect.Array;

/* compiled from: SpecialDanmaku.java */
/* loaded from: classes2.dex */
public class q extends d {
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public long Q;
    public long R;
    public c S;
    public int T;
    public int X;
    public int Y;
    public int Z;
    public long a0;
    public float b0;
    public a[] d0;
    public int U = 0;
    public int V = 0;
    public boolean W = false;
    public float[] c0 = new float[4];

    /* compiled from: SpecialDanmaku.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public float f13379a;

        /* renamed from: b  reason: collision with root package name */
        public float f13380b;

        public b(q qVar, float f2, float f3) {
            this.f13379a = f2;
            this.f13380b = f3;
        }

        public float a(b bVar) {
            float abs = Math.abs(this.f13379a - bVar.f13379a);
            float abs2 = Math.abs(this.f13380b - bVar.f13380b);
            return (float) Math.sqrt((abs * abs) + (abs2 * abs2));
        }
    }

    public static final float a(long j, long j2) {
        float f2 = ((float) j) / ((float) j2);
        return (-1.0f) * f2 * (f2 - 2.0f);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public void a(m mVar, boolean z) {
        super.a(mVar, z);
        if (this.U == 0 || this.V == 0) {
            this.U = mVar.getWidth();
            this.V = mVar.getHeight();
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float c() {
        return this.c0[3];
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float f() {
        return this.c0[0];
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float g() {
        return this.c0[2];
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float j() {
        return this.c0[1];
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public int k() {
        return 7;
    }

    /* compiled from: SpecialDanmaku.java */
    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public b f13372a;

        /* renamed from: b  reason: collision with root package name */
        public b f13373b;

        /* renamed from: c  reason: collision with root package name */
        public long f13374c;

        /* renamed from: d  reason: collision with root package name */
        public long f13375d;

        /* renamed from: e  reason: collision with root package name */
        public long f13376e;

        /* renamed from: f  reason: collision with root package name */
        public float f13377f;

        /* renamed from: g  reason: collision with root package name */
        public float f13378g;

        public a(q qVar) {
        }

        public void a(b bVar, b bVar2) {
            this.f13372a = bVar;
            this.f13373b = bVar2;
            this.f13377f = bVar2.f13379a - bVar.f13379a;
            this.f13378g = bVar2.f13380b - bVar.f13380b;
        }

        public float b() {
            return this.f13373b.a(this.f13372a);
        }

        public float[] c() {
            b bVar = this.f13373b;
            return new float[]{bVar.f13379a, bVar.f13380b};
        }

        public float[] a() {
            b bVar = this.f13372a;
            return new float[]{bVar.f13379a, bVar.f13380b};
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public void a(m mVar, float f2, float f3) {
        a(mVar, this.D.f13360a);
    }

    /* compiled from: SpecialDanmaku.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public int f13381a = 0;

        /* renamed from: b  reason: collision with root package name */
        public float f13382b;

        /* renamed from: c  reason: collision with root package name */
        public float f13383c;

        /* renamed from: d  reason: collision with root package name */
        public int f13384d;

        /* renamed from: e  reason: collision with root package name */
        public int f13385e;

        public c(int i2, int i3, float f2, float f3) {
            a(i2, i3, f2, f3);
        }

        public void a(int i2, int i3, float f2, float f3) {
            if (!(Float.compare(this.f13382b, f2) == 0 && Float.compare(this.f13383c, f3) == 0)) {
                this.f13381a++;
            }
            this.f13384d = i2;
            this.f13385e = i3;
            this.f13382b = f2;
            this.f13383c = f3;
        }

        public boolean a(int i2, int i3, int i4) {
            return (this.f13381a == i2 || (this.f13384d == i3 && this.f13385e == i4)) ? false : true;
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.d
    public float[] a(m mVar, long j) {
        a aVar;
        int i2;
        if (!o()) {
            return null;
        }
        if (this.S.a(this.T, this.U, this.V)) {
            c cVar = this.S;
            float f2 = cVar.f13382b;
            float f3 = cVar.f13383c;
            a(this.K * f2, this.L * f3, this.M * f2, this.N * f3, this.Q, this.R);
            a[] aVarArr = this.d0;
            if (aVarArr != null && aVarArr.length > 0) {
                int length = aVarArr.length;
                float[][] fArr = (float[][]) Array.newInstance(float.class, length + 1, 2);
                int i3 = 0;
                while (i3 < length) {
                    fArr[i3] = this.d0[i3].a();
                    int i4 = i3 + 1;
                    fArr[i4] = this.d0[i3].c();
                    i3 = i4;
                }
                for (int i5 = 0; i5 < fArr.length; i5++) {
                    float[] fArr2 = fArr[i5];
                    fArr2[0] = fArr2[0] * f2;
                    float[] fArr3 = fArr[i5];
                    fArr3[1] = fArr3[1] * f3;
                }
                a(fArr);
            }
            c cVar2 = this.S;
            this.T = cVar2.f13381a;
            this.U = cVar2.f13384d;
            this.V = cVar2.f13385e;
        }
        long a2 = j - a();
        long j2 = this.a0;
        if (j2 > 0 && (i2 = this.Z) != 0) {
            if (a2 >= j2) {
                this.E = this.Y;
            } else {
                this.E = this.X + ((int) (i2 * (((float) a2) / ((float) j2))));
            }
        }
        float f4 = this.K;
        float f5 = this.L;
        long j3 = a2 - this.R;
        long j4 = this.Q;
        if (j4 > 0 && j3 >= 0 && j3 <= j4) {
            a[] aVarArr2 = this.d0;
            if (aVarArr2 != null) {
                int length2 = aVarArr2.length;
                f5 = f5;
                f4 = f4;
                int i6 = 0;
                while (true) {
                    if (i6 >= length2) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArr2[i6];
                    if (j3 >= aVar.f13375d && j3 < aVar.f13376e) {
                        break;
                    }
                    b bVar = aVar.f13373b;
                    f4 = bVar.f13379a;
                    f5 = bVar.f13380b;
                    i6++;
                }
                if (aVar != null) {
                    float f6 = aVar.f13377f;
                    float f7 = aVar.f13378g;
                    float f8 = ((float) (a2 - aVar.f13375d)) / ((float) aVar.f13374c);
                    b bVar2 = aVar.f13372a;
                    float f9 = bVar2.f13379a;
                    float f10 = bVar2.f13380b;
                    if (f6 != 0.0f) {
                        f4 = f9 + (f6 * f8);
                    }
                    if (f7 != 0.0f) {
                        f5 = f10 + (f7 * f8);
                    }
                }
            } else {
                float a3 = this.W ? a(j3, j4) : ((float) j3) / ((float) j4);
                float f11 = this.O;
                if (f11 != 0.0f) {
                    f4 = this.K + (f11 * a3);
                }
                float f12 = this.P;
                if (f12 != 0.0f) {
                    f5 = this.L + (f12 * a3);
                }
            }
        } else if (j3 > this.Q) {
            f4 = this.M;
            f5 = this.N;
        }
        float[] fArr4 = this.c0;
        fArr4[0] = f4;
        fArr4[1] = f5;
        fArr4[2] = f4 + this.o;
        fArr4[3] = f5 + this.p;
        a(!q());
        return this.c0;
    }

    public void a(float f2, float f3, float f4, float f5, long j, long j2) {
        this.K = f2;
        this.L = f3;
        this.M = f4;
        this.N = f5;
        this.O = f4 - f2;
        this.P = f5 - f3;
        this.Q = j;
        this.R = j2;
    }

    public void a(int i2, int i3, long j) {
        this.X = i2;
        this.Y = i3;
        this.Z = i3 - i2;
        this.a0 = j;
        if (i2 != e.t.a.h.f.k.n.a.a.a.b.a.c.f13349a) {
            this.E = i2;
        }
    }

    public void a(float[][] fArr) {
        a[] aVarArr;
        if (fArr != null) {
            int length = fArr.length;
            int i2 = 0;
            this.K = fArr[0][0];
            this.L = fArr[0][1];
            int i3 = length - 1;
            this.M = fArr[i3][0];
            this.N = fArr[i3][1];
            if (fArr.length > 1) {
                this.d0 = new a[fArr.length - 1];
                int i4 = 0;
                while (true) {
                    aVarArr = this.d0;
                    if (i4 >= aVarArr.length) {
                        break;
                    }
                    aVarArr[i4] = new a(this);
                    i4++;
                    this.d0[i4].a(new b(this, fArr[i4][0], fArr[i4][1]), new b(this, fArr[i4][0], fArr[i4][1]));
                }
                float f2 = 0.0f;
                for (a aVar : aVarArr) {
                    f2 += aVar.b();
                }
                a aVar2 = null;
                a[] aVarArr2 = this.d0;
                int length2 = aVarArr2.length;
                while (i2 < length2) {
                    a aVar3 = aVarArr2[i2];
                    aVar3.f13374c = (aVar3.b() / f2) * ((float) this.Q);
                    aVar3.f13375d = aVar2 == null ? 0L : aVar2.f13376e;
                    aVar3.f13376e = aVar3.f13375d + aVar3.f13374c;
                    i2++;
                    aVar2 = aVar3;
                }
            }
        }
    }

    public void a(c cVar) {
        this.S = cVar;
        this.T = cVar.f13381a;
    }
}
