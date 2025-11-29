package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: androidx.constraintlayout.solver.widgets.e */
/* loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* renamed from: a */
    public static final int f3278a = 0;

    /* renamed from: aY */
    public static final int f3279aY = 2;

    /* renamed from: aZ */
    public static final int f3280aZ = 3;

    /* renamed from: b */
    public static final int f3281b = 1;

    /* renamed from: ba */
    public static final int f3282ba = 0;

    /* renamed from: bb */
    public static final int f3283bb = 1;

    /* renamed from: bc */
    public static final int f3284bc = 2;

    /* renamed from: c */
    public static final int f3285c = 2;

    /* renamed from: d */
    public static final int f3286d = 0;

    /* renamed from: e */
    public static final int f3287e = 1;

    /* renamed from: bE */
    private ConstraintWidget[] f3292bE;

    /* renamed from: bh */
    private int f3294bh = -1;

    /* renamed from: bi */
    private int f3295bi = -1;

    /* renamed from: bj */
    private int f3296bj = -1;

    /* renamed from: bk */
    private int f3297bk = -1;

    /* renamed from: bl */
    private int f3298bl = -1;

    /* renamed from: bm */
    private int f3299bm = -1;

    /* renamed from: bn */
    private float f3300bn = 0.5f;

    /* renamed from: bo */
    private float f3301bo = 0.5f;

    /* renamed from: bp */
    private float f3302bp = 0.5f;

    /* renamed from: bq */
    private float f3303bq = 0.5f;

    /* renamed from: br */
    private float f3304br = 0.5f;

    /* renamed from: bs */
    private float f3305bs = 0.5f;

    /* renamed from: bt */
    private int f3306bt = 0;

    /* renamed from: bu */
    private int f3307bu = 0;

    /* renamed from: bv */
    private int f3308bv = 2;

    /* renamed from: bw */
    private int f3309bw = 2;

    /* renamed from: bx */
    private int f3310bx = 0;

    /* renamed from: by */
    private int f3311by = -1;

    /* renamed from: bz */
    private int f3312bz = 0;

    /* renamed from: bA */
    private ArrayList<C0405a> f3288bA = new ArrayList<>();

    /* renamed from: bB */
    private ConstraintWidget[] f3289bB = null;

    /* renamed from: bC */
    private ConstraintWidget[] f3290bC = null;

    /* renamed from: bD */
    private int[] f3291bD = null;

    /* renamed from: bF */
    private int f3293bF = 0;

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40785a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo40785a(constraintWidget, hashMap);
        Flow eVar = (Flow) constraintWidget;
        this.f3294bh = eVar.f3294bh;
        this.f3295bi = eVar.f3295bi;
        this.f3296bj = eVar.f3296bj;
        this.f3297bk = eVar.f3297bk;
        this.f3298bl = eVar.f3298bl;
        this.f3299bm = eVar.f3299bm;
        this.f3300bn = eVar.f3300bn;
        this.f3301bo = eVar.f3301bo;
        this.f3302bp = eVar.f3302bp;
        this.f3303bq = eVar.f3303bq;
        this.f3304br = eVar.f3304br;
        this.f3305bs = eVar.f3305bs;
        this.f3306bt = eVar.f3306bt;
        this.f3307bu = eVar.f3307bu;
        this.f3308bv = eVar.f3308bv;
        this.f3309bw = eVar.f3309bw;
        this.f3310bx = eVar.f3310bx;
        this.f3311by = eVar.f3311by;
        this.f3312bz = eVar.f3312bz;
    }

    /* renamed from: a */
    public void m40856a(int i) {
        this.f3312bz = i;
    }

    /* renamed from: b */
    public void m40851b(int i) {
        this.f3296bj = i;
    }

    /* renamed from: B */
    public void m40867B(int i) {
        this.f3297bk = i;
    }

    /* renamed from: C */
    public void m40866C(int i) {
        this.f3298bl = i;
    }

    /* renamed from: D */
    public void m40865D(int i) {
        this.f3299bm = i;
    }

    /* renamed from: E */
    public void m40864E(int i) {
        this.f3294bh = i;
    }

    /* renamed from: F */
    public void m40863F(int i) {
        this.f3295bi = i;
    }

    /* renamed from: e */
    public void m40843e(float f) {
        this.f3300bn = f;
    }

    /* renamed from: f */
    public void m40841f(float f) {
        this.f3301bo = f;
    }

    /* renamed from: g */
    public void m40839g(float f) {
        this.f3302bp = f;
    }

    /* renamed from: h */
    public void m40837h(float f) {
        this.f3303bq = f;
    }

    /* renamed from: i */
    public void m40835i(float f) {
        this.f3304br = f;
    }

    /* renamed from: j */
    public void m40832j(float f) {
        this.f3305bs = f;
    }

    /* renamed from: G */
    public void m40862G(int i) {
        this.f3308bv = i;
    }

    /* renamed from: H */
    public void m40861H(int i) {
        this.f3309bw = i;
    }

    /* renamed from: I */
    public void m40860I(int i) {
        this.f3310bx = i;
    }

    /* renamed from: J */
    public void m40859J(int i) {
        this.f3306bt = i;
    }

    /* renamed from: K */
    public void m40858K(int i) {
        this.f3307bu = i;
    }

    /* renamed from: L */
    public void m40857L(int i) {
        this.f3311by = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final int m40855a(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (constraintWidget.f3008G == 0) {
                return 0;
            }
            if (constraintWidget.f3008G == 2) {
                int i2 = (int) (constraintWidget.f3013L * i);
                if (i2 != constraintWidget.m41142I()) {
                    constraintWidget.m41065e(true);
                    m40767a(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i2, constraintWidget.m41089ak(), constraintWidget.m41139L());
                }
                return i2;
            } else if (constraintWidget.f3008G == 1) {
                return constraintWidget.m41142I();
            } else {
                if (constraintWidget.f3008G == 3) {
                    return (int) ((constraintWidget.m41139L() * constraintWidget.f3061ao) + 0.5f);
                }
            }
        }
        return constraintWidget.m41142I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final int m40850b(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m41089ak() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (constraintWidget.f3009H == 0) {
                return 0;
            }
            if (constraintWidget.f3009H == 2) {
                int i2 = (int) (constraintWidget.f3016O * i);
                if (i2 != constraintWidget.m41139L()) {
                    constraintWidget.m41065e(true);
                    m40767a(constraintWidget, constraintWidget.m41090aj(), constraintWidget.m41142I(), ConstraintWidget.DimensionBehaviour.FIXED, i2);
                }
                return i2;
            } else if (constraintWidget.f3009H == 1) {
                return constraintWidget.m41139L();
            } else {
                if (constraintWidget.f3009H == 3) {
                    return (int) ((constraintWidget.m41142I() * constraintWidget.f3061ao) + 0.5f);
                }
            }
        }
        return constraintWidget.m41139L();
    }

    @Override // androidx.constraintlayout.solver.widgets.VirtualLayout
    /* renamed from: b */
    public void mo40760b(int i, int i2, int i3, int i4) {
        int i5;
        ConstraintWidget[] constraintWidgetArr;
        int[] iArr;
        boolean z;
        char c;
        if (this.f3346be <= 0 || m40762as()) {
            int f = m40758f();
            int g = m40757g();
            int b = m40761b();
            int c2 = m40759c();
            int[] iArr2 = new int[2];
            int i6 = (i2 - f) - g;
            if (this.f3312bz == 1) {
                i6 = (i4 - b) - c2;
            }
            if (this.f3312bz == 0) {
                if (this.f3294bh == -1) {
                    this.f3294bh = 0;
                }
                if (this.f3295bi == -1) {
                    this.f3295bi = 0;
                }
            } else {
                if (this.f3294bh == -1) {
                    this.f3294bh = 0;
                }
                if (this.f3295bi == -1) {
                    this.f3295bi = 0;
                }
            }
            ConstraintWidget[] constraintWidgetArr2 = this.f3345bd;
            int i7 = 0;
            for (int i8 = 0; i8 < this.f3346be; i8++) {
                if (this.f3345bd[i8].m41146E() == 8) {
                    i7++;
                }
            }
            int i9 = this.f3346be;
            if (i7 > 0) {
                ConstraintWidget[] constraintWidgetArr3 = new ConstraintWidget[this.f3346be - i7];
                i5 = 0;
                for (int i10 = 0; i10 < this.f3346be; i10++) {
                    ConstraintWidget constraintWidget = this.f3345bd[i10];
                    if (constraintWidget.m41146E() != 8) {
                        constraintWidgetArr3[i5] = constraintWidget;
                        i5++;
                    }
                }
                constraintWidgetArr = constraintWidgetArr3;
            } else {
                i5 = i9;
                constraintWidgetArr = constraintWidgetArr2;
            }
            this.f3292bE = constraintWidgetArr;
            this.f3293bF = i5;
            switch (this.f3310bx) {
                case 0:
                    iArr = iArr2;
                    z = true;
                    m40847b(constraintWidgetArr, i5, this.f3312bz, i6, iArr2);
                    c = 0;
                    break;
                case 1:
                    iArr = iArr2;
                    z = true;
                    m40852a(constraintWidgetArr, i5, this.f3312bz, i6, iArr2);
                    c = 0;
                    break;
                case 2:
                    z = true;
                    iArr = iArr2;
                    m40845c(constraintWidgetArr, i5, this.f3312bz, i6, iArr2);
                    c = 0;
                    break;
                default:
                    iArr = iArr2;
                    z = true;
                    c = 0;
                    break;
            }
            int i11 = iArr[c] + f + g;
            char c3 = z ? 1 : 0;
            char c4 = z ? 1 : 0;
            char c5 = z ? 1 : 0;
            char c6 = z ? 1 : 0;
            char c7 = z ? 1 : 0;
            char c8 = z ? 1 : 0;
            int i12 = iArr[c3] + b + c2;
            if (i == 1073741824) {
                i11 = i2;
            } else if (i == Integer.MIN_VALUE) {
                i11 = Math.min(i11, i2);
            } else if (i != 0) {
                i11 = 0;
            }
            if (i3 == 1073741824) {
                i12 = i4;
            } else if (i3 == Integer.MIN_VALUE) {
                i12 = Math.min(i12, i4);
            } else if (i3 != 0) {
                i12 = 0;
            }
            m40753k(i11, i12);
            m41041p(i11);
            m41039q(i12);
            if (this.f3346be <= 0) {
                z = false;
            }
            m40755h(z);
            return;
        }
        m40753k(0, 0);
        m40755h(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Flow.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.e$a */
    /* loaded from: classes.dex */
    public class C0405a {

        /* renamed from: c */
        private int f3315c;

        /* renamed from: e */
        private ConstraintAnchor f3317e;

        /* renamed from: f */
        private ConstraintAnchor f3318f;

        /* renamed from: g */
        private ConstraintAnchor f3319g;

        /* renamed from: h */
        private ConstraintAnchor f3320h;

        /* renamed from: i */
        private int f3321i;

        /* renamed from: j */
        private int f3322j;

        /* renamed from: k */
        private int f3323k;

        /* renamed from: l */
        private int f3324l;

        /* renamed from: r */
        private int f3330r;

        /* renamed from: d */
        private ConstraintWidget f3316d = null;

        /* renamed from: a */
        int f3313a = 0;

        /* renamed from: m */
        private int f3325m = 0;

        /* renamed from: n */
        private int f3326n = 0;

        /* renamed from: o */
        private int f3327o = 0;

        /* renamed from: p */
        private int f3328p = 0;

        /* renamed from: q */
        private int f3329q = 0;

        public C0405a(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.f3315c = 0;
            this.f3321i = 0;
            this.f3322j = 0;
            this.f3323k = 0;
            this.f3324l = 0;
            this.f3330r = 0;
            this.f3315c = i;
            this.f3317e = constraintAnchor;
            this.f3318f = constraintAnchor2;
            this.f3319g = constraintAnchor3;
            this.f3320h = constraintAnchor4;
            this.f3321i = Flow.this.m40758f();
            this.f3322j = Flow.this.m40761b();
            this.f3323k = Flow.this.m40757g();
            this.f3324l = Flow.this.m40759c();
            this.f3330r = i2;
        }

        /* renamed from: a */
        public void m40820a(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.f3315c = i;
            this.f3317e = constraintAnchor;
            this.f3318f = constraintAnchor2;
            this.f3319g = constraintAnchor3;
            this.f3320h = constraintAnchor4;
            this.f3321i = i2;
            this.f3322j = i3;
            this.f3323k = i4;
            this.f3324l = i5;
            this.f3330r = i6;
        }

        /* renamed from: a */
        public void m40822a() {
            this.f3313a = 0;
            this.f3316d = null;
            this.f3325m = 0;
            this.f3326n = 0;
            this.f3327o = 0;
            this.f3328p = 0;
            this.f3329q = 0;
        }

        /* renamed from: a */
        public void m40821a(int i) {
            this.f3327o = i;
        }

        /* renamed from: b */
        public int m40816b() {
            if (this.f3315c == 0) {
                return this.f3325m - Flow.this.f3306bt;
            }
            return this.f3325m;
        }

        /* renamed from: c */
        public int m40814c() {
            if (this.f3315c == 1) {
                return this.f3326n - Flow.this.f3307bu;
            }
            return this.f3326n;
        }

        /* renamed from: a */
        public void m40819a(ConstraintWidget constraintWidget) {
            int i = 0;
            if (this.f3315c == 0) {
                int a = Flow.this.m40855a(constraintWidget, this.f3330r);
                if (constraintWidget.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3329q++;
                    a = 0;
                }
                i = Flow.this.f3306bt;
                if (constraintWidget.m41146E() != 8) {
                }
                this.f3325m += a + i;
                int b = Flow.this.m40850b(constraintWidget, this.f3330r);
                if (this.f3316d == null || this.f3313a < b) {
                    this.f3316d = constraintWidget;
                    this.f3313a = b;
                    this.f3326n = b;
                }
            } else {
                int a2 = Flow.this.m40855a(constraintWidget, this.f3330r);
                int b2 = Flow.this.m40850b(constraintWidget, this.f3330r);
                if (constraintWidget.m41089ak() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3329q++;
                    b2 = 0;
                }
                i = Flow.this.f3307bu;
                if (constraintWidget.m41146E() != 8) {
                }
                this.f3326n += b2 + i;
                if (this.f3316d == null || this.f3313a < a2) {
                    this.f3316d = constraintWidget;
                    this.f3313a = a2;
                    this.f3325m = a2;
                }
            }
            this.f3328p++;
        }

        /* renamed from: a */
        public void m40817a(boolean z, int i, boolean z2) {
            ConstraintWidget constraintWidget;
            int i2 = this.f3328p;
            for (int i3 = 0; i3 < i2 && this.f3327o + i3 < Flow.this.f3293bF; i3++) {
                ConstraintWidget constraintWidget2 = Flow.this.f3292bE[this.f3327o + i3];
                if (constraintWidget2 != null) {
                    constraintWidget2.m41091ai();
                }
            }
            if (!(i2 == 0 || this.f3316d == null)) {
                boolean z3 = z2 && i == 0;
                int i4 = -1;
                int i5 = -1;
                for (int i6 = 0; i6 < i2; i6++) {
                    int i7 = z ? (i2 - 1) - i6 : i6;
                    if (this.f3327o + i7 >= Flow.this.f3293bF) {
                        break;
                    }
                    if (Flow.this.f3292bE[this.f3327o + i7].m41146E() == 0) {
                        if (i4 == -1) {
                            i4 = i6;
                        }
                        i5 = i6;
                    }
                }
                if (this.f3315c == 0) {
                    ConstraintWidget constraintWidget3 = this.f3316d;
                    constraintWidget3.m41026x(Flow.this.f3295bi);
                    int i8 = this.f3322j;
                    if (i > 0) {
                        i8 += Flow.this.f3307bu;
                    }
                    constraintWidget3.f3022U.m41174a(this.f3318f, i8);
                    if (z2) {
                        constraintWidget3.f3024W.m41174a(this.f3320h, this.f3324l);
                    }
                    if (i > 0) {
                        this.f3318f.f2967a.f3024W.m41174a(constraintWidget3.f3022U, 0);
                    }
                    if (Flow.this.f3309bw == 3 && !constraintWidget3.m41126Y()) {
                        for (int i9 = 0; i9 < i2; i9++) {
                            int i10 = z ? (i2 - 1) - i9 : i9;
                            if (this.f3327o + i10 >= Flow.this.f3293bF) {
                                break;
                            }
                            constraintWidget = Flow.this.f3292bE[this.f3327o + i10];
                            if (constraintWidget.m41126Y()) {
                                break;
                            }
                        }
                    }
                    constraintWidget = constraintWidget3;
                    ConstraintWidget constraintWidget4 = null;
                    int i11 = 0;
                    while (i11 < i2) {
                        int i12 = z ? (i2 - 1) - i11 : i11;
                        if (this.f3327o + i12 < Flow.this.f3293bF) {
                            ConstraintWidget constraintWidget5 = Flow.this.f3292bE[this.f3327o + i12];
                            if (i11 == 0) {
                                constraintWidget5.m41107a(constraintWidget5.f3021T, this.f3317e, this.f3321i);
                            }
                            if (i12 == 0) {
                                int i13 = Flow.this.f3294bh;
                                float f = Flow.this.f3300bn;
                                if (this.f3327o == 0 && Flow.this.f3296bj != -1) {
                                    i13 = Flow.this.f3296bj;
                                    f = Flow.this.f3302bp;
                                } else if (z2 && Flow.this.f3298bl != -1) {
                                    i13 = Flow.this.f3298bl;
                                    f = Flow.this.f3304br;
                                }
                                constraintWidget5.m41028w(i13);
                                constraintWidget5.m41124a(f);
                            }
                            if (i11 == i2 - 1) {
                                constraintWidget5.m41107a(constraintWidget5.f3023V, this.f3319g, this.f3323k);
                            }
                            if (constraintWidget4 != null) {
                                constraintWidget5.f3021T.m41174a(constraintWidget4.f3023V, Flow.this.f3306bt);
                                if (i11 == i4) {
                                    constraintWidget5.f3021T.m41164c(this.f3321i);
                                }
                                constraintWidget4.f3023V.m41174a(constraintWidget5.f3021T, 0);
                                if (i11 == i5 + 1) {
                                    constraintWidget4.f3023V.m41164c(this.f3323k);
                                }
                            }
                            if (constraintWidget5 != constraintWidget3) {
                                if (Flow.this.f3309bw != 3 || !constraintWidget.m41126Y() || constraintWidget5 == constraintWidget || !constraintWidget5.m41126Y()) {
                                    switch (Flow.this.f3309bw) {
                                        case 0:
                                            constraintWidget5.f3022U.m41174a(constraintWidget3.f3022U, 0);
                                            continue;
                                        case 1:
                                            constraintWidget5.f3024W.m41174a(constraintWidget3.f3024W, 0);
                                            continue;
                                        default:
                                            if (!z3) {
                                                constraintWidget5.f3022U.m41174a(constraintWidget3.f3022U, 0);
                                                constraintWidget5.f3024W.m41174a(constraintWidget3.f3024W, 0);
                                                break;
                                            } else {
                                                constraintWidget5.f3022U.m41174a(this.f3318f, this.f3322j);
                                                constraintWidget5.f3024W.m41174a(this.f3320h, this.f3324l);
                                                continue;
                                            }
                                    }
                                } else {
                                    constraintWidget5.f3025X.m41174a(constraintWidget.f3025X, 0);
                                }
                            }
                            i11++;
                            constraintWidget4 = constraintWidget5;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                ConstraintWidget constraintWidget6 = this.f3316d;
                constraintWidget6.m41028w(Flow.this.f3294bh);
                int i14 = this.f3321i;
                if (i > 0) {
                    i14 += Flow.this.f3306bt;
                }
                if (z) {
                    constraintWidget6.f3023V.m41174a(this.f3319g, i14);
                    if (z2) {
                        constraintWidget6.f3021T.m41174a(this.f3317e, this.f3323k);
                    }
                    if (i > 0) {
                        this.f3319g.f2967a.f3021T.m41174a(constraintWidget6.f3023V, 0);
                    }
                } else {
                    constraintWidget6.f3021T.m41174a(this.f3317e, i14);
                    if (z2) {
                        constraintWidget6.f3023V.m41174a(this.f3319g, this.f3323k);
                    }
                    if (i > 0) {
                        this.f3317e.f2967a.f3023V.m41174a(constraintWidget6.f3021T, 0);
                    }
                }
                ConstraintWidget constraintWidget7 = null;
                int i15 = 0;
                while (i15 < i2 && this.f3327o + i15 < Flow.this.f3293bF) {
                    ConstraintWidget constraintWidget8 = Flow.this.f3292bE[this.f3327o + i15];
                    if (i15 == 0) {
                        constraintWidget8.m41107a(constraintWidget8.f3022U, this.f3318f, this.f3322j);
                        int i16 = Flow.this.f3295bi;
                        float f2 = Flow.this.f3301bo;
                        if (this.f3327o == 0 && Flow.this.f3297bk != -1) {
                            i16 = Flow.this.f3297bk;
                            f2 = Flow.this.f3303bq;
                        } else if (z2 && Flow.this.f3299bm != -1) {
                            i16 = Flow.this.f3299bm;
                            f2 = Flow.this.f3305bs;
                        }
                        constraintWidget8.m41026x(i16);
                        constraintWidget8.m41082b(f2);
                    }
                    if (i15 == i2 - 1) {
                        constraintWidget8.m41107a(constraintWidget8.f3024W, this.f3320h, this.f3324l);
                    }
                    if (constraintWidget7 != null) {
                        constraintWidget8.f3022U.m41174a(constraintWidget7.f3024W, Flow.this.f3307bu);
                        if (i15 == i4) {
                            constraintWidget8.f3022U.m41164c(this.f3322j);
                        }
                        constraintWidget7.f3024W.m41174a(constraintWidget8.f3022U, 0);
                        if (i15 == i5 + 1) {
                            constraintWidget7.f3024W.m41164c(this.f3324l);
                        }
                    }
                    if (constraintWidget8 != constraintWidget6) {
                        if (!z) {
                            switch (Flow.this.f3308bv) {
                                case 0:
                                    constraintWidget8.f3021T.m41174a(constraintWidget6.f3021T, 0);
                                    continue;
                                case 1:
                                    constraintWidget8.f3023V.m41174a(constraintWidget6.f3023V, 0);
                                    continue;
                                case 2:
                                    if (!z3) {
                                        constraintWidget8.f3021T.m41174a(constraintWidget6.f3021T, 0);
                                        constraintWidget8.f3023V.m41174a(constraintWidget6.f3023V, 0);
                                        break;
                                    } else {
                                        constraintWidget8.f3021T.m41174a(this.f3317e, this.f3321i);
                                        constraintWidget8.f3023V.m41174a(this.f3319g, this.f3323k);
                                        continue;
                                    }
                            }
                        } else {
                            switch (Flow.this.f3308bv) {
                                case 0:
                                    constraintWidget8.f3023V.m41174a(constraintWidget6.f3023V, 0);
                                    continue;
                                case 1:
                                    constraintWidget8.f3021T.m41174a(constraintWidget6.f3021T, 0);
                                    continue;
                                case 2:
                                    constraintWidget8.f3021T.m41174a(constraintWidget6.f3021T, 0);
                                    constraintWidget8.f3023V.m41174a(constraintWidget6.f3023V, 0);
                                    continue;
                            }
                        }
                    }
                    i15++;
                    constraintWidget7 = constraintWidget8;
                }
            }
        }

        /* renamed from: b */
        public void m40815b(int i) {
            int i2 = this.f3329q;
            if (i2 != 0) {
                int i3 = this.f3328p;
                int i4 = i / i2;
                for (int i5 = 0; i5 < i3 && this.f3327o + i5 < Flow.this.f3293bF; i5++) {
                    ConstraintWidget constraintWidget = Flow.this.f3292bE[this.f3327o + i5];
                    if (this.f3315c == 0) {
                        if (constraintWidget != null && constraintWidget.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3008G == 0) {
                            Flow.this.m40767a(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i4, constraintWidget.m41089ak(), constraintWidget.m41139L());
                        }
                    } else if (constraintWidget != null && constraintWidget.m41089ak() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3009H == 0) {
                        Flow.this.m40767a(constraintWidget, constraintWidget.m41090aj(), constraintWidget.m41142I(), ConstraintWidget.DimensionBehaviour.FIXED, i4);
                    }
                }
                m40813d();
            }
        }

        /* renamed from: d */
        private void m40813d() {
            this.f3325m = 0;
            this.f3326n = 0;
            this.f3316d = null;
            this.f3313a = 0;
            int i = this.f3328p;
            for (int i2 = 0; i2 < i && this.f3327o + i2 < Flow.this.f3293bF; i2++) {
                ConstraintWidget constraintWidget = Flow.this.f3292bE[this.f3327o + i2];
                if (this.f3315c == 0) {
                    int I = constraintWidget.m41142I();
                    int i3 = Flow.this.f3306bt;
                    if (constraintWidget.m41146E() == 8) {
                        i3 = 0;
                    }
                    this.f3325m += I + i3;
                    int b = Flow.this.m40850b(constraintWidget, this.f3330r);
                    if (this.f3316d == null || this.f3313a < b) {
                        this.f3316d = constraintWidget;
                        this.f3313a = b;
                        this.f3326n = b;
                    }
                } else {
                    int a = Flow.this.m40855a(constraintWidget, this.f3330r);
                    int b2 = Flow.this.m40850b(constraintWidget, this.f3330r);
                    int i4 = Flow.this.f3307bu;
                    if (constraintWidget.m41146E() == 8) {
                        i4 = 0;
                    }
                    this.f3326n += b2 + i4;
                    if (this.f3316d == null || this.f3313a < a) {
                        this.f3316d = constraintWidget;
                        this.f3313a = a;
                        this.f3325m = a;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m40852a(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        if (i != 0) {
            this.f3288bA.clear();
            C0405a aVar = new C0405a(i2, this.f3021T, this.f3022U, this.f3023V, this.f3024W, i3);
            this.f3288bA.add(aVar);
            if (i2 == 0) {
                C0405a aVar2 = aVar;
                i4 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i8 < i) {
                    ConstraintWidget constraintWidget = constraintWidgetArr[i8];
                    int a = m40855a(constraintWidget, i3);
                    i4 = constraintWidget.m41090aj() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT ? i4 + 1 : i4;
                    boolean z = (i7 == i3 || (this.f3306bt + i7) + a > i3) && aVar2.f3316d != null;
                    if (!z && i8 > 0 && (i6 = this.f3311by) > 0 && i8 % i6 == 0) {
                        z = true;
                    }
                    if (z) {
                        C0405a aVar3 = new C0405a(i2, this.f3021T, this.f3022U, this.f3023V, this.f3024W, i3);
                        aVar3.m40821a(i8);
                        this.f3288bA.add(aVar3);
                        i7 = a;
                        aVar2 = aVar3;
                    } else {
                        i7 = i8 > 0 ? i7 + this.f3306bt + a : a;
                    }
                    aVar2.m40819a(constraintWidget);
                    i8++;
                }
            } else {
                C0405a aVar4 = aVar;
                i4 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i10 < i) {
                    ConstraintWidget constraintWidget2 = constraintWidgetArr[i10];
                    int b = m40850b(constraintWidget2, i3);
                    i4 = constraintWidget2.m41089ak() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT ? i4 + 1 : i4;
                    boolean z2 = (i9 == i3 || (this.f3307bu + i9) + b > i3) && aVar4.f3316d != null;
                    if (!z2 && i10 > 0 && (i5 = this.f3311by) > 0 && i10 % i5 == 0) {
                        z2 = true;
                    }
                    if (z2) {
                        C0405a aVar5 = new C0405a(i2, this.f3021T, this.f3022U, this.f3023V, this.f3024W, i3);
                        aVar5.m40821a(i10);
                        this.f3288bA.add(aVar5);
                        i9 = b;
                        aVar4 = aVar5;
                    } else {
                        i9 = i10 > 0 ? i9 + this.f3307bu + b : b;
                    }
                    aVar4.m40819a(constraintWidget2);
                    i10++;
                }
            }
            int size = this.f3288bA.size();
            ConstraintAnchor constraintAnchor = this.f3021T;
            ConstraintAnchor constraintAnchor2 = this.f3022U;
            ConstraintAnchor constraintAnchor3 = this.f3023V;
            ConstraintAnchor constraintAnchor4 = this.f3024W;
            int f = m40758f();
            int b2 = m40761b();
            int g = m40757g();
            int c = m40759c();
            boolean z3 = m41090aj() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || m41089ak() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (i4 > 0 && z3) {
                for (int i11 = 0; i11 < size; i11++) {
                    C0405a aVar6 = this.f3288bA.get(i11);
                    if (i2 == 0) {
                        aVar6.m40815b(i3 - aVar6.m40816b());
                    } else {
                        aVar6.m40815b(i3 - aVar6.m40814c());
                    }
                }
            }
            ConstraintAnchor constraintAnchor5 = constraintAnchor3;
            int i12 = b2;
            int i13 = g;
            int i14 = c;
            ConstraintAnchor constraintAnchor6 = constraintAnchor;
            int i15 = f;
            int i16 = 0;
            ConstraintAnchor constraintAnchor7 = constraintAnchor4;
            ConstraintAnchor constraintAnchor8 = constraintAnchor2;
            int i17 = 0;
            for (int i18 = 0; i18 < size; i18++) {
                C0405a aVar7 = this.f3288bA.get(i18);
                if (i2 == 0) {
                    if (i18 < size - 1) {
                        constraintAnchor7 = this.f3288bA.get(i18 + 1).f3316d.f3022U;
                        i14 = 0;
                    } else {
                        constraintAnchor7 = this.f3024W;
                        i14 = m40759c();
                    }
                    constraintAnchor8 = aVar7.f3316d.f3024W;
                    aVar7.m40820a(i2, constraintAnchor6, constraintAnchor8, constraintAnchor5, constraintAnchor7, i15, i12, i13, i14, i3);
                    i16 = Math.max(i16, aVar7.m40816b());
                    i17 += aVar7.m40814c();
                    if (i18 > 0) {
                        i17 += this.f3307bu;
                    }
                    i12 = 0;
                } else {
                    if (i18 < size - 1) {
                        constraintAnchor5 = this.f3288bA.get(i18 + 1).f3316d.f3021T;
                        i13 = 0;
                    } else {
                        constraintAnchor5 = this.f3023V;
                        i13 = m40757g();
                    }
                    constraintAnchor6 = aVar7.f3316d.f3023V;
                    aVar7.m40820a(i2, constraintAnchor6, constraintAnchor8, constraintAnchor5, constraintAnchor7, i15, i12, i13, i14, i3);
                    i16 += aVar7.m40816b();
                    i17 = Math.max(i17, aVar7.m40814c());
                    if (i18 > 0) {
                        i16 += this.f3306bt;
                        i15 = 0;
                    } else {
                        i15 = 0;
                    }
                }
            }
            iArr[0] = i16;
            iArr[1] = i17;
        }
    }

    /* renamed from: b */
    private void m40847b(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        C0405a aVar;
        if (i != 0) {
            if (this.f3288bA.size() == 0) {
                aVar = new C0405a(i2, this.f3021T, this.f3022U, this.f3023V, this.f3024W, i3);
                this.f3288bA.add(aVar);
            } else {
                C0405a aVar2 = this.f3288bA.get(0);
                aVar2.m40822a();
                aVar = aVar2;
                aVar.m40820a(i2, this.f3021T, this.f3022U, this.f3023V, this.f3024W, m40758f(), m40761b(), m40757g(), m40759c(), i3);
            }
            for (int i4 = 0; i4 < i; i4++) {
                aVar.m40819a(constraintWidgetArr[i4]);
            }
            iArr[0] = aVar.m40816b();
            iArr[1] = aVar.m40814c();
        }
    }

    /* renamed from: c */
    private void m40845c(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        boolean z;
        ConstraintWidget constraintWidget;
        if (i2 == 0) {
            int i7 = this.f3311by;
            if (i7 <= 0) {
                int i8 = 0;
                i4 = 0;
                for (int i9 = 0; i9 < i; i9++) {
                    if (i9 > 0) {
                        i8 += this.f3306bt;
                    }
                    ConstraintWidget constraintWidget2 = constraintWidgetArr[i9];
                    if (constraintWidget2 != null) {
                        i8 += m40855a(constraintWidget2, i3);
                        if (i8 > i3) {
                            break;
                        }
                        i4++;
                    }
                }
                i5 = 0;
            } else {
                i4 = i7;
                i5 = 0;
            }
        } else {
            i5 = this.f3311by;
            if (i5 <= 0) {
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < i; i12++) {
                    if (i12 > 0) {
                        i10 += this.f3307bu;
                    }
                    ConstraintWidget constraintWidget3 = constraintWidgetArr[i12];
                    if (constraintWidget3 != null) {
                        i10 += m40850b(constraintWidget3, i3);
                        if (i10 > i3) {
                            break;
                        }
                        i11++;
                    }
                }
                i5 = i11;
                i4 = 0;
            } else {
                i4 = 0;
            }
        }
        if (this.f3291bD == null) {
            this.f3291bD = new int[2];
        }
        if ((i5 == 0 && i2 == 1) || (i4 == 0 && i2 == 0)) {
            i6 = i5;
            z = true;
        } else {
            i6 = i5;
            z = false;
        }
        while (!z) {
            if (i2 == 0) {
                i6 = (int) Math.ceil(i / i4);
            } else {
                i4 = (int) Math.ceil(i / i6);
            }
            ConstraintWidget[] constraintWidgetArr2 = this.f3290bC;
            if (constraintWidgetArr2 == null || constraintWidgetArr2.length < i4) {
                this.f3290bC = new ConstraintWidget[i4];
            } else {
                Arrays.fill(constraintWidgetArr2, (Object) null);
            }
            ConstraintWidget[] constraintWidgetArr3 = this.f3289bB;
            if (constraintWidgetArr3 == null || constraintWidgetArr3.length < i6) {
                this.f3289bB = new ConstraintWidget[i6];
            } else {
                Arrays.fill(constraintWidgetArr3, (Object) null);
            }
            for (int i13 = 0; i13 < i4; i13++) {
                for (int i14 = 0; i14 < i6; i14++) {
                    int i15 = (i14 * i4) + i13;
                    if (i2 == 1) {
                        i15 = (i13 * i6) + i14;
                    }
                    if (i15 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i15]) != null) {
                        int a = m40855a(constraintWidget, i3);
                        ConstraintWidget[] constraintWidgetArr4 = this.f3290bC;
                        if (constraintWidgetArr4[i13] == null || constraintWidgetArr4[i13].m41142I() < a) {
                            this.f3290bC[i13] = constraintWidget;
                        }
                        int b = m40850b(constraintWidget, i3);
                        ConstraintWidget[] constraintWidgetArr5 = this.f3289bB;
                        if (constraintWidgetArr5[i14] == null || constraintWidgetArr5[i14].m41139L() < b) {
                            this.f3289bB[i14] = constraintWidget;
                        }
                    }
                }
            }
            int i16 = 0;
            for (int i17 = 0; i17 < i4; i17++) {
                ConstraintWidget constraintWidget4 = this.f3290bC[i17];
                if (constraintWidget4 != null) {
                    if (i17 > 0) {
                        i16 += this.f3306bt;
                    }
                    i16 += m40855a(constraintWidget4, i3);
                }
            }
            int i18 = 0;
            for (int i19 = 0; i19 < i6; i19++) {
                ConstraintWidget constraintWidget5 = this.f3289bB[i19];
                if (constraintWidget5 != null) {
                    if (i19 > 0) {
                        i18 += this.f3307bu;
                    }
                    i18 += m40850b(constraintWidget5, i3);
                }
            }
            iArr[0] = i16;
            iArr[1] = i18;
            if (i2 == 0) {
                if (i16 <= i3) {
                    z = true;
                } else if (i4 > 1) {
                    i4--;
                } else {
                    z = true;
                }
            } else if (i18 <= i3) {
                z = true;
            } else if (i6 > 1) {
                i6--;
            } else {
                z = true;
            }
        }
        int[] iArr2 = this.f3291bD;
        iArr2[0] = i4;
        iArr2[1] = i6;
    }

    /* renamed from: i */
    private void m40833i(boolean z) {
        ConstraintWidget constraintWidget;
        if (!(this.f3291bD == null || this.f3290bC == null || this.f3289bB == null)) {
            for (int i = 0; i < this.f3293bF; i++) {
                this.f3292bE[i].m41091ai();
            }
            int[] iArr = this.f3291bD;
            int i2 = iArr[0];
            int i3 = iArr[1];
            ConstraintWidget constraintWidget2 = null;
            for (int i4 = 0; i4 < i2; i4++) {
                ConstraintWidget constraintWidget3 = this.f3290bC[z ? (i2 - i4) - 1 : i4];
                if (!(constraintWidget3 == null || constraintWidget3.m41146E() == 8)) {
                    if (i4 == 0) {
                        constraintWidget3.m41107a(constraintWidget3.f3021T, this.f3021T, m40758f());
                        constraintWidget3.m41028w(this.f3294bh);
                        constraintWidget3.m41124a(this.f3300bn);
                    }
                    if (i4 == i2 - 1) {
                        constraintWidget3.m41107a(constraintWidget3.f3023V, this.f3023V, m40757g());
                    }
                    if (i4 > 0) {
                        constraintWidget3.m41107a(constraintWidget3.f3021T, constraintWidget2.f3023V, this.f3306bt);
                        constraintWidget2.m41107a(constraintWidget2.f3023V, constraintWidget3.f3021T, 0);
                    }
                    constraintWidget2 = constraintWidget3;
                }
            }
            for (int i5 = 0; i5 < i3; i5++) {
                ConstraintWidget constraintWidget4 = this.f3289bB[i5];
                if (!(constraintWidget4 == null || constraintWidget4.m41146E() == 8)) {
                    if (i5 == 0) {
                        constraintWidget4.m41107a(constraintWidget4.f3022U, this.f3022U, m40761b());
                        constraintWidget4.m41026x(this.f3295bi);
                        constraintWidget4.m41082b(this.f3301bo);
                    }
                    if (i5 == i3 - 1) {
                        constraintWidget4.m41107a(constraintWidget4.f3024W, this.f3024W, m40759c());
                    }
                    if (i5 > 0) {
                        constraintWidget4.m41107a(constraintWidget4.f3022U, constraintWidget2.f3024W, this.f3307bu);
                        constraintWidget2.m41107a(constraintWidget2.f3024W, constraintWidget4.f3022U, 0);
                    }
                    constraintWidget2 = constraintWidget4;
                }
            }
            for (int i6 = 0; i6 < i2; i6++) {
                for (int i7 = 0; i7 < i3; i7++) {
                    int i8 = (i7 * i2) + i6;
                    if (this.f3312bz == 1) {
                        i8 = (i6 * i3) + i7;
                    }
                    ConstraintWidget[] constraintWidgetArr = this.f3292bE;
                    if (!(i8 >= constraintWidgetArr.length || (constraintWidget = constraintWidgetArr[i8]) == null || constraintWidget.m41146E() == 8)) {
                        ConstraintWidget constraintWidget5 = this.f3290bC[i6];
                        ConstraintWidget constraintWidget6 = this.f3289bB[i7];
                        if (constraintWidget != constraintWidget5) {
                            constraintWidget.m41107a(constraintWidget.f3021T, constraintWidget5.f3021T, 0);
                            constraintWidget.m41107a(constraintWidget.f3023V, constraintWidget5.f3023V, 0);
                        }
                        if (constraintWidget != constraintWidget6) {
                            constraintWidget.m41107a(constraintWidget.f3022U, constraintWidget6.f3022U, 0);
                            constraintWidget.m41107a(constraintWidget.f3024W, constraintWidget6.f3024W, 0);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: a */
    public void mo40805a(LinearSystem eVar, boolean z) {
        super.mo40805a(eVar, z);
        boolean as = m41150A() != null ? ((ConstraintWidgetContainer) m41150A()).m40890as() : false;
        switch (this.f3310bx) {
            case 0:
                if (this.f3288bA.size() > 0) {
                    this.f3288bA.get(0).m40817a(as, 0, true);
                    break;
                }
                break;
            case 1:
                int size = this.f3288bA.size();
                int i = 0;
                while (i < size) {
                    this.f3288bA.get(i).m40817a(as, i, i == size + (-1));
                    i++;
                }
                break;
            case 2:
                m40833i(as);
                break;
        }
        m40755h(false);
    }
}
