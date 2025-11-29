package com.duoduo.ui.widgets;

import android.content.Context;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;

/* loaded from: classes.dex */
public class ScaleLayoutManager extends ViewPagerLayoutManager {
    private int m0;
    private float n0;
    private float o0;
    private float p0;
    private float q0;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: k  reason: collision with root package name */
        private static final float f4602k = 0.9f;
        private static final float l = 1.0f;
        private static float m = 1.0f;
        private static float n = 1.0f;

        /* renamed from: a  reason: collision with root package name */
        private int f4603a;

        /* renamed from: h  reason: collision with root package name */
        private Context f4610h;

        /* renamed from: b  reason: collision with root package name */
        private int f4604b = 0;

        /* renamed from: c  reason: collision with root package name */
        private float f4605c = f4602k;

        /* renamed from: d  reason: collision with root package name */
        private float f4606d = l;

        /* renamed from: e  reason: collision with root package name */
        private float f4607e = n;

        /* renamed from: f  reason: collision with root package name */
        private float f4608f = m;

        /* renamed from: g  reason: collision with root package name */
        private boolean f4609g = false;

        /* renamed from: j  reason: collision with root package name */
        private int f4612j = m3666(-698984874);

        /* renamed from: i  reason: collision with root package name */
        private int f4611i = -1;

        public a(Context context, int i2) {
            this.f4603a = i2;
            this.f4610h = context;
        }

        /* renamed from: ًًًًٌٍٍٍٍٍََُُِِّّّْْٟٕٖٜٓٙٔٔٗٔٚٓٙٗ٘ٞٔٙٚ  reason: not valid java name and contains not printable characters */
        private static String m3665(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21916));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4286));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10795));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍٍٍٍَِِّّّْٜٟٖٖٜٖٜٔٛٛٙٝ٘ٚٞٙٚ٘ٗ٘ٗٙٙٚ  reason: not valid java name and contains not printable characters */
        private static int m3666(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-336256599);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public a a(boolean z) {
            this.f4609g = z;
            return this;
        }

        public a b(float f2) {
            if (f2 < CropImageView.DEFAULT_ASPECT_RATIO) {
                f2 = CropImageView.DEFAULT_ASPECT_RATIO;
            }
            this.f4608f = f2;
            return this;
        }

        public a c(int i2) {
            this.f4604b = i2;
            return this;
        }

        public a d(float f2) {
            this.f4606d = f2;
            return this;
        }

        public a a(float f2) {
            if (f2 > l) {
                f2 = l;
            }
            this.f4607e = f2;
            return this;
        }

        public a b(int i2) {
            this.f4611i = i2;
            return this;
        }

        public a c(float f2) {
            this.f4605c = f2;
            return this;
        }

        public a a(int i2) {
            this.f4612j = i2;
            return this;
        }

        public ScaleLayoutManager a() {
            return new ScaleLayoutManager(this);
        }
    }

    public ScaleLayoutManager(Context context, int i2) {
        this(new a(context, i2));
    }

    private float e(float f2) {
        float abs = Math.abs(f2);
        float f3 = this.q0;
        float f4 = this.p0;
        float f5 = this.X;
        return abs >= f5 ? f3 : f4 + (((f3 - f4) / f5) * abs);
    }

    private float f(float f2) {
        float abs = Math.abs(f2 - this.O);
        int i2 = this.L;
        if (abs - i2 > CropImageView.DEFAULT_ASPECT_RATIO) {
            abs = i2;
        }
        return 1.0f - ((abs / this.L) * (1.0f - this.n0));
    }

    /* renamed from: ًًٌٍٍٍَُُُُُِّّْٕٖٟٟٜٕٖٕٖٟٔٙٙٙ٘ٙٗٛ٘ٝٛٚ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m3663(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49191));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 644));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46842));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍََُِّْٜٕٟٕٜٕٖٜٕٟٝٙ٘ٙٝٙٛٗ٘ٞٗ٘ٓٔٗٝٝ  reason: not valid java name and contains not printable characters */
    private static int m3664(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 130393206;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(float f2) {
        b((String) null);
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (this.p0 != f2) {
            this.p0 = f2;
            F();
        }
    }

    public void b(float f2) {
        b((String) null);
        if (f2 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f2 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (this.q0 != f2) {
            this.q0 = f2;
            F();
        }
    }

    @Override // com.duoduo.ui.widgets.ViewPagerLayoutManager
    protected float b0() {
        float f2 = this.o0;
        if (f2 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return Float.MAX_VALUE;
        }
        return 1.0f / f2;
    }

    public void c(float f2) {
        b((String) null);
        if (this.n0 != f2) {
            this.n0 = f2;
            E();
        }
    }

    public void d(float f2) {
        b((String) null);
        if (this.o0 != f2) {
            this.o0 = f2;
        }
    }

    @Override // com.duoduo.ui.widgets.ViewPagerLayoutManager
    protected float m0() {
        return this.m0 + this.L;
    }

    public int o0() {
        return this.m0;
    }

    public void p(int i2) {
        b((String) null);
        if (this.m0 != i2) {
            this.m0 = i2;
            E();
        }
    }

    public float p0() {
        return this.p0;
    }

    public float q0() {
        return this.q0;
    }

    public float r0() {
        return this.n0;
    }

    public float s0() {
        return this.o0;
    }

    public ScaleLayoutManager(Context context, int i2, int i3) {
        this(new a(context, i2).c(i3));
    }

    public ScaleLayoutManager(Context context, int i2, int i3, boolean z) {
        this(new a(context, i2).c(i3).a(z));
    }

    public ScaleLayoutManager(a aVar) {
        this(aVar.f4610h, aVar.f4603a, aVar.f4605c, aVar.f4607e, aVar.f4608f, aVar.f4604b, aVar.f4606d, aVar.f4611i, aVar.f4612j, aVar.f4609g);
    }

    @Override // com.duoduo.ui.widgets.ViewPagerLayoutManager
    protected void c(View view, float f2) {
        float f3 = f(this.O + f2);
        view.setScaleX(f3);
        view.setScaleY(f3);
        view.setAlpha(e(f2));
    }

    private ScaleLayoutManager(Context context, int i2, float f2, float f3, float f4, int i3, float f5, int i4, int i5, boolean z) {
        super(context, i3, z);
        n(i5);
        o(i4);
        this.m0 = i2;
        this.n0 = f2;
        this.o0 = f5;
        this.p0 = f3;
        this.q0 = f4;
    }
}
