package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: b */
    public final ConstraintWidget f2311b;

    /* renamed from: c */
    public final Type f2312c;

    /* renamed from: d */
    public ConstraintAnchor f2313d;

    /* renamed from: g */
    public SolverVariable f2316g;

    /* renamed from: a */
    public HashSet<ConstraintAnchor> f2310a = null;

    /* renamed from: e */
    public int f2314e = 0;

    /* renamed from: f */
    public int f2315f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.solver.widgets.ConstraintAnchor$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C02081 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2317a = new int[Type.values().length];

        static {
            try {
                f2317a[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2317a[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2317a[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2317a[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2317a[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2317a[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2317a[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2317a[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2317a[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f2311b = constraintWidget;
        this.f2312c = type;
    }

    /* renamed from: a */
    public void m40833a(Cache cache) {
        SolverVariable solverVariable = this.f2316g;
        if (solverVariable == null) {
            this.f2316g = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.m40870b();
        }
    }

    /* renamed from: b */
    public final ConstraintAnchor m40829b() {
        switch (C02081.f2317a[this.f2312c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f2311b.f2341G;
            case 3:
                return this.f2311b.f2337E;
            case 4:
                return this.f2311b.f2342H;
            case 5:
                return this.f2311b.f2339F;
            default:
                throw new AssertionError(this.f2312c.name());
        }
    }

    /* renamed from: c */
    public ConstraintWidget m40828c() {
        return this.f2311b;
    }

    /* renamed from: d */
    public SolverVariable m40827d() {
        return this.f2316g;
    }

    /* renamed from: e */
    public ConstraintAnchor m40826e() {
        return this.f2313d;
    }

    /* renamed from: f */
    public Type m40825f() {
        return this.f2312c;
    }

    /* renamed from: g */
    public boolean m40824g() {
        HashSet<ConstraintAnchor> hashSet = this.f2310a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m40829b().m40823h()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public boolean m40823h() {
        return this.f2313d != null;
    }

    /* renamed from: i */
    public void m40822i() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.f2313d;
        if (!(constraintAnchor == null || (hashSet = constraintAnchor.f2310a) == null)) {
            hashSet.remove(this);
        }
        this.f2313d = null;
        this.f2314e = 0;
        this.f2315f = -1;
    }

    public String toString() {
        return this.f2311b.m40774h() + ":" + this.f2312c.toString();
    }

    /* renamed from: a */
    public int m40835a() {
        ConstraintAnchor constraintAnchor;
        if (this.f2311b.m40744z() == 8) {
            return 0;
        }
        if (this.f2315f <= -1 || (constraintAnchor = this.f2313d) == null || constraintAnchor.f2311b.m40744z() != 8) {
            return this.f2314e;
        }
        return this.f2315f;
    }

    /* renamed from: a */
    public boolean m40830a(ConstraintAnchor constraintAnchor, int i, int i2, boolean z) {
        if (constraintAnchor == null) {
            m40822i();
            return true;
        } else if (!z && !m40832a(constraintAnchor)) {
            return false;
        } else {
            this.f2313d = constraintAnchor;
            ConstraintAnchor constraintAnchor2 = this.f2313d;
            if (constraintAnchor2.f2310a == null) {
                constraintAnchor2.f2310a = new HashSet<>();
            }
            this.f2313d.f2310a.add(this);
            if (i > 0) {
                this.f2314e = i;
            } else {
                this.f2314e = 0;
            }
            this.f2315f = i2;
            return true;
        }
    }

    /* renamed from: a */
    public boolean m40831a(ConstraintAnchor constraintAnchor, int i) {
        return m40830a(constraintAnchor, i, -1, false);
    }

    /* renamed from: a */
    public boolean m40832a(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type f = constraintAnchor.m40825f();
        Type type = this.f2312c;
        if (f == type) {
            return type != Type.BASELINE || (constraintAnchor.m40828c().m40818D() && m40828c().m40818D());
        }
        switch (C02081.f2317a[type.ordinal()]) {
            case 1:
                return (f == Type.BASELINE || f == Type.CENTER_X || f == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = f == Type.LEFT || f == Type.RIGHT;
                return constraintAnchor.m40828c() instanceof Guideline ? z || f == Type.CENTER_X : z;
            case 4:
            case 5:
                boolean z2 = f == Type.TOP || f == Type.BOTTOM;
                return constraintAnchor.m40828c() instanceof Guideline ? z2 || f == Type.CENTER_Y : z2;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f2312c.name());
        }
    }

    /* renamed from: a */
    public void m40834a(int i) {
        if (m40823h()) {
            this.f2315f = i;
        }
    }
}
