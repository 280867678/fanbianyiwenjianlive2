package com.duoduo.ui.widgets;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class ViewPagerLayoutManager extends LinearLayoutManager {
    public static final int DETERMINE_BY_MAX_AND_MIN = -1;
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    private static final int i0 = -1;
    private static final int j0 = 0;
    private static final int k0 = 1;
    protected static final int l0 = Integer.MAX_VALUE;
    private SparseArray<View> K;
    protected int L;
    protected int M;
    int N;
    protected int O;
    protected int P;
    protected float Q;
    protected l R;
    private boolean S;
    private boolean T;
    private boolean U;
    private int V;
    private SavedState W;
    protected float X;
    a Y;
    private boolean Z;
    private boolean a0;
    private boolean b0;
    private int c0;
    private int d0;
    private int e0;
    private Interpolator f0;
    private int g0;
    private View h0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f4618a;

        /* renamed from: b  reason: collision with root package name */
        float f4619b;

        /* renamed from: c  reason: collision with root package name */
        boolean f4620c;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: ًٌٍَََُُِّّْْْٖٜٜٕٖٟٖٕٜٖٚٝٚٓٓٞٚٓٔٔ٘ٛٞٚٗٗ  reason: not valid java name and contains not printable characters */
            private static String m3681(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 41160));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 33857));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 39018));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٌٍٍَُُّّّّّّٜٖٖٟٜٖٜٗٗٛٞٗٗٞٙٓٞٛ٘ٓٙٛٓ  reason: not valid java name and contains not printable characters */
            private static int m3682(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1793059250);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        }

        SavedState() {
        }

        /* renamed from: ًًٌٌَََُِِِّّْْْْٖٕٟٜٟٟٖٛ٘ٔ٘ٔٝٓٓٗٔٔ٘ٞٛٙ٘  reason: not valid java name and contains not printable characters */
        private static int m3679(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1057624390);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٍَََُِِْْْٕٖٖٖٟٕٟٚٞٙٚ٘ٛٙٝ٘ٛٙٚٛٞٞٗٝٞٛ٘ٛٓٓ  reason: not valid java name and contains not printable characters */
        private static String m3680(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32055));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11387));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62123));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f4618a);
            parcel.writeFloat(this.f4619b);
            parcel.writeInt(this.f4620c ? 1 : 0);
        }

        SavedState(Parcel parcel) {
            this.f4618a = parcel.readInt();
            this.f4619b = parcel.readFloat();
            this.f4620c = parcel.readInt() != 1 ? false : true;
        }

        public SavedState(SavedState savedState) {
            this.f4618a = savedState.f4618a;
            this.f4619b = savedState.f4619b;
            this.f4620c = savedState.f4620c;
        }
    }

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًًٌٌٌٌٍٍٍٍٍُُِّْْٕٖٜٜٖٟٜٖٕ٘ٗٗٗٚ٘ٞٓٙ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m3683(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56504));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60768));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23376));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍٍََُُُِِِّْْْٟٖٟٟٖٜٖٕٜٜٚٔٞٗٓٔٗٙٝٛٗ  reason: not valid java name and contains not printable characters */
        private static int m3684(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1546360067;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onPageScrollStateChanged(int i2);

        void onPageSelected(int i2);
    }

    public ViewPagerLayoutManager(Context context) {
        this(context, 0, false);
    }

    private int o0() {
        if (e() == 0) {
            return 0;
        }
        if (!this.U) {
            return 1;
        }
        return (int) this.X;
    }

    private int p(int i2) {
        if (this.N == 1) {
            if (i2 == 33) {
                return !this.T ? 1 : 0;
            }
            if (i2 == 130) {
                return this.T ? 1 : 0;
            }
            return -1;
        } else if (i2 == 17) {
            return !this.T ? 1 : 0;
        } else {
            if (i2 == 66) {
                return this.T ? 1 : 0;
            }
            return -1;
        }
    }

    private int p0() {
        if (e() == 0) {
            return 0;
        }
        if (!this.U) {
            return !this.T ? Z() : (j() - Z()) - 1;
        }
        float r0 = r0();
        return !this.T ? (int) r0 : (int) (((j() - 1) * this.X) + r0);
    }

    private float q(int i2) {
        return i2 * (this.T ? -this.X : this.X);
    }

    private int q0() {
        if (e() == 0) {
            return 0;
        }
        if (!this.U) {
            return j();
        }
        return (int) (j() * this.X);
    }

    private float r0() {
        if (this.T) {
            if (!this.a0) {
                return this.Q;
            }
            float f2 = this.Q;
            if (f2 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                return f2 % (this.X * j());
            }
            float f3 = this.X;
            return (j() * (-f3)) + (this.Q % (f3 * j()));
        } else if (!this.a0) {
            return this.Q;
        } else {
            float f4 = this.Q;
            if (f4 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                return f4 % (this.X * j());
            }
            float f5 = this.X;
            return (j() * f5) + (this.Q % (f5 * j()));
        }
    }

    private void s0() {
        if (this.N == 1 || !V()) {
            this.T = this.S;
        } else {
            this.T = !this.S;
        }
    }

    private boolean t0() {
        return this.e0 != -1;
    }

    private void x(View view) {
        view.setRotation(CropImageView.DEFAULT_ASPECT_RATIO);
        view.setRotationY(CropImageView.DEFAULT_ASPECT_RATIO);
        view.setRotationX(CropImageView.DEFAULT_ASPECT_RATIO);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    /* renamed from: ًًٌٌٌٍٍََُِِِّْْٕٜٟٜٟٜٟٜٜٛ٘ٙٗٓٙ٘ٓٚٓٚٚٛٙٔ  reason: not valid java name and contains not printable characters */
    private static String m3677(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39998));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23175));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39565));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًََُُِِِّْْْٕٖٜٕٖٖٛٝٝٝ٘ٚٗ٘ٞٛٙٚٞٓ٘ٗٚٔ٘ٓٝٛ  reason: not valid java name and contains not printable characters */
    private static int m3678(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1317137037);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public Parcelable D() {
        SavedState savedState = this.W;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f4618a = this.V;
        savedState2.f4619b = this.Q;
        savedState2.f4620c = this.T;
        return savedState2;
    }

    void L() {
        if (this.R == null) {
            this.R = l.a(this, this.N);
        }
    }

    public int R() {
        return this.N;
    }

    public boolean S() {
        return this.Z;
    }

    public boolean T() {
        return this.S;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int Z() {
        /*
            r4 = this;
            int r0 = r4.j()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            int r0 = r4.a0()
            boolean r2 = r4.a0
            if (r2 != 0) goto L_0x0015
            int r0 = java.lang.Math.abs(r0)
            return r0
        L_0x0015:
            boolean r2 = r4.T
            if (r2 != 0) goto L_0x002c
            if (r0 < 0) goto L_0x0021
            int r2 = r4.j()
            int r0 = r0 % r2
            goto L_0x0040
        L_0x0021:
            int r2 = r4.j()
            int r3 = r4.j()
            int r0 = r0 % r3
            int r2 = r2 + r0
            goto L_0x0038
        L_0x002c:
            if (r0 <= 0) goto L_0x003a
            int r2 = r4.j()
            int r3 = r4.j()
            int r0 = r0 % r3
            int r2 = r2 - r0
        L_0x0038:
            r0 = r2
            goto L_0x0040
        L_0x003a:
            int r0 = -r0
            int r2 = r4.j()
            int r0 = r0 % r2
        L_0x0040:
            int r2 = r4.j()
            if (r0 != r2) goto L_0x0047
            r0 = 0
        L_0x0047:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.ui.widgets.ViewPagerLayoutManager.Z():int");
    }

    public View a(View view, int i2, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return null;
    }

    public void a(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.W = new SavedState((SavedState) parcelable);
            F();
        }
    }

    int a0() {
        float f2 = this.X;
        if (f2 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        return Math.round(this.Q / f2);
    }

    public void b(RecyclerView recyclerView, RecyclerView.v vVar) {
        ViewPagerLayoutManager.super.b(recyclerView, vVar);
        if (this.Z) {
            b(vVar);
            vVar.a();
        }
    }

    protected float b0() {
        return 1.0f;
    }

    public RecyclerView.LayoutParams c() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    protected abstract void c(View view, float f2);

    public int c0() {
        int i2 = this.g0;
        return i2 == m3678(210537612) ? (this.R.i() - this.M) / 2 : i2;
    }

    protected float d(View view, float f2) {
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public void d(boolean z) {
        this.Z = z;
    }

    public boolean d0() {
        return this.b0;
    }

    public void e(boolean z) {
        b((String) null);
        if (z != this.S) {
            this.S = z;
            E();
        }
    }

    public boolean e0() {
        return this.a0;
    }

    public int f(RecyclerView.a0 a0Var) {
        return q0();
    }

    float f0() {
        return !this.T ? (j() - 1) * this.X : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public void g(RecyclerView.a0 a0Var) {
        ViewPagerLayoutManager.super.g(a0Var);
        this.W = null;
        this.V = -1;
    }

    public int g0() {
        return this.e0;
    }

    public void h(boolean z) {
        b((String) null);
        if (this.b0 != z) {
            this.b0 = z;
            F();
        }
    }

    float h0() {
        return !this.T ? CropImageView.DEFAULT_ASPECT_RATIO : (-(j() - 1)) * this.X;
    }

    public void i(int i2) {
        if (this.a0 || (i2 >= 0 && i2 < j())) {
            this.V = i2;
            this.Q = i2 * (this.T ? -this.X : this.X);
            F();
        }
    }

    public int i0() {
        float Z;
        float b0;
        if (this.a0) {
            Z = (a0() * this.X) - this.Q;
            b0 = b0();
        } else {
            Z = (Z() * (!this.T ? this.X : -this.X)) - this.Q;
            b0 = b0();
        }
        return (int) (Z * b0);
    }

    public boolean j0() {
        return this.U;
    }

    protected float k0() {
        return this.R.g() - this.O;
    }

    public void l(int i2) {
        if (i2 == 0 || i2 == 1) {
            b((String) null);
            if (i2 != this.N) {
                this.N = i2;
                this.R = null;
                this.g0 = m3678(210537612);
                E();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(m3677("鱗嫩髻ﾞ鱒嫮髩\uffdf鱑嫵髤ﾚ鱐嫳髬ﾋ鱗嫨髣ￅ").intern() + i2);
    }

    protected float l0() {
        return ((-this.L) - this.R.f()) - this.O;
    }

    public int m(int i2) {
        float f2;
        float b0;
        if (this.a0) {
            f2 = ((a0() + (!this.T ? i2 - a0() : (-a0()) - i2)) * this.X) - this.Q;
            b0 = b0();
        } else {
            f2 = (i2 * (!this.T ? this.X : -this.X)) - this.Q;
            b0 = b0();
        }
        return (int) (f2 * b0);
    }

    protected abstract float m0();

    public void n(int i2) {
        b((String) null);
        if (this.g0 != i2) {
            this.g0 = i2;
            E();
        }
    }

    protected void n0() {
    }

    public void o(int i2) {
        b((String) null);
        if (this.e0 != i2) {
            this.e0 = i2;
            E();
        }
    }

    public int w(View view) {
        for (int i2 = 0; i2 < this.K.size(); i2++) {
            int keyAt = this.K.keyAt(i2);
            if (this.K.get(keyAt) == view) {
                return keyAt;
            }
        }
        return -1;
    }

    public ViewPagerLayoutManager(Context context, int i2, boolean z) {
        super(context);
        this.K = new SparseArray<>();
        this.S = false;
        this.T = false;
        this.U = true;
        this.V = -1;
        this.W = null;
        this.a0 = false;
        this.e0 = -1;
        this.g0 = m3678(210537612);
        l(i2);
        e(z);
        a(true);
        b(false);
    }

    public int c(RecyclerView.a0 a0Var) {
        return q0();
    }

    public int d(RecyclerView.a0 a0Var) {
        return o0();
    }

    public void f(boolean z) {
        this.U = z;
    }

    private int c(int i2, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (e() == 0 || i2 == 0) {
            return 0;
        }
        L();
        float f2 = i2;
        float b0 = f2 / b0();
        if (Math.abs(b0) < 1.0E-8f) {
            return 0;
        }
        float f3 = this.Q + b0;
        if (!this.a0 && f3 < h0()) {
            i2 = (int) (f2 - ((f3 - h0()) * b0()));
        } else if (!this.a0 && f3 > f0()) {
            i2 = (int) ((f0() - this.Q) * b0());
        }
        this.Q += i2 / b0();
        d(vVar);
        return i2;
    }

    private void d(RecyclerView.v vVar) {
        int i2;
        int i3;
        a(vVar);
        this.K.clear();
        int j2 = j();
        if (j2 != 0) {
            int a0 = this.T ? -a0() : a0();
            int i4 = a0 - this.c0;
            int i5 = this.d0 + a0;
            if (t0()) {
                if (this.e0 % 2 == 0) {
                    i3 = this.e0 / 2;
                    i4 = (a0 - i3) + 1;
                } else {
                    i3 = (this.e0 - 1) / 2;
                    i4 = a0 - i3;
                }
                i5 = i3 + a0 + 1;
            }
            if (!this.a0) {
                if (i4 < 0) {
                    if (t0()) {
                        i5 = this.e0;
                    }
                    i4 = 0;
                }
                if (i5 > j2) {
                    i5 = j2;
                }
            }
            float f2 = Float.MIN_VALUE;
            while (i4 < i5) {
                if (t0() || !a(q(i4) - this.Q)) {
                    if (i4 >= j2) {
                        i2 = i4 % j2;
                    } else if (i4 < 0) {
                        int i6 = (-i4) % j2;
                        if (i6 == 0) {
                            i6 = j2;
                        }
                        i2 = j2 - i6;
                    } else {
                        i2 = i4;
                    }
                    View d2 = vVar.d(i2);
                    b(d2, 0, 0);
                    x(d2);
                    float q = q(i4) - this.Q;
                    e(d2, q);
                    float d3 = this.b0 ? d(d2, q) : i2;
                    if (d3 > f2) {
                        b(d2);
                    } else {
                        b(d2, 0);
                    }
                    if (i4 == a0) {
                        this.h0 = d2;
                    }
                    this.K.put(i4, d2);
                    f2 = d3;
                }
                i4++;
            }
            this.h0.requestFocus();
        }
    }

    public boolean a() {
        return this.N == 0;
    }

    public void a(Interpolator interpolator) {
        this.f0 = interpolator;
    }

    public boolean b() {
        return this.N == 1;
    }

    public void e(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (a0Var.b() == 0) {
            b(vVar);
            this.Q = CropImageView.DEFAULT_ASPECT_RATIO;
            return;
        }
        L();
        s0();
        View a2 = a(vVar, a0Var, 0);
        if (a2 == null) {
            b(vVar);
            this.Q = CropImageView.DEFAULT_ASPECT_RATIO;
            return;
        }
        b(a2, 0, 0);
        this.L = this.R.b(a2);
        this.M = this.R.c(a2);
        this.O = (this.R.g() - this.L) / 2;
        if (this.g0 == m3678(210537612)) {
            this.P = (this.R.i() - this.M) / 2;
        } else {
            this.P = (this.R.i() - this.M) - this.g0;
        }
        this.X = m0();
        n0();
        if (this.X == CropImageView.DEFAULT_ASPECT_RATIO) {
            this.c0 = 1;
            this.d0 = 1;
        } else {
            this.c0 = ((int) Math.abs(l0() / this.X)) + 1;
            this.d0 = ((int) Math.abs(k0() / this.X)) + 1;
        }
        SavedState savedState = this.W;
        if (savedState != null) {
            this.T = savedState.f4620c;
            this.V = savedState.f4618a;
            this.Q = savedState.f4619b;
        }
        int i2 = this.V;
        if (i2 != -1) {
            this.Q = i2 * (this.T ? -this.X : this.X);
        }
        d(vVar);
    }

    public void i(boolean z) {
        b((String) null);
        if (z != this.a0) {
            this.a0 = z;
            F();
        }
    }

    public void a(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i2) {
        int i3;
        int i4;
        if (this.a0) {
            int Z = Z();
            int j2 = j();
            if (i2 < Z) {
                int i5 = Z - i2;
                int i6 = (j2 - Z) + i2;
                i4 = i5 < i6 ? Z - i5 : Z + i6;
            } else {
                int i7 = i2 - Z;
                int i8 = (j2 + Z) - i2;
                i4 = i7 < i8 ? Z + i7 : Z - i8;
            }
            i3 = m(i4);
        } else {
            i3 = m(i2);
        }
        if (this.N == 1) {
            recyclerView.a(0, i3, this.f0);
        } else {
            recyclerView.a(i3, 0, this.f0);
        }
    }

    public int b(RecyclerView.a0 a0Var) {
        return p0();
    }

    public int b(int i2, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.N == 0) {
            return 0;
        }
        return c(i2, vVar, a0Var);
    }

    protected int b(View view, float f2) {
        if (this.N == 1) {
            return (int) f2;
        }
        return 0;
    }

    private View a(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i2) {
        if (i2 >= a0Var.b() || i2 < 0) {
            return null;
        }
        try {
            return vVar.d(i2);
        } catch (Exception unused) {
            return a(vVar, a0Var, i2 + 1);
        }
    }

    public View c(int i2) {
        int j2 = j();
        if (j2 == 0) {
            return null;
        }
        for (int i3 = 0; i3 < this.K.size(); i3++) {
            int keyAt = this.K.keyAt(i3);
            if (keyAt < 0) {
                int i4 = keyAt % j2;
                if (i4 == 0) {
                    i4 = -j2;
                }
                if (i4 + j2 == i2) {
                    return this.K.valueAt(i3);
                }
            } else if (i2 == keyAt % j2) {
                return this.K.valueAt(i3);
            }
        }
        return null;
    }

    public boolean a(RecyclerView recyclerView, ArrayList<View> arrayList, int i2, int i3) {
        int Z = Z();
        View c2 = c(Z);
        if (c2 == null) {
            return true;
        }
        if (recyclerView.hasFocus()) {
            int p = p(i2);
            if (p != -1) {
                p.a(recyclerView, this, p == 1 ? Z - 1 : Z + 1);
            }
        } else {
            c2.addFocusables(arrayList, i2, i3);
        }
        return true;
    }

    public void a(RecyclerView.g gVar, RecyclerView.g gVar2) {
        E();
        this.Q = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public int a(RecyclerView.a0 a0Var) {
        return o0();
    }

    public int a(int i2, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.N == 1) {
            return 0;
        }
        return c(i2, vVar, a0Var);
    }

    private boolean a(float f2) {
        return f2 > k0() || f2 < l0();
    }

    protected int a(View view, float f2) {
        if (this.N == 1) {
            return 0;
        }
        return (int) f2;
    }

    public void a(a aVar) {
        this.Y = aVar;
    }

    public int e(RecyclerView.a0 a0Var) {
        return p0();
    }

    private void e(View view, float f2) {
        int a2 = a(view, f2);
        int b2 = b(view, f2);
        if (this.N == 1) {
            int i2 = this.P;
            int i3 = this.O;
            a(view, i2 + a2, i3 + b2, i2 + a2 + this.M, i3 + b2 + this.L);
        } else {
            int i4 = this.O;
            int i5 = this.P;
            a(view, i4 + a2, i5 + b2, i4 + a2 + this.L, i5 + b2 + this.M);
        }
        c(view, f2);
    }
}
