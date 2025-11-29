package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ConstraintWidget {

    /* renamed from: U */
    protected static final int f2036U = 0;

    /* renamed from: V */
    protected static final int f2037V = 1;

    /* renamed from: W */
    protected static final int f2038W = 2;

    /* renamed from: X */
    protected static final int f2039X = 3;

    /* renamed from: Y */
    protected static final int f2040Y = 4;

    /* renamed from: a */
    private static final boolean f2041a = false;

    /* renamed from: ab */
    static final int f2042ab = 0;

    /* renamed from: ac */
    static final int f2043ac = 1;

    /* renamed from: as */
    public static float f2044as = 0.5f;

    /* renamed from: b */
    private static final int f2045b = -2;

    /* renamed from: e */
    protected static final int f2046e = 1;

    /* renamed from: f */
    protected static final int f2047f = 2;

    /* renamed from: g */
    public static final int f2048g = 0;

    /* renamed from: h */
    public static final int f2049h = 1;

    /* renamed from: i */
    public static final int f2050i = 2;

    /* renamed from: j */
    public static final int f2051j = 3;

    /* renamed from: k */
    public static final int f2052k = 4;

    /* renamed from: l */
    public static final int f2053l = -1;

    /* renamed from: m */
    public static final int f2054m = 0;

    /* renamed from: n */
    public static final int f2055n = 1;

    /* renamed from: o */
    public static final int f2056o = 0;

    /* renamed from: p */
    public static final int f2057p = 4;

    /* renamed from: q */
    public static final int f2058q = 8;

    /* renamed from: r */
    public static final int f2059r = 0;

    /* renamed from: s */
    public static final int f2060s = 1;

    /* renamed from: t */
    public static final int f2061t = 2;

    /* renamed from: A */
    int[] f2062A;

    /* renamed from: B */
    int f2063B;

    /* renamed from: C */
    int f2064C;

    /* renamed from: D */
    float f2065D;

    /* renamed from: E */
    int f2066E;

    /* renamed from: F */
    int f2067F;

    /* renamed from: G */
    float f2068G;

    /* renamed from: H */
    boolean f2069H;

    /* renamed from: I */
    boolean f2070I;

    /* renamed from: J */
    int f2071J;

    /* renamed from: K */
    float f2072K;

    /* renamed from: L */
    ConstraintWidgetGroup f2073L;

    /* renamed from: M */
    ConstraintAnchor f2074M;

    /* renamed from: N */
    ConstraintAnchor f2075N;

    /* renamed from: O */
    ConstraintAnchor f2076O;

    /* renamed from: P */
    ConstraintAnchor f2077P;

    /* renamed from: Q */
    ConstraintAnchor f2078Q;

    /* renamed from: R */
    ConstraintAnchor f2079R;

    /* renamed from: S */
    ConstraintAnchor f2080S;

    /* renamed from: T */
    ConstraintAnchor f2081T;

    /* renamed from: Z */
    protected ConstraintAnchor[] f2082Z;

    /* renamed from: aA */
    boolean f2083aA;

    /* renamed from: aB */
    boolean f2084aB;

    /* renamed from: aC */
    boolean f2085aC;

    /* renamed from: aD */
    boolean f2086aD;

    /* renamed from: aE */
    boolean f2087aE;

    /* renamed from: aF */
    boolean f2088aF;

    /* renamed from: aG */
    boolean f2089aG;

    /* renamed from: aH */
    boolean f2090aH;

    /* renamed from: aI */
    int f2091aI;

    /* renamed from: aJ */
    int f2092aJ;

    /* renamed from: aK */
    boolean f2093aK;

    /* renamed from: aL */
    boolean f2094aL;

    /* renamed from: aM */
    float[] f2095aM;

    /* renamed from: aN */
    protected ConstraintWidget[] f2096aN;

    /* renamed from: aO */
    protected ConstraintWidget[] f2097aO;

    /* renamed from: aP */
    ConstraintWidget f2098aP;

    /* renamed from: aQ */
    ConstraintWidget f2099aQ;

    /* renamed from: aR */
    private int f2100aR;

    /* renamed from: aS */
    private int f2101aS;

    /* renamed from: aT */
    private int f2102aT;

    /* renamed from: aU */
    private int f2103aU;

    /* renamed from: aV */
    private int f2104aV;

    /* renamed from: aW */
    private int f2105aW;

    /* renamed from: aX */
    private Object f2106aX;

    /* renamed from: aY */
    private int f2107aY;

    /* renamed from: aZ */
    private int f2108aZ;

    /* renamed from: aa */
    protected ArrayList<ConstraintAnchor> f2109aa;

    /* renamed from: ad */
    protected DimensionBehaviour[] f2110ad;

    /* renamed from: ae */
    ConstraintWidget f2111ae;

    /* renamed from: af */
    int f2112af;

    /* renamed from: ag */
    int f2113ag;

    /* renamed from: ah */
    protected float f2114ah;

    /* renamed from: ai */
    protected int f2115ai;

    /* renamed from: aj */
    protected int f2116aj;

    /* renamed from: ak */
    protected int f2117ak;

    /* renamed from: al */
    int f2118al;

    /* renamed from: am */
    int f2119am;

    /* renamed from: an */
    protected int f2120an;

    /* renamed from: ao */
    protected int f2121ao;

    /* renamed from: ap */
    int f2122ap;

    /* renamed from: aq */
    protected int f2123aq;

    /* renamed from: ar */
    protected int f2124ar;

    /* renamed from: at */
    float f2125at;

    /* renamed from: au */
    float f2126au;

    /* renamed from: av */
    int f2127av;

    /* renamed from: aw */
    int f2128aw;

    /* renamed from: ax */
    int f2129ax;

    /* renamed from: ay */
    int f2130ay;

    /* renamed from: az */
    boolean f2131az;

    /* renamed from: ba */
    private String f2132ba;

    /* renamed from: bb */
    private String f2133bb;

    /* renamed from: c */
    private int[] f2134c;

    /* renamed from: d */
    private float f2135d;

    /* renamed from: u */
    public int f2136u;

    /* renamed from: v */
    public int f2137v;

    /* renamed from: w */
    ResolutionDimension f2138w;

    /* renamed from: x */
    ResolutionDimension f2139x;

    /* renamed from: y */
    int f2140y;

    /* renamed from: z */
    int f2141z;

    /* loaded from: classes.dex */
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

    /* loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* renamed from: c */
    public void m36927c(ConstraintWidget constraintWidget) {
    }

    /* renamed from: d */
    public void mo36867d() {
    }

    /* renamed from: o */
    public int m36906o() {
        return this.f2134c[1];
    }

    /* renamed from: p */
    public int m36904p() {
        return this.f2134c[0];
    }

    /* renamed from: g */
    public void m36917g(int i) {
        this.f2134c[0] = i;
    }

    /* renamed from: h */
    public void m36915h(int i) {
        this.f2134c[1] = i;
    }

    /* renamed from: q */
    public boolean m36902q() {
        return this.f2140y == 0 && this.f2114ah == 0.0f && this.f2063B == 0 && this.f2064C == 0 && this.f2110ad[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    /* renamed from: r */
    public boolean m36900r() {
        return this.f2141z == 0 && this.f2114ah == 0.0f && this.f2066E == 0 && this.f2067F == 0 && this.f2110ad[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    /* renamed from: s */
    public void mo36723s() {
        this.f2074M.m37020j();
        this.f2075N.m37020j();
        this.f2076O.m37020j();
        this.f2077P.m37020j();
        this.f2078Q.m37020j();
        this.f2079R.m37020j();
        this.f2080S.m37020j();
        this.f2081T.m37020j();
        this.f2111ae = null;
        this.f2135d = 0.0f;
        this.f2112af = 0;
        this.f2113ag = 0;
        this.f2114ah = 0.0f;
        this.f2115ai = -1;
        this.f2116aj = 0;
        this.f2117ak = 0;
        this.f2100aR = 0;
        this.f2101aS = 0;
        this.f2102aT = 0;
        this.f2103aU = 0;
        this.f2120an = 0;
        this.f2121ao = 0;
        this.f2122ap = 0;
        this.f2123aq = 0;
        this.f2124ar = 0;
        this.f2104aV = 0;
        this.f2105aW = 0;
        float f = f2044as;
        this.f2125at = f;
        this.f2126au = f;
        this.f2110ad[0] = DimensionBehaviour.FIXED;
        this.f2110ad[1] = DimensionBehaviour.FIXED;
        this.f2106aX = null;
        this.f2107aY = 0;
        this.f2108aZ = 0;
        this.f2133bb = null;
        this.f2086aD = false;
        this.f2087aE = false;
        this.f2091aI = 0;
        this.f2092aJ = 0;
        this.f2093aK = false;
        this.f2094aL = false;
        float[] fArr = this.f2095aM;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f2136u = -1;
        this.f2137v = -1;
        int[] iArr = this.f2134c;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f2140y = 0;
        this.f2141z = 0;
        this.f2065D = 1.0f;
        this.f2068G = 1.0f;
        this.f2064C = Integer.MAX_VALUE;
        this.f2067F = Integer.MAX_VALUE;
        this.f2063B = 0;
        this.f2066E = 0;
        this.f2071J = -1;
        this.f2072K = 1.0f;
        ResolutionDimension mVar = this.f2138w;
        if (mVar != null) {
            mVar.mo36745b();
        }
        ResolutionDimension mVar2 = this.f2139x;
        if (mVar2 != null) {
            mVar2.mo36745b();
        }
        this.f2073L = null;
        this.f2088aF = false;
        this.f2089aG = false;
        this.f2090aH = false;
    }

    /* renamed from: c */
    public void mo36868c() {
        for (int i = 0; i < 6; i++) {
            this.f2082Z[i].m37045a().mo36745b();
        }
    }

    /* renamed from: t */
    public void m36897t() {
        for (int i = 0; i < 6; i++) {
            this.f2082Z[i].m37045a().m36752c();
        }
    }

    /* renamed from: b */
    public void mo36793b(int i) {
        Optimizer.m36772a(i, this);
    }

    /* renamed from: u */
    public boolean m36895u() {
        return this.f2074M.m37045a().f2289r == 1 && this.f2076O.m37045a().f2289r == 1 && this.f2075N.m37045a().f2289r == 1 && this.f2077P.m37045a().f2289r == 1;
    }

    /* renamed from: v */
    public ResolutionDimension m36893v() {
        if (this.f2138w == null) {
            this.f2138w = new ResolutionDimension();
        }
        return this.f2138w;
    }

    /* renamed from: w */
    public ResolutionDimension m36891w() {
        if (this.f2139x == null) {
            this.f2139x = new ResolutionDimension();
        }
        return this.f2139x;
    }

    public ConstraintWidget() {
        this.f2136u = -1;
        this.f2137v = -1;
        this.f2140y = 0;
        this.f2141z = 0;
        this.f2062A = new int[2];
        this.f2063B = 0;
        this.f2064C = 0;
        this.f2065D = 1.0f;
        this.f2066E = 0;
        this.f2067F = 0;
        this.f2068G = 1.0f;
        this.f2071J = -1;
        this.f2072K = 1.0f;
        this.f2073L = null;
        this.f2134c = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f2135d = 0.0f;
        this.f2074M = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f2075N = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f2076O = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f2077P = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f2078Q = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f2079R = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f2080S = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.f2081T = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f2082Z = new ConstraintAnchor[]{this.f2074M, this.f2076O, this.f2075N, this.f2077P, this.f2078Q, this.f2081T};
        this.f2109aa = new ArrayList<>();
        this.f2110ad = new DimensionBehaviour[]{DimensionBehaviour.FIXED, DimensionBehaviour.FIXED};
        this.f2111ae = null;
        this.f2112af = 0;
        this.f2113ag = 0;
        this.f2114ah = 0.0f;
        this.f2115ai = -1;
        this.f2116aj = 0;
        this.f2117ak = 0;
        this.f2118al = 0;
        this.f2119am = 0;
        this.f2100aR = 0;
        this.f2101aS = 0;
        this.f2102aT = 0;
        this.f2103aU = 0;
        this.f2120an = 0;
        this.f2121ao = 0;
        this.f2122ap = 0;
        float f = f2044as;
        this.f2125at = f;
        this.f2126au = f;
        this.f2107aY = 0;
        this.f2108aZ = 0;
        this.f2132ba = null;
        this.f2133bb = null;
        this.f2088aF = false;
        this.f2089aG = false;
        this.f2090aH = false;
        this.f2091aI = 0;
        this.f2092aJ = 0;
        this.f2095aM = new float[]{-1.0f, -1.0f};
        this.f2096aN = new ConstraintWidget[]{null, null};
        this.f2097aO = new ConstraintWidget[]{null, null};
        this.f2098aP = null;
        this.f2099aQ = null;
        m36921e();
    }

    public ConstraintWidget(int i, int i2, int i3, int i4) {
        this.f2136u = -1;
        this.f2137v = -1;
        this.f2140y = 0;
        this.f2141z = 0;
        this.f2062A = new int[2];
        this.f2063B = 0;
        this.f2064C = 0;
        this.f2065D = 1.0f;
        this.f2066E = 0;
        this.f2067F = 0;
        this.f2068G = 1.0f;
        this.f2071J = -1;
        this.f2072K = 1.0f;
        this.f2073L = null;
        this.f2134c = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f2135d = 0.0f;
        this.f2074M = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.f2075N = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.f2076O = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.f2077P = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.f2078Q = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.f2079R = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.f2080S = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        this.f2081T = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f2082Z = new ConstraintAnchor[]{this.f2074M, this.f2076O, this.f2075N, this.f2077P, this.f2078Q, this.f2081T};
        this.f2109aa = new ArrayList<>();
        this.f2110ad = new DimensionBehaviour[]{DimensionBehaviour.FIXED, DimensionBehaviour.FIXED};
        this.f2111ae = null;
        this.f2112af = 0;
        this.f2113ag = 0;
        this.f2114ah = 0.0f;
        this.f2115ai = -1;
        this.f2116aj = 0;
        this.f2117ak = 0;
        this.f2118al = 0;
        this.f2119am = 0;
        this.f2100aR = 0;
        this.f2101aS = 0;
        this.f2102aT = 0;
        this.f2103aU = 0;
        this.f2120an = 0;
        this.f2121ao = 0;
        this.f2122ap = 0;
        float f = f2044as;
        this.f2125at = f;
        this.f2126au = f;
        this.f2107aY = 0;
        this.f2108aZ = 0;
        this.f2132ba = null;
        this.f2133bb = null;
        this.f2088aF = false;
        this.f2089aG = false;
        this.f2090aH = false;
        this.f2091aI = 0;
        this.f2092aJ = 0;
        this.f2095aM = new float[]{-1.0f, -1.0f};
        this.f2096aN = new ConstraintWidget[]{null, null};
        this.f2097aO = new ConstraintWidget[]{null, null};
        this.f2098aP = null;
        this.f2099aQ = null;
        this.f2116aj = i;
        this.f2117ak = i2;
        this.f2112af = i3;
        this.f2113ag = i4;
        m36921e();
        m36949an();
    }

    public ConstraintWidget(int i, int i2) {
        this(0, 0, i, i2);
    }

    /* renamed from: a */
    public void mo36735a(Cache cVar) {
        this.f2074M.m37043a(cVar);
        this.f2075N.m37043a(cVar);
        this.f2076O.m37043a(cVar);
        this.f2077P.m37043a(cVar);
        this.f2078Q.m37043a(cVar);
        this.f2081T.m37043a(cVar);
        this.f2079R.m37043a(cVar);
        this.f2080S.m37043a(cVar);
    }

    /* renamed from: e */
    private void m36921e() {
        this.f2109aa.add(this.f2074M);
        this.f2109aa.add(this.f2075N);
        this.f2109aa.add(this.f2076O);
        this.f2109aa.add(this.f2077P);
        this.f2109aa.add(this.f2079R);
        this.f2109aa.add(this.f2080S);
        this.f2109aa.add(this.f2081T);
        this.f2109aa.add(this.f2078Q);
    }

    /* renamed from: x */
    public boolean m36889x() {
        return this.f2111ae == null;
    }

    /* renamed from: y */
    public boolean m36887y() {
        ConstraintWidget constraintWidget;
        return (this instanceof ConstraintWidgetContainer) && ((constraintWidget = this.f2111ae) == null || !(constraintWidget instanceof ConstraintWidgetContainer));
    }

    /* renamed from: z */
    public boolean m36885z() {
        ConstraintWidget B = m37011B();
        if (B == null) {
            return false;
        }
        while (B != null) {
            if (B instanceof ConstraintWidgetContainer) {
                return true;
            }
            B = B.m37011B();
        }
        return false;
    }

    /* renamed from: a */
    public boolean m36965a(ConstraintWidget constraintWidget) {
        ConstraintWidget B = m37011B();
        if (B == constraintWidget) {
            return true;
        }
        if (B == constraintWidget.m37011B()) {
            return false;
        }
        while (B != null) {
            if (B == constraintWidget || B == constraintWidget.m37011B()) {
                return true;
            }
            B = B.m37011B();
        }
        return false;
    }

    /* renamed from: A */
    public WidgetContainer m37013A() {
        ConstraintWidget constraintWidget = this;
        while (constraintWidget.m37011B() != null) {
            constraintWidget = constraintWidget.m37011B();
        }
        if (constraintWidget instanceof WidgetContainer) {
            return (WidgetContainer) constraintWidget;
        }
        return null;
    }

    /* renamed from: B */
    public ConstraintWidget m37011B() {
        return this.f2111ae;
    }

    /* renamed from: b */
    public void m36932b(ConstraintWidget constraintWidget) {
        this.f2111ae = constraintWidget;
    }

    /* renamed from: b */
    public void m36930b(boolean z) {
        this.f2069H = z;
    }

    /* renamed from: C */
    public boolean m37009C() {
        return this.f2069H;
    }

    /* renamed from: c */
    public void m36925c(boolean z) {
        this.f2070I = z;
    }

    /* renamed from: D */
    public boolean m37007D() {
        return this.f2070I;
    }

    /* renamed from: a */
    public void m36964a(ConstraintWidget constraintWidget, float f, int i) {
        m36973a(ConstraintAnchor.Type.CENTER, constraintWidget, ConstraintAnchor.Type.CENTER, i, 0);
        this.f2135d = f;
    }

    /* renamed from: c_ */
    public String mo36790c_() {
        return this.f2133bb;
    }

    /* renamed from: b */
    public void m36931b(String str) {
        this.f2133bb = str;
    }

    /* renamed from: i */
    public void m36913i(int i) {
        this.f2108aZ = i;
    }

    /* renamed from: E */
    public int m37005E() {
        return this.f2108aZ;
    }

    /* renamed from: F */
    public String m37004F() {
        return this.f2132ba;
    }

    /* renamed from: c */
    public void m36926c(String str) {
        this.f2132ba = str;
    }

    /* renamed from: a */
    public void mo36851a(LinearSystem eVar, String str) {
        this.f2132ba = str;
        SolverVariable a = eVar.m37091a(this.f2074M);
        SolverVariable a2 = eVar.m37091a(this.f2075N);
        SolverVariable a3 = eVar.m37091a(this.f2076O);
        SolverVariable a4 = eVar.m37091a(this.f2077P);
        a.m37161a(str + ".left");
        a2.m37161a(str + ".top");
        a3.m37161a(str + ".right");
        a4.m37161a(str + ".bottom");
        if (this.f2122ap > 0) {
            SolverVariable a5 = eVar.m37091a(this.f2078Q);
            a5.m37161a(str + ".baseline");
        }
    }

    /* renamed from: c */
    public void m36928c(LinearSystem eVar) {
        eVar.m37091a(this.f2074M);
        eVar.m37091a(this.f2075N);
        eVar.m37091a(this.f2076O);
        eVar.m37091a(this.f2077P);
        if (this.f2122ap > 0) {
            eVar.m37091a(this.f2078Q);
        }
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (this.f2133bb != null) {
            str = "type: " + this.f2133bb + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f2132ba != null) {
            str2 = "id: " + this.f2132ba + " ";
        } else {
            str2 = "";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f2116aj);
        sb.append(", ");
        sb.append(this.f2117ak);
        sb.append(") - (");
        sb.append(this.f2112af);
        sb.append(" x ");
        sb.append(this.f2113ag);
        sb.append(") wrap: (");
        sb.append(this.f2104aV);
        sb.append(" x ");
        sb.append(this.f2105aW);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: G */
    int m37003G() {
        return this.f2100aR;
    }

    /* renamed from: H */
    int m37002H() {
        return this.f2101aS;
    }

    /* renamed from: I */
    public int m37001I() {
        return this.f2100aR + this.f2102aT;
    }

    /* renamed from: J */
    public int m37000J() {
        return this.f2101aS + this.f2103aU;
    }

    /* renamed from: K */
    public int m36999K() {
        return this.f2116aj;
    }

    /* renamed from: L */
    public int m36998L() {
        return this.f2117ak;
    }

    /* renamed from: M */
    public int m36997M() {
        if (this.f2108aZ == 8) {
            return 0;
        }
        return this.f2112af;
    }

    /* renamed from: N */
    public int m36996N() {
        int i;
        int i2 = this.f2112af;
        if (this.f2110ad[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.f2140y == 1) {
            i = Math.max(this.f2063B, i2);
        } else {
            i = this.f2063B;
            if (i > 0) {
                this.f2112af = i;
            } else {
                i = 0;
            }
        }
        int i3 = this.f2064C;
        return (i3 <= 0 || i3 >= i) ? i : i3;
    }

    /* renamed from: O */
    public int m36995O() {
        int i;
        int i2 = this.f2113ag;
        if (this.f2110ad[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i2;
        }
        if (this.f2141z == 1) {
            i = Math.max(this.f2066E, i2);
        } else {
            i = this.f2066E;
            if (i > 0) {
                this.f2113ag = i;
            } else {
                i = 0;
            }
        }
        int i3 = this.f2067F;
        return (i3 <= 0 || i3 >= i) ? i : i3;
    }

    /* renamed from: P */
    public int m36994P() {
        return this.f2104aV;
    }

    /* renamed from: Q */
    public int m36993Q() {
        if (this.f2108aZ == 8) {
            return 0;
        }
        return this.f2113ag;
    }

    /* renamed from: R */
    public int m36992R() {
        return this.f2105aW;
    }

    /* renamed from: j */
    public int m36911j(int i) {
        if (i == 0) {
            return m36997M();
        }
        if (i == 1) {
            return m36993Q();
        }
        return 0;
    }

    /* renamed from: S */
    public int m36991S() {
        return this.f2100aR + this.f2120an;
    }

    /* renamed from: T */
    public int m36990T() {
        return this.f2101aS + this.f2121ao;
    }

    /* renamed from: U */
    public int m36989U() {
        return this.f2102aT;
    }

    /* renamed from: V */
    public int m36988V() {
        return this.f2103aU;
    }

    /* renamed from: W */
    public int m36987W() {
        return m36990T() + this.f2103aU;
    }

    /* renamed from: X */
    public int m36986X() {
        return m36991S() + this.f2102aT;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: Y */
    public int m36985Y() {
        return this.f2116aj + this.f2120an;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: Z */
    public int m36984Z() {
        return this.f2117ak + this.f2121ao;
    }

    /* renamed from: aa */
    public int m36960aa() {
        return this.f2123aq;
    }

    /* renamed from: ab */
    public int m36959ab() {
        return this.f2124ar;
    }

    /* renamed from: ac */
    public int m36958ac() {
        return m36999K();
    }

    /* renamed from: ad */
    public int m36957ad() {
        return m36998L();
    }

    /* renamed from: ae */
    public int m36956ae() {
        return m36999K() + this.f2112af;
    }

    /* renamed from: af */
    public int m36955af() {
        return m36998L() + this.f2113ag;
    }

    /* renamed from: ag */
    public float m36954ag() {
        return this.f2125at;
    }

    /* renamed from: ah */
    public float m36953ah() {
        return this.f2126au;
    }

    /* renamed from: k */
    public float m36910k(int i) {
        if (i == 0) {
            return this.f2125at;
        }
        if (i == 1) {
            return this.f2126au;
        }
        return -1.0f;
    }

    /* renamed from: ai */
    public boolean m36952ai() {
        return this.f2122ap > 0;
    }

    /* renamed from: aj */
    public int m36951aj() {
        return this.f2122ap;
    }

    /* renamed from: ak */
    public Object m36950ak() {
        return this.f2106aX;
    }

    /* renamed from: al */
    public ArrayList<ConstraintAnchor> mo36794al() {
        return this.f2109aa;
    }

    /* renamed from: l */
    public void m36909l(int i) {
        this.f2116aj = i;
    }

    /* renamed from: m */
    public void m36908m(int i) {
        this.f2117ak = i;
    }

    /* renamed from: b */
    public void m36935b(int i, int i2) {
        this.f2116aj = i;
        this.f2117ak = i2;
    }

    /* renamed from: c */
    public void mo36727c(int i, int i2) {
        this.f2120an = i;
        this.f2121ao = i2;
    }

    /* renamed from: a */
    public void m36976a(ConstraintAnchor.Type type, int i) {
        switch (type) {
            case LEFT:
                this.f2074M.f2024h = i;
                return;
            case TOP:
                this.f2075N.f2024h = i;
                return;
            case RIGHT:
                this.f2076O.f2024h = i;
                return;
            case BOTTOM:
                this.f2077P.f2024h = i;
                return;
            default:
                return;
        }
    }

    /* renamed from: am */
    public void mo36728am() {
        int i = this.f2116aj;
        int i2 = this.f2117ak;
        this.f2100aR = i;
        this.f2101aS = i2;
        this.f2102aT = (this.f2112af + i) - i;
        this.f2103aU = (this.f2113ag + i2) - i2;
    }

    /* renamed from: an */
    public void m36949an() {
        int i = this.f2116aj;
        int i2 = this.f2117ak;
        this.f2100aR = i;
        this.f2101aS = i2;
        this.f2102aT = (this.f2112af + i) - i;
        this.f2103aU = (this.f2113ag + i2) - i2;
    }

    /* renamed from: d */
    public void mo36788d(int i, int i2) {
        this.f2100aR = i - this.f2120an;
        this.f2101aS = i2 - this.f2121ao;
        this.f2116aj = this.f2100aR;
        this.f2117ak = this.f2101aS;
    }

    /* renamed from: n */
    public void m36907n(int i) {
        this.f2100aR = i - this.f2120an;
        this.f2116aj = this.f2100aR;
    }

    /* renamed from: o */
    public void m36905o(int i) {
        this.f2101aS = i - this.f2121ao;
        this.f2117ak = this.f2101aS;
    }

    /* renamed from: p */
    public void m36903p(int i) {
        this.f2102aT = i;
    }

    /* renamed from: q */
    public void m36901q(int i) {
        this.f2103aU = i;
    }

    /* renamed from: r */
    public void m36899r(int i) {
        this.f2112af = i;
        int i2 = this.f2112af;
        int i3 = this.f2123aq;
        if (i2 < i3) {
            this.f2112af = i3;
        }
    }

    /* renamed from: s */
    public void m36898s(int i) {
        this.f2113ag = i;
        int i2 = this.f2113ag;
        int i3 = this.f2124ar;
        if (i2 < i3) {
            this.f2113ag = i3;
        }
    }

    /* renamed from: e */
    public void m36920e(int i, int i2) {
        if (i2 == 0) {
            m36899r(i);
        } else if (i2 == 1) {
            m36898s(i);
        }
    }

    /* renamed from: a */
    public void m36979a(int i, int i2, int i3, float f) {
        this.f2140y = i;
        this.f2063B = i2;
        this.f2064C = i3;
        this.f2065D = f;
        if (f < 1.0f && this.f2140y == 0) {
            this.f2140y = 2;
        }
    }

    /* renamed from: b */
    public void m36934b(int i, int i2, int i3, float f) {
        this.f2141z = i;
        this.f2066E = i2;
        this.f2067F = i3;
        this.f2068G = f;
        if (f < 1.0f && this.f2141z == 0) {
            this.f2141z = 2;
        }
    }

    /* renamed from: d */
    public void m36922d(String str) {
        float f;
        if (str == null || str.length() == 0) {
            this.f2114ah = 0.0f;
            return;
        }
        int i = -1;
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i2 = 0;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            if (substring.equalsIgnoreCase(ExifInterface.f4743eh)) {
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
            this.f2114ah = f;
            this.f2115ai = i;
        }
    }

    /* renamed from: a */
    public void m36982a(float f, int i) {
        this.f2114ah = f;
        this.f2115ai = i;
    }

    /* renamed from: ao */
    public float m36948ao() {
        return this.f2114ah;
    }

    /* renamed from: ap */
    public int m36947ap() {
        return this.f2115ai;
    }

    /* renamed from: a */
    public void m36983a(float f) {
        this.f2125at = f;
    }

    /* renamed from: b */
    public void m36936b(float f) {
        this.f2126au = f;
    }

    /* renamed from: t */
    public void m36896t(int i) {
        if (i < 0) {
            this.f2123aq = 0;
        } else {
            this.f2123aq = i;
        }
    }

    /* renamed from: u */
    public void m36894u(int i) {
        if (i < 0) {
            this.f2124ar = 0;
        } else {
            this.f2124ar = i;
        }
    }

    /* renamed from: v */
    public void m36892v(int i) {
        this.f2104aV = i;
    }

    /* renamed from: w */
    public void m36890w(int i) {
        this.f2105aW = i;
    }

    /* renamed from: f */
    public void m36918f(int i, int i2) {
        this.f2112af = i;
        int i3 = this.f2112af;
        int i4 = this.f2123aq;
        if (i3 < i4) {
            this.f2112af = i4;
        }
        this.f2113ag = i2;
        int i5 = this.f2113ag;
        int i6 = this.f2124ar;
        if (i5 < i6) {
            this.f2113ag = i6;
        }
    }

    /* renamed from: a */
    public void m36978a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.f2116aj = i;
        this.f2117ak = i2;
        if (this.f2108aZ == 8) {
            this.f2112af = 0;
            this.f2113ag = 0;
            return;
        }
        if (this.f2110ad[0] != DimensionBehaviour.FIXED || i7 >= (i5 = this.f2112af)) {
            i5 = i7;
        }
        if (this.f2110ad[1] != DimensionBehaviour.FIXED || i8 >= (i6 = this.f2113ag)) {
            i6 = i8;
        }
        this.f2112af = i5;
        this.f2113ag = i6;
        int i9 = this.f2113ag;
        int i10 = this.f2124ar;
        if (i9 < i10) {
            this.f2113ag = i10;
        }
        int i11 = this.f2112af;
        int i12 = this.f2123aq;
        if (i11 < i12) {
            this.f2112af = i12;
        }
        this.f2089aG = true;
    }

    /* renamed from: a */
    public void m36980a(int i, int i2, int i3) {
        if (i3 == 0) {
            m36916g(i, i2);
        } else if (i3 == 1) {
            m36914h(i, i2);
        }
        this.f2089aG = true;
    }

    /* renamed from: g */
    public void m36916g(int i, int i2) {
        this.f2116aj = i;
        this.f2112af = i2 - i;
        int i3 = this.f2112af;
        int i4 = this.f2123aq;
        if (i3 < i4) {
            this.f2112af = i4;
        }
    }

    /* renamed from: h */
    public void m36914h(int i, int i2) {
        this.f2117ak = i;
        this.f2113ag = i2 - i;
        int i3 = this.f2113ag;
        int i4 = this.f2124ar;
        if (i3 < i4) {
            this.f2113ag = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public int m36888x(int i) {
        if (i == 0) {
            return this.f2118al;
        }
        if (i == 1) {
            return this.f2119am;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m36912i(int i, int i2) {
        if (i2 == 0) {
            this.f2118al = i;
        } else if (i2 == 1) {
            this.f2119am = i;
        }
    }

    /* renamed from: y */
    public void m36886y(int i) {
        this.f2122ap = i;
    }

    /* renamed from: a */
    public void m36963a(Object obj) {
        this.f2106aX = obj;
    }

    /* renamed from: z */
    public void m36884z(int i) {
        if (i >= 0) {
            this.f2107aY = i;
        } else {
            this.f2107aY = 0;
        }
    }

    /* renamed from: aq */
    public int m36946aq() {
        return this.f2107aY;
    }

    /* renamed from: c */
    public void m36929c(float f) {
        this.f2095aM[0] = f;
    }

    /* renamed from: d */
    public void m36924d(float f) {
        this.f2095aM[1] = f;
    }

    /* renamed from: A */
    public void m37012A(int i) {
        this.f2091aI = i;
    }

    /* renamed from: ar */
    public int m36945ar() {
        return this.f2091aI;
    }

    /* renamed from: B */
    public void m37010B(int i) {
        this.f2092aJ = i;
    }

    /* renamed from: as */
    public int m36944as() {
        return this.f2092aJ;
    }

    /* renamed from: a */
    public boolean mo36800a() {
        return this.f2108aZ != 8;
    }

    /* renamed from: a */
    public void m36973a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        mo36797a(type).m37037a(constraintWidget.mo36797a(type2), i, i2, ConstraintAnchor.Strength.STRONG, 0, true);
    }

    /* renamed from: a */
    public void m36968a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i, int i2) {
        m36967a(constraintAnchor, constraintAnchor2, i, ConstraintAnchor.Strength.STRONG, i2);
    }

    /* renamed from: a */
    public void m36969a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        m36967a(constraintAnchor, constraintAnchor2, i, ConstraintAnchor.Strength.STRONG, 0);
    }

    /* renamed from: a */
    public void m36967a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i, ConstraintAnchor.Strength strength, int i2) {
        if (constraintAnchor.m37029c() == this) {
            m36971a(constraintAnchor.m37026d(), constraintAnchor2.m37029c(), constraintAnchor2.m37026d(), i, strength, i2);
        }
    }

    /* renamed from: a */
    public void m36974a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        m36972a(type, constraintWidget, type2, i, ConstraintAnchor.Strength.STRONG);
    }

    /* renamed from: a */
    public void m36975a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        m36972a(type, constraintWidget, type2, 0, ConstraintAnchor.Strength.STRONG);
    }

    /* renamed from: a */
    public void m36972a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, ConstraintAnchor.Strength strength) {
        m36971a(type, constraintWidget, type2, i, strength, 0);
    }

    /* renamed from: a */
    public void m36971a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, ConstraintAnchor.Strength strength, int i2) {
        ConstraintAnchor.Strength strength2;
        boolean z;
        int i3 = 0;
        if (type == ConstraintAnchor.Type.CENTER) {
            if (type2 == ConstraintAnchor.Type.CENTER) {
                ConstraintAnchor a = mo36797a(ConstraintAnchor.Type.LEFT);
                ConstraintAnchor a2 = mo36797a(ConstraintAnchor.Type.RIGHT);
                ConstraintAnchor a3 = mo36797a(ConstraintAnchor.Type.TOP);
                ConstraintAnchor a4 = mo36797a(ConstraintAnchor.Type.BOTTOM);
                boolean z2 = true;
                if ((a == null || !a.m37019k()) && (a2 == null || !a2.m37019k())) {
                    m36971a(ConstraintAnchor.Type.LEFT, constraintWidget, ConstraintAnchor.Type.LEFT, 0, strength, i2);
                    m36971a(ConstraintAnchor.Type.RIGHT, constraintWidget, ConstraintAnchor.Type.RIGHT, 0, strength, i2);
                    z = true;
                } else {
                    z = false;
                }
                if ((a3 == null || !a3.m37019k()) && (a4 == null || !a4.m37019k())) {
                    m36971a(ConstraintAnchor.Type.TOP, constraintWidget, ConstraintAnchor.Type.TOP, 0, strength, i2);
                    m36971a(ConstraintAnchor.Type.BOTTOM, constraintWidget, ConstraintAnchor.Type.BOTTOM, 0, strength, i2);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    mo36797a(ConstraintAnchor.Type.CENTER).m37038a(constraintWidget.mo36797a(ConstraintAnchor.Type.CENTER), 0, i2);
                } else if (z) {
                    mo36797a(ConstraintAnchor.Type.CENTER_X).m37038a(constraintWidget.mo36797a(ConstraintAnchor.Type.CENTER_X), 0, i2);
                } else if (z2) {
                    mo36797a(ConstraintAnchor.Type.CENTER_Y).m37038a(constraintWidget.mo36797a(ConstraintAnchor.Type.CENTER_Y), 0, i2);
                }
            } else if (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT) {
                m36971a(ConstraintAnchor.Type.LEFT, constraintWidget, type2, 0, strength, i2);
                m36971a(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0, strength, i2);
                mo36797a(ConstraintAnchor.Type.CENTER).m37038a(constraintWidget.mo36797a(type2), 0, i2);
            } else if (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM) {
                m36971a(ConstraintAnchor.Type.TOP, constraintWidget, type2, 0, strength, i2);
                m36971a(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0, strength, i2);
                mo36797a(ConstraintAnchor.Type.CENTER).m37038a(constraintWidget.mo36797a(type2), 0, i2);
            }
        } else if (type == ConstraintAnchor.Type.CENTER_X && (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor a5 = mo36797a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a6 = constraintWidget.mo36797a(type2);
            ConstraintAnchor a7 = mo36797a(ConstraintAnchor.Type.RIGHT);
            a5.m37038a(a6, 0, i2);
            a7.m37038a(a6, 0, i2);
            mo36797a(ConstraintAnchor.Type.CENTER_X).m37038a(a6, 0, i2);
        } else if (type == ConstraintAnchor.Type.CENTER_Y && (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor a8 = constraintWidget.mo36797a(type2);
            mo36797a(ConstraintAnchor.Type.TOP).m37038a(a8, 0, i2);
            mo36797a(ConstraintAnchor.Type.BOTTOM).m37038a(a8, 0, i2);
            mo36797a(ConstraintAnchor.Type.CENTER_Y).m37038a(a8, 0, i2);
        } else if (type == ConstraintAnchor.Type.CENTER_X && type2 == ConstraintAnchor.Type.CENTER_X) {
            mo36797a(ConstraintAnchor.Type.LEFT).m37038a(constraintWidget.mo36797a(ConstraintAnchor.Type.LEFT), 0, i2);
            mo36797a(ConstraintAnchor.Type.RIGHT).m37038a(constraintWidget.mo36797a(ConstraintAnchor.Type.RIGHT), 0, i2);
            mo36797a(ConstraintAnchor.Type.CENTER_X).m37038a(constraintWidget.mo36797a(type2), 0, i2);
        } else if (type == ConstraintAnchor.Type.CENTER_Y && type2 == ConstraintAnchor.Type.CENTER_Y) {
            mo36797a(ConstraintAnchor.Type.TOP).m37038a(constraintWidget.mo36797a(ConstraintAnchor.Type.TOP), 0, i2);
            mo36797a(ConstraintAnchor.Type.BOTTOM).m37038a(constraintWidget.mo36797a(ConstraintAnchor.Type.BOTTOM), 0, i2);
            mo36797a(ConstraintAnchor.Type.CENTER_Y).m37038a(constraintWidget.mo36797a(type2), 0, i2);
        } else {
            ConstraintAnchor a9 = mo36797a(type);
            ConstraintAnchor a10 = constraintWidget.mo36797a(type2);
            if (a9.m37040a(a10)) {
                if (type == ConstraintAnchor.Type.BASELINE) {
                    ConstraintAnchor a11 = mo36797a(ConstraintAnchor.Type.TOP);
                    ConstraintAnchor a12 = mo36797a(ConstraintAnchor.Type.BOTTOM);
                    if (a11 != null) {
                        a11.m37020j();
                    }
                    if (a12 != null) {
                        a12.m37020j();
                    }
                    strength2 = strength;
                } else {
                    if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                        ConstraintAnchor a13 = mo36797a(ConstraintAnchor.Type.BASELINE);
                        if (a13 != null) {
                            a13.m37020j();
                        }
                        ConstraintAnchor a14 = mo36797a(ConstraintAnchor.Type.CENTER);
                        if (a14.m37023g() != a10) {
                            a14.m37020j();
                        }
                        ConstraintAnchor p = mo36797a(type).m37014p();
                        ConstraintAnchor a15 = mo36797a(ConstraintAnchor.Type.CENTER_Y);
                        if (a15.m37019k()) {
                            p.m37020j();
                            a15.m37020j();
                        }
                    } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                        ConstraintAnchor a16 = mo36797a(ConstraintAnchor.Type.CENTER);
                        if (a16.m37023g() != a10) {
                            a16.m37020j();
                        }
                        ConstraintAnchor p2 = mo36797a(type).m37014p();
                        ConstraintAnchor a17 = mo36797a(ConstraintAnchor.Type.CENTER_X);
                        if (a17.m37019k()) {
                            p2.m37020j();
                            a17.m37020j();
                        }
                    }
                    i3 = i;
                    strength2 = strength;
                }
                a9.m37036a(a10, i3, strength2, i2);
                a10.m37029c().m36927c(a9.m37029c());
            }
        }
    }

    /* renamed from: at */
    public void m36943at() {
        m36942au();
        m36936b(f2044as);
        m36983a(f2044as);
        if (!(this instanceof ConstraintWidgetContainer)) {
            if (m36941av() == DimensionBehaviour.MATCH_CONSTRAINT) {
                if (m36997M() == m36994P()) {
                    m36966a(DimensionBehaviour.WRAP_CONTENT);
                } else if (m36997M() > m36960aa()) {
                    m36966a(DimensionBehaviour.FIXED);
                }
            }
            if (m36940aw() != DimensionBehaviour.MATCH_CONSTRAINT) {
                return;
            }
            if (m36993Q() == m36992R()) {
                m36933b(DimensionBehaviour.WRAP_CONTENT);
            } else if (m36993Q() > m36959ab()) {
                m36933b(DimensionBehaviour.FIXED);
            }
        }
    }

    /* renamed from: a */
    public void m36970a(ConstraintAnchor constraintAnchor) {
        if (m37011B() == null || !(m37011B() instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) m37011B()).mo36808m()) {
            ConstraintAnchor a = mo36797a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a2 = mo36797a(ConstraintAnchor.Type.RIGHT);
            ConstraintAnchor a3 = mo36797a(ConstraintAnchor.Type.TOP);
            ConstraintAnchor a4 = mo36797a(ConstraintAnchor.Type.BOTTOM);
            ConstraintAnchor a5 = mo36797a(ConstraintAnchor.Type.CENTER);
            ConstraintAnchor a6 = mo36797a(ConstraintAnchor.Type.CENTER_X);
            ConstraintAnchor a7 = mo36797a(ConstraintAnchor.Type.CENTER_Y);
            if (constraintAnchor == a5) {
                if (a.m37019k() && a2.m37019k() && a.m37023g() == a2.m37023g()) {
                    a.m37020j();
                    a2.m37020j();
                }
                if (a3.m37019k() && a4.m37019k() && a3.m37023g() == a4.m37023g()) {
                    a3.m37020j();
                    a4.m37020j();
                }
                this.f2125at = 0.5f;
                this.f2126au = 0.5f;
            } else if (constraintAnchor == a6) {
                if (a.m37019k() && a2.m37019k() && a.m37023g().m37029c() == a2.m37023g().m37029c()) {
                    a.m37020j();
                    a2.m37020j();
                }
                this.f2125at = 0.5f;
            } else if (constraintAnchor == a7) {
                if (a3.m37019k() && a4.m37019k() && a3.m37023g().m37029c() == a4.m37023g().m37029c()) {
                    a3.m37020j();
                    a4.m37020j();
                }
                this.f2126au = 0.5f;
            } else if (constraintAnchor == a || constraintAnchor == a2) {
                if (a.m37019k() && a.m37023g() == a2.m37023g()) {
                    a5.m37020j();
                }
            } else if ((constraintAnchor == a3 || constraintAnchor == a4) && a3.m37019k() && a3.m37023g() == a4.m37023g()) {
                a5.m37020j();
            }
            constraintAnchor.m37020j();
        }
    }

    /* renamed from: au */
    public void m36942au() {
        ConstraintWidget B = m37011B();
        if (B == null || !(B instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) m37011B()).mo36808m()) {
            int size = this.f2109aa.size();
            for (int i = 0; i < size; i++) {
                this.f2109aa.get(i).m37020j();
            }
        }
    }

    /* renamed from: C */
    public void m37008C(int i) {
        ConstraintWidget B = m37011B();
        if (B == null || !(B instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) m37011B()).mo36808m()) {
            int size = this.f2109aa.size();
            for (int i2 = 0; i2 < size; i2++) {
                ConstraintAnchor constraintAnchor = this.f2109aa.get(i2);
                if (i == constraintAnchor.m37021i()) {
                    if (constraintAnchor.m37017m()) {
                        m36936b(f2044as);
                    } else {
                        m36983a(f2044as);
                    }
                    constraintAnchor.m37020j();
                }
            }
        }
    }

    /* renamed from: d */
    public void m36923d(ConstraintWidget constraintWidget) {
        ArrayList<ConstraintAnchor> al = mo36794al();
        int size = al.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = al.get(i);
            if (constraintAnchor.m37019k() && constraintAnchor.m37023g().m37029c() == constraintWidget) {
                constraintAnchor.m37020j();
            }
        }
    }

    /* renamed from: e */
    public void m36919e(ConstraintWidget constraintWidget) {
        ArrayList<ConstraintAnchor> al = mo36794al();
        int size = al.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = al.get(i);
            if (constraintAnchor.m37019k() && constraintAnchor.m37023g().m37029c() == constraintWidget && constraintAnchor.m37021i() == 2) {
                constraintAnchor.m37020j();
            }
        }
    }

    /* renamed from: a */
    public ConstraintAnchor mo36797a(ConstraintAnchor.Type type) {
        switch (type) {
            case LEFT:
                return this.f2074M;
            case TOP:
                return this.f2075N;
            case RIGHT:
                return this.f2076O;
            case BOTTOM:
                return this.f2077P;
            case BASELINE:
                return this.f2078Q;
            case CENTER:
                return this.f2081T;
            case CENTER_X:
                return this.f2079R;
            case CENTER_Y:
                return this.f2080S;
            case NONE:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    /* renamed from: av */
    public DimensionBehaviour m36941av() {
        return this.f2110ad[0];
    }

    /* renamed from: aw */
    public DimensionBehaviour m36940aw() {
        return this.f2110ad[1];
    }

    /* renamed from: D */
    public DimensionBehaviour m37006D(int i) {
        if (i == 0) {
            return m36941av();
        }
        if (i == 1) {
            return m36940aw();
        }
        return null;
    }

    /* renamed from: a */
    public void m36966a(DimensionBehaviour dimensionBehaviour) {
        this.f2110ad[0] = dimensionBehaviour;
        if (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
            m36899r(this.f2104aV);
        }
    }

    /* renamed from: b */
    public void m36933b(DimensionBehaviour dimensionBehaviour) {
        this.f2110ad[1] = dimensionBehaviour;
        if (dimensionBehaviour == DimensionBehaviour.WRAP_CONTENT) {
            m36898s(this.f2105aW);
        }
    }

    /* renamed from: ax */
    public boolean m36939ax() {
        if (this.f2074M.f2022f == null || this.f2074M.f2022f.f2022f != this.f2074M) {
            return this.f2076O.f2022f != null && this.f2076O.f2022f.f2022f == this.f2076O;
        }
        return true;
    }

    /* renamed from: ay */
    public ConstraintWidget m36938ay() {
        if (!m36939ax()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor a = constraintWidget.mo36797a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor g = a == null ? null : a.m37023g();
            ConstraintWidget c = g == null ? null : g.m37029c();
            if (c == m37011B()) {
                return constraintWidget;
            }
            ConstraintAnchor g2 = c == null ? null : c.mo36797a(ConstraintAnchor.Type.RIGHT).m37023g();
            if (g2 == null || g2.m37029c() == constraintWidget) {
                constraintWidget = c;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    /* renamed from: az */
    public boolean m36937az() {
        if (this.f2075N.f2022f == null || this.f2075N.f2022f.f2022f != this.f2075N) {
            return this.f2077P.f2022f != null && this.f2077P.f2022f.f2022f == this.f2077P;
        }
        return true;
    }

    /* renamed from: aA */
    public ConstraintWidget m36961aA() {
        if (!m36937az()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor a = constraintWidget.mo36797a(ConstraintAnchor.Type.TOP);
            ConstraintAnchor g = a == null ? null : a.m37023g();
            ConstraintWidget c = g == null ? null : g.m37029c();
            if (c == m37011B()) {
                return constraintWidget;
            }
            ConstraintAnchor g2 = c == null ? null : c.mo36797a(ConstraintAnchor.Type.BOTTOM).m37023g();
            if (g2 == null || g2.m37029c() == constraintWidget) {
                constraintWidget = c;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    /* renamed from: a */
    private boolean m36981a(int i) {
        int i2 = i * 2;
        if (this.f2082Z[i2].f2022f != null) {
            ConstraintAnchor constraintAnchor = this.f2082Z[i2].f2022f.f2022f;
            ConstraintAnchor[] constraintAnchorArr = this.f2082Z;
            if (constraintAnchor != constraintAnchorArr[i2]) {
                int i3 = i2 + 1;
                if (constraintAnchorArr[i3].f2022f != null && this.f2082Z[i3].f2022f.f2022f == this.f2082Z[i3]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c5, code lost:
        if (r1 == (-1)) goto L_0x01c9;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo36798a(androidx.constraintlayout.solver.LinearSystem r39) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.mo36798a(androidx.constraintlayout.solver.e):void");
    }

    /* renamed from: a */
    public void m36962a(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.f2071J == -1) {
            if (z3 && !z4) {
                this.f2071J = 0;
            } else if (!z3 && z4) {
                this.f2071J = 1;
                if (this.f2115ai == -1) {
                    this.f2072K = 1.0f / this.f2072K;
                }
            }
        }
        if (this.f2071J == 0 && (!this.f2075N.m37019k() || !this.f2077P.m37019k())) {
            this.f2071J = 1;
        } else if (this.f2071J == 1 && (!this.f2074M.m37019k() || !this.f2076O.m37019k())) {
            this.f2071J = 0;
        }
        if (this.f2071J == -1 && (!this.f2075N.m37019k() || !this.f2077P.m37019k() || !this.f2074M.m37019k() || !this.f2076O.m37019k())) {
            if (this.f2075N.m37019k() && this.f2077P.m37019k()) {
                this.f2071J = 0;
            } else if (this.f2074M.m37019k() && this.f2076O.m37019k()) {
                this.f2072K = 1.0f / this.f2072K;
                this.f2071J = 1;
            }
        }
        if (this.f2071J == -1) {
            if (z && !z2) {
                this.f2071J = 0;
            } else if (!z && z2) {
                this.f2072K = 1.0f / this.f2072K;
                this.f2071J = 1;
            }
        }
        if (this.f2071J == -1) {
            if (this.f2063B > 0 && this.f2066E == 0) {
                this.f2071J = 0;
            } else if (this.f2063B == 0 && this.f2066E > 0) {
                this.f2072K = 1.0f / this.f2072K;
                this.f2071J = 1;
            }
        }
        if (this.f2071J == -1 && z && z2) {
            this.f2072K = 1.0f / this.f2072K;
            this.f2071J = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0368 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x037c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m36977a(androidx.constraintlayout.solver.LinearSystem r29, boolean r30, androidx.constraintlayout.solver.SolverVariable r31, androidx.constraintlayout.solver.SolverVariable r32, androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour r33, boolean r34, androidx.constraintlayout.solver.widgets.ConstraintAnchor r35, androidx.constraintlayout.solver.widgets.ConstraintAnchor r36, int r37, int r38, int r39, int r40, float r41, boolean r42, boolean r43, int r44, int r45, int r46, float r47, boolean r48) {
        /*
            Method dump skipped, instructions count: 932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.m36977a(androidx.constraintlayout.solver.e, boolean, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.solver.widgets.ConstraintAnchor, androidx.constraintlayout.solver.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, int, int, int, float, boolean):void");
    }

    /* renamed from: b */
    public void mo36792b(LinearSystem eVar) {
        int b = eVar.m37080b(this.f2074M);
        int b2 = eVar.m37080b(this.f2075N);
        int b3 = eVar.m37080b(this.f2076O);
        int b4 = eVar.m37080b(this.f2077P);
        int i = b4 - b2;
        if (b3 - b < 0 || i < 0 || b == Integer.MIN_VALUE || b == Integer.MAX_VALUE || b2 == Integer.MIN_VALUE || b2 == Integer.MAX_VALUE || b3 == Integer.MIN_VALUE || b3 == Integer.MAX_VALUE || b4 == Integer.MIN_VALUE || b4 == Integer.MAX_VALUE) {
            b4 = 0;
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        m36978a(b, b2, b3, b4);
    }
}
