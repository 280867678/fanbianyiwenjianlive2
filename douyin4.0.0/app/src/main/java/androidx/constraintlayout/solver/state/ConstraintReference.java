package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.state.a */
/* loaded from: classes.dex */
public class ConstraintReference implements Reference {

    /* renamed from: H */
    private Object f2898H;

    /* renamed from: I */
    private Object f2899I;

    /* renamed from: J */
    private ConstraintWidget f2900J;

    /* renamed from: a */
    final State f2901a;

    /* renamed from: b */
    int f2902b = 0;

    /* renamed from: c */
    int f2903c = 0;

    /* renamed from: d */
    float f2904d = 0.5f;

    /* renamed from: e */
    float f2905e = 0.5f;

    /* renamed from: f */
    int f2906f = 0;

    /* renamed from: g */
    int f2907g = 0;

    /* renamed from: h */
    int f2908h = 0;

    /* renamed from: i */
    int f2909i = 0;

    /* renamed from: j */
    int f2910j = 0;

    /* renamed from: k */
    int f2911k = 0;

    /* renamed from: l */
    int f2912l = 0;

    /* renamed from: m */
    int f2913m = 0;

    /* renamed from: n */
    int f2914n = 0;

    /* renamed from: o */
    int f2915o = 0;

    /* renamed from: p */
    int f2916p = 0;

    /* renamed from: q */
    int f2917q = 0;

    /* renamed from: r */
    Object f2918r = null;

    /* renamed from: s */
    Object f2919s = null;

    /* renamed from: t */
    Object f2920t = null;

    /* renamed from: u */
    Object f2921u = null;

    /* renamed from: v */
    Object f2922v = null;

    /* renamed from: w */
    Object f2923w = null;

    /* renamed from: x */
    Object f2924x = null;

    /* renamed from: y */
    Object f2925y = null;

    /* renamed from: z */
    Object f2926z = null;

    /* renamed from: A */
    Object f2891A = null;

    /* renamed from: B */
    Object f2892B = null;

    /* renamed from: C */
    Object f2893C = null;

    /* renamed from: D */
    Object f2894D = null;

    /* renamed from: E */
    State.Constraint f2895E = null;

    /* renamed from: F */
    Dimension f2896F = Dimension.m41306b(Dimension.f2864b);

    /* renamed from: G */
    Dimension f2897G = Dimension.m41306b(Dimension.f2864b);

    /* compiled from: ConstraintReference.java */
    /* renamed from: androidx.constraintlayout.solver.state.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC0389a {
        /* renamed from: a */
        ConstraintReference m41220a(State state);
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: a */
    public void mo41182a(Object obj) {
        this.f2898H = obj;
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: a */
    public Object mo41184a() {
        return this.f2898H;
    }

    /* renamed from: b */
    public void m41262b(Object obj) {
        this.f2899I = obj;
        ConstraintWidget constraintWidget = this.f2900J;
        if (constraintWidget != null) {
            constraintWidget.m41103a(this.f2899I);
        }
    }

    /* renamed from: b */
    public Object m41266b() {
        return this.f2899I;
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: a */
    public void mo41183a(ConstraintWidget constraintWidget) {
        if (constraintWidget != null) {
            this.f2900J = constraintWidget;
            this.f2900J.m41103a(this.f2899I);
        }
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: c */
    public ConstraintWidget mo41181c() {
        if (this.f2900J == null) {
            this.f2900J = m41257d();
            this.f2900J.m41103a(this.f2899I);
        }
        return this.f2900J;
    }

    /* renamed from: d */
    public ConstraintWidget m41257d() {
        return new ConstraintWidget(m41230p().m41301d(), m41228q().m41301d());
    }

    /* compiled from: ConstraintReference.java */
    /* renamed from: androidx.constraintlayout.solver.state.a$b */
    /* loaded from: classes.dex */
    class C0390b extends Exception {
        private final ArrayList<String> mErrors;

        public C0390b(ArrayList<String> arrayList) {
            this.mErrors = arrayList;
        }

        /* renamed from: a */
        public ArrayList<String> m41215a() {
            return this.mErrors;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.mErrors.toString();
        }
    }

    /* renamed from: e */
    public void m41253e() throws C0390b {
        ArrayList arrayList = new ArrayList();
        if (!(this.f2918r == null || this.f2919s == null)) {
            arrayList.add("LeftToLeft and LeftToRight both defined");
        }
        if (!(this.f2920t == null || this.f2921u == null)) {
            arrayList.add("RightToLeft and RightToRight both defined");
        }
        if (!(this.f2922v == null || this.f2923w == null)) {
            arrayList.add("StartToStart and StartToEnd both defined");
        }
        if (!(this.f2924x == null || this.f2925y == null)) {
            arrayList.add("EndToStart and EndToEnd both defined");
        }
        if (!((this.f2918r == null && this.f2919s == null && this.f2920t == null && this.f2921u == null) || (this.f2922v == null && this.f2923w == null && this.f2924x == null && this.f2925y == null))) {
            arrayList.add("Both left/right and start/end constraints defined");
        }
        if (arrayList.size() > 0) {
            throw new C0390b(arrayList);
        }
    }

    /* renamed from: s */
    private Object m41224s(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof ConstraintReference) ? this.f2901a.m41277c(obj) : obj;
    }

    public ConstraintReference(State state) {
        this.f2901a = state;
    }

    /* renamed from: a */
    public void m41269a(int i) {
        this.f2902b = i;
    }

    /* renamed from: f */
    public int m41250f() {
        return this.f2902b;
    }

    /* renamed from: b */
    public void m41264b(int i) {
        this.f2903c = i;
    }

    /* renamed from: c */
    public int m41260c(int i) {
        return this.f2903c;
    }

    /* renamed from: g */
    public ConstraintReference m41248g() {
        m41236m().m41226r();
        m41232o().m41226r();
        m41234n().m41226r();
        return this;
    }

    /* renamed from: h */
    public ConstraintReference m41246h() {
        m41240k().m41226r();
        m41238l().m41226r();
        m41244i().m41226r();
        m41242j().m41226r();
        return this;
    }

    /* renamed from: i */
    public ConstraintReference m41244i() {
        if (this.f2918r != null) {
            this.f2895E = State.Constraint.LEFT_TO_LEFT;
        } else {
            this.f2895E = State.Constraint.LEFT_TO_RIGHT;
        }
        return this;
    }

    /* renamed from: j */
    public ConstraintReference m41242j() {
        if (this.f2920t != null) {
            this.f2895E = State.Constraint.RIGHT_TO_LEFT;
        } else {
            this.f2895E = State.Constraint.RIGHT_TO_RIGHT;
        }
        return this;
    }

    /* renamed from: k */
    public ConstraintReference m41240k() {
        if (this.f2922v != null) {
            this.f2895E = State.Constraint.START_TO_START;
        } else {
            this.f2895E = State.Constraint.START_TO_END;
        }
        return this;
    }

    /* renamed from: l */
    public ConstraintReference m41238l() {
        if (this.f2924x != null) {
            this.f2895E = State.Constraint.END_TO_START;
        } else {
            this.f2895E = State.Constraint.END_TO_END;
        }
        return this;
    }

    /* renamed from: m */
    public ConstraintReference m41236m() {
        if (this.f2926z != null) {
            this.f2895E = State.Constraint.TOP_TO_TOP;
        } else {
            this.f2895E = State.Constraint.TOP_TO_BOTTOM;
        }
        return this;
    }

    /* renamed from: n */
    public ConstraintReference m41234n() {
        if (this.f2892B != null) {
            this.f2895E = State.Constraint.BOTTOM_TO_TOP;
        } else {
            this.f2895E = State.Constraint.BOTTOM_TO_BOTTOM;
        }
        return this;
    }

    /* renamed from: o */
    public ConstraintReference m41232o() {
        this.f2895E = State.Constraint.BASELINE_TO_BASELINE;
        return this;
    }

    /* renamed from: t */
    private void m41223t() {
        this.f2918r = m41224s(this.f2918r);
        this.f2919s = m41224s(this.f2919s);
        this.f2920t = m41224s(this.f2920t);
        this.f2921u = m41224s(this.f2921u);
        this.f2922v = m41224s(this.f2922v);
        this.f2923w = m41224s(this.f2923w);
        this.f2924x = m41224s(this.f2924x);
        this.f2925y = m41224s(this.f2925y);
        this.f2926z = m41224s(this.f2926z);
        this.f2891A = m41224s(this.f2891A);
        this.f2892B = m41224s(this.f2892B);
        this.f2893C = m41224s(this.f2893C);
        this.f2894D = m41224s(this.f2894D);
    }

    /* renamed from: c */
    public ConstraintReference m41258c(Object obj) {
        this.f2895E = State.Constraint.LEFT_TO_LEFT;
        this.f2918r = obj;
        return this;
    }

    /* renamed from: d */
    public ConstraintReference m41254d(Object obj) {
        this.f2895E = State.Constraint.LEFT_TO_RIGHT;
        this.f2919s = obj;
        return this;
    }

    /* renamed from: e */
    public ConstraintReference m41251e(Object obj) {
        this.f2895E = State.Constraint.RIGHT_TO_LEFT;
        this.f2920t = obj;
        return this;
    }

    /* renamed from: f */
    public ConstraintReference m41249f(Object obj) {
        this.f2895E = State.Constraint.RIGHT_TO_RIGHT;
        this.f2921u = obj;
        return this;
    }

    /* renamed from: g */
    public ConstraintReference m41247g(Object obj) {
        this.f2895E = State.Constraint.START_TO_START;
        this.f2922v = obj;
        return this;
    }

    /* renamed from: h */
    public ConstraintReference m41245h(Object obj) {
        this.f2895E = State.Constraint.START_TO_END;
        this.f2923w = obj;
        return this;
    }

    /* renamed from: i */
    public ConstraintReference m41243i(Object obj) {
        this.f2895E = State.Constraint.END_TO_START;
        this.f2924x = obj;
        return this;
    }

    /* renamed from: j */
    public ConstraintReference m41241j(Object obj) {
        this.f2895E = State.Constraint.END_TO_END;
        this.f2925y = obj;
        return this;
    }

    /* renamed from: k */
    public ConstraintReference m41239k(Object obj) {
        this.f2895E = State.Constraint.TOP_TO_TOP;
        this.f2926z = obj;
        return this;
    }

    /* renamed from: l */
    public ConstraintReference m41237l(Object obj) {
        this.f2895E = State.Constraint.TOP_TO_BOTTOM;
        this.f2891A = obj;
        return this;
    }

    /* renamed from: m */
    public ConstraintReference m41235m(Object obj) {
        this.f2895E = State.Constraint.BOTTOM_TO_TOP;
        this.f2892B = obj;
        return this;
    }

    /* renamed from: n */
    public ConstraintReference m41233n(Object obj) {
        this.f2895E = State.Constraint.BOTTOM_TO_BOTTOM;
        this.f2893C = obj;
        return this;
    }

    /* renamed from: o */
    public ConstraintReference m41231o(Object obj) {
        this.f2895E = State.Constraint.BASELINE_TO_BASELINE;
        this.f2894D = obj;
        return this;
    }

    /* renamed from: p */
    public ConstraintReference m41229p(Object obj) {
        Object s = m41224s(obj);
        this.f2922v = s;
        this.f2925y = s;
        this.f2895E = State.Constraint.CENTER_HORIZONTALLY;
        this.f2904d = 0.5f;
        return this;
    }

    /* renamed from: q */
    public ConstraintReference m41227q(Object obj) {
        Object s = m41224s(obj);
        this.f2926z = s;
        this.f2893C = s;
        this.f2895E = State.Constraint.CENTER_VERTICALLY;
        this.f2905e = 0.5f;
        return this;
    }

    /* renamed from: a */
    public ConstraintReference m41268a(Dimension dimension) {
        return m41259c(dimension);
    }

    /* renamed from: b */
    public ConstraintReference m41263b(Dimension dimension) {
        return m41255d(dimension);
    }

    /* renamed from: p */
    public Dimension m41230p() {
        return this.f2896F;
    }

    /* renamed from: c */
    public ConstraintReference m41259c(Dimension dimension) {
        this.f2896F = dimension;
        return this;
    }

    /* renamed from: q */
    public Dimension m41228q() {
        return this.f2897G;
    }

    /* renamed from: d */
    public ConstraintReference m41255d(Dimension dimension) {
        this.f2897G = dimension;
        return this;
    }

    /* renamed from: r */
    public ConstraintReference m41225r(Object obj) {
        return m41256d(this.f2901a.m41289a(obj));
    }

    /* renamed from: d */
    public ConstraintReference m41256d(int i) {
        if (this.f2895E != null) {
            switch (this.f2895E) {
                case LEFT_TO_LEFT:
                case LEFT_TO_RIGHT:
                    this.f2906f = i;
                    break;
                case RIGHT_TO_LEFT:
                case RIGHT_TO_RIGHT:
                    this.f2907g = i;
                    break;
                case START_TO_START:
                case START_TO_END:
                    this.f2908h = i;
                    break;
                case END_TO_START:
                case END_TO_END:
                    this.f2909i = i;
                    break;
                case TOP_TO_TOP:
                case TOP_TO_BOTTOM:
                    this.f2910j = i;
                    break;
                case BOTTOM_TO_TOP:
                case BOTTOM_TO_BOTTOM:
                    this.f2911k = i;
                    break;
            }
        } else {
            this.f2906f = i;
            this.f2907g = i;
            this.f2908h = i;
            this.f2909i = i;
            this.f2910j = i;
            this.f2911k = i;
        }
        return this;
    }

    /* renamed from: e */
    public ConstraintReference m41252e(int i) {
        if (this.f2895E != null) {
            switch (this.f2895E) {
                case LEFT_TO_LEFT:
                case LEFT_TO_RIGHT:
                    this.f2912l = i;
                    break;
                case RIGHT_TO_LEFT:
                case RIGHT_TO_RIGHT:
                    this.f2913m = i;
                    break;
                case START_TO_START:
                case START_TO_END:
                    this.f2914n = i;
                    break;
                case END_TO_START:
                case END_TO_END:
                    this.f2915o = i;
                    break;
                case TOP_TO_TOP:
                case TOP_TO_BOTTOM:
                    this.f2916p = i;
                    break;
                case BOTTOM_TO_TOP:
                case BOTTOM_TO_BOTTOM:
                    this.f2917q = i;
                    break;
            }
        } else {
            this.f2912l = i;
            this.f2913m = i;
            this.f2914n = i;
            this.f2915o = i;
            this.f2916p = i;
            this.f2917q = i;
        }
        return this;
    }

    /* renamed from: a */
    public ConstraintReference m41270a(float f) {
        this.f2904d = f;
        return this;
    }

    /* renamed from: b */
    public ConstraintReference m41265b(float f) {
        this.f2905e = f;
        return this;
    }

    /* renamed from: c */
    public ConstraintReference m41261c(float f) {
        if (this.f2895E == null) {
            return this;
        }
        switch (this.f2895E) {
            case LEFT_TO_LEFT:
            case LEFT_TO_RIGHT:
            case RIGHT_TO_LEFT:
            case RIGHT_TO_RIGHT:
            case START_TO_START:
            case START_TO_END:
            case END_TO_START:
            case END_TO_END:
            case CENTER_HORIZONTALLY:
                this.f2904d = f;
                break;
            case TOP_TO_TOP:
            case TOP_TO_BOTTOM:
            case BOTTOM_TO_TOP:
            case BOTTOM_TO_BOTTOM:
            case CENTER_VERTICALLY:
                this.f2905e = f;
                break;
        }
        return this;
    }

    /* renamed from: r */
    public ConstraintReference m41226r() {
        if (this.f2895E != null) {
            switch (this.f2895E) {
                case LEFT_TO_LEFT:
                case LEFT_TO_RIGHT:
                    this.f2918r = null;
                    this.f2919s = null;
                    this.f2906f = 0;
                    this.f2912l = 0;
                    break;
                case RIGHT_TO_LEFT:
                case RIGHT_TO_RIGHT:
                    this.f2920t = null;
                    this.f2921u = null;
                    this.f2907g = 0;
                    this.f2913m = 0;
                    break;
                case START_TO_START:
                case START_TO_END:
                    this.f2922v = null;
                    this.f2923w = null;
                    this.f2908h = 0;
                    this.f2914n = 0;
                    break;
                case END_TO_START:
                case END_TO_END:
                    this.f2924x = null;
                    this.f2925y = null;
                    this.f2909i = 0;
                    this.f2915o = 0;
                    break;
                case TOP_TO_TOP:
                case TOP_TO_BOTTOM:
                    this.f2926z = null;
                    this.f2891A = null;
                    this.f2910j = 0;
                    this.f2916p = 0;
                    break;
                case BOTTOM_TO_TOP:
                case BOTTOM_TO_BOTTOM:
                    this.f2892B = null;
                    this.f2893C = null;
                    this.f2911k = 0;
                    this.f2917q = 0;
                    break;
                case BASELINE_TO_BASELINE:
                    this.f2894D = null;
                    break;
            }
        } else {
            this.f2918r = null;
            this.f2919s = null;
            this.f2906f = 0;
            this.f2920t = null;
            this.f2921u = null;
            this.f2907g = 0;
            this.f2922v = null;
            this.f2923w = null;
            this.f2908h = 0;
            this.f2924x = null;
            this.f2925y = null;
            this.f2909i = 0;
            this.f2926z = null;
            this.f2891A = null;
            this.f2910j = 0;
            this.f2892B = null;
            this.f2893C = null;
            this.f2911k = 0;
            this.f2894D = null;
            this.f2904d = 0.5f;
            this.f2905e = 0.5f;
            this.f2912l = 0;
            this.f2913m = 0;
            this.f2914n = 0;
            this.f2915o = 0;
            this.f2916p = 0;
            this.f2917q = 0;
        }
        return this;
    }

    /* renamed from: t */
    private ConstraintWidget m41222t(Object obj) {
        if (obj instanceof Reference) {
            return ((Reference) obj).mo41181c();
        }
        return null;
    }

    /* renamed from: a */
    private void m41267a(ConstraintWidget constraintWidget, Object obj, State.Constraint constraint) {
        ConstraintWidget t = m41222t(obj);
        if (t != null) {
            int i = C03881.f2927a[constraint.ordinal()];
            switch (constraint) {
                case LEFT_TO_LEFT:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT).m41173a(t.mo40804a(ConstraintAnchor.Type.LEFT), this.f2906f, this.f2912l, false);
                    return;
                case LEFT_TO_RIGHT:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT).m41173a(t.mo40804a(ConstraintAnchor.Type.RIGHT), this.f2906f, this.f2912l, false);
                    return;
                case RIGHT_TO_LEFT:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.RIGHT).m41173a(t.mo40804a(ConstraintAnchor.Type.LEFT), this.f2907g, this.f2913m, false);
                    return;
                case RIGHT_TO_RIGHT:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.RIGHT).m41173a(t.mo40804a(ConstraintAnchor.Type.RIGHT), this.f2907g, this.f2913m, false);
                    return;
                case START_TO_START:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT).m41173a(t.mo40804a(ConstraintAnchor.Type.LEFT), this.f2908h, this.f2914n, false);
                    return;
                case START_TO_END:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.LEFT).m41173a(t.mo40804a(ConstraintAnchor.Type.RIGHT), this.f2908h, this.f2914n, false);
                    return;
                case END_TO_START:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.RIGHT).m41173a(t.mo40804a(ConstraintAnchor.Type.LEFT), this.f2909i, this.f2915o, false);
                    return;
                case END_TO_END:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.RIGHT).m41173a(t.mo40804a(ConstraintAnchor.Type.RIGHT), this.f2909i, this.f2915o, false);
                    return;
                case TOP_TO_TOP:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.TOP).m41173a(t.mo40804a(ConstraintAnchor.Type.TOP), this.f2910j, this.f2916p, false);
                    return;
                case TOP_TO_BOTTOM:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.TOP).m41173a(t.mo40804a(ConstraintAnchor.Type.BOTTOM), this.f2910j, this.f2916p, false);
                    return;
                case BOTTOM_TO_TOP:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.BOTTOM).m41173a(t.mo40804a(ConstraintAnchor.Type.TOP), this.f2911k, this.f2917q, false);
                    return;
                case BOTTOM_TO_BOTTOM:
                    constraintWidget.mo40804a(ConstraintAnchor.Type.BOTTOM).m41173a(t.mo40804a(ConstraintAnchor.Type.BOTTOM), this.f2911k, this.f2917q, false);
                    return;
                case BASELINE_TO_BASELINE:
                    constraintWidget.m41109a(ConstraintAnchor.Type.BASELINE, t, ConstraintAnchor.Type.BASELINE, 0, 0);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.state.Reference
    /* renamed from: s */
    public void mo41180s() {
        ConstraintWidget constraintWidget = this.f2900J;
        if (constraintWidget != null) {
            this.f2896F.m41312a(this.f2901a, constraintWidget, 0);
            this.f2897G.m41312a(this.f2901a, this.f2900J, 1);
            m41223t();
            m41267a(this.f2900J, this.f2918r, State.Constraint.LEFT_TO_LEFT);
            m41267a(this.f2900J, this.f2919s, State.Constraint.LEFT_TO_RIGHT);
            m41267a(this.f2900J, this.f2920t, State.Constraint.RIGHT_TO_LEFT);
            m41267a(this.f2900J, this.f2921u, State.Constraint.RIGHT_TO_RIGHT);
            m41267a(this.f2900J, this.f2922v, State.Constraint.START_TO_START);
            m41267a(this.f2900J, this.f2923w, State.Constraint.START_TO_END);
            m41267a(this.f2900J, this.f2924x, State.Constraint.END_TO_START);
            m41267a(this.f2900J, this.f2925y, State.Constraint.END_TO_END);
            m41267a(this.f2900J, this.f2926z, State.Constraint.TOP_TO_TOP);
            m41267a(this.f2900J, this.f2891A, State.Constraint.TOP_TO_BOTTOM);
            m41267a(this.f2900J, this.f2892B, State.Constraint.BOTTOM_TO_TOP);
            m41267a(this.f2900J, this.f2893C, State.Constraint.BOTTOM_TO_BOTTOM);
            m41267a(this.f2900J, this.f2894D, State.Constraint.BASELINE_TO_BASELINE);
            int i = this.f2902b;
            if (i != 0) {
                this.f2900J.m41028w(i);
            }
            int i2 = this.f2903c;
            if (i2 != 0) {
                this.f2900J.m41026x(i2);
            }
            this.f2900J.m41124a(this.f2904d);
            this.f2900J.m41082b(this.f2905e);
        }
    }
}
