package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.analyzer.ChainRun;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ConstraintWidget {

    /* renamed from: a */
    public static float f2328a = 0.5f;

    /* renamed from: Aa */
    public boolean f2330Aa;

    /* renamed from: C */
    public boolean f2333C;

    /* renamed from: P */
    public DimensionBehaviour[] f2350P;

    /* renamed from: ca */
    public int f2365ca;

    /* renamed from: d */
    public ChainRun f2366d;

    /* renamed from: da */
    public int f2367da;

    /* renamed from: e */
    public ChainRun f2368e;

    /* renamed from: ea */
    public float f2369ea;

    /* renamed from: fa */
    public float f2371fa;

    /* renamed from: ga */
    public Object f2373ga;

    /* renamed from: la */
    public int f2383la;

    /* renamed from: ma */
    public int f2385ma;

    /* renamed from: na */
    public int f2387na;

    /* renamed from: oa */
    public int f2389oa;

    /* renamed from: pa */
    public boolean f2391pa;

    /* renamed from: qa */
    public boolean f2393qa;

    /* renamed from: ra */
    public boolean f2395ra;

    /* renamed from: sa */
    public boolean f2397sa;

    /* renamed from: ta */
    public boolean f2399ta;

    /* renamed from: ua */
    public boolean f2401ua;

    /* renamed from: v */
    public boolean f2402v;

    /* renamed from: w */
    public boolean f2404w;

    /* renamed from: za */
    public boolean f2411za;

    /* renamed from: b */
    public boolean f2362b = false;

    /* renamed from: c */
    public WidgetRun[] f2364c = new WidgetRun[2];

    /* renamed from: f */
    public HorizontalWidgetRun f2370f = new HorizontalWidgetRun(this);

    /* renamed from: g */
    public VerticalWidgetRun f2372g = new VerticalWidgetRun(this);

    /* renamed from: h */
    public boolean[] f2374h = {true, true};

    /* renamed from: i */
    public int[] f2376i = {0, 0, 0, 0};

    /* renamed from: j */
    public boolean f2378j = false;

    /* renamed from: k */
    public int f2380k = -1;

    /* renamed from: l */
    public int f2382l = -1;

    /* renamed from: m */
    public int f2384m = 0;

    /* renamed from: n */
    public int f2386n = 0;

    /* renamed from: o */
    public int[] f2388o = new int[2];

    /* renamed from: p */
    public int f2390p = 0;

    /* renamed from: q */
    public int f2392q = 0;

    /* renamed from: r */
    public float f2394r = 1.0f;

    /* renamed from: s */
    public int f2396s = 0;

    /* renamed from: t */
    public int f2398t = 0;

    /* renamed from: u */
    public float f2400u = 1.0f;

    /* renamed from: x */
    public int f2406x = -1;

    /* renamed from: y */
    public float f2408y = 1.0f;

    /* renamed from: z */
    public int[] f2410z = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: A */
    public float f2329A = 0.0f;

    /* renamed from: B */
    public boolean f2331B = false;

    /* renamed from: D */
    public boolean f2335D = false;

    /* renamed from: E */
    public ConstraintAnchor f2337E = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);

    /* renamed from: F */
    public ConstraintAnchor f2339F = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);

    /* renamed from: G */
    public ConstraintAnchor f2341G = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);

    /* renamed from: H */
    public ConstraintAnchor f2342H = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);

    /* renamed from: I */
    public ConstraintAnchor f2343I = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);

    /* renamed from: J */
    public ConstraintAnchor f2344J = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);

    /* renamed from: K */
    public ConstraintAnchor f2345K = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    /* renamed from: L */
    public ConstraintAnchor f2346L = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);

    /* renamed from: M */
    public ConstraintAnchor[] f2347M = {this.f2337E, this.f2341G, this.f2339F, this.f2342H, this.f2343I, this.f2346L};

    /* renamed from: N */
    public ArrayList<ConstraintAnchor> f2348N = new ArrayList<>();

    /* renamed from: O */
    public boolean[] f2349O = new boolean[2];

    /* renamed from: Q */
    public ConstraintWidget f2351Q = null;

    /* renamed from: R */
    public int f2352R = 0;

    /* renamed from: S */
    public int f2353S = 0;

    /* renamed from: T */
    public float f2354T = 0.0f;

    /* renamed from: U */
    public int f2355U = -1;

    /* renamed from: V */
    public int f2356V = 0;

    /* renamed from: W */
    public int f2357W = 0;

    /* renamed from: X */
    public int f2358X = 0;

    /* renamed from: Y */
    public int f2359Y = 0;

    /* renamed from: Z */
    public int f2360Z = 0;

    /* renamed from: aa */
    public int f2361aa = 0;

    /* renamed from: ba */
    public int f2363ba = 0;

    /* renamed from: ha */
    public int f2375ha = 0;

    /* renamed from: ia */
    public int f2377ia = 0;

    /* renamed from: ja */
    public String f2379ja = null;

    /* renamed from: ka */
    public String f2381ka = null;

    /* renamed from: va */
    public boolean f2403va = false;

    /* renamed from: wa */
    public boolean f2405wa = false;

    /* renamed from: xa */
    public int f2407xa = 0;

    /* renamed from: ya */
    public int f2409ya = 0;

    /* renamed from: Ba */
    public float[] f2332Ba = {-1.0f, -1.0f};

    /* renamed from: Ca */
    public ConstraintWidget[] f2334Ca = {null, null};

    /* renamed from: Da */
    public ConstraintWidget[] f2336Da = {null, null};

    /* renamed from: Ea */
    public ConstraintWidget f2338Ea = null;

    /* renamed from: Fa */
    public ConstraintWidget f2340Fa = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.solver.widgets.ConstraintWidget$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C02091 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2412a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f2413b = new int[DimensionBehaviour.values().length];

        static {
            try {
                f2413b[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2413b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2413b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2413b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2412a = new int[ConstraintAnchor.Type.values().length];
            try {
                f2412a[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2412a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2412a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2412a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2412a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2412a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2412a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2412a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2412a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public ConstraintWidget() {
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f2350P = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        float f = f2328a;
        this.f2369ea = f;
        this.f2371fa = f;
        m40797b();
    }

    /* renamed from: A */
    public int m40821A() {
        if (this.f2377ia == 8) {
            return 0;
        }
        return this.f2352R;
    }

    /* renamed from: B */
    public int m40820B() {
        ConstraintWidget constraintWidget = this.f2351Q;
        if (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) {
            return this.f2356V;
        }
        return ((ConstraintWidgetContainer) constraintWidget).f2425Na + this.f2356V;
    }

    /* renamed from: C */
    public int m40819C() {
        ConstraintWidget constraintWidget = this.f2351Q;
        if (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) {
            return this.f2357W;
        }
        return ((ConstraintWidgetContainer) constraintWidget).f2426Oa + this.f2357W;
    }

    /* renamed from: D */
    public boolean m40818D() {
        return this.f2331B;
    }

    /* renamed from: E */
    public boolean m40817E() {
        ConstraintAnchor constraintAnchor = this.f2337E;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f2313d;
        if (constraintAnchor2 != null && constraintAnchor2.f2313d == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f2341G;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f2313d;
        return constraintAnchor4 != null && constraintAnchor4.f2313d == constraintAnchor3;
    }

    /* renamed from: F */
    public boolean m40816F() {
        return this.f2333C;
    }

    /* renamed from: G */
    public boolean m40815G() {
        ConstraintAnchor constraintAnchor = this.f2339F;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f2313d;
        if (constraintAnchor2 != null && constraintAnchor2.f2313d == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f2342H;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f2313d;
        return constraintAnchor4 != null && constraintAnchor4.f2313d == constraintAnchor3;
    }

    /* renamed from: H */
    public void mo40625H() {
        this.f2337E.m40822i();
        this.f2339F.m40822i();
        this.f2341G.m40822i();
        this.f2342H.m40822i();
        this.f2343I.m40822i();
        this.f2344J.m40822i();
        this.f2345K.m40822i();
        this.f2346L.m40822i();
        this.f2351Q = null;
        this.f2329A = 0.0f;
        this.f2352R = 0;
        this.f2353S = 0;
        this.f2354T = 0.0f;
        this.f2355U = -1;
        this.f2356V = 0;
        this.f2357W = 0;
        this.f2360Z = 0;
        this.f2361aa = 0;
        this.f2363ba = 0;
        this.f2365ca = 0;
        this.f2367da = 0;
        float f = f2328a;
        this.f2369ea = f;
        this.f2371fa = f;
        DimensionBehaviour[] dimensionBehaviourArr = this.f2350P;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f2373ga = null;
        this.f2375ha = 0;
        this.f2377ia = 0;
        this.f2381ka = null;
        this.f2399ta = false;
        this.f2401ua = false;
        this.f2407xa = 0;
        this.f2409ya = 0;
        this.f2411za = false;
        this.f2330Aa = false;
        float[] fArr = this.f2332Ba;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f2380k = -1;
        this.f2382l = -1;
        int[] iArr = this.f2410z;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f2384m = 0;
        this.f2386n = 0;
        this.f2394r = 1.0f;
        this.f2400u = 1.0f;
        this.f2392q = Integer.MAX_VALUE;
        this.f2398t = Integer.MAX_VALUE;
        this.f2390p = 0;
        this.f2396s = 0;
        this.f2378j = false;
        this.f2406x = -1;
        this.f2408y = 1.0f;
        this.f2403va = false;
        this.f2405wa = false;
        boolean[] zArr = this.f2374h;
        zArr[0] = true;
        zArr[1] = true;
        this.f2335D = false;
        boolean[] zArr2 = this.f2349O;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    /* renamed from: I */
    public void m40814I() {
        ConstraintWidget t = m40750t();
        if (t == null || !(t instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer) m40750t()).m40741O()) {
            int size = this.f2348N.size();
            for (int i = 0; i < size; i++) {
                this.f2348N.get(i).m40822i();
            }
        }
    }

    /* renamed from: a */
    public void m40799a(boolean z) {
        this.f2331B = z;
    }

    /* renamed from: b */
    public void m40788b(boolean z) {
        this.f2333C = z;
    }

    /* renamed from: c */
    public void m40783c(boolean z) {
        this.f2335D = z;
    }

    /* renamed from: d */
    public void m40782d(float f) {
        this.f2332Ba[1] = f;
    }

    /* renamed from: e */
    public int m40780e() {
        return this.f2363ba;
    }

    /* renamed from: f */
    public WidgetRun m40777f(int i) {
        if (i == 0) {
            return this.f2370f;
        }
        if (i == 1) {
            return this.f2372g;
        }
        return null;
    }

    /* renamed from: g */
    public Object m40776g() {
        return this.f2373ga;
    }

    /* renamed from: h */
    public String m40774h() {
        return this.f2379ja;
    }

    /* renamed from: i */
    public void m40771i(int i) {
        this.f2353S = i;
        int i2 = this.f2353S;
        int i3 = this.f2367da;
        if (i2 < i3) {
            this.f2353S = i3;
        }
    }

    /* renamed from: j */
    public int m40770j() {
        return this.f2355U;
    }

    /* renamed from: k */
    public void m40767k(int i) {
        this.f2410z[1] = i;
    }

    /* renamed from: l */
    public void m40765l(int i) {
        this.f2410z[0] = i;
    }

    /* renamed from: m */
    public void m40763m(int i) {
        if (i < 0) {
            this.f2367da = 0;
        } else {
            this.f2367da = i;
        }
    }

    /* renamed from: n */
    public void m40761n(int i) {
        if (i < 0) {
            this.f2365ca = 0;
        } else {
            this.f2365ca = i;
        }
    }

    /* renamed from: o */
    public int m40760o() {
        ConstraintAnchor constraintAnchor = this.f2337E;
        int i = 0;
        if (constraintAnchor != null) {
            i = 0 + constraintAnchor.f2314e;
        }
        ConstraintAnchor constraintAnchor2 = this.f2341G;
        return constraintAnchor2 != null ? i + constraintAnchor2.f2314e : i;
    }

    /* renamed from: p */
    public int m40758p() {
        return this.f2410z[1];
    }

    /* renamed from: q */
    public int m40756q() {
        return this.f2410z[0];
    }

    /* renamed from: r */
    public int m40754r() {
        return this.f2367da;
    }

    /* renamed from: s */
    public int m40752s() {
        return this.f2365ca;
    }

    /* renamed from: t */
    public ConstraintWidget m40750t() {
        return this.f2351Q;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f2381ka != null) {
            str = "type: " + this.f2381ka + " ";
        } else {
            str = str2;
        }
        sb.append(str);
        if (this.f2379ja != null) {
            str2 = "id: " + this.f2379ja + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f2356V);
        sb.append(", ");
        sb.append(this.f2357W);
        sb.append(") - (");
        sb.append(this.f2352R);
        sb.append(" x ");
        sb.append(this.f2353S);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public int m40749u() {
        return m40820B() + this.f2352R;
    }

    /* renamed from: v */
    public float m40748v() {
        return this.f2371fa;
    }

    /* renamed from: w */
    public int m40747w() {
        return this.f2409ya;
    }

    /* renamed from: x */
    public DimensionBehaviour m40746x() {
        return this.f2350P[1];
    }

    /* renamed from: y */
    public int m40745y() {
        int i = 0;
        if (this.f2337E != null) {
            i = 0 + this.f2339F.f2314e;
        }
        return this.f2341G != null ? i + this.f2342H.f2314e : i;
    }

    /* renamed from: z */
    public int m40744z() {
        return this.f2377ia;
    }

    /* renamed from: a */
    public void m40808a(int i, boolean z) {
        this.f2349O[i] = z;
    }

    /* renamed from: b */
    public final void m40797b() {
        this.f2348N.add(this.f2337E);
        this.f2348N.add(this.f2339F);
        this.f2348N.add(this.f2341G);
        this.f2348N.add(this.f2342H);
        this.f2348N.add(this.f2344J);
        this.f2348N.add(this.f2345K);
        this.f2348N.add(this.f2346L);
        this.f2348N.add(this.f2343I);
    }

    /* renamed from: c */
    public int m40785c(int i) {
        if (i == 0) {
            return m40821A();
        }
        if (i == 1) {
            return m40768k();
        }
        return 0;
    }

    /* renamed from: d */
    public boolean mo40657d() {
        return this.f2377ia != 8;
    }

    /* renamed from: e */
    public ConstraintWidget m40779e(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.f2337E;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f2313d;
            if (constraintAnchor4 == null || constraintAnchor4.f2313d != constraintAnchor3) {
                return null;
            }
            return constraintAnchor4.f2311b;
        } else if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.f2339F).f2313d) != null && constraintAnchor2.f2313d == constraintAnchor) {
            return constraintAnchor2.f2311b;
        } else {
            return null;
        }
    }

    /* renamed from: g */
    public final boolean m40775g(int i) {
        int i2 = i * 2;
        ConstraintAnchor[] constraintAnchorArr = this.f2347M;
        if (!(constraintAnchorArr[i2].f2313d == null || constraintAnchorArr[i2].f2313d.f2313d == constraintAnchorArr[i2])) {
            int i3 = i2 + 1;
            if (constraintAnchorArr[i3].f2313d != null && constraintAnchorArr[i3].f2313d.f2313d == constraintAnchorArr[i3]) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public void m40773h(int i) {
        this.f2363ba = i;
        this.f2331B = i > 0;
    }

    /* renamed from: j */
    public void m40769j(int i) {
        this.f2407xa = i;
    }

    /* renamed from: k */
    public int m40768k() {
        if (this.f2377ia == 8) {
            return 0;
        }
        return this.f2353S;
    }

    /* renamed from: l */
    public float m40766l() {
        return this.f2369ea;
    }

    /* renamed from: p */
    public void m40757p(int i) {
        this.f2377ia = i;
    }

    /* renamed from: q */
    public void m40755q(int i) {
        this.f2352R = i;
        int i2 = this.f2352R;
        int i3 = this.f2365ca;
        if (i2 < i3) {
            this.f2352R = i3;
        }
    }

    /* renamed from: r */
    public void m40753r(int i) {
        this.f2356V = i;
    }

    /* renamed from: s */
    public void m40751s(int i) {
        this.f2357W = i;
    }

    /* renamed from: a */
    public void mo40621a(Cache cache) {
        this.f2337E.m40833a(cache);
        this.f2339F.m40833a(cache);
        this.f2341G.m40833a(cache);
        this.f2342H.m40833a(cache);
        this.f2343I.m40833a(cache);
        this.f2346L.m40833a(cache);
        this.f2344J.m40833a(cache);
        this.f2345K.m40833a(cache);
    }

    /* renamed from: d */
    public ConstraintWidget m40781d(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.f2341G;
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.f2313d;
            if (constraintAnchor4 == null || constraintAnchor4.f2313d != constraintAnchor3) {
                return null;
            }
            return constraintAnchor4.f2311b;
        } else if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.f2342H).f2313d) != null && constraintAnchor2.f2313d == constraintAnchor) {
            return constraintAnchor2.f2311b;
        } else {
            return null;
        }
    }

    /* renamed from: f */
    public int m40778f() {
        return m40819C() + this.f2353S;
    }

    /* renamed from: m */
    public int m40764m() {
        return this.f2407xa;
    }

    /* renamed from: n */
    public DimensionBehaviour m40762n() {
        return this.f2350P[0];
    }

    /* renamed from: c */
    public void m40786c(float f) {
        this.f2371fa = f;
    }

    /* renamed from: i */
    public float m40772i() {
        return this.f2354T;
    }

    /* renamed from: c */
    public void m40784c(int i, int i2) {
        this.f2357W = i;
        this.f2353S = i2 - i;
        int i3 = this.f2353S;
        int i4 = this.f2367da;
        if (i3 < i4) {
            this.f2353S = i4;
        }
    }

    /* renamed from: o */
    public void m40759o(int i) {
        this.f2409ya = i;
    }

    /* renamed from: c */
    public boolean m40787c() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    /* renamed from: b */
    public void m40790b(ConstraintWidget constraintWidget) {
        this.f2351Q = constraintWidget;
    }

    /* renamed from: c */
    public void mo40658c(LinearSystem linearSystem) {
        int b = linearSystem.m40900b(this.f2337E);
        int b2 = linearSystem.m40900b(this.f2339F);
        int b3 = linearSystem.m40900b(this.f2341G);
        int b4 = linearSystem.m40900b(this.f2342H);
        HorizontalWidgetRun horizontalWidgetRun = this.f2370f;
        DependencyNode dependencyNode = horizontalWidgetRun.f2576h;
        if (dependencyNode.f2543j) {
            DependencyNode dependencyNode2 = horizontalWidgetRun.f2577i;
            if (dependencyNode2.f2543j) {
                b = dependencyNode.f2540g;
                b3 = dependencyNode2.f2540g;
            }
        }
        VerticalWidgetRun verticalWidgetRun = this.f2372g;
        DependencyNode dependencyNode3 = verticalWidgetRun.f2576h;
        if (dependencyNode3.f2543j) {
            DependencyNode dependencyNode4 = verticalWidgetRun.f2577i;
            if (dependencyNode4.f2543j) {
                b2 = dependencyNode3.f2540g;
                b4 = dependencyNode4.f2540g;
            }
        }
        int i = b4 - b2;
        if (b3 - b < 0 || i < 0 || b == Integer.MIN_VALUE || b == Integer.MAX_VALUE || b2 == Integer.MIN_VALUE || b2 == Integer.MAX_VALUE || b3 == Integer.MIN_VALUE || b3 == Integer.MAX_VALUE || b4 == Integer.MIN_VALUE || b4 == Integer.MAX_VALUE) {
            b4 = 0;
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        m40809a(b, b2, b3, b4);
    }

    /* renamed from: a */
    public void m40802a(ConstraintWidget constraintWidget, float f, int i) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        m40805a(type, constraintWidget, type, i, 0);
        this.f2329A = f;
    }

    /* renamed from: b */
    public void m40792b(LinearSystem linearSystem) {
        linearSystem.m40906a(this.f2337E);
        linearSystem.m40906a(this.f2339F);
        linearSystem.m40906a(this.f2341G);
        linearSystem.m40906a(this.f2342H);
        if (this.f2363ba > 0) {
            linearSystem.m40906a(this.f2343I);
        }
    }

    /* renamed from: a */
    public void m40800a(String str) {
        this.f2379ja = str;
    }

    /* renamed from: a */
    public float m40812a(int i) {
        if (i == 0) {
            return this.f2369ea;
        }
        if (i == 1) {
            return this.f2371fa;
        }
        return -1.0f;
    }

    /* renamed from: a */
    public void m40810a(int i, int i2, int i3, float f) {
        this.f2384m = i;
        this.f2390p = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.f2392q = i3;
        this.f2394r = f;
        if (f > 0.0f && f < 1.0f && this.f2384m == 0) {
            this.f2384m = 2;
        }
    }

    /* renamed from: b */
    public void m40794b(int i, int i2) {
        this.f2356V = i;
        this.f2357W = i2;
    }

    /* renamed from: b */
    public void m40793b(int i, int i2, int i3, float f) {
        this.f2386n = i;
        this.f2396s = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.f2398t = i3;
        this.f2400u = f;
        if (f > 0.0f && f < 1.0f && this.f2386n == 0) {
            this.f2386n = 2;
        }
    }

    /* renamed from: a */
    public void m40813a(float f) {
        this.f2369ea = f;
    }

    /* renamed from: a */
    public void m40809a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.f2356V = i;
        this.f2357W = i2;
        if (this.f2377ia == 8) {
            this.f2352R = 0;
            this.f2353S = 0;
            return;
        }
        if (this.f2350P[0] != DimensionBehaviour.FIXED || i7 >= (i5 = this.f2352R)) {
            i5 = i7;
        }
        if (this.f2350P[1] != DimensionBehaviour.FIXED || i8 >= (i6 = this.f2353S)) {
            i6 = i8;
        }
        this.f2352R = i5;
        this.f2353S = i6;
        int i9 = this.f2353S;
        int i10 = this.f2367da;
        if (i9 < i10) {
            this.f2353S = i10;
        }
        int i11 = this.f2352R;
        int i12 = this.f2365ca;
        if (i11 < i12) {
            this.f2352R = i12;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0084 -> B:36:0x0085). Please submit an issue!!! */
    /* renamed from: b */
    public void m40789b(String str) {
        float f;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.f2354T = 0.0f;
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
            this.f2354T = f;
            this.f2355U = i2;
        }
    }

    /* renamed from: a */
    public void m40811a(int i, int i2) {
        this.f2356V = i;
        this.f2352R = i2 - i;
        int i3 = this.f2352R;
        int i4 = this.f2365ca;
        if (i3 < i4) {
            this.f2352R = i4;
        }
    }

    /* renamed from: a */
    public void m40801a(Object obj) {
        this.f2373ga = obj;
    }

    /* renamed from: a */
    public void m40805a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        mo40659a(type).m40830a(constraintWidget.mo40659a(type2), i, i2, true);
    }

    /* renamed from: a */
    public void m40804a(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.m40828c() == this) {
            m40806a(constraintAnchor.m40825f(), constraintAnchor2.m40828c(), constraintAnchor2.m40825f(), i);
        }
    }

    /* renamed from: b */
    public void m40796b(float f) {
        this.f2332Ba[0] = f;
    }

    /* renamed from: a */
    public void m40806a(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        boolean z;
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.CENTER;
        if (type == type3) {
            if (type2 == type3) {
                ConstraintAnchor a = mo40659a(ConstraintAnchor.Type.LEFT);
                ConstraintAnchor a2 = mo40659a(ConstraintAnchor.Type.RIGHT);
                ConstraintAnchor a3 = mo40659a(ConstraintAnchor.Type.TOP);
                ConstraintAnchor a4 = mo40659a(ConstraintAnchor.Type.BOTTOM);
                boolean z2 = true;
                if ((a == null || !a.m40823h()) && (a2 == null || !a2.m40823h())) {
                    ConstraintAnchor.Type type4 = ConstraintAnchor.Type.LEFT;
                    m40806a(type4, constraintWidget, type4, 0);
                    ConstraintAnchor.Type type5 = ConstraintAnchor.Type.RIGHT;
                    m40806a(type5, constraintWidget, type5, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((a3 == null || !a3.m40823h()) && (a4 == null || !a4.m40823h())) {
                    ConstraintAnchor.Type type6 = ConstraintAnchor.Type.TOP;
                    m40806a(type6, constraintWidget, type6, 0);
                    ConstraintAnchor.Type type7 = ConstraintAnchor.Type.BOTTOM;
                    m40806a(type7, constraintWidget, type7, 0);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    mo40659a(ConstraintAnchor.Type.CENTER).m40831a(constraintWidget.mo40659a(ConstraintAnchor.Type.CENTER), 0);
                } else if (z) {
                    mo40659a(ConstraintAnchor.Type.CENTER_X).m40831a(constraintWidget.mo40659a(ConstraintAnchor.Type.CENTER_X), 0);
                } else if (z2) {
                    mo40659a(ConstraintAnchor.Type.CENTER_Y).m40831a(constraintWidget.mo40659a(ConstraintAnchor.Type.CENTER_Y), 0);
                }
            } else if (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT) {
                m40806a(ConstraintAnchor.Type.LEFT, constraintWidget, type2, 0);
                m40806a(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                mo40659a(ConstraintAnchor.Type.CENTER).m40831a(constraintWidget.mo40659a(type2), 0);
            } else if (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM) {
                m40806a(ConstraintAnchor.Type.TOP, constraintWidget, type2, 0);
                m40806a(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                mo40659a(ConstraintAnchor.Type.CENTER).m40831a(constraintWidget.mo40659a(type2), 0);
            }
        } else if (type == ConstraintAnchor.Type.CENTER_X && (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor a5 = mo40659a(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor a6 = constraintWidget.mo40659a(type2);
            ConstraintAnchor a7 = mo40659a(ConstraintAnchor.Type.RIGHT);
            a5.m40831a(a6, 0);
            a7.m40831a(a6, 0);
            mo40659a(ConstraintAnchor.Type.CENTER_X).m40831a(a6, 0);
        } else if (type == ConstraintAnchor.Type.CENTER_Y && (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor a8 = constraintWidget.mo40659a(type2);
            mo40659a(ConstraintAnchor.Type.TOP).m40831a(a8, 0);
            mo40659a(ConstraintAnchor.Type.BOTTOM).m40831a(a8, 0);
            mo40659a(ConstraintAnchor.Type.CENTER_Y).m40831a(a8, 0);
        } else {
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.CENTER_X;
            if (type == type8 && type2 == type8) {
                mo40659a(ConstraintAnchor.Type.LEFT).m40831a(constraintWidget.mo40659a(ConstraintAnchor.Type.LEFT), 0);
                mo40659a(ConstraintAnchor.Type.RIGHT).m40831a(constraintWidget.mo40659a(ConstraintAnchor.Type.RIGHT), 0);
                mo40659a(ConstraintAnchor.Type.CENTER_X).m40831a(constraintWidget.mo40659a(type2), 0);
                return;
            }
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.CENTER_Y;
            if (type == type9 && type2 == type9) {
                mo40659a(ConstraintAnchor.Type.TOP).m40831a(constraintWidget.mo40659a(ConstraintAnchor.Type.TOP), 0);
                mo40659a(ConstraintAnchor.Type.BOTTOM).m40831a(constraintWidget.mo40659a(ConstraintAnchor.Type.BOTTOM), 0);
                mo40659a(ConstraintAnchor.Type.CENTER_Y).m40831a(constraintWidget.mo40659a(type2), 0);
                return;
            }
            ConstraintAnchor a9 = mo40659a(type);
            ConstraintAnchor a10 = constraintWidget.mo40659a(type2);
            if (a9.m40832a(a10)) {
                if (type == ConstraintAnchor.Type.BASELINE) {
                    ConstraintAnchor a11 = mo40659a(ConstraintAnchor.Type.TOP);
                    ConstraintAnchor a12 = mo40659a(ConstraintAnchor.Type.BOTTOM);
                    if (a11 != null) {
                        a11.m40822i();
                    }
                    if (a12 != null) {
                        a12.m40822i();
                    }
                    i = 0;
                } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                    ConstraintAnchor a13 = mo40659a(ConstraintAnchor.Type.BASELINE);
                    if (a13 != null) {
                        a13.m40822i();
                    }
                    ConstraintAnchor a14 = mo40659a(ConstraintAnchor.Type.CENTER);
                    if (a14.m40826e() != a10) {
                        a14.m40822i();
                    }
                    ConstraintAnchor b = mo40659a(type).m40829b();
                    ConstraintAnchor a15 = mo40659a(ConstraintAnchor.Type.CENTER_Y);
                    if (a15.m40823h()) {
                        b.m40822i();
                        a15.m40822i();
                    }
                } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                    ConstraintAnchor a16 = mo40659a(ConstraintAnchor.Type.CENTER);
                    if (a16.m40826e() != a10) {
                        a16.m40822i();
                    }
                    ConstraintAnchor b2 = mo40659a(type).m40829b();
                    ConstraintAnchor a17 = mo40659a(ConstraintAnchor.Type.CENTER_X);
                    if (a17.m40823h()) {
                        b2.m40822i();
                        a17.m40822i();
                    }
                }
                a9.m40831a(a10, i);
            }
        }
    }

    /* renamed from: b */
    public DimensionBehaviour m40795b(int i) {
        if (i == 0) {
            return m40762n();
        }
        if (i == 1) {
            return m40746x();
        }
        return null;
    }

    /* renamed from: b */
    public void m40791b(DimensionBehaviour dimensionBehaviour) {
        this.f2350P[1] = dimensionBehaviour;
    }

    /* renamed from: a */
    public ConstraintAnchor mo40659a(ConstraintAnchor.Type type) {
        switch (C02091.f2412a[type.ordinal()]) {
            case 1:
                return this.f2337E;
            case 2:
                return this.f2339F;
            case 3:
                return this.f2341G;
            case 4:
                return this.f2342H;
            case 5:
                return this.f2343I;
            case 6:
                return this.f2346L;
            case 7:
                return this.f2344J;
            case 8:
                return this.f2345K;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    /* renamed from: a */
    public void m40803a(DimensionBehaviour dimensionBehaviour) {
        this.f2350P[0] = dimensionBehaviour;
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x026e, code lost:
        if (r2 == (-1)) goto L149;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:257:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo40660a(androidx.constraintlayout.solver.LinearSystem r44) {
        /*
            Method dump skipped, instructions count: 1284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.mo40660a(androidx.constraintlayout.solver.LinearSystem):void");
    }

    /* renamed from: a */
    public void m40798a(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.f2406x == -1) {
            if (z3 && !z4) {
                this.f2406x = 0;
            } else if (!z3 && z4) {
                this.f2406x = 1;
                if (this.f2355U == -1) {
                    this.f2408y = 1.0f / this.f2408y;
                }
            }
        }
        if (this.f2406x == 0 && (!this.f2339F.m40823h() || !this.f2342H.m40823h())) {
            this.f2406x = 1;
        } else if (this.f2406x == 1 && (!this.f2337E.m40823h() || !this.f2341G.m40823h())) {
            this.f2406x = 0;
        }
        if (this.f2406x == -1 && (!this.f2339F.m40823h() || !this.f2342H.m40823h() || !this.f2337E.m40823h() || !this.f2341G.m40823h())) {
            if (this.f2339F.m40823h() && this.f2342H.m40823h()) {
                this.f2406x = 0;
            } else if (this.f2337E.m40823h() && this.f2341G.m40823h()) {
                this.f2408y = 1.0f / this.f2408y;
                this.f2406x = 1;
            }
        }
        if (this.f2406x != -1) {
            return;
        }
        if (this.f2390p > 0 && this.f2396s == 0) {
            this.f2406x = 0;
        } else if (this.f2390p == 0 && this.f2396s > 0) {
            this.f2408y = 1.0f / this.f2408y;
            this.f2406x = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x0361, code lost:
        if ((r3 instanceof androidx.constraintlayout.solver.widgets.Barrier) != false) goto L204;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x034c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0443 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:302:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m40807a(androidx.constraintlayout.solver.LinearSystem r34, boolean r35, boolean r36, boolean r37, boolean r38, androidx.constraintlayout.solver.SolverVariable r39, androidx.constraintlayout.solver.SolverVariable r40, androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour r41, boolean r42, androidx.constraintlayout.solver.widgets.ConstraintAnchor r43, androidx.constraintlayout.solver.widgets.ConstraintAnchor r44, int r45, int r46, int r47, int r48, float r49, boolean r50, boolean r51, boolean r52, boolean r53, int r54, int r55, int r56, int r57, float r58, boolean r59) {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.m40807a(androidx.constraintlayout.solver.LinearSystem, boolean, boolean, boolean, boolean, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.solver.widgets.ConstraintAnchor, androidx.constraintlayout.solver.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    /* renamed from: a */
    public void mo40650a(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        this.f2380k = constraintWidget.f2380k;
        this.f2382l = constraintWidget.f2382l;
        this.f2384m = constraintWidget.f2384m;
        this.f2386n = constraintWidget.f2386n;
        int[] iArr = this.f2388o;
        int[] iArr2 = constraintWidget.f2388o;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f2390p = constraintWidget.f2390p;
        this.f2392q = constraintWidget.f2392q;
        this.f2396s = constraintWidget.f2396s;
        this.f2398t = constraintWidget.f2398t;
        this.f2400u = constraintWidget.f2400u;
        this.f2402v = constraintWidget.f2402v;
        this.f2404w = constraintWidget.f2404w;
        this.f2406x = constraintWidget.f2406x;
        this.f2408y = constraintWidget.f2408y;
        int[] iArr3 = constraintWidget.f2410z;
        this.f2410z = Arrays.copyOf(iArr3, iArr3.length);
        this.f2329A = constraintWidget.f2329A;
        this.f2331B = constraintWidget.f2331B;
        this.f2333C = constraintWidget.f2333C;
        this.f2337E.m40822i();
        this.f2339F.m40822i();
        this.f2341G.m40822i();
        this.f2342H.m40822i();
        this.f2343I.m40822i();
        this.f2344J.m40822i();
        this.f2345K.m40822i();
        this.f2346L.m40822i();
        this.f2350P = (DimensionBehaviour[]) Arrays.copyOf(this.f2350P, 2);
        ConstraintWidget constraintWidget2 = null;
        this.f2351Q = this.f2351Q == null ? null : hashMap.get(constraintWidget.f2351Q);
        this.f2352R = constraintWidget.f2352R;
        this.f2353S = constraintWidget.f2353S;
        this.f2354T = constraintWidget.f2354T;
        this.f2355U = constraintWidget.f2355U;
        this.f2356V = constraintWidget.f2356V;
        this.f2357W = constraintWidget.f2357W;
        this.f2358X = constraintWidget.f2358X;
        this.f2359Y = constraintWidget.f2359Y;
        this.f2360Z = constraintWidget.f2360Z;
        this.f2361aa = constraintWidget.f2361aa;
        this.f2363ba = constraintWidget.f2363ba;
        this.f2365ca = constraintWidget.f2365ca;
        this.f2367da = constraintWidget.f2367da;
        this.f2369ea = constraintWidget.f2369ea;
        this.f2371fa = constraintWidget.f2371fa;
        this.f2373ga = constraintWidget.f2373ga;
        this.f2375ha = constraintWidget.f2375ha;
        this.f2377ia = constraintWidget.f2377ia;
        this.f2379ja = constraintWidget.f2379ja;
        this.f2381ka = constraintWidget.f2381ka;
        this.f2383la = constraintWidget.f2383la;
        this.f2385ma = constraintWidget.f2385ma;
        this.f2387na = constraintWidget.f2387na;
        this.f2389oa = constraintWidget.f2389oa;
        this.f2391pa = constraintWidget.f2391pa;
        this.f2393qa = constraintWidget.f2393qa;
        this.f2395ra = constraintWidget.f2395ra;
        this.f2397sa = constraintWidget.f2397sa;
        this.f2399ta = constraintWidget.f2399ta;
        this.f2401ua = constraintWidget.f2401ua;
        this.f2403va = constraintWidget.f2403va;
        this.f2405wa = constraintWidget.f2405wa;
        this.f2407xa = constraintWidget.f2407xa;
        this.f2409ya = constraintWidget.f2409ya;
        this.f2411za = constraintWidget.f2411za;
        this.f2330Aa = constraintWidget.f2330Aa;
        float[] fArr = this.f2332Ba;
        float[] fArr2 = constraintWidget.f2332Ba;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.f2334Ca;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.f2334Ca;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.f2336Da;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.f2336Da;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget3 = constraintWidget.f2338Ea;
        this.f2338Ea = constraintWidget3 == null ? null : hashMap.get(constraintWidget3);
        ConstraintWidget constraintWidget4 = constraintWidget.f2340Fa;
        if (constraintWidget4 != null) {
            constraintWidget2 = hashMap.get(constraintWidget4);
        }
        this.f2340Fa = constraintWidget2;
    }

    /* renamed from: a */
    public void mo40728a(boolean z, boolean z2) {
        int i;
        int i2;
        boolean e = z & this.f2370f.m40570e();
        boolean e2 = z2 & this.f2372g.m40570e();
        HorizontalWidgetRun horizontalWidgetRun = this.f2370f;
        int i3 = horizontalWidgetRun.f2576h.f2540g;
        VerticalWidgetRun verticalWidgetRun = this.f2372g;
        int i4 = verticalWidgetRun.f2576h.f2540g;
        int i5 = horizontalWidgetRun.f2577i.f2540g;
        int i6 = verticalWidgetRun.f2577i.f2540g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (e) {
            this.f2356V = i3;
        }
        if (e2) {
            this.f2357W = i4;
        }
        if (this.f2377ia == 8) {
            this.f2352R = 0;
            this.f2353S = 0;
            return;
        }
        if (e) {
            if (this.f2350P[0] != DimensionBehaviour.FIXED || i8 >= (i2 = this.f2352R)) {
                i2 = i8;
            }
            this.f2352R = i2;
            int i10 = this.f2352R;
            int i11 = this.f2365ca;
            if (i10 < i11) {
                this.f2352R = i11;
            }
        }
        if (e2) {
            if (this.f2350P[1] != DimensionBehaviour.FIXED || i9 >= (i = this.f2353S)) {
                i = i9;
            }
            this.f2353S = i;
            int i12 = this.f2353S;
            int i13 = this.f2367da;
            if (i12 < i13) {
                this.f2353S = i13;
            }
        }
    }
}
