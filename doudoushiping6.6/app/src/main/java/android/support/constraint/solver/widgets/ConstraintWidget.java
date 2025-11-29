package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0273c;
import android.support.constraint.solver.C0275e;
import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ConstraintWidget {

    /* renamed from: T */
    protected static final int f722T = 0;

    /* renamed from: U */
    protected static final int f723U = 1;

    /* renamed from: V */
    protected static final int f724V = 2;

    /* renamed from: W */
    protected static final int f725W = 3;

    /* renamed from: X */
    protected static final int f726X = 4;

    /* renamed from: a */
    private static final boolean f727a = false;

    /* renamed from: aa */
    static final int f728aa = 0;

    /* renamed from: ab */
    static final int f729ab = 1;

    /* renamed from: ap */
    public static float f730ap = 0.5f;

    /* renamed from: b */
    private static final int f731b = -2;

    /* renamed from: e */
    protected static final int f732e = 1;

    /* renamed from: f */
    protected static final int f733f = 2;

    /* renamed from: g */
    public static final int f734g = 0;

    /* renamed from: h */
    public static final int f735h = 1;

    /* renamed from: i */
    public static final int f736i = 2;

    /* renamed from: j */
    public static final int f737j = 3;

    /* renamed from: k */
    public static final int f738k = 4;

    /* renamed from: l */
    public static final int f739l = -1;

    /* renamed from: m */
    public static final int f740m = 0;

    /* renamed from: n */
    public static final int f741n = 1;

    /* renamed from: o */
    public static final int f742o = 0;

    /* renamed from: p */
    public static final int f743p = 4;

    /* renamed from: q */
    public static final int f744q = 8;

    /* renamed from: r */
    public static final int f745r = 0;

    /* renamed from: s */
    public static final int f746s = 1;

    /* renamed from: t */
    public static final int f747t = 2;

    /* renamed from: A */
    int[] f748A;

    /* renamed from: B */
    int f749B;

    /* renamed from: C */
    int f750C;

    /* renamed from: D */
    float f751D;

    /* renamed from: E */
    int f752E;

    /* renamed from: F */
    int f753F;

    /* renamed from: G */
    float f754G;

    /* renamed from: H */
    boolean f755H;

    /* renamed from: I */
    boolean f756I;

    /* renamed from: J */
    int f757J;

    /* renamed from: K */
    float f758K;

    /* renamed from: L */
    ConstraintAnchor f759L;

    /* renamed from: M */
    ConstraintAnchor f760M;

    /* renamed from: N */
    ConstraintAnchor f761N;

    /* renamed from: O */
    ConstraintAnchor f762O;

    /* renamed from: P */
    ConstraintAnchor f763P;

    /* renamed from: Q */
    ConstraintAnchor f764Q;

    /* renamed from: R */
    ConstraintAnchor f765R;

    /* renamed from: S */
    ConstraintAnchor f766S;

    /* renamed from: Y */
    protected ConstraintAnchor[] f767Y;

    /* renamed from: Z */
    protected ArrayList<ConstraintAnchor> f768Z;

    /* renamed from: aA */
    boolean f769aA;

    /* renamed from: aB */
    boolean f770aB;

    /* renamed from: aC */
    int f771aC;

    /* renamed from: aD */
    int f772aD;

    /* renamed from: aE */
    boolean f773aE;

    /* renamed from: aF */
    boolean f774aF;

    /* renamed from: aG */
    float[] f775aG;

    /* renamed from: aH */
    protected ConstraintWidget[] f776aH;

    /* renamed from: aI */
    protected ConstraintWidget[] f777aI;

    /* renamed from: aJ */
    ConstraintWidget f778aJ;

    /* renamed from: aK */
    ConstraintWidget f779aK;

    /* renamed from: aL */
    private int f780aL;

    /* renamed from: aM */
    private int f781aM;

    /* renamed from: aN */
    private int f782aN;

    /* renamed from: aO */
    private int f783aO;

    /* renamed from: aP */
    private int f784aP;

    /* renamed from: aQ */
    private int f785aQ;

    /* renamed from: aR */
    private Object f786aR;

    /* renamed from: aS */
    private int f787aS;

    /* renamed from: aT */
    private int f788aT;

    /* renamed from: aU */
    private String f789aU;

    /* renamed from: aV */
    private String f790aV;

    /* renamed from: ac */
    protected DimensionBehaviour[] f791ac;

    /* renamed from: ad */
    ConstraintWidget f792ad;

    /* renamed from: ae */
    int f793ae;

    /* renamed from: af */
    int f794af;

    /* renamed from: ag */
    protected float f795ag;

    /* renamed from: ah */
    protected int f796ah;

    /* renamed from: ai */
    protected int f797ai;

    /* renamed from: aj */
    protected int f798aj;

    /* renamed from: ak */
    protected int f799ak;

    /* renamed from: al */
    protected int f800al;

    /* renamed from: am */
    int f801am;

    /* renamed from: an */
    protected int f802an;

    /* renamed from: ao */
    protected int f803ao;

    /* renamed from: aq */
    float f804aq;

    /* renamed from: ar */
    float f805ar;

    /* renamed from: as */
    int f806as;

    /* renamed from: at */
    int f807at;

    /* renamed from: au */
    int f808au;

    /* renamed from: av */
    int f809av;

    /* renamed from: aw */
    boolean f810aw;

    /* renamed from: ax */
    boolean f811ax;

    /* renamed from: ay */
    boolean f812ay;

    /* renamed from: az */
    boolean f813az;

    /* renamed from: c */
    private int[] f814c;

    /* renamed from: d */
    private float f815d;

    /* renamed from: u */
    public int f816u;

    /* renamed from: v */
    public int f817v;

    /* renamed from: w */
    C0296k f818w;

    /* renamed from: x */
    C0296k f819x;

    /* renamed from: y */
    int f820y;

    /* renamed from: z */
    int f821z;

    /* loaded from: classes3.dex */
    public enum ContentAlignment {
        BEGIN,
        MIDDLE,
        END,
        TOP,
        VERTICAL_MIDDLE,
        BOTTOM,
        LEFT,
        RIGHT
    }

    /* loaded from: classes3.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* renamed from: c */
    public void mo71814c() {
    }

    /* renamed from: c */
    public void m71859c(ConstraintWidget constraintWidget) {
    }

    /* renamed from: o */
    public int m71840o() {
        return this.f814c[1];
    }

    /* renamed from: p */
    public int m71838p() {
        return this.f814c[0];
    }

    /* renamed from: g */
    public void m71849g(int i) {
        this.f814c[0] = i;
    }

    /* renamed from: h */
    public void m71847h(int i) {
        this.f814c[1] = i;
    }

    /* renamed from: q */
    public boolean m71836q() {
        return this.f820y == 0 && this.f795ag == 0.0f && this.f749B == 0 && this.f750C == 0 && this.f791ac[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    /* renamed from: r */
    public boolean m71834r() {
        return this.f821z == 0 && this.f795ag == 0.0f && this.f752E == 0 && this.f753F == 0 && this.f791ac[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    /* renamed from: s */
    public void mo71680s() {
        this.f759L.m71946j();
        this.f760M.m71946j();
        this.f761N.m71946j();
        this.f762O.m71946j();
        this.f763P.m71946j();
        this.f764Q.m71946j();
        this.f765R.m71946j();
        this.f766S.m71946j();
        this.f792ad = null;
        this.f815d = 0.0f;
        this.f793ae = 0;
        this.f794af = 0;
        this.f795ag = 0.0f;
        this.f796ah = -1;
        this.f797ai = 0;
        this.f798aj = 0;
        this.f780aL = 0;
        this.f781aM = 0;
        this.f782aN = 0;
        this.f783aO = 0;
        this.f799ak = 0;
        this.f800al = 0;
        this.f801am = 0;
        this.f802an = 0;
        this.f803ao = 0;
        this.f784aP = 0;
        this.f785aQ = 0;
        float f = f730ap;
        this.f804aq = f;
        this.f805ar = f;
        this.f791ac[0] = DimensionBehaviour.FIXED;
        this.f791ac[1] = DimensionBehaviour.FIXED;
        this.f786aR = null;
        this.f787aS = 0;
        this.f788aT = 0;
        this.f790aV = null;
        this.f769aA = false;
        this.f770aB = false;
        this.f771aC = 0;
        this.f772aD = 0;
        this.f773aE = false;
        this.f774aF = false;
        float[] fArr = this.f775aG;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f816u = -1;
        this.f817v = -1;
        int[] iArr = this.f814c;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f820y = 0;
        this.f821z = 0;
        this.f751D = 1.0f;
        this.f754G = 1.0f;
        this.f750C = Integer.MAX_VALUE;
        this.f753F = Integer.MAX_VALUE;
        this.f749B = 0;
        this.f752E = 0;
        this.f757J = -1;
        this.f758K = 1.0f;
        C0296k kVar = this.f818w;
        if (kVar != null) {
            kVar.mo71701b();
        }
        C0296k kVar2 = this.f819x;
        if (kVar2 != null) {
            kVar2.mo71701b();
        }
    }

    /* renamed from: b */
    public void mo71815b() {
        for (int i = 0; i < 6; i++) {
            this.f767Y[i].m71971a().mo71701b();
        }
    }

    /* renamed from: t */
    public void m71831t() {
        for (int i = 0; i < 6; i++) {
            this.f767Y[i].m71971a().m71708c();
        }
    }

    /* renamed from: b */
    public void mo71748b(int i) {
        C0293h.m71727a(i, this);
    }

    /* renamed from: u */
    public boolean m71829u() {
        return this.f759L.m71971a().f950r == 1 && this.f761N.m71971a().f950r == 1 && this.f760M.m71971a().f950r == 1 && this.f762O.m71971a().f950r == 1;
    }

    /* renamed from: v */
    public C0296k m71827v() {
        if (this.f818w == null) {
            this.f818w = new C0296k();
        }
        return this.f818w;
    }

    /* renamed from: w */
    public C0296k m71825w() {
        if (this.f819x == null) {
            this.f819x = new C0296k();
        }
        return this.f819x;
    }

    public ConstraintWidget() {
        this.f816u = -1;
        this.f817v = -1;
        this.f820y = 0;
        this.f821z = 0;
        this.f748A = new int[2];
        this.f749B = 0;
        this.f750C = 0;
        this.f751D = 1.0f;
        this.f752E = 0;
        this.f753F = 0;
        this.f754G = 1.0f;
        this.f757J = -1;
        this.f758K = 1.0f;
        this.f814c = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f815d = 0.0f;
        this.f759L = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f760M = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f761N = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f762O = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f763P = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f764Q = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f765R = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.f766S = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f767Y = new ConstraintAnchor[]{this.f759L, this.f761N, this.f760M, this.f762O, this.f763P, this.f766S};
        this.f768Z = new ArrayList<>();
        this.f791ac = new DimensionBehaviour[]{DimensionBehaviour.FIXED, DimensionBehaviour.FIXED};
        this.f792ad = null;
        this.f793ae = 0;
        this.f794af = 0;
        this.f795ag = 0.0f;
        this.f796ah = -1;
        this.f797ai = 0;
        this.f798aj = 0;
        this.f780aL = 0;
        this.f781aM = 0;
        this.f782aN = 0;
        this.f783aO = 0;
        this.f799ak = 0;
        this.f800al = 0;
        this.f801am = 0;
        float f = f730ap;
        this.f804aq = f;
        this.f805ar = f;
        this.f787aS = 0;
        this.f788aT = 0;
        this.f789aU = null;
        this.f790aV = null;
        this.f771aC = 0;
        this.f772aD = 0;
        this.f775aG = new float[]{-1.0f, -1.0f};
        this.f776aH = new ConstraintWidget[]{null, null};
        this.f777aI = new ConstraintWidget[]{null, null};
        this.f778aJ = null;
        this.f779aK = null;
        m71853e();
    }

    public ConstraintWidget(int i, int i2, int i3, int i4) {
        this.f816u = -1;
        this.f817v = -1;
        this.f820y = 0;
        this.f821z = 0;
        this.f748A = new int[2];
        this.f749B = 0;
        this.f750C = 0;
        this.f751D = 1.0f;
        this.f752E = 0;
        this.f753F = 0;
        this.f754G = 1.0f;
        this.f757J = -1;
        this.f758K = 1.0f;
        this.f814c = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f815d = 0.0f;
        this.f759L = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f760M = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f761N = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f762O = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f763P = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f764Q = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f765R = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.f766S = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f767Y = new ConstraintAnchor[]{this.f759L, this.f761N, this.f760M, this.f762O, this.f763P, this.f766S};
        this.f768Z = new ArrayList<>();
        this.f791ac = new DimensionBehaviour[]{DimensionBehaviour.FIXED, DimensionBehaviour.FIXED};
        this.f792ad = null;
        this.f793ae = 0;
        this.f794af = 0;
        this.f795ag = 0.0f;
        this.f796ah = -1;
        this.f797ai = 0;
        this.f798aj = 0;
        this.f780aL = 0;
        this.f781aM = 0;
        this.f782aN = 0;
        this.f783aO = 0;
        this.f799ak = 0;
        this.f800al = 0;
        this.f801am = 0;
        float f = f730ap;
        this.f804aq = f;
        this.f805ar = f;
        this.f787aS = 0;
        this.f788aT = 0;
        this.f789aU = null;
        this.f790aV = null;
        this.f771aC = 0;
        this.f772aD = 0;
        this.f775aG = new float[]{-1.0f, -1.0f};
        this.f776aH = new ConstraintWidget[]{null, null};
        this.f777aI = new ConstraintWidget[]{null, null};
        this.f778aJ = null;
        this.f779aK = null;
        this.f797ai = i;
        this.f798aj = i2;
        this.f793ae = i3;
        this.f794af = i4;
        m71853e();
        m71881an();
    }

    public ConstraintWidget(int i, int i2) {
        this(0, 0, i, i2);
    }

    /* renamed from: a */
    public void mo71691a(C0273c cVar) {
        this.f759L.m71969a(cVar);
        this.f760M.m71969a(cVar);
        this.f761N.m71969a(cVar);
        this.f762O.m71969a(cVar);
        this.f763P.m71969a(cVar);
        this.f766S.m71969a(cVar);
        this.f764Q.m71969a(cVar);
        this.f765R.m71969a(cVar);
    }

    /* renamed from: e */
    private void m71853e() {
        this.f768Z.add(this.f759L);
        this.f768Z.add(this.f760M);
        this.f768Z.add(this.f761N);
        this.f768Z.add(this.f762O);
        this.f768Z.add(this.f764Q);
        this.f768Z.add(this.f765R);
        this.f768Z.add(this.f766S);
        this.f768Z.add(this.f763P);
    }

    /* renamed from: x */
    public boolean m71823x() {
        return this.f792ad == null;
    }

    /* renamed from: y */
    public boolean m71821y() {
        ConstraintWidget constraintWidget;
        return (this instanceof C0289e) && ((constraintWidget = this.f792ad) == null || !(constraintWidget instanceof C0289e));
    }

    /* renamed from: z */
    public boolean m71819z() {
        ConstraintWidget B = m71938B();
        if (B == null) {
            return false;
        }
        while (B != null) {
            if (B instanceof C0289e) {
                return true;
            }
            B = B.m71938B();
        }
        return false;
    }

    /* renamed from: a */
    public boolean m71897a(ConstraintWidget constraintWidget) {
        ConstraintWidget B = m71938B();
        if (B == constraintWidget) {
            return true;
        }
        if (B == constraintWidget.m71938B()) {
            return false;
        }
        while (B != null) {
            if (B == constraintWidget || B == constraintWidget.m71938B()) {
                return true;
            }
            B = B.m71938B();
        }
        return false;
    }

    /* renamed from: A */
    public C0300n m71939A() {
        ConstraintWidget constraintWidget = this;
        while (constraintWidget.m71938B() != null) {
            constraintWidget = constraintWidget.m71938B();
        }
        if (constraintWidget instanceof C0300n) {
            return (C0300n) constraintWidget;
        }
        return null;
    }

    /* renamed from: B */
    public ConstraintWidget m71938B() {
        return this.f792ad;
    }

    /* renamed from: b */
    public void m71864b(ConstraintWidget constraintWidget) {
        this.f792ad = constraintWidget;
    }

    /* renamed from: b */
    public void m71862b(boolean z) {
        this.f755H = z;
    }

    /* renamed from: C */
    public boolean m71937C() {
        return this.f755H;
    }

    /* renamed from: c */
    public void m71857c(boolean z) {
        this.f756I = z;
    }

    /* renamed from: D */
    public boolean m71936D() {
        return this.f756I;
    }

    /* renamed from: a */
    public void m71896a(ConstraintWidget constraintWidget, float f, int i) {
        m71905a(ConstraintAnchor.Type.CENTER, constraintWidget, ConstraintAnchor.Type.CENTER, i, 0);
        this.f815d = f;
    }

    /* renamed from: d */
    public String mo71745d() {
        return this.f790aV;
    }

    /* renamed from: b */
    public void m71863b(String str) {
        this.f790aV = str;
    }

    /* renamed from: i */
    public void m71846i(int i) {
        this.f788aT = i;
    }

    /* renamed from: E */
    public int m71935E() {
        return this.f788aT;
    }

    /* renamed from: F */
    public String m71934F() {
        return this.f789aU;
    }

    /* renamed from: c */
    public void m71858c(String str) {
        this.f789aU = str;
    }

    /* renamed from: a */
    public void mo71798a(C0275e eVar, String str) {
        this.f789aU = str;
        SolverVariable a = eVar.m72017a(this.f759L);
        SolverVariable a2 = eVar.m72017a(this.f760M);
        SolverVariable a3 = eVar.m72017a(this.f761N);
        SolverVariable a4 = eVar.m72017a(this.f762O);
        a.m72087a(str + ".left");
        a2.m72087a(str + ".top");
        a3.m72087a(str + ".right");
        a4.m72087a(str + ".bottom");
        if (this.f801am > 0) {
            SolverVariable a5 = eVar.m72017a(this.f763P);
            a5.m72087a(str + ".baseline");
        }
    }

    /* renamed from: c */
    public void m71860c(C0275e eVar) {
        eVar.m72017a(this.f759L);
        eVar.m72017a(this.f760M);
        eVar.m72017a(this.f761N);
        eVar.m72017a(this.f762O);
        if (this.f801am > 0) {
            eVar.m72017a(this.f763P);
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f790aV != null) {
            str = "type: " + this.f790aV + ConstantUtils.PLACEHOLDER_STR_ONE;
        } else {
            str = str2;
        }
        sb.append(str);
        if (this.f789aU != null) {
            str2 = "id: " + this.f789aU + ConstantUtils.PLACEHOLDER_STR_ONE;
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f797ai);
        sb.append(", ");
        sb.append(this.f798aj);
        sb.append(") - (");
        sb.append(this.f793ae);
        sb.append(" x ");
        sb.append(this.f794af);
        sb.append(") wrap: (");
        sb.append(this.f784aP);
        sb.append(" x ");
        sb.append(this.f785aQ);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: G */
    int m71933G() {
        return this.f780aL;
    }

    /* renamed from: H */
    int m71932H() {
        return this.f781aM;
    }

    /* renamed from: I */
    public int m71931I() {
        return this.f780aL + this.f782aN;
    }

    /* renamed from: J */
    public int m71930J() {
        return this.f781aM + this.f783aO;
    }

    /* renamed from: K */
    public int m71929K() {
        return this.f797ai;
    }

    /* renamed from: L */
    public int m71928L() {
        return this.f798aj;
    }

    /* renamed from: M */
    public int m71927M() {
        if (this.f788aT == 8) {
            return 0;
        }
        return this.f793ae;
    }

    /* renamed from: N */
    public int m71926N() {
        int i;
        int i2 = this.f793ae;
        if (this.f791ac[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.f820y == 1) {
            i = Math.max(this.f749B, i2);
        } else {
            i = this.f749B;
            if (i > 0) {
                this.f793ae = i;
            } else {
                i = 0;
            }
        }
        int i3 = this.f750C;
        return (i3 <= 0 || i3 >= i) ? i : i3;
    }

    /* renamed from: O */
    public int m71925O() {
        int i;
        int i2 = this.f794af;
        if (this.f791ac[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.f821z == 1) {
            i = Math.max(this.f752E, i2);
        } else {
            i = this.f752E;
            if (i > 0) {
                this.f794af = i;
            } else {
                i = 0;
            }
        }
        int i3 = this.f753F;
        return (i3 <= 0 || i3 >= i) ? i : i3;
    }

    /* renamed from: P */
    public int m71924P() {
        return this.f784aP;
    }

    /* renamed from: Q */
    public int m71923Q() {
        if (this.f788aT == 8) {
            return 0;
        }
        return this.f794af;
    }

    /* renamed from: R */
    public int m71922R() {
        return this.f785aQ;
    }

    /* renamed from: S */
    public int m71921S() {
        return this.f780aL + this.f799ak;
    }

    /* renamed from: T */
    public int m71920T() {
        return this.f781aM + this.f800al;
    }

    /* renamed from: U */
    public int m71919U() {
        return this.f782aN;
    }

    /* renamed from: V */
    public int m71918V() {
        return this.f783aO;
    }

    /* renamed from: W */
    public int m71917W() {
        return m71920T() + this.f783aO;
    }

    /* renamed from: X */
    public int m71916X() {
        return m71921S() + this.f782aN;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: Y */
    public int m71915Y() {
        return this.f797ai + this.f799ak;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: Z */
    public int m71914Z() {
        return this.f798aj + this.f800al;
    }

    /* renamed from: aa */
    public int m71892aa() {
        return this.f802an;
    }

    /* renamed from: ab */
    public int m71891ab() {
        return this.f803ao;
    }

    /* renamed from: ac */
    public int m71890ac() {
        return m71929K();
    }

    /* renamed from: ad */
    public int m71889ad() {
        return m71928L();
    }

    /* renamed from: ae */
    public int m71888ae() {
        return m71929K() + this.f793ae;
    }

    /* renamed from: af */
    public int m71887af() {
        return m71928L() + this.f794af;
    }

    /* renamed from: ag */
    public float m71886ag() {
        return this.f804aq;
    }

    /* renamed from: ah */
    public float m71885ah() {
        return this.f805ar;
    }

    /* renamed from: ai */
    public boolean m71884ai() {
        return this.f801am > 0;
    }

    /* renamed from: aj */
    public int m71883aj() {
        return this.f801am;
    }

    /* renamed from: ak */
    public Object m71882ak() {
        return this.f786aR;
    }

    /* renamed from: al */
    public ArrayList<ConstraintAnchor> mo71749al() {
        return this.f768Z;
    }

    /* renamed from: j */
    public void m71845j(int i) {
        this.f797ai = i;
    }

    /* renamed from: k */
    public void m71844k(int i) {
        this.f798aj = i;
    }

    /* renamed from: b */
    public void m71867b(int i, int i2) {
        this.f797ai = i;
        this.f798aj = i2;
    }

    /* renamed from: c */
    public void mo71684c(int i, int i2) {
        this.f799ak = i;
        this.f800al = i2;
    }

    /* renamed from: a */
    public void m71908a(ConstraintAnchor.Type type, int i) {
        int i2 = C02821.f822a[type.ordinal()];
        if (i2 == 1) {
            this.f759L.f710h = i;
        } else if (i2 == 2) {
            this.f760M.f710h = i;
        } else if (i2 == 3) {
            this.f761N.f710h = i;
        } else if (i2 == 4) {
            this.f762O.f710h = i;
        }
    }

    /* renamed from: am */
    public void mo71685am() {
        int i = this.f797ai;
        int i2 = this.f798aj;
        this.f780aL = i;
        this.f781aM = i2;
        this.f782aN = (this.f793ae + i) - i;
        this.f783aO = (this.f794af + i2) - i2;
    }

    /* renamed from: an */
    public void m71881an() {
        int i = this.f797ai;
        int i2 = this.f798aj;
        this.f780aL = i;
        this.f781aM = i2;
        this.f782aN = (this.f793ae + i) - i;
        this.f783aO = (this.f794af + i2) - i2;
    }

    /* renamed from: d */
    public void mo71743d(int i, int i2) {
        this.f780aL = i - this.f799ak;
        this.f781aM = i2 - this.f800al;
        this.f797ai = this.f780aL;
        this.f798aj = this.f781aM;
    }

    /* renamed from: l */
    public void m71843l(int i) {
        this.f780aL = i - this.f799ak;
        this.f797ai = this.f780aL;
    }

    /* renamed from: m */
    public void m71842m(int i) {
        this.f781aM = i - this.f800al;
        this.f798aj = this.f781aM;
    }

    /* renamed from: n */
    public void m71841n(int i) {
        this.f782aN = i;
    }

    /* renamed from: o */
    public void m71839o(int i) {
        this.f783aO = i;
    }

    /* renamed from: p */
    public void m71837p(int i) {
        this.f793ae = i;
        int i2 = this.f793ae;
        int i3 = this.f802an;
        if (i2 < i3) {
            this.f793ae = i3;
        }
    }

    /* renamed from: q */
    public void m71835q(int i) {
        this.f794af = i;
        int i2 = this.f794af;
        int i3 = this.f803ao;
        if (i2 < i3) {
            this.f794af = i3;
        }
    }

    /* renamed from: a */
    public void m71911a(int i, int i2, int i3, float f) {
        this.f820y = i;
        this.f749B = i2;
        this.f750C = i3;
        this.f751D = f;
        if (f < 1.0f && this.f820y == 0) {
            this.f820y = 2;
        }
    }

    /* renamed from: b */
    public void m71866b(int i, int i2, int i3, float f) {
        this.f821z = i;
        this.f752E = i2;
        this.f753F = i3;
        this.f754G = f;
        if (f < 1.0f && this.f821z == 0) {
            this.f821z = 2;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0084 -> B:36:0x0085). Please submit an issue!!! */
    /* renamed from: d */
    public void m71854d(String str) {
        float f;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.f795ag = 0.0f;
            return;
        }
        int i2 = -1;
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i3 = 0;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            if (substring.equalsIgnoreCase("W")) {
                i2 = 0;
            } else if (substring.equalsIgnoreCase("H")) {
                i2 = 1;
            }
            i3 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(i3);
            if (substring2.length() > 0) {
                f = Float.parseFloat(substring2);
            }
            f = 0.0f;
        } else {
            String substring3 = str.substring(i3, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                float parseFloat = Float.parseFloat(substring3);
                float parseFloat2 = Float.parseFloat(substring4);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    if (i2 == 1) {
                        f = Math.abs(parseFloat2 / parseFloat);
                    } else {
                        f = Math.abs(parseFloat / parseFloat2);
                    }
                }
            }
            f = 0.0f;
        }
        i = (f > i ? 1 : (f == i ? 0 : -1));
        if (i > 0) {
            this.f795ag = f;
            this.f796ah = i2;
        }
    }

    /* renamed from: a */
    public void m71912a(float f, int i) {
        this.f795ag = f;
        this.f796ah = i;
    }

    /* renamed from: ao */
    public float m71880ao() {
        return this.f795ag;
    }

    /* renamed from: ap */
    public int m71879ap() {
        return this.f796ah;
    }

    /* renamed from: a */
    public void m71913a(float f) {
        this.f804aq = f;
    }

    /* renamed from: b */
    public void m71868b(float f) {
        this.f805ar = f;
    }

    /* renamed from: r */
    public void m71833r(int i) {
        if (i < 0) {
            this.f802an = 0;
        } else {
            this.f802an = i;
        }
    }

    /* renamed from: s */
    public void m71832s(int i) {
        if (i < 0) {
            this.f803ao = 0;
        } else {
            this.f803ao = i;
        }
    }

    /* renamed from: t */
    public void m71830t(int i) {
        this.f784aP = i;
    }

    /* renamed from: u */
    public void m71828u(int i) {
        this.f785aQ = i;
    }

    /* renamed from: e */
    public void m71852e(int i, int i2) {
        this.f793ae = i;
        int i3 = this.f793ae;
        int i4 = this.f802an;
        if (i3 < i4) {
            this.f793ae = i4;
        }
        this.f794af = i2;
        int i5 = this.f794af;
        int i6 = this.f803ao;
        if (i5 < i6) {
            this.f794af = i6;
        }
    }

    /* renamed from: a */
    public void m71910a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.f797ai = i;
        this.f798aj = i2;
        if (this.f788aT == 8) {
            this.f793ae = 0;
            this.f794af = 0;
            return;
        }
        if (this.f791ac[0] != DimensionBehaviour.FIXED || i7 >= (i5 = this.f793ae)) {
            i5 = i7;
        }
        if (this.f791ac[1] != DimensionBehaviour.FIXED || i8 >= (i6 = this.f794af)) {
            i6 = i8;
        }
        this.f793ae = i5;
        this.f794af = i6;
        int i9 = this.f794af;
        int i10 = this.f803ao;
        if (i9 < i10) {
            this.f794af = i10;
        }
        int i11 = this.f793ae;
        int i12 = this.f802an;
        if (i11 < i12) {
            this.f793ae = i12;
        }
    }

    /* renamed from: f */
    public void m71850f(int i, int i2) {
        this.f797ai = i;
        this.f793ae = i2 - i;
        int i3 = this.f793ae;
        int i4 = this.f802an;
        if (i3 < i4) {
            this.f793ae = i4;
        }
    }

    /* renamed from: g */
    public void m71848g(int i, int i2) {
        this.f798aj = i;
        this.f794af = i2 - i;
        int i3 = this.f794af;
        int i4 = this.f803ao;
        if (i3 < i4) {
            this.f794af = i4;
        }
    }

    /* renamed from: v */
    public void m71826v(int i) {
        this.f801am = i;
    }

    /* renamed from: a */
    public void m71895a(Object obj) {
        this.f786aR = obj;
    }

    /* renamed from: w */
    public void m71824w(int i) {
        if (i >= 0) {
            this.f787aS = i;
        } else {
            this.f787aS = 0;
        }
    }

    /* renamed from: aq */
    public int m71878aq() {
        return this.f787aS;
    }

    /* renamed from: c */
    public void m71861c(float f) {
        this.f775aG[0] = f;
    }

    /* renamed from: d */
    public void m71856d(float f) {
        this.f775aG[1] = f;
    }

    /* renamed from: x */
    public void m71822x(int i) {
        this.f771aC = i;
    }

    /* renamed from: ar */
    public int m71877ar() {
        return this.f771aC;
    }

    /* renamed from: y */
    public void m71820y(int i) {
        this.f772aD = i;
    }

    /* renamed from: as */
    public int m71876as() {
        return this.f772aD;
    }

    /* renamed from: a */
    public boolean mo71755a() {
        return this.f788aT != 8;
    }

    /* renamed from: a */
    public void m71905a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        mo71752a(type).m71963a(constraintWidget.mo71752a(type2), i, i2, ConstraintAnchor.Strength.STRONG, 0, true);
    }

    /* renamed from: a */
    public void m71900a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i, int i2) {
        m71899a(constraintAnchor, constraintAnchor2, i, ConstraintAnchor.Strength.STRONG, i2);
    }

    /* renamed from: a */
    public void m71901a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        m71899a(constraintAnchor, constraintAnchor2, i, ConstraintAnchor.Strength.STRONG, 0);
    }

    /* renamed from: a */
    public void m71899a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i, ConstraintAnchor.Strength strength, int i2) {
        if (constraintAnchor.m71955c() == this) {
            m71903a(constraintAnchor.m71952d(), constraintAnchor2.m71955c(), constraintAnchor2.m71952d(), i, strength, i2);
        }
    }

    /* renamed from: a */
    public void m71906a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        m71904a(type, constraintWidget, type2, i, ConstraintAnchor.Strength.STRONG);
    }

    /* renamed from: a */
    public void m71907a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        m71904a(type, constraintWidget, type2, 0, ConstraintAnchor.Strength.STRONG);
    }

    /* renamed from: a */
    public void m71904a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, ConstraintAnchor.Strength strength) {
        m71903a(type, constraintWidget, type2, i, strength, 0);
    }

    /* renamed from: a */
    public void m71903a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, ConstraintAnchor.Strength strength, int i2) {
        boolean z;
        int i3 = 0;
        if (type == ConstraintAnchor.Type.CENTER) {
            if (type2 == ConstraintAnchor.Type.CENTER) {
                ConstraintAnchor a = mo71752a(ConstraintAnchor.Type.LEFT);
                ConstraintAnchor a2 = mo71752a(ConstraintAnchor.Type.RIGHT);
                ConstraintAnchor a3 = mo71752a(ConstraintAnchor.Type.TOP);
                ConstraintAnchor a4 = mo71752a(ConstraintAnchor.Type.BOTTOM);
                boolean z2 = true;
                if ((a == null || !a.m71945k()) && (a2 == null || !a2.m71945k())) {
                    m71903a(ConstraintAnchor.Type.LEFT, constraintWidget, ConstraintAnchor.Type.LEFT, 0, strength, i2);
                    m71903a(ConstraintAnchor.Type.RIGHT, constraintWidget, ConstraintAnchor.Type.RIGHT, 0, strength, i2);
                    z = true;
                } else {
                    z = false;
                }
                if ((a3 == null || !a3.m71945k()) && (a4 == null || !a4.m71945k())) {
                    m71903a(ConstraintAnchor.Type.TOP, constraintWidget, ConstraintAnchor.Type.TOP, 0, strength, i2);
                    m71903a(ConstraintAnchor.Type.BOTTOM, constraintWidget, ConstraintAnchor.Type.BOTTOM, 0, strength, i2);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    mo71752a(ConstraintAnchor.Type.CENTER).m71964a(constraintWidget.mo71752a(ConstraintAnchor.Type.CENTER), 0, i2);
                } else if (z) {
                    mo71752a(ConstraintAnchor.Type.CENTER_X).m71964a(constraintWidget.mo71752a(ConstraintAnchor.Type.CENTER_X), 0, i2);
                } else if (z2) {
                    mo71752a(ConstraintAnchor.Type.CENTER_Y).m71964a(constraintWidget.mo71752a(ConstraintAnchor.Type.CENTER_Y), 0, i2);
                }
            } else if (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT) {
                m71903a(ConstraintAnchor.Type.LEFT, constraintWidget, type2, 0, strength, i2);
                m71903a(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0, strength, i2);
                mo71752a(ConstraintAnchor.Type.CENTER).m71964a(constraintWidget.mo71752a(type2), 0, i2);
            } else if (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM) {
                m71903a(ConstraintAnchor.Type.TOP, constraintWidget, type2, 0, strength, i2);
                m71903a(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0, strength, i2);
                mo71752a(ConstraintAnchor.Type.CENTER).m71964a(constraintWidget.mo71752a(type2), 0, i2);
            }
        } else if (type == ConstraintAnchor.Type.CENTER_X && (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor a5 = mo71752a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a6 = constraintWidget.mo71752a(type2);
            ConstraintAnchor a7 = mo71752a(ConstraintAnchor.Type.RIGHT);
            a5.m71964a(a6, 0, i2);
            a7.m71964a(a6, 0, i2);
            mo71752a(ConstraintAnchor.Type.CENTER_X).m71964a(a6, 0, i2);
        } else if (type == ConstraintAnchor.Type.CENTER_Y && (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor a8 = constraintWidget.mo71752a(type2);
            mo71752a(ConstraintAnchor.Type.TOP).m71964a(a8, 0, i2);
            mo71752a(ConstraintAnchor.Type.BOTTOM).m71964a(a8, 0, i2);
            mo71752a(ConstraintAnchor.Type.CENTER_Y).m71964a(a8, 0, i2);
        } else if (type == ConstraintAnchor.Type.CENTER_X && type2 == ConstraintAnchor.Type.CENTER_X) {
            mo71752a(ConstraintAnchor.Type.LEFT).m71964a(constraintWidget.mo71752a(ConstraintAnchor.Type.LEFT), 0, i2);
            mo71752a(ConstraintAnchor.Type.RIGHT).m71964a(constraintWidget.mo71752a(ConstraintAnchor.Type.RIGHT), 0, i2);
            mo71752a(ConstraintAnchor.Type.CENTER_X).m71964a(constraintWidget.mo71752a(type2), 0, i2);
        } else if (type == ConstraintAnchor.Type.CENTER_Y && type2 == ConstraintAnchor.Type.CENTER_Y) {
            mo71752a(ConstraintAnchor.Type.TOP).m71964a(constraintWidget.mo71752a(ConstraintAnchor.Type.TOP), 0, i2);
            mo71752a(ConstraintAnchor.Type.BOTTOM).m71964a(constraintWidget.mo71752a(ConstraintAnchor.Type.BOTTOM), 0, i2);
            mo71752a(ConstraintAnchor.Type.CENTER_Y).m71964a(constraintWidget.mo71752a(type2), 0, i2);
        } else {
            ConstraintAnchor a9 = mo71752a(type);
            ConstraintAnchor a10 = constraintWidget.mo71752a(type2);
            if (a9.m71966a(a10)) {
                if (type == ConstraintAnchor.Type.BASELINE) {
                    ConstraintAnchor a11 = mo71752a(ConstraintAnchor.Type.TOP);
                    ConstraintAnchor a12 = mo71752a(ConstraintAnchor.Type.BOTTOM);
                    if (a11 != null) {
                        a11.m71946j();
                    }
                    if (a12 != null) {
                        a12.m71946j();
                    }
                } else {
                    if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                        ConstraintAnchor a13 = mo71752a(ConstraintAnchor.Type.BASELINE);
                        if (a13 != null) {
                            a13.m71946j();
                        }
                        ConstraintAnchor a14 = mo71752a(ConstraintAnchor.Type.CENTER);
                        if (a14.m71949g() != a10) {
                            a14.m71946j();
                        }
                        ConstraintAnchor p = mo71752a(type).m71940p();
                        ConstraintAnchor a15 = mo71752a(ConstraintAnchor.Type.CENTER_Y);
                        if (a15.m71945k()) {
                            p.m71946j();
                            a15.m71946j();
                        }
                    } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                        ConstraintAnchor a16 = mo71752a(ConstraintAnchor.Type.CENTER);
                        if (a16.m71949g() != a10) {
                            a16.m71946j();
                        }
                        ConstraintAnchor p2 = mo71752a(type).m71940p();
                        ConstraintAnchor a17 = mo71752a(ConstraintAnchor.Type.CENTER_X);
                        if (a17.m71945k()) {
                            p2.m71946j();
                            a17.m71946j();
                        }
                    }
                    i3 = i;
                }
                a9.m71962a(a10, i3, strength, i2);
                a10.m71955c().m71859c(a9.m71955c());
            }
        }
    }

    /* renamed from: at */
    public void m71875at() {
        m71874au();
        m71868b(f730ap);
        m71913a(f730ap);
        if (!(this instanceof C0289e)) {
            if (m71873av() == DimensionBehaviour.MATCH_CONSTRAINT) {
                if (m71927M() == m71924P()) {
                    m71898a(DimensionBehaviour.WRAP_CONTENT);
                } else if (m71927M() > m71892aa()) {
                    m71898a(DimensionBehaviour.FIXED);
                }
            }
            if (m71872aw() != DimensionBehaviour.MATCH_CONSTRAINT) {
                return;
            }
            if (m71923Q() == m71922R()) {
                m71865b(DimensionBehaviour.WRAP_CONTENT);
            } else if (m71923Q() > m71891ab()) {
                m71865b(DimensionBehaviour.FIXED);
            }
        }
    }

    /* renamed from: a */
    public void m71902a(ConstraintAnchor constraintAnchor) {
        if (m71938B() == null || !(m71938B() instanceof C0289e) || !((C0289e) m71938B()).mo71756m()) {
            ConstraintAnchor a = mo71752a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a2 = mo71752a(ConstraintAnchor.Type.RIGHT);
            ConstraintAnchor a3 = mo71752a(ConstraintAnchor.Type.TOP);
            ConstraintAnchor a4 = mo71752a(ConstraintAnchor.Type.BOTTOM);
            ConstraintAnchor a5 = mo71752a(ConstraintAnchor.Type.CENTER);
            ConstraintAnchor a6 = mo71752a(ConstraintAnchor.Type.CENTER_X);
            ConstraintAnchor a7 = mo71752a(ConstraintAnchor.Type.CENTER_Y);
            if (constraintAnchor == a5) {
                if (a.m71945k() && a2.m71945k() && a.m71949g() == a2.m71949g()) {
                    a.m71946j();
                    a2.m71946j();
                }
                if (a3.m71945k() && a4.m71945k() && a3.m71949g() == a4.m71949g()) {
                    a3.m71946j();
                    a4.m71946j();
                }
                this.f804aq = 0.5f;
                this.f805ar = 0.5f;
            } else if (constraintAnchor == a6) {
                if (a.m71945k() && a2.m71945k() && a.m71949g().m71955c() == a2.m71949g().m71955c()) {
                    a.m71946j();
                    a2.m71946j();
                }
                this.f804aq = 0.5f;
            } else if (constraintAnchor == a7) {
                if (a3.m71945k() && a4.m71945k() && a3.m71949g().m71955c() == a4.m71949g().m71955c()) {
                    a3.m71946j();
                    a4.m71946j();
                }
                this.f805ar = 0.5f;
            } else if (constraintAnchor == a || constraintAnchor == a2) {
                if (a.m71945k() && a.m71949g() == a2.m71949g()) {
                    a5.m71946j();
                }
            } else if ((constraintAnchor == a3 || constraintAnchor == a4) && a3.m71945k() && a3.m71949g() == a4.m71949g()) {
                a5.m71946j();
            }
            constraintAnchor.m71946j();
        }
    }

    /* renamed from: au */
    public void m71874au() {
        ConstraintWidget B = m71938B();
        if (B == null || !(B instanceof C0289e) || !((C0289e) m71938B()).mo71756m()) {
            int size = this.f768Z.size();
            for (int i = 0; i < size; i++) {
                this.f768Z.get(i).m71946j();
            }
        }
    }

    /* renamed from: z */
    public void m71818z(int i) {
        ConstraintWidget B = m71938B();
        if (B == null || !(B instanceof C0289e) || !((C0289e) m71938B()).mo71756m()) {
            int size = this.f768Z.size();
            for (int i2 = 0; i2 < size; i2++) {
                ConstraintAnchor constraintAnchor = this.f768Z.get(i2);
                if (i == constraintAnchor.m71947i()) {
                    if (constraintAnchor.m71943m()) {
                        m71868b(f730ap);
                    } else {
                        m71913a(f730ap);
                    }
                    constraintAnchor.m71946j();
                }
            }
        }
    }

    /* renamed from: d */
    public void m71855d(ConstraintWidget constraintWidget) {
        ArrayList<ConstraintAnchor> al = mo71749al();
        int size = al.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = al.get(i);
            if (constraintAnchor.m71945k() && constraintAnchor.m71949g().m71955c() == constraintWidget) {
                constraintAnchor.m71946j();
            }
        }
    }

    /* renamed from: e */
    public void m71851e(ConstraintWidget constraintWidget) {
        ArrayList<ConstraintAnchor> al = mo71749al();
        int size = al.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = al.get(i);
            if (constraintAnchor.m71945k() && constraintAnchor.m71949g().m71955c() == constraintWidget && constraintAnchor.m71947i() == 2) {
                constraintAnchor.m71946j();
            }
        }
    }

    /* renamed from: a */
    public ConstraintAnchor mo71752a(ConstraintAnchor.Type type) {
        switch (type) {
            case LEFT:
                return this.f759L;
            case TOP:
                return this.f760M;
            case RIGHT:
                return this.f761N;
            case BOTTOM:
                return this.f762O;
            case BASELINE:
                return this.f763P;
            case CENTER:
                return this.f766S;
            case CENTER_X:
                return this.f764Q;
            case CENTER_Y:
                return this.f765R;
            case NONE:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    /* renamed from: av */
    public DimensionBehaviour m71873av() {
        return this.f791ac[0];
    }

    /* renamed from: aw */
    public DimensionBehaviour m71872aw() {
        return this.f791ac[1];
    }

    /* renamed from: a */
    public void m71898a(DimensionBehaviour dimensionBehaviour) {
        this.f791ac[0] = dimensionBehaviour;
        if (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
            m71837p(this.f784aP);
        }
    }

    /* renamed from: b */
    public void m71865b(DimensionBehaviour dimensionBehaviour) {
        this.f791ac[1] = dimensionBehaviour;
        if (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
            m71835q(this.f785aQ);
        }
    }

    /* renamed from: ax */
    public boolean m71871ax() {
        if (this.f759L.f708f == null || this.f759L.f708f.f708f != this.f759L) {
            return this.f761N.f708f != null && this.f761N.f708f.f708f == this.f761N;
        }
        return true;
    }

    /* renamed from: ay */
    public ConstraintWidget m71870ay() {
        if (!m71871ax()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor a = constraintWidget.mo71752a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor g = a == null ? null : a.m71949g();
            ConstraintWidget c = g == null ? null : g.m71955c();
            if (c == m71938B()) {
                return constraintWidget;
            }
            ConstraintAnchor g2 = c == null ? null : c.mo71752a(ConstraintAnchor.Type.RIGHT).m71949g();
            if (g2 == null || g2.m71955c() == constraintWidget) {
                constraintWidget = c;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    /* renamed from: az */
    public boolean m71869az() {
        if (this.f760M.f708f == null || this.f760M.f708f.f708f != this.f760M) {
            return this.f762O.f708f != null && this.f762O.f708f.f708f == this.f762O;
        }
        return true;
    }

    /* renamed from: aA */
    public ConstraintWidget m71893aA() {
        if (!m71869az()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor a = constraintWidget.mo71752a(ConstraintAnchor.Type.TOP);
            ConstraintAnchor g = a == null ? null : a.m71949g();
            ConstraintWidget c = g == null ? null : g.m71955c();
            if (c == m71938B()) {
                return constraintWidget;
            }
            ConstraintAnchor g2 = c == null ? null : c.mo71752a(ConstraintAnchor.Type.BOTTOM).m71949g();
            if (g2 == null || g2.m71955c() == constraintWidget) {
                constraintWidget = c;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x0224, code lost:
        if (r1 != (-1)) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo71753a(android.support.constraint.solver.C0275e r39) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.widgets.ConstraintWidget.mo71753a(android.support.constraint.solver.e):void");
    }

    /* renamed from: a */
    public void m71894a(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.f757J == -1) {
            if (z3 && !z4) {
                this.f757J = 0;
            } else if (!z3 && z4) {
                this.f757J = 1;
                if (this.f796ah == -1) {
                    this.f758K = 1.0f / this.f758K;
                }
            }
        }
        if (this.f757J == 0 && (!this.f760M.m71945k() || !this.f762O.m71945k())) {
            this.f757J = 1;
        } else if (this.f757J == 1 && (!this.f759L.m71945k() || !this.f761N.m71945k())) {
            this.f757J = 0;
        }
        if (this.f757J == -1 && (!this.f760M.m71945k() || !this.f762O.m71945k() || !this.f759L.m71945k() || !this.f761N.m71945k())) {
            if (this.f760M.m71945k() && this.f762O.m71945k()) {
                this.f757J = 0;
            } else if (this.f759L.m71945k() && this.f761N.m71945k()) {
                this.f758K = 1.0f / this.f758K;
                this.f757J = 1;
            }
        }
        if (this.f757J == -1) {
            if (z && !z2) {
                this.f757J = 0;
            } else if (!z && z2) {
                this.f758K = 1.0f / this.f758K;
                this.f757J = 1;
            }
        }
        if (this.f757J == -1) {
            if (this.f749B > 0 && this.f752E == 0) {
                this.f757J = 0;
            } else if (this.f749B == 0 && this.f752E > 0) {
                this.f758K = 1.0f / this.f758K;
                this.f757J = 1;
            }
        }
        if (this.f757J == -1 && z && z2) {
            this.f758K = 1.0f / this.f758K;
            this.f757J = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x024a, code lost:
        if (r2 > 0) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x024c, code lost:
        if (r15 <= 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x024f, code lost:
        r1 = 6;
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0252, code lost:
        r1 = 4;
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0254, code lost:
        r7 = r22;
        r26.m72002c(r14, r7, r32.m71951e(), r1);
        r26.m72002c(r9, r8, -r33.m71951e(), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0265, code lost:
        if (r2 > 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0267, code lost:
        if (r15 <= 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x026a, code lost:
        r23 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x026d, code lost:
        r23 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x026f, code lost:
        r16 = r6;
        r1 = r23;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0108  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m71909a(android.support.constraint.solver.C0275e r26, boolean r27, android.support.constraint.solver.SolverVariable r28, android.support.constraint.solver.SolverVariable r29, android.support.constraint.solver.widgets.ConstraintWidget.DimensionBehaviour r30, boolean r31, android.support.constraint.solver.widgets.ConstraintAnchor r32, android.support.constraint.solver.widgets.ConstraintAnchor r33, int r34, int r35, int r36, int r37, float r38, boolean r39, boolean r40, int r41, int r42, int r43, float r44, boolean r45) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.solver.widgets.ConstraintWidget.m71909a(android.support.constraint.solver.e, boolean, android.support.constraint.solver.SolverVariable, android.support.constraint.solver.SolverVariable, android.support.constraint.solver.widgets.ConstraintWidget$DimensionBehaviour, boolean, android.support.constraint.solver.widgets.ConstraintAnchor, android.support.constraint.solver.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, int, int, int, float, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.constraint.solver.widgets.ConstraintWidget$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C02821 {

        /* renamed from: b */
        static final /* synthetic */ int[] f823b = new int[DimensionBehaviour.values().length];

        static {
            try {
                f823b[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f823b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f823b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f823b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f822a = new int[ConstraintAnchor.Type.values().length];
            try {
                f822a[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f822a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f822a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f822a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f822a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f822a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f822a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f822a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f822a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* renamed from: b */
    public void mo71747b(C0275e eVar) {
        int b = eVar.m72006b(this.f759L);
        int b2 = eVar.m72006b(this.f760M);
        int b3 = eVar.m72006b(this.f761N);
        int b4 = eVar.m72006b(this.f762O);
        int i = b4 - b2;
        if (b3 - b < 0 || i < 0 || b == Integer.MIN_VALUE || b == Integer.MAX_VALUE || b2 == Integer.MIN_VALUE || b2 == Integer.MAX_VALUE || b3 == Integer.MIN_VALUE || b3 == Integer.MAX_VALUE || b4 == Integer.MIN_VALUE || b4 == Integer.MAX_VALUE) {
            b4 = 0;
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        m71910a(b, b2, b3, b4);
    }
}
