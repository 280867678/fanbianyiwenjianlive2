package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.p018a.ChainRun;
import androidx.constraintlayout.solver.widgets.p018a.HorizontalWidgetRun;
import androidx.constraintlayout.solver.widgets.p018a.VerticalWidgetRun;
import androidx.constraintlayout.solver.widgets.p018a.WidgetRun;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintWidget {

    /* renamed from: A */
    public static final int f2978A = 8;

    /* renamed from: B */
    public static final int f2979B = 0;

    /* renamed from: C */
    public static final int f2980C = 1;

    /* renamed from: D */
    public static final int f2981D = 2;

    /* renamed from: a */
    private static final boolean f2982a = false;

    /* renamed from: ab */
    public static final int f2983ab = 0;

    /* renamed from: ac */
    public static final int f2984ac = 1;

    /* renamed from: ad */
    public static final int f2985ad = 2;

    /* renamed from: ae */
    public static final int f2986ae = 3;

    /* renamed from: af */
    public static final int f2987af = 4;

    /* renamed from: ai */
    static final int f2988ai = 0;

    /* renamed from: aj */
    static final int f2989aj = 1;

    /* renamed from: az */
    public static float f2990az = 0.5f;

    /* renamed from: b */
    private static final boolean f2991b = false;

    /* renamed from: ba */
    private static final int f2992ba = -2;

    /* renamed from: f */
    protected static final int f2993f = 1;

    /* renamed from: g */
    protected static final int f2994g = 2;

    /* renamed from: p */
    public static final int f2995p = 0;

    /* renamed from: q */
    public static final int f2996q = 1;

    /* renamed from: r */
    public static final int f2997r = 2;

    /* renamed from: s */
    public static final int f2998s = 3;

    /* renamed from: t */
    public static final int f2999t = 4;

    /* renamed from: u */
    public static final int f3000u = -1;

    /* renamed from: v */
    public static final int f3001v = 0;

    /* renamed from: w */
    public static final int f3002w = 1;

    /* renamed from: x */
    public static final int f3003x = 2;

    /* renamed from: y */
    public static final int f3004y = 0;

    /* renamed from: z */
    public static final int f3005z = 4;

    /* renamed from: E */
    public int f3006E;

    /* renamed from: F */
    public int f3007F;

    /* renamed from: G */
    public int f3008G;

    /* renamed from: H */
    public int f3009H;

    /* renamed from: I */
    public int[] f3010I;

    /* renamed from: J */
    public int f3011J;

    /* renamed from: K */
    public int f3012K;

    /* renamed from: L */
    public float f3013L;

    /* renamed from: M */
    public int f3014M;

    /* renamed from: N */
    public int f3015N;

    /* renamed from: O */
    public float f3016O;

    /* renamed from: P */
    public boolean f3017P;

    /* renamed from: Q */
    public boolean f3018Q;

    /* renamed from: R */
    int f3019R;

    /* renamed from: S */
    float f3020S;

    /* renamed from: T */
    public ConstraintAnchor f3021T;

    /* renamed from: U */
    public ConstraintAnchor f3022U;

    /* renamed from: V */
    public ConstraintAnchor f3023V;

    /* renamed from: W */
    public ConstraintAnchor f3024W;

    /* renamed from: X */
    public ConstraintAnchor f3025X;

    /* renamed from: Y */
    ConstraintAnchor f3026Y;

    /* renamed from: Z */
    ConstraintAnchor f3027Z;

    /* renamed from: aA */
    float f3028aA;

    /* renamed from: aB */
    float f3029aB;

    /* renamed from: aC */
    int f3030aC;

    /* renamed from: aD */
    int f3031aD;

    /* renamed from: aE */
    int f3032aE;

    /* renamed from: aF */
    int f3033aF;

    /* renamed from: aG */
    boolean f3034aG;

    /* renamed from: aH */
    boolean f3035aH;

    /* renamed from: aI */
    boolean f3036aI;

    /* renamed from: aJ */
    boolean f3037aJ;

    /* renamed from: aK */
    boolean f3038aK;

    /* renamed from: aL */
    boolean f3039aL;

    /* renamed from: aM */
    boolean f3040aM;

    /* renamed from: aN */
    int f3041aN;

    /* renamed from: aO */
    int f3042aO;

    /* renamed from: aP */
    boolean f3043aP;

    /* renamed from: aQ */
    boolean f3044aQ;

    /* renamed from: aR */
    public float[] f3045aR;

    /* renamed from: aS */
    protected ConstraintWidget[] f3046aS;

    /* renamed from: aT */
    protected ConstraintWidget[] f3047aT;

    /* renamed from: aU */
    ConstraintWidget f3048aU;

    /* renamed from: aV */
    ConstraintWidget f3049aV;

    /* renamed from: aW */
    public int f3050aW;

    /* renamed from: aX */
    public int f3051aX;

    /* renamed from: aY */
    private boolean f3052aY;

    /* renamed from: aZ */
    private boolean f3053aZ;

    /* renamed from: aa */
    public ConstraintAnchor f3054aa;

    /* renamed from: ag */
    public ConstraintAnchor[] f3055ag;

    /* renamed from: ah */
    protected ArrayList<ConstraintAnchor> f3056ah;

    /* renamed from: ak */
    public DimensionBehaviour[] f3057ak;

    /* renamed from: al */
    public ConstraintWidget f3058al;

    /* renamed from: am */
    int f3059am;

    /* renamed from: an */
    int f3060an;

    /* renamed from: ao */
    public float f3061ao;

    /* renamed from: ap */
    protected int f3062ap;

    /* renamed from: aq */
    protected int f3063aq;

    /* renamed from: ar */
    protected int f3064ar;

    /* renamed from: as */
    int f3065as;

    /* renamed from: at */
    int f3066at;

    /* renamed from: au */
    protected int f3067au;

    /* renamed from: av */
    protected int f3068av;

    /* renamed from: aw */
    int f3069aw;

    /* renamed from: ax */
    protected int f3070ax;

    /* renamed from: ay */
    protected int f3071ay;

    /* renamed from: bb */
    private int[] f3072bb;

    /* renamed from: bc */
    private float f3073bc;

    /* renamed from: bd */
    private boolean f3074bd;

    /* renamed from: be */
    private boolean f3075be;

    /* renamed from: bf */
    private boolean f3076bf;

    /* renamed from: bg */
    private int f3077bg;

    /* renamed from: bh */
    private int f3078bh;

    /* renamed from: bi */
    private boolean[] f3079bi;

    /* renamed from: bj */
    private Object f3080bj;

    /* renamed from: bk */
    private int f3081bk;

    /* renamed from: bl */
    private int f3082bl;

    /* renamed from: bm */
    private String f3083bm;

    /* renamed from: bn */
    private String f3084bn;

    /* renamed from: c */
    private boolean f3085c;

    /* renamed from: d */
    private boolean f3086d;

    /* renamed from: e */
    private boolean f3087e;

    /* renamed from: h */
    public boolean f3088h;

    /* renamed from: i */
    public WidgetRun[] f3089i;

    /* renamed from: j */
    public ChainRun f3090j;

    /* renamed from: k */
    public ChainRun f3091k;

    /* renamed from: l */
    public HorizontalWidgetRun f3092l;

    /* renamed from: m */
    public VerticalWidgetRun f3093m;

    /* renamed from: n */
    public boolean[] f3094n;

    /* renamed from: o */
    boolean f3095o;

    /* loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* renamed from: c */
    public WidgetRun m41075c(int i) {
        if (i == 0) {
            return this.f3092l;
        }
        if (i == 1) {
            return this.f3093m;
        }
        return null;
    }

    /* renamed from: a */
    public void m41117a(int i, int i2, int i3, int i4, int i5, int i6) {
        m41118a(i, i2, i3, i4);
        m41031u(i5);
        if (i6 == 0) {
            this.f3052aY = true;
            this.f3053aZ = false;
        } else if (i6 == 1) {
            this.f3052aY = false;
            this.f3053aZ = true;
        } else if (i6 == 2) {
            this.f3052aY = true;
            this.f3053aZ = true;
        } else {
            this.f3052aY = false;
            this.f3053aZ = false;
        }
    }

    /* renamed from: d */
    public void m41069d(int i) {
        this.f3021T.m41178a(i);
        this.f3063aq = i;
    }

    /* renamed from: e */
    public void m41066e(int i) {
        this.f3022U.m41178a(i);
        this.f3064ar = i;
    }

    /* renamed from: a */
    public void m41121a(int i, int i2) {
        this.f3021T.m41178a(i);
        this.f3023V.m41178a(i2);
        this.f3063aq = i;
        this.f3059am = i2 - i;
        this.f3052aY = true;
    }

    /* renamed from: b */
    public void m41081b(int i, int i2) {
        this.f3022U.m41178a(i);
        this.f3024W.m41178a(i2);
        this.f3064ar = i;
        this.f3060an = i2 - i;
        if (this.f3074bd) {
            this.f3025X.m41178a(i + this.f3069aw);
        }
        this.f3053aZ = true;
    }

    /* renamed from: f */
    public void m41064f(int i) {
        if (this.f3074bd) {
            int i2 = i - this.f3069aw;
            int i3 = this.f3060an + i2;
            this.f3064ar = i2;
            this.f3022U.m41178a(i2);
            this.f3024W.m41178a(i3);
            this.f3025X.m41178a(i);
            this.f3053aZ = true;
        }
    }

    /* renamed from: d */
    public boolean mo40794d() {
        return this.f3052aY || (this.f3021T.m41161f() && this.f3023V.m41161f());
    }

    /* renamed from: e */
    public boolean mo40793e() {
        return this.f3053aZ || (this.f3022U.m41161f() && this.f3024W.m41161f());
    }

    /* renamed from: c_ */
    public void m41071c_() {
        this.f3052aY = false;
        this.f3053aZ = false;
        int size = this.f3056ah.size();
        for (int i = 0; i < size; i++) {
            this.f3056ah.get(i).m41162e();
        }
    }

    /* renamed from: k */
    public void m41052k() {
        this.f3085c = true;
    }

    /* renamed from: l */
    public boolean m41050l() {
        int size = this.f3056ah.size();
        for (int i = 0; i < size; i++) {
            if (this.f3056ah.get(i).m41168b()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public boolean m41061g(int i) {
        if (i == 0) {
            return (this.f3021T.f2969c != null ? 1 : 0) + (this.f3023V.f2969c != null ? 1 : 0) < 2;
        }
        return ((this.f3022U.f2969c != null ? 1 : 0) + (this.f3024W.f2969c != null ? 1 : 0)) + (this.f3025X.f2969c != null ? 1 : 0) < 2;
    }

    /* renamed from: m */
    public boolean m41048m() {
        return this.f3076bf;
    }

    /* renamed from: b */
    public void m41077b(boolean z) {
        this.f3076bf = z;
    }

    /* renamed from: n */
    public int m41046n() {
        return this.f3072bb[1];
    }

    /* renamed from: o */
    public int m41044o() {
        return this.f3072bb[0];
    }

    /* renamed from: h */
    public void m41058h(int i) {
        this.f3072bb[0] = i;
    }

    /* renamed from: i */
    public void m41056i(int i) {
        this.f3072bb[1] = i;
    }

    /* renamed from: p */
    public boolean m41042p() {
        return this.f3008G == 0 && this.f3061ao == 0.0f && this.f3011J == 0 && this.f3012K == 0 && this.f3057ak[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    /* renamed from: q */
    public boolean m41040q() {
        return this.f3009H == 0 && this.f3061ao == 0.0f && this.f3014M == 0 && this.f3015N == 0 && this.f3057ak[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    /* renamed from: c */
    public void m41072c(boolean z) {
        this.f3074bd = z;
    }

    /* renamed from: r */
    public boolean m41038r() {
        return this.f3074bd;
    }

    /* renamed from: s */
    public boolean m41036s() {
        return this.f3075be;
    }

    /* renamed from: d */
    public void m41067d(boolean z) {
        this.f3075be = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41116a(int i, boolean z) {
        this.f3079bi[i] = z;
    }

    /* renamed from: e */
    public void m41065e(boolean z) {
        this.f3085c = z;
    }

    /* renamed from: t */
    public boolean m41034t() {
        return this.f3085c && this.f3082bl != 8;
    }

    /* renamed from: u */
    public int m41032u() {
        return this.f3077bg;
    }

    /* renamed from: v */
    public int m41030v() {
        return this.f3078bh;
    }

    /* renamed from: c */
    public void m41074c(int i, int i2) {
        this.f3077bg = i;
        this.f3078bh = i2;
        m41065e(false);
    }

    /* renamed from: w */
    public void mo40743w() {
        this.f3021T.m41155l();
        this.f3022U.m41155l();
        this.f3023V.m41155l();
        this.f3024W.m41155l();
        this.f3025X.m41155l();
        this.f3026Y.m41155l();
        this.f3027Z.m41155l();
        this.f3054aa.m41155l();
        this.f3058al = null;
        this.f3073bc = 0.0f;
        this.f3059am = 0;
        this.f3060an = 0;
        this.f3061ao = 0.0f;
        this.f3062ap = -1;
        this.f3063aq = 0;
        this.f3064ar = 0;
        this.f3067au = 0;
        this.f3068av = 0;
        this.f3069aw = 0;
        this.f3070ax = 0;
        this.f3071ay = 0;
        float f = f2990az;
        this.f3028aA = f;
        this.f3029aB = f;
        this.f3057ak[0] = DimensionBehaviour.FIXED;
        this.f3057ak[1] = DimensionBehaviour.FIXED;
        this.f3080bj = null;
        this.f3081bk = 0;
        this.f3082bl = 0;
        this.f3084bn = null;
        this.f3038aK = false;
        this.f3039aL = false;
        this.f3041aN = 0;
        this.f3042aO = 0;
        this.f3043aP = false;
        this.f3044aQ = false;
        float[] fArr = this.f3045aR;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f3006E = -1;
        this.f3007F = -1;
        int[] iArr = this.f3072bb;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f3008G = 0;
        this.f3009H = 0;
        this.f3013L = 1.0f;
        this.f3016O = 1.0f;
        this.f3012K = Integer.MAX_VALUE;
        this.f3015N = Integer.MAX_VALUE;
        this.f3011J = 0;
        this.f3014M = 0;
        this.f3095o = false;
        this.f3019R = -1;
        this.f3020S = 1.0f;
        this.f3040aM = false;
        boolean[] zArr = this.f3094n;
        zArr[0] = true;
        zArr[1] = true;
        this.f3076bf = false;
        boolean[] zArr2 = this.f3079bi;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f3085c = true;
    }

    /* renamed from: j */
    public boolean m41054j(int i) {
        char c = i == 0 ? (char) 1 : (char) 0;
        DimensionBehaviour[] dimensionBehaviourArr = this.f3057ak;
        return dimensionBehaviourArr[i] == DimensionBehaviour.MATCH_CONSTRAINT && dimensionBehaviourArr[c] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    /* renamed from: x */
    public boolean m41027x() {
        return this.f3057ak[0] == DimensionBehaviour.MATCH_CONSTRAINT && this.f3057ak[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public ConstraintWidget() {
        this.f3088h = false;
        this.f3089i = new WidgetRun[2];
        this.f3092l = null;
        this.f3093m = null;
        this.f3094n = new boolean[]{true, true};
        this.f3095o = false;
        this.f3085c = true;
        this.f3086d = false;
        this.f3087e = true;
        this.f3052aY = false;
        this.f3053aZ = false;
        this.f3006E = -1;
        this.f3007F = -1;
        this.f3008G = 0;
        this.f3009H = 0;
        this.f3010I = new int[2];
        this.f3011J = 0;
        this.f3012K = 0;
        this.f3013L = 1.0f;
        this.f3014M = 0;
        this.f3015N = 0;
        this.f3016O = 1.0f;
        this.f3019R = -1;
        this.f3020S = 1.0f;
        this.f3072bb = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f3073bc = 0.0f;
        this.f3074bd = false;
        this.f3076bf = false;
        this.f3077bg = 0;
        this.f3078bh = 0;
        this.f3021T = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f3022U = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f3023V = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f3024W = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f3025X = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f3026Y = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f3027Z = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.f3054aa = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f3055ag = new ConstraintAnchor[]{this.f3021T, this.f3023V, this.f3022U, this.f3024W, this.f3025X, this.f3054aa};
        this.f3056ah = new ArrayList<>();
        this.f3079bi = new boolean[2];
        this.f3057ak = new DimensionBehaviour[]{DimensionBehaviour.FIXED, DimensionBehaviour.FIXED};
        this.f3058al = null;
        this.f3059am = 0;
        this.f3060an = 0;
        this.f3061ao = 0.0f;
        this.f3062ap = -1;
        this.f3063aq = 0;
        this.f3064ar = 0;
        this.f3065as = 0;
        this.f3066at = 0;
        this.f3067au = 0;
        this.f3068av = 0;
        this.f3069aw = 0;
        float f = f2990az;
        this.f3028aA = f;
        this.f3029aB = f;
        this.f3081bk = 0;
        this.f3082bl = 0;
        this.f3083bm = null;
        this.f3084bn = null;
        this.f3040aM = false;
        this.f3041aN = 0;
        this.f3042aO = 0;
        this.f3045aR = new float[]{-1.0f, -1.0f};
        this.f3046aS = new ConstraintWidget[]{null, null};
        this.f3047aT = new ConstraintWidget[]{null, null};
        this.f3048aU = null;
        this.f3049aV = null;
        this.f3050aW = -1;
        this.f3051aX = -1;
        m41083b();
    }

    public ConstraintWidget(String str) {
        this.f3088h = false;
        this.f3089i = new WidgetRun[2];
        this.f3092l = null;
        this.f3093m = null;
        this.f3094n = new boolean[]{true, true};
        this.f3095o = false;
        this.f3085c = true;
        this.f3086d = false;
        this.f3087e = true;
        this.f3052aY = false;
        this.f3053aZ = false;
        this.f3006E = -1;
        this.f3007F = -1;
        this.f3008G = 0;
        this.f3009H = 0;
        this.f3010I = new int[2];
        this.f3011J = 0;
        this.f3012K = 0;
        this.f3013L = 1.0f;
        this.f3014M = 0;
        this.f3015N = 0;
        this.f3016O = 1.0f;
        this.f3019R = -1;
        this.f3020S = 1.0f;
        this.f3072bb = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f3073bc = 0.0f;
        this.f3074bd = false;
        this.f3076bf = false;
        this.f3077bg = 0;
        this.f3078bh = 0;
        this.f3021T = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f3022U = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f3023V = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f3024W = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f3025X = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f3026Y = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f3027Z = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.f3054aa = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f3055ag = new ConstraintAnchor[]{this.f3021T, this.f3023V, this.f3022U, this.f3024W, this.f3025X, this.f3054aa};
        this.f3056ah = new ArrayList<>();
        this.f3079bi = new boolean[2];
        this.f3057ak = new DimensionBehaviour[]{DimensionBehaviour.FIXED, DimensionBehaviour.FIXED};
        this.f3058al = null;
        this.f3059am = 0;
        this.f3060an = 0;
        this.f3061ao = 0.0f;
        this.f3062ap = -1;
        this.f3063aq = 0;
        this.f3064ar = 0;
        this.f3065as = 0;
        this.f3066at = 0;
        this.f3067au = 0;
        this.f3068av = 0;
        this.f3069aw = 0;
        float f = f2990az;
        this.f3028aA = f;
        this.f3029aB = f;
        this.f3081bk = 0;
        this.f3082bl = 0;
        this.f3083bm = null;
        this.f3084bn = null;
        this.f3040aM = false;
        this.f3041aN = 0;
        this.f3042aO = 0;
        this.f3045aR = new float[]{-1.0f, -1.0f};
        this.f3046aS = new ConstraintWidget[]{null, null};
        this.f3047aT = new ConstraintWidget[]{null, null};
        this.f3048aU = null;
        this.f3049aV = null;
        this.f3050aW = -1;
        this.f3051aX = -1;
        m41083b();
        m41078b(str);
    }

    public ConstraintWidget(int i, int i2, int i3, int i4) {
        this.f3088h = false;
        this.f3089i = new WidgetRun[2];
        this.f3092l = null;
        this.f3093m = null;
        this.f3094n = new boolean[]{true, true};
        this.f3095o = false;
        this.f3085c = true;
        this.f3086d = false;
        this.f3087e = true;
        this.f3052aY = false;
        this.f3053aZ = false;
        this.f3006E = -1;
        this.f3007F = -1;
        this.f3008G = 0;
        this.f3009H = 0;
        this.f3010I = new int[2];
        this.f3011J = 0;
        this.f3012K = 0;
        this.f3013L = 1.0f;
        this.f3014M = 0;
        this.f3015N = 0;
        this.f3016O = 1.0f;
        this.f3019R = -1;
        this.f3020S = 1.0f;
        this.f3072bb = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f3073bc = 0.0f;
        this.f3074bd = false;
        this.f3076bf = false;
        this.f3077bg = 0;
        this.f3078bh = 0;
        this.f3021T = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f3022U = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f3023V = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f3024W = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f3025X = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f3026Y = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f3027Z = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.f3054aa = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f3055ag = new ConstraintAnchor[]{this.f3021T, this.f3023V, this.f3022U, this.f3024W, this.f3025X, this.f3054aa};
        this.f3056ah = new ArrayList<>();
        this.f3079bi = new boolean[2];
        this.f3057ak = new DimensionBehaviour[]{DimensionBehaviour.FIXED, DimensionBehaviour.FIXED};
        this.f3058al = null;
        this.f3059am = 0;
        this.f3060an = 0;
        this.f3061ao = 0.0f;
        this.f3062ap = -1;
        this.f3063aq = 0;
        this.f3064ar = 0;
        this.f3065as = 0;
        this.f3066at = 0;
        this.f3067au = 0;
        this.f3068av = 0;
        this.f3069aw = 0;
        float f = f2990az;
        this.f3028aA = f;
        this.f3029aB = f;
        this.f3081bk = 0;
        this.f3082bl = 0;
        this.f3083bm = null;
        this.f3084bn = null;
        this.f3040aM = false;
        this.f3041aN = 0;
        this.f3042aO = 0;
        this.f3045aR = new float[]{-1.0f, -1.0f};
        this.f3046aS = new ConstraintWidget[]{null, null};
        this.f3047aT = new ConstraintWidget[]{null, null};
        this.f3048aU = null;
        this.f3049aV = null;
        this.f3050aW = -1;
        this.f3051aX = -1;
        this.f3063aq = i;
        this.f3064ar = i2;
        this.f3059am = i3;
        this.f3060an = i4;
        m41083b();
    }

    public ConstraintWidget(String str, int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4);
        m41078b(str);
    }

    public ConstraintWidget(int i, int i2) {
        this(0, 0, i, i2);
    }

    /* renamed from: y */
    public void m41025y() {
        if (this.f3092l == null) {
            this.f3092l = new HorizontalWidgetRun(this);
        }
        if (this.f3093m == null) {
            this.f3093m = new VerticalWidgetRun(this);
        }
    }

    public ConstraintWidget(String str, int i, int i2) {
        this(i, i2);
        m41078b(str);
    }

    /* renamed from: a */
    public void mo40752a(Cache cVar) {
        this.f3021T.m41176a(cVar);
        this.f3022U.m41176a(cVar);
        this.f3023V.m41176a(cVar);
        this.f3024W.m41176a(cVar);
        this.f3025X.m41176a(cVar);
        this.f3054aa.m41176a(cVar);
        this.f3026Y.m41176a(cVar);
        this.f3027Z.m41176a(cVar);
    }

    /* renamed from: b */
    private void m41083b() {
        this.f3056ah.add(this.f3021T);
        this.f3056ah.add(this.f3022U);
        this.f3056ah.add(this.f3023V);
        this.f3056ah.add(this.f3024W);
        this.f3056ah.add(this.f3026Y);
        this.f3056ah.add(this.f3027Z);
        this.f3056ah.add(this.f3054aa);
        this.f3056ah.add(this.f3025X);
    }

    /* renamed from: z */
    public boolean m41023z() {
        return this.f3058al == null;
    }

    /* renamed from: A */
    public ConstraintWidget m41150A() {
        return this.f3058al;
    }

    /* renamed from: a_ */
    public void m41100a_(ConstraintWidget constraintWidget) {
        this.f3058al = constraintWidget;
    }

    /* renamed from: f */
    public void m41062f(boolean z) {
        this.f3017P = z;
    }

    /* renamed from: B */
    public boolean m41148B() {
        return this.f3017P;
    }

    /* renamed from: g */
    public void m41059g(boolean z) {
        this.f3018Q = z;
    }

    /* renamed from: C */
    public boolean m41147C() {
        return this.f3018Q;
    }

    /* renamed from: a */
    public void m41105a(ConstraintWidget constraintWidget, float f, int i) {
        m41109a(ConstraintAnchor.Type.CENTER, constraintWidget, ConstraintAnchor.Type.CENTER, i, 0);
        this.f3073bc = f;
    }

    /* renamed from: D */
    public String mo40810D() {
        return this.f3084bn;
    }

    /* renamed from: a */
    public void m41102a(String str) {
        this.f3084bn = str;
    }

    /* renamed from: k */
    public void m41051k(int i) {
        this.f3082bl = i;
    }

    /* renamed from: E */
    public int m41146E() {
        return this.f3082bl;
    }

    /* renamed from: F */
    public String m41145F() {
        return this.f3083bm;
    }

    /* renamed from: b */
    public void m41078b(String str) {
        this.f3083bm = str;
    }

    /* renamed from: a */
    public void m41114a(LinearSystem eVar, String str) {
        this.f3083bm = str;
        SolverVariable a = eVar.m41395a(this.f3021T);
        SolverVariable a2 = eVar.m41395a(this.f3022U);
        SolverVariable a3 = eVar.m41395a(this.f3023V);
        SolverVariable a4 = eVar.m41395a(this.f3024W);
        a.m41453a(str + ".left");
        a2.m41453a(str + ".top");
        a3.m41453a(str + ".right");
        a4.m41453a(str + ".bottom");
        SolverVariable a5 = eVar.m41395a(this.f3025X);
        a5.m41453a(str + ".baseline");
    }

    /* renamed from: a */
    public void m41115a(LinearSystem eVar) {
        eVar.m41395a(this.f3021T);
        eVar.m41395a(this.f3022U);
        eVar.m41395a(this.f3023V);
        eVar.m41395a(this.f3024W);
        if (this.f3069aw > 0) {
            eVar.m41395a(this.f3025X);
        }
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (this.f3084bn != null) {
            str = "type: " + this.f3084bn + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f3083bm != null) {
            str2 = "id: " + this.f3083bm + " ";
        } else {
            str2 = "";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f3063aq);
        sb.append(", ");
        sb.append(this.f3064ar);
        sb.append(") - (");
        sb.append(this.f3059am);
        sb.append(" x ");
        sb.append(this.f3060an);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: G */
    public int m41144G() {
        ConstraintWidget constraintWidget = this.f3058al;
        if (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) {
            return this.f3063aq;
        }
        return ((ConstraintWidgetContainer) constraintWidget).f3250aZ + this.f3063aq;
    }

    /* renamed from: H */
    public int m41143H() {
        ConstraintWidget constraintWidget = this.f3058al;
        if (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) {
            return this.f3064ar;
        }
        return ((ConstraintWidgetContainer) constraintWidget).f3254ba + this.f3064ar;
    }

    /* renamed from: I */
    public int m41142I() {
        if (this.f3082bl == 8) {
            return 0;
        }
        return this.f3059am;
    }

    /* renamed from: J */
    public int m41141J() {
        int i;
        int i2 = this.f3059am;
        if (this.f3057ak[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.f3008G == 1) {
            i = Math.max(this.f3011J, i2);
        } else {
            i = this.f3011J;
            if (i > 0) {
                this.f3059am = i;
            } else {
                i = 0;
            }
        }
        int i3 = this.f3012K;
        return (i3 <= 0 || i3 >= i) ? i : i3;
    }

    /* renamed from: K */
    public int m41140K() {
        int i;
        int i2 = this.f3060an;
        if (this.f3057ak[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.f3009H == 1) {
            i = Math.max(this.f3014M, i2);
        } else {
            i = this.f3014M;
            if (i > 0) {
                this.f3060an = i;
            } else {
                i = 0;
            }
        }
        int i3 = this.f3015N;
        return (i3 <= 0 || i3 >= i) ? i : i3;
    }

    /* renamed from: L */
    public int m41139L() {
        if (this.f3082bl == 8) {
            return 0;
        }
        return this.f3060an;
    }

    /* renamed from: l */
    public int m41049l(int i) {
        if (i == 0) {
            return m41142I();
        }
        if (i == 1) {
            return m41139L();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: M */
    public int m41138M() {
        return this.f3063aq + this.f3067au;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: N */
    public int m41137N() {
        return this.f3064ar + this.f3068av;
    }

    /* renamed from: O */
    public int m41136O() {
        return this.f3070ax;
    }

    /* renamed from: P */
    public int m41135P() {
        return this.f3071ay;
    }

    /* renamed from: Q */
    public int m41134Q() {
        return m41144G();
    }

    /* renamed from: R */
    public int m41133R() {
        return m41143H();
    }

    /* renamed from: S */
    public int m41132S() {
        return m41144G() + this.f3059am;
    }

    /* renamed from: T */
    public int m41131T() {
        return m41143H() + this.f3060an;
    }

    /* renamed from: U */
    public int m41130U() {
        ConstraintAnchor constraintAnchor = this.f3021T;
        int i = 0;
        if (constraintAnchor != null) {
            i = 0 + constraintAnchor.f2970d;
        }
        ConstraintAnchor constraintAnchor2 = this.f3023V;
        return constraintAnchor2 != null ? i + constraintAnchor2.f2970d : i;
    }

    /* renamed from: V */
    public int m41129V() {
        int i = 0;
        if (this.f3021T != null) {
            i = 0 + this.f3022U.f2970d;
        }
        return this.f3023V != null ? i + this.f3024W.f2970d : i;
    }

    /* renamed from: W */
    public float m41128W() {
        return this.f3028aA;
    }

    /* renamed from: X */
    public float m41127X() {
        return this.f3029aB;
    }

    /* renamed from: m */
    public float m41047m(int i) {
        if (i == 0) {
            return this.f3028aA;
        }
        if (i == 1) {
            return this.f3029aB;
        }
        return -1.0f;
    }

    /* renamed from: Y */
    public boolean m41126Y() {
        return this.f3074bd;
    }

    /* renamed from: Z */
    public int m41125Z() {
        return this.f3069aw;
    }

    /* renamed from: aa */
    public Object m41099aa() {
        return this.f3080bj;
    }

    /* renamed from: ab */
    public ArrayList<ConstraintAnchor> m41098ab() {
        return this.f3056ah;
    }

    /* renamed from: n */
    public void m41045n(int i) {
        this.f3063aq = i;
    }

    /* renamed from: o */
    public void m41043o(int i) {
        this.f3064ar = i;
    }

    /* renamed from: d */
    public void m41068d(int i, int i2) {
        this.f3063aq = i;
        this.f3064ar = i2;
    }

    /* renamed from: e */
    public void mo40744e(int i, int i2) {
        this.f3067au = i;
        this.f3068av = i2;
    }

    /* renamed from: a */
    public void m41112a(ConstraintAnchor.Type type, int i) {
        switch (type) {
            case LEFT:
                this.f3021T.f2971e = i;
                return;
            case TOP:
                this.f3022U.f2971e = i;
                return;
            case RIGHT:
                this.f3023V.f2971e = i;
                return;
            case BOTTOM:
                this.f3024W.f2971e = i;
                return;
            default:
                return;
        }
    }

    /* renamed from: p */
    public void m41041p(int i) {
        this.f3059am = i;
        int i2 = this.f3059am;
        int i3 = this.f3070ax;
        if (i2 < i3) {
            this.f3059am = i3;
        }
    }

    /* renamed from: q */
    public void m41039q(int i) {
        this.f3060an = i;
        int i2 = this.f3060an;
        int i3 = this.f3071ay;
        if (i2 < i3) {
            this.f3060an = i3;
        }
    }

    /* renamed from: f */
    public void m41063f(int i, int i2) {
        if (i2 == 0) {
            m41041p(i);
        } else if (i2 == 1) {
            m41039q(i);
        }
    }

    /* renamed from: a */
    public void m41119a(int i, int i2, int i3, float f) {
        this.f3008G = i;
        this.f3011J = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.f3012K = i3;
        this.f3013L = f;
        if (f > 0.0f && f < 1.0f && this.f3008G == 0) {
            this.f3008G = 2;
        }
    }

    /* renamed from: b */
    public void m41080b(int i, int i2, int i3, float f) {
        this.f3009H = i;
        this.f3014M = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.f3015N = i3;
        this.f3016O = f;
        if (f > 0.0f && f < 1.0f && this.f3009H == 0) {
            this.f3009H = 2;
        }
    }

    /* renamed from: c */
    public void m41073c(String str) {
        float f;
        if (str == null || str.length() == 0) {
            this.f3061ao = 0.0f;
            return;
        }
        int i = -1;
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i2 = 0;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            if (substring.equalsIgnoreCase(ExifInterface.f6154en)) {
                i = 0;
            } else if (substring.equalsIgnoreCase("H")) {
                i = 1;
            }
            i2 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(i2);
            if (substring2.length() > 0) {
                try {
                    f = Float.parseFloat(substring2);
                } catch (NumberFormatException unused) {
                }
            }
            f = 0.0f;
        } else {
            String substring3 = str.substring(i2, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                try {
                    float parseFloat = Float.parseFloat(substring3);
                    float parseFloat2 = Float.parseFloat(substring4);
                    if (parseFloat <= 0.0f || parseFloat2 <= 0.0f) {
                        f = 0.0f;
                    } else if (i == 1) {
                        f = Math.abs(parseFloat2 / parseFloat);
                    } else {
                        f = Math.abs(parseFloat / parseFloat2);
                    }
                } catch (NumberFormatException unused2) {
                }
            }
            f = 0.0f;
        }
        if (f > 0.0f) {
            this.f3061ao = f;
            this.f3062ap = i;
        }
    }

    /* renamed from: a */
    public void m41123a(float f, int i) {
        this.f3061ao = f;
        this.f3062ap = i;
    }

    /* renamed from: ac */
    public float m41097ac() {
        return this.f3061ao;
    }

    /* renamed from: ad */
    public int m41096ad() {
        return this.f3062ap;
    }

    /* renamed from: a */
    public void m41124a(float f) {
        this.f3028aA = f;
    }

    /* renamed from: b */
    public void m41082b(float f) {
        this.f3029aB = f;
    }

    /* renamed from: r */
    public void m41037r(int i) {
        if (i < 0) {
            this.f3070ax = 0;
        } else {
            this.f3070ax = i;
        }
    }

    /* renamed from: s */
    public void m41035s(int i) {
        if (i < 0) {
            this.f3071ay = 0;
        } else {
            this.f3071ay = i;
        }
    }

    /* renamed from: g */
    public void m41060g(int i, int i2) {
        this.f3059am = i;
        int i3 = this.f3059am;
        int i4 = this.f3070ax;
        if (i3 < i4) {
            this.f3059am = i4;
        }
        this.f3060an = i2;
        int i5 = this.f3060an;
        int i6 = this.f3071ay;
        if (i5 < i6) {
            this.f3060an = i6;
        }
    }

    /* renamed from: a */
    public void m41118a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.f3063aq = i;
        this.f3064ar = i2;
        if (this.f3082bl == 8) {
            this.f3059am = 0;
            this.f3060an = 0;
            return;
        }
        if (this.f3057ak[0] != DimensionBehaviour.FIXED || i7 >= (i5 = this.f3059am)) {
            i5 = i7;
        }
        if (this.f3057ak[1] != DimensionBehaviour.FIXED || i8 >= (i6 = this.f3060an)) {
            i6 = i8;
        }
        this.f3059am = i5;
        this.f3060an = i6;
        int i9 = this.f3060an;
        int i10 = this.f3071ay;
        if (i9 < i10) {
            this.f3060an = i10;
        }
        int i11 = this.f3059am;
        int i12 = this.f3070ax;
        if (i11 < i12) {
            this.f3059am = i12;
        }
    }

    /* renamed from: a */
    public void m41120a(int i, int i2, int i3) {
        if (i3 == 0) {
            m41057h(i, i2);
        } else if (i3 == 1) {
            m41055i(i, i2);
        }
    }

    /* renamed from: h */
    public void m41057h(int i, int i2) {
        this.f3063aq = i;
        this.f3059am = i2 - i;
        int i3 = this.f3059am;
        int i4 = this.f3070ax;
        if (i3 < i4) {
            this.f3059am = i4;
        }
    }

    /* renamed from: i */
    public void m41055i(int i, int i2) {
        this.f3064ar = i;
        this.f3060an = i2 - i;
        int i3 = this.f3060an;
        int i4 = this.f3071ay;
        if (i3 < i4) {
            this.f3060an = i4;
        }
    }

    /* renamed from: t */
    int m41033t(int i) {
        if (i == 0) {
            return this.f3065as;
        }
        if (i == 1) {
            return this.f3066at;
        }
        return 0;
    }

    /* renamed from: j */
    void m41053j(int i, int i2) {
        if (i2 == 0) {
            this.f3065as = i;
        } else if (i2 == 1) {
            this.f3066at = i;
        }
    }

    /* renamed from: u */
    public void m41031u(int i) {
        this.f3069aw = i;
        this.f3074bd = i > 0;
    }

    /* renamed from: a */
    public void m41103a(Object obj) {
        this.f3080bj = obj;
    }

    /* renamed from: v */
    public void m41029v(int i) {
        if (i >= 0) {
            this.f3081bk = i;
        } else {
            this.f3081bk = 0;
        }
    }

    /* renamed from: ae */
    public int m41095ae() {
        return this.f3081bk;
    }

    /* renamed from: c */
    public void m41076c(float f) {
        this.f3045aR[0] = f;
    }

    /* renamed from: d */
    public void m41070d(float f) {
        this.f3045aR[1] = f;
    }

    /* renamed from: w */
    public void m41028w(int i) {
        this.f3041aN = i;
    }

    /* renamed from: af */
    public int m41094af() {
        return this.f3041aN;
    }

    /* renamed from: x */
    public void m41026x(int i) {
        this.f3042aO = i;
    }

    /* renamed from: ag */
    public int m41093ag() {
        return this.f3042aO;
    }

    /* renamed from: a */
    public boolean mo40807a() {
        return this.f3082bl != 8;
    }

    /* renamed from: a */
    public void m41109a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        mo40804a(type).m41173a(constraintWidget.mo40804a(type2), i, i2, true);
    }

    /* renamed from: a */
    public void m41107a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.m41159h() == this) {
            m41110a(constraintAnchor.m41158i(), constraintAnchor2.m41159h(), constraintAnchor2.m41158i(), i);
        }
    }

    /* renamed from: a */
    public void m41111a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        m41110a(type, constraintWidget, type2, 0);
    }

    /* renamed from: a */
    public void m41110a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        boolean z;
        if (type == ConstraintAnchor.Type.CENTER) {
            if (type2 == ConstraintAnchor.Type.CENTER) {
                ConstraintAnchor a = mo40804a(ConstraintAnchor.Type.LEFT);
                ConstraintAnchor a2 = mo40804a(ConstraintAnchor.Type.RIGHT);
                ConstraintAnchor a3 = mo40804a(ConstraintAnchor.Type.TOP);
                ConstraintAnchor a4 = mo40804a(ConstraintAnchor.Type.BOTTOM);
                boolean z2 = true;
                if ((a == null || !a.m41154m()) && (a2 == null || !a2.m41154m())) {
                    m41110a(ConstraintAnchor.Type.LEFT, constraintWidget, ConstraintAnchor.Type.LEFT, 0);
                    m41110a(ConstraintAnchor.Type.RIGHT, constraintWidget, ConstraintAnchor.Type.RIGHT, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((a3 == null || !a3.m41154m()) && (a4 == null || !a4.m41154m())) {
                    m41110a(ConstraintAnchor.Type.TOP, constraintWidget, ConstraintAnchor.Type.TOP, 0);
                    m41110a(ConstraintAnchor.Type.BOTTOM, constraintWidget, ConstraintAnchor.Type.BOTTOM, 0);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    mo40804a(ConstraintAnchor.Type.CENTER).m41174a(constraintWidget.mo40804a(ConstraintAnchor.Type.CENTER), 0);
                } else if (z) {
                    mo40804a(ConstraintAnchor.Type.CENTER_X).m41174a(constraintWidget.mo40804a(ConstraintAnchor.Type.CENTER_X), 0);
                } else if (z2) {
                    mo40804a(ConstraintAnchor.Type.CENTER_Y).m41174a(constraintWidget.mo40804a(ConstraintAnchor.Type.CENTER_Y), 0);
                }
            } else if (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT) {
                m41110a(ConstraintAnchor.Type.LEFT, constraintWidget, type2, 0);
                m41110a(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                mo40804a(ConstraintAnchor.Type.CENTER).m41174a(constraintWidget.mo40804a(type2), 0);
            } else if (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM) {
                m41110a(ConstraintAnchor.Type.TOP, constraintWidget, type2, 0);
                m41110a(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                mo40804a(ConstraintAnchor.Type.CENTER).m41174a(constraintWidget.mo40804a(type2), 0);
            }
        } else if (type == ConstraintAnchor.Type.CENTER_X && (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor a5 = mo40804a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a6 = constraintWidget.mo40804a(type2);
            ConstraintAnchor a7 = mo40804a(ConstraintAnchor.Type.RIGHT);
            a5.m41174a(a6, 0);
            a7.m41174a(a6, 0);
            mo40804a(ConstraintAnchor.Type.CENTER_X).m41174a(a6, 0);
        } else if (type == ConstraintAnchor.Type.CENTER_Y && (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor a8 = constraintWidget.mo40804a(type2);
            mo40804a(ConstraintAnchor.Type.TOP).m41174a(a8, 0);
            mo40804a(ConstraintAnchor.Type.BOTTOM).m41174a(a8, 0);
            mo40804a(ConstraintAnchor.Type.CENTER_Y).m41174a(a8, 0);
        } else if (type == ConstraintAnchor.Type.CENTER_X && type2 == ConstraintAnchor.Type.CENTER_X) {
            mo40804a(ConstraintAnchor.Type.LEFT).m41174a(constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT), 0);
            mo40804a(ConstraintAnchor.Type.RIGHT).m41174a(constraintWidget.mo40804a(ConstraintAnchor.Type.RIGHT), 0);
            mo40804a(ConstraintAnchor.Type.CENTER_X).m41174a(constraintWidget.mo40804a(type2), 0);
        } else if (type == ConstraintAnchor.Type.CENTER_Y && type2 == ConstraintAnchor.Type.CENTER_Y) {
            mo40804a(ConstraintAnchor.Type.TOP).m41174a(constraintWidget.mo40804a(ConstraintAnchor.Type.TOP), 0);
            mo40804a(ConstraintAnchor.Type.BOTTOM).m41174a(constraintWidget.mo40804a(ConstraintAnchor.Type.BOTTOM), 0);
            mo40804a(ConstraintAnchor.Type.CENTER_Y).m41174a(constraintWidget.mo40804a(type2), 0);
        } else {
            ConstraintAnchor a9 = mo40804a(type);
            ConstraintAnchor a10 = constraintWidget.mo40804a(type2);
            if (a9.m41175a(a10)) {
                if (type == ConstraintAnchor.Type.BASELINE) {
                    ConstraintAnchor a11 = mo40804a(ConstraintAnchor.Type.TOP);
                    ConstraintAnchor a12 = mo40804a(ConstraintAnchor.Type.BOTTOM);
                    if (a11 != null) {
                        a11.m41155l();
                    }
                    if (a12 != null) {
                        a12.m41155l();
                    }
                    i = 0;
                } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                    ConstraintAnchor a13 = mo40804a(ConstraintAnchor.Type.BASELINE);
                    if (a13 != null) {
                        a13.m41155l();
                    }
                    ConstraintAnchor a14 = mo40804a(ConstraintAnchor.Type.CENTER);
                    if (a14.m41156k() != a10) {
                        a14.m41155l();
                    }
                    ConstraintAnchor p = mo40804a(type).m41151p();
                    ConstraintAnchor a15 = mo40804a(ConstraintAnchor.Type.CENTER_Y);
                    if (a15.m41154m()) {
                        p.m41155l();
                        a15.m41155l();
                    }
                } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                    ConstraintAnchor a16 = mo40804a(ConstraintAnchor.Type.CENTER);
                    if (a16.m41156k() != a10) {
                        a16.m41155l();
                    }
                    ConstraintAnchor p2 = mo40804a(type).m41151p();
                    ConstraintAnchor a17 = mo40804a(ConstraintAnchor.Type.CENTER_X);
                    if (a17.m41154m()) {
                        p2.m41155l();
                        a17.m41155l();
                    }
                }
                a9.m41174a(a10, i);
            }
        }
    }

    /* renamed from: ah */
    public void m41092ah() {
        m41091ai();
        m41082b(f2990az);
        m41124a(f2990az);
    }

    /* renamed from: a */
    public void m41108a(ConstraintAnchor constraintAnchor) {
        if (m41150A() == null || !(m41150A() instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) m41150A()).m40889au()) {
            ConstraintAnchor a = mo40804a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a2 = mo40804a(ConstraintAnchor.Type.RIGHT);
            ConstraintAnchor a3 = mo40804a(ConstraintAnchor.Type.TOP);
            ConstraintAnchor a4 = mo40804a(ConstraintAnchor.Type.BOTTOM);
            ConstraintAnchor a5 = mo40804a(ConstraintAnchor.Type.CENTER);
            ConstraintAnchor a6 = mo40804a(ConstraintAnchor.Type.CENTER_X);
            ConstraintAnchor a7 = mo40804a(ConstraintAnchor.Type.CENTER_Y);
            if (constraintAnchor == a5) {
                if (a.m41154m() && a2.m41154m() && a.m41156k() == a2.m41156k()) {
                    a.m41155l();
                    a2.m41155l();
                }
                if (a3.m41154m() && a4.m41154m() && a3.m41156k() == a4.m41156k()) {
                    a3.m41155l();
                    a4.m41155l();
                }
                this.f3028aA = 0.5f;
                this.f3029aB = 0.5f;
            } else if (constraintAnchor == a6) {
                if (a.m41154m() && a2.m41154m() && a.m41156k().m41159h() == a2.m41156k().m41159h()) {
                    a.m41155l();
                    a2.m41155l();
                }
                this.f3028aA = 0.5f;
            } else if (constraintAnchor == a7) {
                if (a3.m41154m() && a4.m41154m() && a3.m41156k().m41159h() == a4.m41156k().m41159h()) {
                    a3.m41155l();
                    a4.m41155l();
                }
                this.f3029aB = 0.5f;
            } else if (constraintAnchor == a || constraintAnchor == a2) {
                if (a.m41154m() && a.m41156k() == a2.m41156k()) {
                    a5.m41155l();
                }
            } else if ((constraintAnchor == a3 || constraintAnchor == a4) && a3.m41154m() && a3.m41156k() == a4.m41156k()) {
                a5.m41155l();
            }
            constraintAnchor.m41155l();
        }
    }

    /* renamed from: ai */
    public void m41091ai() {
        ConstraintWidget A = m41150A();
        if (A == null || !(A instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) m41150A()).m40889au()) {
            int size = this.f3056ah.size();
            for (int i = 0; i < size; i++) {
                this.f3056ah.get(i).m41155l();
            }
        }
    }

    /* renamed from: a */
    public ConstraintAnchor mo40804a(ConstraintAnchor.Type type) {
        switch (type) {
            case LEFT:
                return this.f3021T;
            case TOP:
                return this.f3022U;
            case RIGHT:
                return this.f3023V;
            case BOTTOM:
                return this.f3024W;
            case BASELINE:
                return this.f3025X;
            case CENTER:
                return this.f3054aa;
            case CENTER_X:
                return this.f3026Y;
            case CENTER_Y:
                return this.f3027Z;
            case NONE:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    /* renamed from: aj */
    public DimensionBehaviour m41090aj() {
        return this.f3057ak[0];
    }

    /* renamed from: ak */
    public DimensionBehaviour m41089ak() {
        return this.f3057ak[1];
    }

    /* renamed from: y */
    public DimensionBehaviour m41024y(int i) {
        if (i == 0) {
            return m41090aj();
        }
        if (i == 1) {
            return m41089ak();
        }
        return null;
    }

    /* renamed from: a */
    public void m41106a(DimensionBehaviour dimensionBehaviour) {
        this.f3057ak[0] = dimensionBehaviour;
    }

    /* renamed from: b */
    public void m41079b(DimensionBehaviour dimensionBehaviour) {
        this.f3057ak[1] = dimensionBehaviour;
    }

    /* renamed from: al */
    public boolean m41088al() {
        if (this.f3021T.f2969c == null || this.f3021T.f2969c.f2969c != this.f3021T) {
            return this.f3023V.f2969c != null && this.f3023V.f2969c.f2969c == this.f3023V;
        }
        return true;
    }

    /* renamed from: z */
    public ConstraintWidget m41022z(int i) {
        if (i == 0) {
            if (this.f3021T.f2969c == null) {
                return null;
            }
            ConstraintAnchor constraintAnchor = this.f3021T.f2969c.f2969c;
            ConstraintAnchor constraintAnchor2 = this.f3021T;
            if (constraintAnchor == constraintAnchor2) {
                return constraintAnchor2.f2969c.f2967a;
            }
            return null;
        } else if (i != 1 || this.f3022U.f2969c == null) {
            return null;
        } else {
            ConstraintAnchor constraintAnchor3 = this.f3022U.f2969c.f2969c;
            ConstraintAnchor constraintAnchor4 = this.f3022U;
            if (constraintAnchor3 == constraintAnchor4) {
                return constraintAnchor4.f2969c.f2967a;
            }
            return null;
        }
    }

    /* renamed from: A */
    public ConstraintWidget m41149A(int i) {
        if (i == 0) {
            if (this.f3023V.f2969c == null) {
                return null;
            }
            ConstraintAnchor constraintAnchor = this.f3023V.f2969c.f2969c;
            ConstraintAnchor constraintAnchor2 = this.f3023V;
            if (constraintAnchor == constraintAnchor2) {
                return constraintAnchor2.f2969c.f2967a;
            }
            return null;
        } else if (i != 1 || this.f3024W.f2969c == null) {
            return null;
        } else {
            ConstraintAnchor constraintAnchor3 = this.f3024W.f2969c.f2969c;
            ConstraintAnchor constraintAnchor4 = this.f3024W;
            if (constraintAnchor3 == constraintAnchor4) {
                return constraintAnchor4.f2969c.f2967a;
            }
            return null;
        }
    }

    /* renamed from: am */
    public ConstraintWidget m41087am() {
        if (!m41088al()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor a = constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor k = a == null ? null : a.m41156k();
            ConstraintWidget h = k == null ? null : k.m41159h();
            if (h == m41150A()) {
                return constraintWidget;
            }
            ConstraintAnchor k2 = h == null ? null : h.mo40804a(ConstraintAnchor.Type.RIGHT).m41156k();
            if (k2 == null || k2.m41159h() == constraintWidget) {
                constraintWidget = h;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    /* renamed from: an */
    public boolean m41086an() {
        if (this.f3022U.f2969c == null || this.f3022U.f2969c.f2969c != this.f3022U) {
            return this.f3024W.f2969c != null && this.f3024W.f2969c.f2969c == this.f3024W;
        }
        return true;
    }

    /* renamed from: ao */
    public ConstraintWidget m41085ao() {
        if (!m41086an()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor a = constraintWidget.mo40804a(ConstraintAnchor.Type.TOP);
            ConstraintAnchor k = a == null ? null : a.m41156k();
            ConstraintWidget h = k == null ? null : k.m41159h();
            if (h == m41150A()) {
                return constraintWidget;
            }
            ConstraintAnchor k2 = h == null ? null : h.mo40804a(ConstraintAnchor.Type.BOTTOM).m41156k();
            if (k2 == null || k2.m41159h() == constraintWidget) {
                constraintWidget = h;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    /* renamed from: a */
    private boolean m41122a(int i) {
        int i2 = i * 2;
        if (this.f3055ag[i2].f2969c != null) {
            ConstraintAnchor constraintAnchor = this.f3055ag[i2].f2969c.f2969c;
            ConstraintAnchor[] constraintAnchorArr = this.f3055ag;
            if (constraintAnchor != constraintAnchorArr[i2]) {
                int i3 = i2 + 1;
                if (constraintAnchorArr[i3].f2969c != null && this.f3055ag[i3].f2969c.f2969c == this.f3055ag[i3]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x031c, code lost:
        if (r0 == (-1)) goto L_0x0320;
     */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0661  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo40805a(androidx.constraintlayout.solver.LinearSystem r51, boolean r52) {
        /*
            Method dump skipped, instructions count: 1639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.mo40805a(androidx.constraintlayout.solver.e, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ap */
    public boolean m41084ap() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    /* renamed from: a */
    public void m41101a(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.f3019R == -1) {
            if (z3 && !z4) {
                this.f3019R = 0;
            } else if (!z3 && z4) {
                this.f3019R = 1;
                if (this.f3062ap == -1) {
                    this.f3020S = 1.0f / this.f3020S;
                }
            }
        }
        if (this.f3019R == 0 && (!this.f3022U.m41154m() || !this.f3024W.m41154m())) {
            this.f3019R = 1;
        } else if (this.f3019R == 1 && (!this.f3021T.m41154m() || !this.f3023V.m41154m())) {
            this.f3019R = 0;
        }
        if (this.f3019R == -1 && (!this.f3022U.m41154m() || !this.f3024W.m41154m() || !this.f3021T.m41154m() || !this.f3023V.m41154m())) {
            if (this.f3022U.m41154m() && this.f3024W.m41154m()) {
                this.f3019R = 0;
            } else if (this.f3021T.m41154m() && this.f3023V.m41154m()) {
                this.f3020S = 1.0f / this.f3020S;
                this.f3019R = 1;
            }
        }
        if (this.f3019R != -1) {
            return;
        }
        if (this.f3011J > 0 && this.f3014M == 0) {
            this.f3019R = 0;
        } else if (this.f3011J == 0 && this.f3014M > 0) {
            this.f3020S = 1.0f / this.f3020S;
            this.f3019R = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x052a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:343:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m41113a(androidx.constraintlayout.solver.LinearSystem r32, boolean r33, boolean r34, boolean r35, boolean r36, androidx.constraintlayout.solver.SolverVariable r37, androidx.constraintlayout.solver.SolverVariable r38, androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour r39, boolean r40, androidx.constraintlayout.solver.widgets.ConstraintAnchor r41, androidx.constraintlayout.solver.widgets.ConstraintAnchor r42, int r43, int r44, int r45, int r46, float r47, boolean r48, boolean r49, boolean r50, boolean r51, boolean r52, int r53, int r54, int r55, int r56, float r57, boolean r58) {
        /*
            Method dump skipped, instructions count: 1466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.m41113a(androidx.constraintlayout.solver.e, boolean, boolean, boolean, boolean, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.solver.widgets.ConstraintAnchor, androidx.constraintlayout.solver.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    /* renamed from: b */
    public void mo40796b(LinearSystem eVar, boolean z) {
        VerticalWidgetRun nVar;
        HorizontalWidgetRun lVar;
        int b = eVar.m41386b(this.f3021T);
        int b2 = eVar.m41386b(this.f3022U);
        int b3 = eVar.m41386b(this.f3023V);
        int b4 = eVar.m41386b(this.f3024W);
        if (z && (lVar = this.f3092l) != null && lVar.f3211j.f3154j && this.f3092l.f3212k.f3154j) {
            b = this.f3092l.f3211j.f3151g;
            b3 = this.f3092l.f3212k.f3151g;
        }
        if (z && (nVar = this.f3093m) != null && nVar.f3211j.f3154j && this.f3093m.f3212k.f3154j) {
            b2 = this.f3093m.f3211j.f3151g;
            b4 = this.f3093m.f3212k.f3151g;
        }
        int i = b4 - b2;
        if (b3 - b < 0 || i < 0 || b == Integer.MIN_VALUE || b == Integer.MAX_VALUE || b2 == Integer.MIN_VALUE || b2 == Integer.MAX_VALUE || b3 == Integer.MIN_VALUE || b3 == Integer.MAX_VALUE || b4 == Integer.MIN_VALUE || b4 == Integer.MAX_VALUE) {
            b4 = 0;
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        m41118a(b, b2, b3, b4);
    }

    /* renamed from: a */
    public void mo40785a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        this.f3006E = constraintWidget.f3006E;
        this.f3007F = constraintWidget.f3007F;
        this.f3008G = constraintWidget.f3008G;
        this.f3009H = constraintWidget.f3009H;
        int[] iArr = this.f3010I;
        int[] iArr2 = constraintWidget.f3010I;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f3011J = constraintWidget.f3011J;
        this.f3012K = constraintWidget.f3012K;
        this.f3014M = constraintWidget.f3014M;
        this.f3015N = constraintWidget.f3015N;
        this.f3016O = constraintWidget.f3016O;
        this.f3017P = constraintWidget.f3017P;
        this.f3018Q = constraintWidget.f3018Q;
        this.f3019R = constraintWidget.f3019R;
        this.f3020S = constraintWidget.f3020S;
        int[] iArr3 = constraintWidget.f3072bb;
        this.f3072bb = Arrays.copyOf(iArr3, iArr3.length);
        this.f3073bc = constraintWidget.f3073bc;
        this.f3074bd = constraintWidget.f3074bd;
        this.f3075be = constraintWidget.f3075be;
        this.f3021T.m41155l();
        this.f3022U.m41155l();
        this.f3023V.m41155l();
        this.f3024W.m41155l();
        this.f3025X.m41155l();
        this.f3026Y.m41155l();
        this.f3027Z.m41155l();
        this.f3054aa.m41155l();
        this.f3057ak = (DimensionBehaviour[]) Arrays.copyOf(this.f3057ak, 2);
        ConstraintWidget constraintWidget2 = null;
        this.f3058al = this.f3058al == null ? null : hashMap.get(constraintWidget.f3058al);
        this.f3059am = constraintWidget.f3059am;
        this.f3060an = constraintWidget.f3060an;
        this.f3061ao = constraintWidget.f3061ao;
        this.f3062ap = constraintWidget.f3062ap;
        this.f3063aq = constraintWidget.f3063aq;
        this.f3064ar = constraintWidget.f3064ar;
        this.f3065as = constraintWidget.f3065as;
        this.f3066at = constraintWidget.f3066at;
        this.f3067au = constraintWidget.f3067au;
        this.f3068av = constraintWidget.f3068av;
        this.f3069aw = constraintWidget.f3069aw;
        this.f3070ax = constraintWidget.f3070ax;
        this.f3071ay = constraintWidget.f3071ay;
        this.f3028aA = constraintWidget.f3028aA;
        this.f3029aB = constraintWidget.f3029aB;
        this.f3080bj = constraintWidget.f3080bj;
        this.f3081bk = constraintWidget.f3081bk;
        this.f3082bl = constraintWidget.f3082bl;
        this.f3083bm = constraintWidget.f3083bm;
        this.f3084bn = constraintWidget.f3084bn;
        this.f3030aC = constraintWidget.f3030aC;
        this.f3031aD = constraintWidget.f3031aD;
        this.f3032aE = constraintWidget.f3032aE;
        this.f3033aF = constraintWidget.f3033aF;
        this.f3034aG = constraintWidget.f3034aG;
        this.f3035aH = constraintWidget.f3035aH;
        this.f3036aI = constraintWidget.f3036aI;
        this.f3037aJ = constraintWidget.f3037aJ;
        this.f3038aK = constraintWidget.f3038aK;
        this.f3039aL = constraintWidget.f3039aL;
        this.f3041aN = constraintWidget.f3041aN;
        this.f3042aO = constraintWidget.f3042aO;
        this.f3043aP = constraintWidget.f3043aP;
        this.f3044aQ = constraintWidget.f3044aQ;
        float[] fArr = this.f3045aR;
        float[] fArr2 = constraintWidget.f3045aR;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.f3046aS;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.f3046aS;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.f3047aT;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.f3047aT;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget3 = constraintWidget.f3048aU;
        this.f3048aU = constraintWidget3 == null ? null : hashMap.get(constraintWidget3);
        ConstraintWidget constraintWidget4 = constraintWidget.f3049aV;
        if (constraintWidget4 != null) {
            constraintWidget2 = hashMap.get(constraintWidget4);
        }
        this.f3049aV = constraintWidget2;
    }

    /* renamed from: a */
    public void mo40894a(boolean z, boolean z2) {
        int i;
        int i2;
        boolean i3 = z & this.f3092l.m40918i();
        boolean i4 = z2 & this.f3093m.m40918i();
        int i5 = this.f3092l.f3211j.f3151g;
        int i6 = this.f3093m.f3211j.f3151g;
        int i7 = this.f3092l.f3212k.f3151g;
        int i8 = this.f3093m.f3212k.f3151g;
        int i9 = i8 - i6;
        if (i7 - i5 < 0 || i9 < 0 || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        int i10 = i7 - i5;
        int i11 = i8 - i6;
        if (i3) {
            this.f3063aq = i5;
        }
        if (i4) {
            this.f3064ar = i6;
        }
        if (this.f3082bl == 8) {
            this.f3059am = 0;
            this.f3060an = 0;
            return;
        }
        if (i3) {
            if (this.f3057ak[0] != DimensionBehaviour.FIXED || i10 >= (i2 = this.f3059am)) {
                i2 = i10;
            }
            this.f3059am = i2;
            int i12 = this.f3059am;
            int i13 = this.f3070ax;
            if (i12 < i13) {
                this.f3059am = i13;
            }
        }
        if (i4) {
            if (this.f3057ak[1] != DimensionBehaviour.FIXED || i11 >= (i = this.f3060an)) {
                i = i11;
            }
            this.f3060an = i;
            int i14 = this.f3060an;
            int i15 = this.f3071ay;
            if (i14 < i15) {
                this.f3060an = i15;
            }
        }
    }

    /* renamed from: a */
    public void m41104a(ConstraintWidgetContainer dVar, LinearSystem eVar, HashSet<ConstraintWidget> hashSet, int i, boolean z) {
        if (z) {
            if (hashSet.contains(this)) {
                Optimizer.m40781a(dVar, eVar, this);
                hashSet.remove(this);
                mo40805a(eVar, dVar.m40884b(64));
            } else {
                return;
            }
        }
        if (i == 0) {
            HashSet<ConstraintAnchor> a = this.f3021T.m41179a();
            if (a != null) {
                Iterator<ConstraintAnchor> it = a.iterator();
                while (it.hasNext()) {
                    it.next().f2967a.m41104a(dVar, eVar, hashSet, i, true);
                }
            }
            HashSet<ConstraintAnchor> a2 = this.f3023V.m41179a();
            if (a2 != null) {
                Iterator<ConstraintAnchor> it2 = a2.iterator();
                while (it2.hasNext()) {
                    it2.next().f2967a.m41104a(dVar, eVar, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> a3 = this.f3022U.m41179a();
        if (a3 != null) {
            Iterator<ConstraintAnchor> it3 = a3.iterator();
            while (it3.hasNext()) {
                it3.next().f2967a.m41104a(dVar, eVar, hashSet, i, true);
            }
        }
        HashSet<ConstraintAnchor> a4 = this.f3024W.m41179a();
        if (a4 != null) {
            Iterator<ConstraintAnchor> it4 = a4.iterator();
            while (it4.hasNext()) {
                it4.next().f2967a.m41104a(dVar, eVar, hashSet, i, true);
            }
        }
        HashSet<ConstraintAnchor> a5 = this.f3025X.m41179a();
        if (a5 != null) {
            Iterator<ConstraintAnchor> it5 = a5.iterator();
            while (it5.hasNext()) {
                it5.next().f2967a.m41104a(dVar, eVar, hashSet, i, true);
            }
        }
    }
}
