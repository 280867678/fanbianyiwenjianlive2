package e.a.a.d.b;

import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Array;

/* compiled from: SpecialDanmaku.java */
/* loaded from: classes.dex */
public class r extends d {
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public long S;
    public long T;
    private c U;
    private int V;
    public int Z;
    public int a0;
    public int b0;
    public long c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public a[] i0;
    private int W = 0;
    private int X = 0;
    public boolean Y = false;
    private float[] h0 = new float[4];

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SpecialDanmaku.java */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        float f11240a;

        /* renamed from: b  reason: collision with root package name */
        float f11241b;

        public b(float f2, float f3) {
            this.f11240a = f2;
            this.f11241b = f3;
        }

        public float a(b bVar) {
            float abs = Math.abs(this.f11240a - bVar.f11240a);
            float abs2 = Math.abs(this.f11241b - bVar.f11241b);
            return (float) Math.sqrt((abs * abs) + (abs2 * abs2));
        }
    }

    private static final float a(long j2, long j3) {
        float f2 = ((float) j2) / ((float) j3);
        return (-1.0f) * f2 * (f2 - 2.0f);
    }

    @Override // e.a.a.d.b.d
    public void a(n nVar, boolean z) {
        super.a(nVar, z);
        if (this.W == 0 || this.X == 0) {
            this.W = nVar.getWidth();
            this.X = nVar.getHeight();
        }
    }

    @Override // e.a.a.d.b.d
    public float c() {
        return this.h0[3];
    }

    @Override // e.a.a.d.b.d
    public float f() {
        return this.h0[0];
    }

    @Override // e.a.a.d.b.d
    public float g() {
        return this.h0[2];
    }

    @Override // e.a.a.d.b.d
    public float j() {
        return this.h0[1];
    }

    @Override // e.a.a.d.b.d
    public int k() {
        return 7;
    }

    /* compiled from: SpecialDanmaku.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        b f11232a;

        /* renamed from: b  reason: collision with root package name */
        b f11233b;

        /* renamed from: c  reason: collision with root package name */
        public long f11234c;

        /* renamed from: d  reason: collision with root package name */
        public long f11235d;

        /* renamed from: e  reason: collision with root package name */
        public long f11236e;

        /* renamed from: f  reason: collision with root package name */
        float f11237f;

        /* renamed from: g  reason: collision with root package name */
        float f11238g;

        public a() {
        }

        public void a(b bVar, b bVar2) {
            this.f11232a = bVar;
            this.f11233b = bVar2;
            this.f11237f = bVar2.f11240a - bVar.f11240a;
            this.f11238g = bVar2.f11241b - bVar.f11241b;
        }

        public float b() {
            return this.f11233b.a(this.f11232a);
        }

        public float[] c() {
            b bVar = this.f11233b;
            return new float[]{bVar.f11240a, bVar.f11241b};
        }

        public float[] a() {
            b bVar = this.f11232a;
            return new float[]{bVar.f11240a, bVar.f11241b};
        }
    }

    @Override // e.a.a.d.b.d
    public void a(n nVar, float f2, float f3) {
        a(nVar, this.E.f11220a);
    }

    /* compiled from: SpecialDanmaku.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        int f11243a = 0;

        /* renamed from: b  reason: collision with root package name */
        float f11244b;

        /* renamed from: c  reason: collision with root package name */
        float f11245c;

        /* renamed from: d  reason: collision with root package name */
        int f11246d;

        /* renamed from: e  reason: collision with root package name */
        int f11247e;

        public c(int i2, int i3, float f2, float f3) {
            a(i2, i3, f2, f3);
        }

        public void a(int i2, int i3, float f2, float f3) {
            if (!(Float.compare(this.f11244b, f2) == 0 && Float.compare(this.f11245c, f3) == 0)) {
                this.f11243a++;
            }
            this.f11246d = i2;
            this.f11247e = i3;
            this.f11244b = f2;
            this.f11245c = f3;
        }

        public boolean a(int i2, int i3, int i4) {
            return (this.f11243a == i2 || (this.f11246d == i3 && this.f11247e == i4)) ? false : true;
        }
    }

    @Override // e.a.a.d.b.d
    public float[] a(n nVar, long j2) {
        a aVar;
        int i2;
        if (!o()) {
            return null;
        }
        if (this.U.a(this.V, this.W, this.X)) {
            c cVar = this.U;
            float f2 = cVar.f11244b;
            float f3 = cVar.f11245c;
            a(this.M * f2, this.N * f3, this.O * f2, this.P * f3, this.S, this.T);
            a[] aVarArr = this.i0;
            if (aVarArr != null && aVarArr.length > 0) {
                int length = aVarArr.length;
                float[][] fArr = (float[][]) Array.newInstance(float.class, length + 1, 2);
                int i3 = 0;
                while (i3 < length) {
                    fArr[i3] = this.i0[i3].a();
                    int i4 = i3 + 1;
                    fArr[i4] = this.i0[i3].c();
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
            c cVar2 = this.U;
            this.V = cVar2.f11243a;
            this.W = cVar2.f11246d;
            this.X = cVar2.f11247e;
        }
        long a2 = j2 - a();
        long j3 = this.c0;
        if (j3 > 0 && (i2 = this.b0) != 0) {
            if (a2 >= j3) {
                this.F = this.a0;
            } else {
                this.F = this.Z + ((int) (i2 * (((float) a2) / ((float) j3))));
            }
        }
        float f4 = this.M;
        float f5 = this.N;
        long j4 = a2 - this.T;
        long j5 = this.S;
        if (j5 > 0 && j4 >= 0 && j4 <= j5) {
            a[] aVarArr2 = this.i0;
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
                    if (j4 >= aVar.f11235d && j4 < aVar.f11236e) {
                        break;
                    }
                    b bVar = aVar.f11233b;
                    f4 = bVar.f11240a;
                    f5 = bVar.f11241b;
                    i6++;
                }
                if (aVar != null) {
                    float f6 = aVar.f11237f;
                    float f7 = aVar.f11238g;
                    float f8 = ((float) (a2 - aVar.f11235d)) / ((float) aVar.f11234c);
                    b bVar2 = aVar.f11232a;
                    float f9 = bVar2.f11240a;
                    float f10 = bVar2.f11241b;
                    if (f6 != CropImageView.DEFAULT_ASPECT_RATIO) {
                        f4 = f9 + (f6 * f8);
                    }
                    if (f7 != CropImageView.DEFAULT_ASPECT_RATIO) {
                        f5 = f10 + (f7 * f8);
                    }
                }
            } else {
                float a3 = this.Y ? a(j4, j5) : ((float) j4) / ((float) j5);
                float f11 = this.Q;
                if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
                    f4 = this.M + (f11 * a3);
                }
                float f12 = this.R;
                if (f12 != CropImageView.DEFAULT_ASPECT_RATIO) {
                    f5 = this.N + (f12 * a3);
                }
            }
        } else if (j4 > this.S) {
            f4 = this.O;
            f5 = this.P;
        }
        float[] fArr4 = this.h0;
        fArr4[0] = f4;
        fArr4[1] = f5;
        fArr4[2] = f4 + this.p;
        fArr4[3] = f5 + this.q;
        a(!q());
        return this.h0;
    }

    public void a(float f2, float f3, float f4, float f5, long j2, long j3) {
        this.M = f2;
        this.N = f3;
        this.O = f4;
        this.P = f5;
        this.Q = f4 - f2;
        this.R = f5 - f3;
        this.S = j2;
        this.T = j3;
    }

    public void a(int i2, int i3, long j2) {
        this.Z = i2;
        this.a0 = i3;
        this.b0 = i3 - i2;
        this.c0 = j2;
        if (i2 != e.a.a.d.b.c.MAX) {
            this.F = i2;
        }
    }

    public void a(float[][] fArr) {
        a[] aVarArr;
        if (fArr != null) {
            int length = fArr.length;
            int i2 = 0;
            this.M = fArr[0][0];
            this.N = fArr[0][1];
            int i3 = length - 1;
            this.O = fArr[i3][0];
            this.P = fArr[i3][1];
            if (fArr.length > 1) {
                this.i0 = new a[fArr.length - 1];
                int i4 = 0;
                while (true) {
                    aVarArr = this.i0;
                    if (i4 >= aVarArr.length) {
                        break;
                    }
                    aVarArr[i4] = new a();
                    i4++;
                    this.i0[i4].a(new b(fArr[i4][0], fArr[i4][1]), new b(fArr[i4][0], fArr[i4][1]));
                }
                float f2 = CropImageView.DEFAULT_ASPECT_RATIO;
                for (a aVar : aVarArr) {
                    f2 += aVar.b();
                }
                a aVar2 = null;
                a[] aVarArr2 = this.i0;
                int length2 = aVarArr2.length;
                while (i2 < length2) {
                    a aVar3 = aVarArr2[i2];
                    aVar3.f11234c = (aVar3.b() / f2) * ((float) this.S);
                    aVar3.f11235d = aVar2 == null ? 0L : aVar2.f11236e;
                    aVar3.f11236e = aVar3.f11235d + aVar3.f11234c;
                    i2++;
                    aVar2 = aVar3;
                }
            }
        }
    }

    public void a(c cVar) {
        this.U = cVar;
        this.V = cVar.f11243a;
    }
}
