package defpackage;

import java.lang.reflect.Array;

/* compiled from: SpecialDanmaku.java */
/* renamed from: tv  reason: default package */
/* loaded from: classes2.dex */
public class tv extends gv {
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public long Q;
    public long R;
    private c S;
    private int T;
    public int X;
    public int Y;
    public int Z;
    public long a0;
    public float b0;
    public a[] d0;
    private int U = 0;
    private int V = 0;
    public boolean W = false;
    private float[] c0 = new float[4];

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpecialDanmaku.java */
    /* renamed from: tv$b */
    /* loaded from: classes2.dex */
    public class b {
        float a;
        float b;

        public b(tv tvVar, float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        public float a(b bVar) {
            float abs = Math.abs(this.a - bVar.a);
            float abs2 = Math.abs(this.b - bVar.b);
            return (float) Math.sqrt((abs * abs) + (abs2 * abs2));
        }
    }

    private static final float a(long j, long j2) {
        float f = ((float) j) / ((float) j2);
        return (-1.0f) * f * (f - 2.0f);
    }

    @Override // defpackage.gv
    public void a(pv pvVar, boolean z) {
        super.a(pvVar, z);
        if (this.U == 0 || this.V == 0) {
            this.U = pvVar.getWidth();
            this.V = pvVar.getHeight();
        }
    }

    @Override // defpackage.gv
    public float c() {
        return this.c0[3];
    }

    @Override // defpackage.gv
    public float f() {
        return this.c0[0];
    }

    @Override // defpackage.gv
    public float g() {
        return this.c0[2];
    }

    @Override // defpackage.gv
    public float j() {
        return this.c0[1];
    }

    @Override // defpackage.gv
    public int k() {
        return 7;
    }

    /* compiled from: SpecialDanmaku.java */
    /* renamed from: tv$a */
    /* loaded from: classes2.dex */
    public class a {
        b a;
        b b;
        public long c;
        public long d;
        public long e;
        float f;
        float g;

        public a(tv tvVar) {
        }

        public void a(b bVar, b bVar2) {
            this.a = bVar;
            this.b = bVar2;
            this.f = bVar2.a - bVar.a;
            this.g = bVar2.b - bVar.b;
        }

        public float b() {
            return this.b.a(this.a);
        }

        public float[] c() {
            b bVar = this.b;
            return new float[]{bVar.a, bVar.b};
        }

        public float[] a() {
            b bVar = this.a;
            return new float[]{bVar.a, bVar.b};
        }
    }

    @Override // defpackage.gv
    public void a(pv pvVar, float f, float f2) {
        a(pvVar, this.D.a);
    }

    /* compiled from: SpecialDanmaku.java */
    /* renamed from: tv$c */
    /* loaded from: classes2.dex */
    public static class c {
        int a = 0;
        float b;
        float c;
        int d;
        int e;

        public c(int i, int i2, float f, float f2) {
            a(i, i2, f, f2);
        }

        public void a(int i, int i2, float f, float f2) {
            if (!(Float.compare(this.b, f) == 0 && Float.compare(this.c, f2) == 0)) {
                this.a++;
            }
            this.d = i;
            this.e = i2;
            this.b = f;
            this.c = f2;
        }

        public boolean a(int i, int i2, int i3) {
            return (this.a == i || (this.d == i2 && this.e == i3)) ? false : true;
        }
    }

    @Override // defpackage.gv
    public float[] a(pv pvVar, long j) {
        a aVar;
        int i;
        if (!o()) {
            return null;
        }
        if (this.S.a(this.T, this.U, this.V)) {
            c cVar = this.S;
            float f = cVar.b;
            float f2 = cVar.c;
            a(this.K * f, this.L * f2, this.M * f, this.N * f2, this.Q, this.R);
            a[] aVarArr = this.d0;
            if (aVarArr != null && aVarArr.length > 0) {
                int length = aVarArr.length;
                float[][] fArr = (float[][]) Array.newInstance(float.class, length + 1, 2);
                int i2 = 0;
                while (i2 < length) {
                    fArr[i2] = this.d0[i2].a();
                    int i3 = i2 + 1;
                    fArr[i3] = this.d0[i2].c();
                    i2 = i3;
                }
                for (int i4 = 0; i4 < fArr.length; i4++) {
                    float[] fArr2 = fArr[i4];
                    fArr2[0] = fArr2[0] * f;
                    float[] fArr3 = fArr[i4];
                    fArr3[1] = fArr3[1] * f2;
                }
                a(fArr);
            }
            c cVar2 = this.S;
            this.T = cVar2.a;
            this.U = cVar2.d;
            this.V = cVar2.e;
        }
        long a2 = j - a();
        long j2 = this.a0;
        if (j2 > 0 && (i = this.Z) != 0) {
            if (a2 >= j2) {
                this.E = this.Y;
            } else {
                this.E = this.X + ((int) (i * (((float) a2) / ((float) j2))));
            }
        }
        float f3 = this.K;
        float f4 = this.L;
        long j3 = a2 - this.R;
        long j4 = this.Q;
        if (j4 > 0 && j3 >= 0 && j3 <= j4) {
            a[] aVarArr2 = this.d0;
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
                    if (j3 >= aVar.d && j3 < aVar.e) {
                        break;
                    }
                    b bVar = aVar.b;
                    f6 = bVar.a;
                    f5 = bVar.b;
                    i5++;
                }
                if (aVar != null) {
                    float f7 = aVar.f;
                    float f8 = aVar.g;
                    float f9 = ((float) (a2 - aVar.d)) / ((float) aVar.c);
                    b bVar2 = aVar.a;
                    float f10 = bVar2.a;
                    float f11 = bVar2.b;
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
                float a3 = this.W ? a(j3, j4) : ((float) j3) / ((float) j4);
                float f12 = this.O;
                if (f12 != 0.0f) {
                    f3 = this.K + (f12 * a3);
                }
                float f13 = this.P;
                if (f13 != 0.0f) {
                    f4 = this.L + (f13 * a3);
                }
            }
        } else if (j3 > this.Q) {
            f3 = this.M;
            f4 = this.N;
        }
        float[] fArr4 = this.c0;
        fArr4[0] = f3;
        fArr4[1] = f4;
        fArr4[2] = f3 + this.o;
        fArr4[3] = f4 + this.p;
        a(!q());
        return this.c0;
    }

    public void a(float f, float f2, float f3, float f4, long j, long j2) {
        this.K = f;
        this.L = f2;
        this.M = f3;
        this.N = f4;
        this.O = f3 - f;
        this.P = f4 - f2;
        this.Q = j;
        this.R = j2;
    }

    public void a(int i, int i2, long j) {
        this.X = i;
        this.Y = i2;
        this.Z = i2 - i;
        this.a0 = j;
        if (i != fv.a) {
            this.E = i;
        }
    }

    public void a(float[][] fArr) {
        a[] aVarArr;
        if (fArr != null) {
            int length = fArr.length;
            int i = 0;
            this.K = fArr[0][0];
            this.L = fArr[0][1];
            int i2 = length - 1;
            this.M = fArr[i2][0];
            this.N = fArr[i2][1];
            if (fArr.length > 1) {
                this.d0 = new a[fArr.length - 1];
                int i3 = 0;
                while (true) {
                    aVarArr = this.d0;
                    if (i3 >= aVarArr.length) {
                        break;
                    }
                    aVarArr[i3] = new a(this);
                    i3++;
                    this.d0[i3].a(new b(this, fArr[i3][0], fArr[i3][1]), new b(this, fArr[i3][0], fArr[i3][1]));
                }
                float f = 0.0f;
                for (a aVar : aVarArr) {
                    f += aVar.b();
                }
                a aVar2 = null;
                a[] aVarArr2 = this.d0;
                int length2 = aVarArr2.length;
                while (i < length2) {
                    a aVar3 = aVarArr2[i];
                    aVar3.c = (aVar3.b() / f) * ((float) this.Q);
                    aVar3.d = aVar2 == null ? 0L : aVar2.e;
                    aVar3.e = aVar3.d + aVar3.c;
                    i++;
                    aVar2 = aVar3;
                }
            }
        }
    }

    public void a(c cVar) {
        this.S = cVar;
        this.T = cVar.a;
    }
}
