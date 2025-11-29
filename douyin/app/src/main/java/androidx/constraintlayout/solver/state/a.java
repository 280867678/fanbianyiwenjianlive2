package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* compiled from: ConstraintReference.java */
/* loaded from: classes.dex */
public class a implements androidx.constraintlayout.solver.state.c {
    private Object I;
    private ConstraintWidget J;

    /* renamed from: a  reason: collision with root package name */
    private Object f465a;

    /* renamed from: b  reason: collision with root package name */
    final State f466b;

    /* renamed from: c  reason: collision with root package name */
    int f467c = 0;

    /* renamed from: d  reason: collision with root package name */
    int f468d = 0;
    float e = 0.5f;
    float f = 0.5f;
    int g = 0;
    int h = 0;
    int i = 0;
    int j = 0;
    int k = 0;
    int l = 0;
    int m = 0;
    int n = 0;
    int o = 0;
    int p = 0;
    int q = 0;
    int r = 0;
    Object s = null;
    Object t = null;
    Object u = null;
    Object v = null;
    Object w = null;
    Object x = null;
    Object y = null;
    Object z = null;
    Object A = null;
    Object B = null;
    Object C = null;
    Object D = null;
    Object E = null;
    State.Constraint F = null;
    Dimension G = Dimension.e(Dimension.j);
    Dimension H = Dimension.e(Dimension.j);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ConstraintReference.java */
    /* renamed from: androidx.constraintlayout.solver.state.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0009a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f469a = new int[State.Constraint.values().length];

        static {
            try {
                f469a[State.Constraint.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f469a[State.Constraint.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f469a[State.Constraint.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f469a[State.Constraint.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f469a[State.Constraint.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f469a[State.Constraint.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f469a[State.Constraint.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f469a[State.Constraint.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f469a[State.Constraint.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f469a[State.Constraint.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f469a[State.Constraint.BOTTOM_TO_TOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f469a[State.Constraint.BOTTOM_TO_BOTTOM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f469a[State.Constraint.BASELINE_TO_BASELINE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f469a[State.Constraint.CENTER_HORIZONTALLY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f469a[State.Constraint.CENTER_VERTICALLY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* compiled from: ConstraintReference.java */
    /* loaded from: classes.dex */
    public interface b {
        a a(State state);
    }

    /* compiled from: ConstraintReference.java */
    /* loaded from: classes.dex */
    class c extends Exception {
        private final ArrayList<String> mErrors;

        public c(ArrayList<String> arrayList) {
            this.mErrors = arrayList;
        }

        public ArrayList<String> a() {
            return this.mErrors;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.mErrors.toString();
        }
    }

    public a(State state) {
        this.f466b = state;
    }

    private Object s(Object obj) {
        if (obj == null) {
            return null;
        }
        return !(obj instanceof a) ? this.f466b.e(obj) : obj;
    }

    private ConstraintWidget t(Object obj) {
        if (obj instanceof androidx.constraintlayout.solver.state.c) {
            return ((androidx.constraintlayout.solver.state.c) obj).b();
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.state.c
    public void a(Object obj) {
        this.f465a = obj;
    }

    @Override // androidx.constraintlayout.solver.state.c
    public ConstraintWidget b() {
        if (this.J == null) {
            this.J = h();
            this.J.a(this.I);
        }
        return this.J;
    }

    public a c() {
        this.F = State.Constraint.BASELINE_TO_BASELINE;
        return this;
    }

    public void d(int i) {
        this.f467c = i;
    }

    public void e(int i) {
        this.f468d = i;
    }

    public a f() {
        p().e();
        i().e();
        n().e();
        o().e();
        return this;
    }

    public a g() {
        q().e();
        c().e();
        d().e();
        return this;
    }

    @Override // androidx.constraintlayout.solver.state.c
    public Object getKey() {
        return this.f465a;
    }

    public ConstraintWidget h() {
        return new ConstraintWidget(m().b(), j().b());
    }

    public a i() {
        if (this.y != null) {
            this.F = State.Constraint.END_TO_START;
        } else {
            this.F = State.Constraint.END_TO_END;
        }
        return this;
    }

    public a j(Object obj) {
        this.F = State.Constraint.LEFT_TO_RIGHT;
        this.t = obj;
        return this;
    }

    public int k() {
        return this.f467c;
    }

    public Object l() {
        return this.I;
    }

    public a m(Object obj) {
        this.F = State.Constraint.RIGHT_TO_RIGHT;
        this.v = obj;
        return this;
    }

    public void n(Object obj) {
        this.I = obj;
        ConstraintWidget constraintWidget = this.J;
        if (constraintWidget != null) {
            constraintWidget.a(this.I);
        }
    }

    public a o() {
        if (this.u != null) {
            this.F = State.Constraint.RIGHT_TO_LEFT;
        } else {
            this.F = State.Constraint.RIGHT_TO_RIGHT;
        }
        return this;
    }

    public a p() {
        if (this.w != null) {
            this.F = State.Constraint.START_TO_START;
        } else {
            this.F = State.Constraint.START_TO_END;
        }
        return this;
    }

    public a q() {
        if (this.A != null) {
            this.F = State.Constraint.TOP_TO_TOP;
        } else {
            this.F = State.Constraint.TOP_TO_BOTTOM;
        }
        return this;
    }

    public void r() throws c {
        ArrayList arrayList = new ArrayList();
        if (!(this.s == null || this.t == null)) {
            arrayList.add("LeftToLeft and LeftToRight both defined");
        }
        if (!(this.u == null || this.v == null)) {
            arrayList.add("RightToLeft and RightToRight both defined");
        }
        if (!(this.w == null || this.x == null)) {
            arrayList.add("StartToStart and StartToEnd both defined");
        }
        if (!(this.y == null || this.z == null)) {
            arrayList.add("EndToStart and EndToEnd both defined");
        }
        if (!((this.s == null && this.t == null && this.u == null && this.v == null) || (this.w == null && this.x == null && this.y == null && this.z == null))) {
            arrayList.add("Both left/right and start/end constraints defined");
        }
        if (arrayList.size() > 0) {
            throw new c(arrayList);
        }
    }

    @Override // androidx.constraintlayout.solver.state.c
    public void a(ConstraintWidget constraintWidget) {
        if (constraintWidget != null) {
            this.J = constraintWidget;
            this.J.a(this.I);
        }
    }

    public a c(Object obj) {
        this.F = State.Constraint.BOTTOM_TO_BOTTOM;
        this.D = obj;
        return this;
    }

    public a d() {
        if (this.C != null) {
            this.F = State.Constraint.BOTTOM_TO_TOP;
        } else {
            this.F = State.Constraint.BOTTOM_TO_BOTTOM;
        }
        return this;
    }

    public a e(Object obj) {
        Object s = s(obj);
        this.w = s;
        this.z = s;
        this.F = State.Constraint.CENTER_HORIZONTALLY;
        this.e = 0.5f;
        return this;
    }

    public a k(Object obj) {
        return b(this.f466b.b(obj));
    }

    public a l(Object obj) {
        this.F = State.Constraint.RIGHT_TO_LEFT;
        this.u = obj;
        return this;
    }

    private void s() {
        this.s = s(this.s);
        this.t = s(this.t);
        this.u = s(this.u);
        this.v = s(this.v);
        this.w = s(this.w);
        this.x = s(this.x);
        this.y = s(this.y);
        this.z = s(this.z);
        this.A = s(this.A);
        this.B = s(this.B);
        this.C = s(this.C);
        this.D = s(this.D);
        this.E = s(this.E);
    }

    public Dimension j() {
        return this.H;
    }

    public Dimension m() {
        return this.G;
    }

    public int a(int i) {
        return this.f468d;
    }

    public a c(Dimension dimension) {
        this.G = dimension;
        return this;
    }

    public a g(Object obj) {
        this.F = State.Constraint.END_TO_END;
        this.z = obj;
        return this;
    }

    public a h(Object obj) {
        this.F = State.Constraint.END_TO_START;
        this.y = obj;
        return this;
    }

    public a i(Object obj) {
        this.F = State.Constraint.LEFT_TO_LEFT;
        this.s = obj;
        return this;
    }

    public a n() {
        if (this.s != null) {
            this.F = State.Constraint.LEFT_TO_LEFT;
        } else {
            this.F = State.Constraint.LEFT_TO_RIGHT;
        }
        return this;
    }

    public a o(Object obj) {
        this.F = State.Constraint.START_TO_END;
        this.x = obj;
        return this;
    }

    public a p(Object obj) {
        this.F = State.Constraint.START_TO_START;
        this.w = obj;
        return this;
    }

    public a q(Object obj) {
        this.F = State.Constraint.TOP_TO_BOTTOM;
        this.B = obj;
        return this;
    }

    public a a(Dimension dimension) {
        return b(dimension);
    }

    public a b(Object obj) {
        this.F = State.Constraint.BASELINE_TO_BASELINE;
        this.E = obj;
        return this;
    }

    public a c(int i) {
        State.Constraint constraint = this.F;
        if (constraint != null) {
            switch (C0009a.f469a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.m = i;
                    break;
                case 3:
                case 4:
                    this.n = i;
                    break;
                case 5:
                case 6:
                    this.o = i;
                    break;
                case 7:
                case 8:
                    this.p = i;
                    break;
                case 9:
                case 10:
                    this.q = i;
                    break;
                case 11:
                case 12:
                    this.r = i;
                    break;
            }
        } else {
            this.m = i;
            this.n = i;
            this.o = i;
            this.p = i;
            this.q = i;
            this.r = i;
        }
        return this;
    }

    public a d(Object obj) {
        this.F = State.Constraint.BOTTOM_TO_TOP;
        this.C = obj;
        return this;
    }

    public a f(Object obj) {
        Object s = s(obj);
        this.A = s;
        this.D = s;
        this.F = State.Constraint.CENTER_VERTICALLY;
        this.f = 0.5f;
        return this;
    }

    public a a(float f) {
        State.Constraint constraint = this.F;
        if (constraint == null) {
            return this;
        }
        switch (C0009a.f469a[constraint.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 14:
                this.e = f;
                break;
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
                this.f = f;
                break;
        }
        return this;
    }

    public a b(Dimension dimension) {
        this.H = dimension;
        return this;
    }

    public a d(Dimension dimension) {
        return c(dimension);
    }

    public a e() {
        State.Constraint constraint = this.F;
        if (constraint != null) {
            switch (C0009a.f469a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.s = null;
                    this.t = null;
                    this.g = 0;
                    this.m = 0;
                    break;
                case 3:
                case 4:
                    this.u = null;
                    this.v = null;
                    this.h = 0;
                    this.n = 0;
                    break;
                case 5:
                case 6:
                    this.w = null;
                    this.x = null;
                    this.i = 0;
                    this.o = 0;
                    break;
                case 7:
                case 8:
                    this.y = null;
                    this.z = null;
                    this.j = 0;
                    this.p = 0;
                    break;
                case 9:
                case 10:
                    this.A = null;
                    this.B = null;
                    this.k = 0;
                    this.q = 0;
                    break;
                case 11:
                case 12:
                    this.C = null;
                    this.D = null;
                    this.l = 0;
                    this.r = 0;
                    break;
                case 13:
                    this.E = null;
                    break;
            }
        } else {
            this.s = null;
            this.t = null;
            this.g = 0;
            this.u = null;
            this.v = null;
            this.h = 0;
            this.w = null;
            this.x = null;
            this.i = 0;
            this.y = null;
            this.z = null;
            this.j = 0;
            this.A = null;
            this.B = null;
            this.k = 0;
            this.C = null;
            this.D = null;
            this.l = 0;
            this.E = null;
            this.e = 0.5f;
            this.f = 0.5f;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            this.p = 0;
            this.q = 0;
            this.r = 0;
        }
        return this;
    }

    public a b(int i) {
        State.Constraint constraint = this.F;
        if (constraint != null) {
            switch (C0009a.f469a[constraint.ordinal()]) {
                case 1:
                case 2:
                    this.g = i;
                    break;
                case 3:
                case 4:
                    this.h = i;
                    break;
                case 5:
                case 6:
                    this.i = i;
                    break;
                case 7:
                case 8:
                    this.j = i;
                    break;
                case 9:
                case 10:
                    this.k = i;
                    break;
                case 11:
                case 12:
                    this.l = i;
                    break;
            }
        } else {
            this.g = i;
            this.h = i;
            this.i = i;
            this.j = i;
            this.k = i;
            this.l = i;
        }
        return this;
    }

    private void a(ConstraintWidget constraintWidget, Object obj, State.Constraint constraint) {
        ConstraintWidget t = t(obj);
        if (t != null) {
            int i = C0009a.f469a[constraint.ordinal()];
            switch (C0009a.f469a[constraint.ordinal()]) {
                case 1:
                    constraintWidget.a(ConstraintAnchor.Type.LEFT).a(t.a(ConstraintAnchor.Type.LEFT), this.g, this.m, false);
                    return;
                case 2:
                    constraintWidget.a(ConstraintAnchor.Type.LEFT).a(t.a(ConstraintAnchor.Type.RIGHT), this.g, this.m, false);
                    return;
                case 3:
                    constraintWidget.a(ConstraintAnchor.Type.RIGHT).a(t.a(ConstraintAnchor.Type.LEFT), this.h, this.n, false);
                    return;
                case 4:
                    constraintWidget.a(ConstraintAnchor.Type.RIGHT).a(t.a(ConstraintAnchor.Type.RIGHT), this.h, this.n, false);
                    return;
                case 5:
                    constraintWidget.a(ConstraintAnchor.Type.LEFT).a(t.a(ConstraintAnchor.Type.LEFT), this.i, this.o, false);
                    return;
                case 6:
                    constraintWidget.a(ConstraintAnchor.Type.LEFT).a(t.a(ConstraintAnchor.Type.RIGHT), this.i, this.o, false);
                    return;
                case 7:
                    constraintWidget.a(ConstraintAnchor.Type.RIGHT).a(t.a(ConstraintAnchor.Type.LEFT), this.j, this.p, false);
                    return;
                case 8:
                    constraintWidget.a(ConstraintAnchor.Type.RIGHT).a(t.a(ConstraintAnchor.Type.RIGHT), this.j, this.p, false);
                    return;
                case 9:
                    constraintWidget.a(ConstraintAnchor.Type.TOP).a(t.a(ConstraintAnchor.Type.TOP), this.k, this.q, false);
                    return;
                case 10:
                    constraintWidget.a(ConstraintAnchor.Type.TOP).a(t.a(ConstraintAnchor.Type.BOTTOM), this.k, this.q, false);
                    return;
                case 11:
                    constraintWidget.a(ConstraintAnchor.Type.BOTTOM).a(t.a(ConstraintAnchor.Type.TOP), this.l, this.r, false);
                    return;
                case 12:
                    constraintWidget.a(ConstraintAnchor.Type.BOTTOM).a(t.a(ConstraintAnchor.Type.BOTTOM), this.l, this.r, false);
                    return;
                case 13:
                    ConstraintAnchor.Type type = ConstraintAnchor.Type.BASELINE;
                    constraintWidget.a(type, t, type, 0, 0);
                    return;
                default:
                    return;
            }
        }
    }

    public a r(Object obj) {
        this.F = State.Constraint.TOP_TO_TOP;
        this.A = obj;
        return this;
    }

    public a c(float f) {
        this.f = f;
        return this;
    }

    public a b(float f) {
        this.e = f;
        return this;
    }

    @Override // androidx.constraintlayout.solver.state.c
    public void a() {
        ConstraintWidget constraintWidget = this.J;
        if (constraintWidget != null) {
            this.G.a(this.f466b, constraintWidget, 0);
            this.H.a(this.f466b, this.J, 1);
            s();
            a(this.J, this.s, State.Constraint.LEFT_TO_LEFT);
            a(this.J, this.t, State.Constraint.LEFT_TO_RIGHT);
            a(this.J, this.u, State.Constraint.RIGHT_TO_LEFT);
            a(this.J, this.v, State.Constraint.RIGHT_TO_RIGHT);
            a(this.J, this.w, State.Constraint.START_TO_START);
            a(this.J, this.x, State.Constraint.START_TO_END);
            a(this.J, this.y, State.Constraint.END_TO_START);
            a(this.J, this.z, State.Constraint.END_TO_END);
            a(this.J, this.A, State.Constraint.TOP_TO_TOP);
            a(this.J, this.B, State.Constraint.TOP_TO_BOTTOM);
            a(this.J, this.C, State.Constraint.BOTTOM_TO_TOP);
            a(this.J, this.D, State.Constraint.BOTTOM_TO_BOTTOM);
            a(this.J, this.E, State.Constraint.BASELINE_TO_BASELINE);
            int i = this.f467c;
            if (i != 0) {
                this.J.p(i);
            }
            int i2 = this.f468d;
            if (i2 != 0) {
                this.J.u(i2);
            }
            this.J.a(this.e);
            this.J.c(this.f);
        }
    }
}
