package androidx.constraintlayout.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.solver.f;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.d;
import androidx.constraintlayout.solver.widgets.m.b;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static final String N0 = "ConstraintLayout-2.0.4";
    private static final String O0 = "ConstraintLayout";
    private static final boolean P0 = true;
    private static final boolean Q0 = false;
    private static final boolean R0 = false;
    private static final boolean S0 = false;
    public static final int T0 = 0;
    private d I0;
    private f J0;
    SparseArray<View> o0 = new SparseArray<>();
    private ArrayList<ConstraintHelper> p0 = new ArrayList<>(4);
    protected d q0 = new d();
    private int r0 = 0;
    private int s0 = 0;
    private int t0 = Integer.MAX_VALUE;
    private int u0 = Integer.MAX_VALUE;
    protected boolean v0 = true;
    private int w0 = 257;
    private c x0 = null;
    protected androidx.constraintlayout.widget.a y0 = null;
    private int z0 = -1;
    private HashMap<String, Integer> A0 = new HashMap<>();
    private int B0 = -1;
    private int C0 = -1;
    int D0 = -1;
    int E0 = -1;
    int F0 = 0;
    int G0 = 0;
    private SparseArray<ConstraintWidget> H0 = new SparseArray<>();
    b K0 = new b(this);
    private int L0 = 0;
    private int M0 = 0;

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public static final int A0 = 7;
        public static final int B0 = 1;
        public static final int C0 = 0;
        public static final int D0 = 2;
        public static final int E0 = 0;
        public static final int F0 = 1;
        public static final int G0 = 2;
        public static final int p0 = 0;
        public static final int q0 = 0;
        public static final int r0 = -1;
        public static final int s0 = 0;
        public static final int t0 = 1;
        public static final int u0 = 1;
        public static final int v0 = 2;
        public static final int w0 = 3;
        public static final int x0 = 4;
        public static final int y0 = 5;
        public static final int z0 = 6;
        public float A;
        public String B;
        float C;
        int D;
        public float E;
        public float F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public int N;
        public float O;
        public float P;
        public int Q;
        public int R;
        public int S;
        public boolean T;
        public boolean U;
        public String V;
        boolean W;
        boolean X;
        boolean Y;
        boolean Z;

        /* renamed from: a  reason: collision with root package name */
        public int f564a;
        boolean a0;

        /* renamed from: b  reason: collision with root package name */
        public int f565b;
        boolean b0;

        /* renamed from: c  reason: collision with root package name */
        public float f566c;
        boolean c0;

        /* renamed from: d  reason: collision with root package name */
        public int f567d;
        int d0;
        public int e;
        int e0;
        public int f;
        int f0;
        public int g;
        int g0;
        public int h;
        int h0;
        public int i;
        int i0;
        public int j;
        float j0;
        public int k;
        int k0;
        public int l;
        int l0;
        public int m;
        float m0;
        public int n;
        ConstraintWidget n0;
        public float o;
        public boolean o0;
        public int p;
        public int q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;
        public int w;
        public int x;
        public int y;
        public float z;

        /* loaded from: classes.dex */
        private static class a {
            public static final int A = 26;
            public static final int B = 27;
            public static final int C = 28;
            public static final int D = 29;
            public static final int E = 30;
            public static final int F = 31;
            public static final int G = 32;
            public static final int H = 33;
            public static final int I = 34;
            public static final int J = 35;
            public static final int K = 36;
            public static final int L = 37;
            public static final int M = 38;
            public static final int N = 39;
            public static final int O = 40;
            public static final int P = 41;
            public static final int Q = 42;
            public static final int R = 43;
            public static final int S = 44;
            public static final int T = 45;
            public static final int U = 46;
            public static final int V = 47;
            public static final int W = 48;
            public static final int X = 49;
            public static final int Y = 50;
            public static final int Z = 51;

            /* renamed from: a  reason: collision with root package name */
            public static final int f568a = 0;
            public static final SparseIntArray a0 = new SparseIntArray();

            /* renamed from: b  reason: collision with root package name */
            public static final int f569b = 1;

            /* renamed from: c  reason: collision with root package name */
            public static final int f570c = 2;

            /* renamed from: d  reason: collision with root package name */
            public static final int f571d = 3;
            public static final int e = 4;
            public static final int f = 5;
            public static final int g = 6;
            public static final int h = 7;
            public static final int i = 8;
            public static final int j = 9;
            public static final int k = 10;
            public static final int l = 11;
            public static final int m = 12;
            public static final int n = 13;
            public static final int o = 14;
            public static final int p = 15;
            public static final int q = 16;
            public static final int r = 17;
            public static final int s = 18;
            public static final int t = 19;
            public static final int u = 20;
            public static final int v = 21;
            public static final int w = 22;
            public static final int x = 23;
            public static final int y = 24;
            public static final int z = 25;

            static {
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                a0.append(R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                a0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
            }

            private a() {
            }
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f564a = -1;
            this.f565b = -1;
            this.f566c = -1.0f;
            this.f567d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = true;
            this.X = true;
            this.Y = false;
            this.Z = false;
            this.a0 = false;
            this.b0 = false;
            this.c0 = false;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = 0.5f;
            this.n0 = new ConstraintWidget();
            this.o0 = false;
            this.f564a = layoutParams.f564a;
            this.f565b = layoutParams.f565b;
            this.f566c = layoutParams.f566c;
            this.f567d = layoutParams.f567d;
            this.e = layoutParams.e;
            this.f = layoutParams.f;
            this.g = layoutParams.g;
            this.h = layoutParams.h;
            this.i = layoutParams.i;
            this.j = layoutParams.j;
            this.k = layoutParams.k;
            this.l = layoutParams.l;
            this.m = layoutParams.m;
            this.n = layoutParams.n;
            this.o = layoutParams.o;
            this.p = layoutParams.p;
            this.q = layoutParams.q;
            this.r = layoutParams.r;
            this.s = layoutParams.s;
            this.t = layoutParams.t;
            this.u = layoutParams.u;
            this.v = layoutParams.v;
            this.w = layoutParams.w;
            this.x = layoutParams.x;
            this.y = layoutParams.y;
            this.z = layoutParams.z;
            this.A = layoutParams.A;
            this.B = layoutParams.B;
            this.C = layoutParams.C;
            this.D = layoutParams.D;
            this.E = layoutParams.E;
            this.F = layoutParams.F;
            this.G = layoutParams.G;
            this.H = layoutParams.H;
            this.T = layoutParams.T;
            this.U = layoutParams.U;
            this.I = layoutParams.I;
            this.J = layoutParams.J;
            this.K = layoutParams.K;
            this.M = layoutParams.M;
            this.L = layoutParams.L;
            this.N = layoutParams.N;
            this.O = layoutParams.O;
            this.P = layoutParams.P;
            this.Q = layoutParams.Q;
            this.R = layoutParams.R;
            this.S = layoutParams.S;
            this.W = layoutParams.W;
            this.X = layoutParams.X;
            this.Y = layoutParams.Y;
            this.Z = layoutParams.Z;
            this.d0 = layoutParams.d0;
            this.e0 = layoutParams.e0;
            this.f0 = layoutParams.f0;
            this.g0 = layoutParams.g0;
            this.h0 = layoutParams.h0;
            this.i0 = layoutParams.i0;
            this.j0 = layoutParams.j0;
            this.V = layoutParams.V;
            this.n0 = layoutParams.n0;
        }

        public void a(String str) {
            this.n0.a(str);
        }

        public ConstraintWidget b() {
            return this.n0;
        }

        public void c() {
            ConstraintWidget constraintWidget = this.n0;
            if (constraintWidget != null) {
                constraintWidget.h0();
            }
        }

        public void d() {
            this.Z = false;
            this.W = true;
            this.X = true;
            if (((ViewGroup.MarginLayoutParams) this).width == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            if (((ViewGroup.MarginLayoutParams) this).height == -2 && this.U) {
                this.X = false;
                if (this.J == 0) {
                    this.J = 1;
                }
            }
            if (((ViewGroup.MarginLayoutParams) this).width == 0 || ((ViewGroup.MarginLayoutParams) this).width == -1) {
                this.W = false;
                if (((ViewGroup.MarginLayoutParams) this).width == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.T = true;
                }
            }
            if (((ViewGroup.MarginLayoutParams) this).height == 0 || ((ViewGroup.MarginLayoutParams) this).height == -1) {
                this.X = false;
                if (((ViewGroup.MarginLayoutParams) this).height == 0 && this.J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.U = true;
                }
            }
            if (this.f566c != -1.0f || this.f564a != -1 || this.f565b != -1) {
                this.Z = true;
                this.W = true;
                this.X = true;
                if (!(this.n0 instanceof androidx.constraintlayout.solver.widgets.f)) {
                    this.n0 = new androidx.constraintlayout.solver.widgets.f();
                }
                ((androidx.constraintlayout.solver.widgets.f) this.n0).E(this.S);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00a0  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void resolveLayoutDirection(int r7) {
            /*
                Method dump skipped, instructions count: 271
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.resolveLayoutDirection(int):void");
        }

        public String a() {
            return this.V;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i;
            this.f564a = -1;
            this.f565b = -1;
            this.f566c = -1.0f;
            this.f567d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = true;
            this.X = true;
            this.Y = false;
            this.Z = false;
            this.a0 = false;
            this.b0 = false;
            this.c0 = false;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = 0.5f;
            this.n0 = new ConstraintWidget();
            this.o0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                switch (a.a0.get(index)) {
                    case 1:
                        this.S = obtainStyledAttributes.getInt(index, this.S);
                        break;
                    case 2:
                        this.m = obtainStyledAttributes.getResourceId(index, this.m);
                        if (this.m == -1) {
                            this.m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.n = obtainStyledAttributes.getDimensionPixelSize(index, this.n);
                        break;
                    case 4:
                        this.o = obtainStyledAttributes.getFloat(index, this.o) % 360.0f;
                        float f = this.o;
                        if (f < 0.0f) {
                            this.o = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f564a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f564a);
                        break;
                    case 6:
                        this.f565b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f565b);
                        break;
                    case 7:
                        this.f566c = obtainStyledAttributes.getFloat(index, this.f566c);
                        break;
                    case 8:
                        this.f567d = obtainStyledAttributes.getResourceId(index, this.f567d);
                        if (this.f567d == -1) {
                            this.f567d = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        this.e = obtainStyledAttributes.getResourceId(index, this.e);
                        if (this.e == -1) {
                            this.e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        this.f = obtainStyledAttributes.getResourceId(index, this.f);
                        if (this.f == -1) {
                            this.f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        this.g = obtainStyledAttributes.getResourceId(index, this.g);
                        if (this.g == -1) {
                            this.g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        this.h = obtainStyledAttributes.getResourceId(index, this.h);
                        if (this.h == -1) {
                            this.h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        this.i = obtainStyledAttributes.getResourceId(index, this.i);
                        if (this.i == -1) {
                            this.i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        this.j = obtainStyledAttributes.getResourceId(index, this.j);
                        if (this.j == -1) {
                            this.j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        this.k = obtainStyledAttributes.getResourceId(index, this.k);
                        if (this.k == -1) {
                            this.k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        this.l = obtainStyledAttributes.getResourceId(index, this.l);
                        if (this.l == -1) {
                            this.l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        this.p = obtainStyledAttributes.getResourceId(index, this.p);
                        if (this.p == -1) {
                            this.p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        this.q = obtainStyledAttributes.getResourceId(index, this.q);
                        if (this.q == -1) {
                            this.q = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        this.r = obtainStyledAttributes.getResourceId(index, this.r);
                        if (this.r == -1) {
                            this.r = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        this.s = obtainStyledAttributes.getResourceId(index, this.s);
                        if (this.s == -1) {
                            this.s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.t = obtainStyledAttributes.getDimensionPixelSize(index, this.t);
                        break;
                    case 22:
                        this.u = obtainStyledAttributes.getDimensionPixelSize(index, this.u);
                        break;
                    case 23:
                        this.v = obtainStyledAttributes.getDimensionPixelSize(index, this.v);
                        break;
                    case 24:
                        this.w = obtainStyledAttributes.getDimensionPixelSize(index, this.w);
                        break;
                    case 25:
                        this.x = obtainStyledAttributes.getDimensionPixelSize(index, this.x);
                        break;
                    case 26:
                        this.y = obtainStyledAttributes.getDimensionPixelSize(index, this.y);
                        break;
                    case 27:
                        this.T = obtainStyledAttributes.getBoolean(index, this.T);
                        break;
                    case 28:
                        this.U = obtainStyledAttributes.getBoolean(index, this.U);
                        break;
                    case 29:
                        this.z = obtainStyledAttributes.getFloat(index, this.z);
                        break;
                    case 30:
                        this.A = obtainStyledAttributes.getFloat(index, this.A);
                        break;
                    case 31:
                        this.I = obtainStyledAttributes.getInt(index, 0);
                        if (this.I == 1) {
                            Log.e(ConstraintLayout.O0, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        this.J = obtainStyledAttributes.getInt(index, 0);
                        if (this.J == 1) {
                            Log.e(ConstraintLayout.O0, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        break;
                    case 36:
                        try {
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.N) == -2) {
                                this.N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.P = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.P));
                        this.J = 2;
                        break;
                    case 44:
                        this.B = obtainStyledAttributes.getString(index);
                        this.C = Float.NaN;
                        this.D = -1;
                        String str = this.B;
                        if (str != null) {
                            int length = str.length();
                            int indexOf = this.B.indexOf(44);
                            if (indexOf <= 0 || indexOf >= length - 1) {
                                i = 0;
                            } else {
                                String substring = this.B.substring(0, indexOf);
                                if (substring.equalsIgnoreCase(ExifInterface.T4)) {
                                    this.D = 0;
                                } else if (substring.equalsIgnoreCase("H")) {
                                    this.D = 1;
                                }
                                i = indexOf + 1;
                            }
                            int indexOf2 = this.B.indexOf(58);
                            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                String substring2 = this.B.substring(i);
                                if (substring2.length() > 0) {
                                    this.C = Float.parseFloat(substring2);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                String substring3 = this.B.substring(i, indexOf2);
                                String substring4 = this.B.substring(indexOf2 + 1);
                                if (substring3.length() > 0 && substring4.length() > 0) {
                                    try {
                                        float parseFloat = Float.parseFloat(substring3);
                                        float parseFloat2 = Float.parseFloat(substring4);
                                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                            if (this.D == 1) {
                                                this.C = Math.abs(parseFloat2 / parseFloat);
                                                break;
                                            } else {
                                                this.C = Math.abs(parseFloat / parseFloat2);
                                                break;
                                            }
                                        }
                                    } catch (NumberFormatException unused5) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            break;
                        }
                        break;
                    case 45:
                        this.E = obtainStyledAttributes.getFloat(index, this.E);
                        break;
                    case 46:
                        this.F = obtainStyledAttributes.getFloat(index, this.F);
                        break;
                    case 47:
                        this.G = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 48:
                        this.H = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 49:
                        this.Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                        break;
                    case 50:
                        this.R = obtainStyledAttributes.getDimensionPixelOffset(index, this.R);
                        break;
                    case 51:
                        this.V = obtainStyledAttributes.getString(index);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
            d();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f564a = -1;
            this.f565b = -1;
            this.f566c = -1.0f;
            this.f567d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = true;
            this.X = true;
            this.Y = false;
            this.Z = false;
            this.a0 = false;
            this.b0 = false;
            this.c0 = false;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = 0.5f;
            this.n0 = new ConstraintWidget();
            this.o0 = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f564a = -1;
            this.f565b = -1;
            this.f566c = -1.0f;
            this.f567d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = true;
            this.X = true;
            this.Y = false;
            this.Z = false;
            this.a0 = false;
            this.b0 = false;
            this.c0 = false;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = -1;
            this.j0 = 0.5f;
            this.n0 = new ConstraintWidget();
            this.o0 = false;
        }
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f572a = new int[ConstraintWidget.DimensionBehaviour.values().length];

        static {
            try {
                f572a[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f572a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f572a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f572a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        a((AttributeSet) null, 0, 0);
    }

    private boolean d() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z) {
            c();
        }
        return z;
    }

    private int getPaddingWidth() {
        int i = 0;
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        if (Build.VERSION.SDK_INT >= 17) {
            i = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        }
        return i > 0 ? i : max;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (Build.VERSION.SDK_INT < 14) {
            onViewAdded(view);
        }
    }

    protected void c(int i) {
        this.y0 = new androidx.constraintlayout.widget.a(getContext(), this, i);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.p0;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.p0.get(i).f(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((parseInt / 1080.0f) * width);
                        int i4 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(androidx.core.d.b.a.f878c);
                        float f = i3;
                        float f2 = i4;
                        float f3 = i3 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i4 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        b();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.u0;
    }

    public int getMaxWidth() {
        return this.t0;
    }

    public int getMinHeight() {
        return this.s0;
    }

    public int getMinWidth() {
        return this.r0;
    }

    public int getOptimizationLevel() {
        return this.q0.s0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            ConstraintWidget constraintWidget = layoutParams.n0;
            if ((childAt.getVisibility() != 8 || layoutParams.Z || layoutParams.a0 || layoutParams.c0 || isInEditMode) && !layoutParams.b0) {
                int Q = constraintWidget.Q();
                int R = constraintWidget.R();
                int P = constraintWidget.P() + Q;
                int o = constraintWidget.o() + R;
                childAt.layout(Q, R, P, o);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(Q, R, P, o);
                }
            }
        }
        int size = this.p0.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.p0.get(i6).d(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.v0) {
            int childCount = getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                } else if (getChildAt(i3).isLayoutRequested()) {
                    this.v0 = true;
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (!this.v0) {
            if (this.L0 == i && this.M0 == i2) {
                a(i, i2, this.q0.P(), this.q0.o(), this.q0.A0(), this.q0.y0());
                return;
            } else if (this.L0 == i && View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.M0) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i2) >= this.q0.o()) {
                this.L0 = i;
                this.M0 = i2;
                a(i, i2, this.q0.P(), this.q0.o(), this.q0.A0(), this.q0.y0());
                return;
            }
        }
        this.L0 = i;
        this.M0 = i2;
        this.q0.i(a());
        if (this.v0) {
            this.v0 = false;
            if (d()) {
                this.q0.B0();
            }
        }
        a(this.q0, this.w0, i, i2);
        a(i, i2, this.q0.P(), this.q0.o(), this.q0.A0(), this.q0.y0());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewAdded(view);
        }
        ConstraintWidget a2 = a(view);
        if ((view instanceof Guideline) && !(a2 instanceof androidx.constraintlayout.solver.widgets.f)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            layoutParams.n0 = new androidx.constraintlayout.solver.widgets.f();
            layoutParams.Z = true;
            ((androidx.constraintlayout.solver.widgets.f) layoutParams.n0).E(layoutParams.S);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.b();
            ((LayoutParams) view.getLayoutParams()).a0 = true;
            if (!this.p0.contains(constraintHelper)) {
                this.p0.add(constraintHelper);
            }
        }
        this.o0.put(view.getId(), view);
        this.v0 = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.o0.remove(view.getId());
        this.q0.c(a(view));
        this.p0.remove(view);
        this.v0 = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (Build.VERSION.SDK_INT < 14) {
            onViewRemoved(view);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        b();
        super.requestLayout();
    }

    public void setConstraintSet(c cVar) {
        this.x0 = cVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.o0.remove(getId());
        super.setId(i);
        this.o0.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i != this.u0) {
            this.u0 = i;
            requestLayout();
        }
    }

    public void setMaxWidth(int i) {
        if (i != this.t0) {
            this.t0 = i;
            requestLayout();
        }
    }

    public void setMinHeight(int i) {
        if (i != this.s0) {
            this.s0 = i;
            requestLayout();
        }
    }

    public void setMinWidth(int i) {
        if (i != this.r0) {
            this.r0 = i;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(d dVar) {
        this.I0 = dVar;
        androidx.constraintlayout.widget.a aVar = this.y0;
        if (aVar != null) {
            aVar.a(dVar);
        }
    }

    public void setOptimizationLevel(int i) {
        this.w0 = i;
        this.q0.A(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    private void c() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ConstraintWidget a2 = a(getChildAt(i));
            if (a2 != null) {
                a2.h0();
            }
        }
        if (isInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    a(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    d(childAt.getId()).a(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.z0 != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.z0 && (childAt2 instanceof Constraints)) {
                    this.x0 = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        c cVar = this.x0;
        if (cVar != null) {
            cVar.a(this, true);
        }
        this.q0.o0();
        int size = this.p0.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                this.p0.get(i4).g(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).b(this);
            }
        }
        this.H0.clear();
        this.H0.put(0, this.q0);
        this.H0.put(getId(), this.q0);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.H0.put(childAt4.getId(), a(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            ConstraintWidget a3 = a(childAt5);
            if (a3 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.q0.a(a3);
                a(isInEditMode, childAt5, a3, layoutParams, this.H0);
            }
        }
    }

    public void a(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.A0 == null) {
                this.A0 = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.A0.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public void b(int i) {
        if (i != 0) {
            try {
                this.y0 = new androidx.constraintlayout.widget.a(getContext(), this, i);
            } catch (Resources.NotFoundException unused) {
                this.y0 = null;
            }
        } else {
            this.y0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    private void b() {
        this.v0 = true;
        this.B0 = -1;
        this.C0 = -1;
        this.D0 = -1;
        this.E0 = -1;
        this.F0 = 0;
        this.G0 = 0;
    }

    private final ConstraintWidget d(int i) {
        if (i == 0) {
            return this.q0;
        }
        View view = this.o0.get(i);
        if (view == null && (view = findViewById(i)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.q0;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).n0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements b.AbstractC0010b {

        /* renamed from: a  reason: collision with root package name */
        ConstraintLayout f573a;

        /* renamed from: b  reason: collision with root package name */
        int f574b;

        /* renamed from: c  reason: collision with root package name */
        int f575c;

        /* renamed from: d  reason: collision with root package name */
        int f576d;
        int e;
        int f;
        int g;

        public b(ConstraintLayout constraintLayout) {
            this.f573a = constraintLayout;
        }

        public void a(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f574b = i3;
            this.f575c = i4;
            this.f576d = i5;
            this.e = i6;
            this.f = i;
            this.g = i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:188:0x0297  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x029d  */
        /* JADX WARN: Removed duplicated region for block: B:191:0x02a2  */
        @Override // androidx.constraintlayout.solver.widgets.m.b.AbstractC0010b
        @android.annotation.SuppressLint({"WrongCall"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a(androidx.constraintlayout.solver.widgets.ConstraintWidget r18, androidx.constraintlayout.solver.widgets.m.b.a r19) {
            /*
                Method dump skipped, instructions count: 744
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.a(androidx.constraintlayout.solver.widgets.ConstraintWidget, androidx.constraintlayout.solver.widgets.m.b$a):void");
        }

        private boolean a(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
            }
            return false;
        }

        @Override // androidx.constraintlayout.solver.widgets.m.b.AbstractC0010b
        public final void a() {
            int childCount = this.f573a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f573a.getChildAt(i);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).a(this.f573a);
                }
            }
            int size = this.f573a.p0.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((ConstraintHelper) this.f573a.p0.get(i2)).e(this.f573a);
                }
            }
        }
    }

    public Object a(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.A0;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.A0.get(str);
    }

    private void a(AttributeSet attributeSet, int i, int i2) {
        this.q0.a(this);
        this.q0.a((b.AbstractC0010b) this.K0);
        this.o0.put(getId(), this);
        this.x0 = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ConstraintLayout_Layout, i, i2);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.r0 = obtainStyledAttributes.getDimensionPixelOffset(index, this.r0);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.s0 = obtainStyledAttributes.getDimensionPixelOffset(index, this.s0);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.t0 = obtainStyledAttributes.getDimensionPixelOffset(index, this.t0);
                } else if (index == R.styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.u0 = obtainStyledAttributes.getDimensionPixelOffset(index, this.u0);
                } else if (index == R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.w0 = obtainStyledAttributes.getInt(index, this.w0);
                } else if (index == R.styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            c(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.y0 = null;
                        }
                    }
                } else if (index == R.styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        this.x0 = new c();
                        this.x0.b(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.x0 = null;
                    }
                    this.z0 = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.q0.A(this.w0);
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r20, android.view.View r21, androidx.constraintlayout.solver.widgets.ConstraintWidget r22, androidx.constraintlayout.widget.ConstraintLayout.LayoutParams r23, android.util.SparseArray<androidx.constraintlayout.solver.widgets.ConstraintWidget> r24) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a(boolean, android.view.View, androidx.constraintlayout.solver.widgets.ConstraintWidget, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams, android.util.SparseArray):void");
    }

    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(attributeSet, i, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(attributeSet, i, i2);
    }

    public final ConstraintWidget a(View view) {
        if (view == this) {
            return this.q0;
        }
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).n0;
    }

    public void a(f fVar) {
        this.J0 = fVar;
        this.q0.a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(d dVar, int i, int i2, int i3) {
        int i4;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i5 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.K0.a(i2, i3, max, max2, paddingWidth, i5);
        if (Build.VERSION.SDK_INT >= 17) {
            i4 = Math.max(0, getPaddingStart());
            int max3 = Math.max(0, getPaddingEnd());
            if (i4 <= 0 && max3 <= 0) {
                i4 = Math.max(0, getPaddingLeft());
            } else if (a()) {
                i4 = max3;
            }
        } else {
            i4 = Math.max(0, getPaddingLeft());
        }
        int i6 = size - paddingWidth;
        int i7 = size2 - i5;
        a(dVar, mode, i6, mode2, i7);
        dVar.a(i, mode, i6, mode2, i7, this.B0, this.C0, i4, max);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        b bVar = this.K0;
        int i5 = bVar.e;
        int i6 = i3 + bVar.f576d;
        int i7 = i4 + i5;
        if (Build.VERSION.SDK_INT >= 11) {
            int resolveSizeAndState = ViewGroup.resolveSizeAndState(i6, i, 0);
            int resolveSizeAndState2 = ViewGroup.resolveSizeAndState(i7, i2, 0);
            int i8 = resolveSizeAndState & ViewCompat.s;
            int i9 = resolveSizeAndState2 & ViewCompat.s;
            int min = Math.min(this.t0, i8);
            int min2 = Math.min(this.u0, i9);
            if (z) {
                min |= 16777216;
            }
            if (z2) {
                min2 |= 16777216;
            }
            setMeasuredDimension(min, min2);
            this.B0 = min;
            this.C0 = min2;
            return;
        }
        setMeasuredDimension(i6, i7);
        this.B0 = i6;
        this.C0 = i7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a() {
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    protected void a(d dVar, int i, int i2, int i3, int i4) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        b bVar = this.K0;
        int i5 = bVar.e;
        int i6 = bVar.f576d;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i == Integer.MIN_VALUE) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.r0);
            }
        } else if (i == 0) {
            dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.r0);
            }
            i2 = 0;
        } else if (i != 1073741824) {
            dimensionBehaviour = dimensionBehaviour2;
            i2 = 0;
        } else {
            i2 = Math.min(this.t0 - i6, i2);
            dimensionBehaviour = dimensionBehaviour2;
        }
        if (i3 == Integer.MIN_VALUE) {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.s0);
            }
        } else if (i3 != 0) {
            if (i3 == 1073741824) {
                i4 = Math.min(this.u0 - i5, i4);
            }
            i4 = 0;
        } else {
            dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.s0);
            }
            i4 = 0;
        }
        if (!(i2 == dVar.P() && i4 == dVar.o())) {
            dVar.x0();
        }
        dVar.x(0);
        dVar.y(0);
        dVar.r(this.t0 - i6);
        dVar.q(this.u0 - i5);
        dVar.t(0);
        dVar.s(0);
        dVar.a(dimensionBehaviour);
        dVar.w(i2);
        dVar.b(dimensionBehaviour2);
        dVar.o(i4);
        dVar.t(this.r0 - i6);
        dVar.s(this.s0 - i5);
    }

    public void a(int i, int i2, int i3) {
        androidx.constraintlayout.widget.a aVar = this.y0;
        if (aVar != null) {
            aVar.b(i, i2, i3);
        }
    }

    public View a(int i) {
        return this.o0.get(i);
    }
}
