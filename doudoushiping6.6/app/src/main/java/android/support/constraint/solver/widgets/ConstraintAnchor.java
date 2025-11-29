package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0273c;
import android.support.constraint.solver.SolverVariable;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes3.dex */
public class ConstraintAnchor {

    /* renamed from: a */
    public static final int f701a = 0;

    /* renamed from: b */
    public static final int f702b = 1;

    /* renamed from: c */
    public static final int f703c = 2;

    /* renamed from: j */
    private static final boolean f704j = false;

    /* renamed from: l */
    private static final int f705l = -1;

    /* renamed from: d */
    final ConstraintWidget f706d;

    /* renamed from: e */
    final Type f707e;

    /* renamed from: f */
    ConstraintAnchor f708f;

    /* renamed from: i */
    SolverVariable f711i;

    /* renamed from: k */
    private C0295j f712k = new C0295j(this);

    /* renamed from: g */
    public int f709g = 0;

    /* renamed from: h */
    int f710h = -1;

    /* renamed from: m */
    private Strength f713m = Strength.NONE;

    /* renamed from: n */
    private ConnectionType f714n = ConnectionType.RELAXED;

    /* renamed from: o */
    private int f715o = 0;

    /* loaded from: classes3.dex */
    public enum ConnectionType {
        RELAXED,
        STRICT
    }

    /* loaded from: classes3.dex */
    public enum Strength {
        NONE,
        STRONG,
        WEAK
    }

    /* loaded from: classes3.dex */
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

    /* renamed from: a */
    public C0295j m71971a() {
        return this.f712k;
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f706d = constraintWidget;
        this.f707e = type;
    }

    /* renamed from: b */
    public SolverVariable m71958b() {
        return this.f711i;
    }

    /* renamed from: a */
    public void m71969a(C0273c cVar) {
        SolverVariable solverVariable = this.f711i;
        if (solverVariable == null) {
            this.f711i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, (String) null);
        } else {
            solverVariable.m72081d();
        }
    }

    /* renamed from: c */
    public ConstraintWidget m71955c() {
        return this.f706d;
    }

    /* renamed from: d */
    public Type m71952d() {
        return this.f707e;
    }

    /* renamed from: e */
    public int m71951e() {
        ConstraintAnchor constraintAnchor;
        if (this.f706d.m71935E() == 8) {
            return 0;
        }
        if (this.f710h <= -1 || (constraintAnchor = this.f708f) == null || constraintAnchor.f706d.m71935E() != 8) {
            return this.f709g;
        }
        return this.f710h;
    }

    /* renamed from: f */
    public Strength m71950f() {
        return this.f713m;
    }

    /* renamed from: g */
    public ConstraintAnchor m71949g() {
        return this.f708f;
    }

    /* renamed from: h */
    public ConnectionType m71948h() {
        return this.f714n;
    }

    /* renamed from: a */
    public void m71968a(ConnectionType connectionType) {
        this.f714n = connectionType;
    }

    /* renamed from: i */
    public int m71947i() {
        return this.f715o;
    }

    /* renamed from: a */
    public void m71970a(int i) {
        this.f715o = i;
    }

    /* renamed from: j */
    public void m71946j() {
        this.f708f = null;
        this.f709g = 0;
        this.f710h = -1;
        this.f713m = Strength.STRONG;
        this.f715o = 0;
        this.f714n = ConnectionType.RELAXED;
        this.f712k.mo71701b();
    }

    /* renamed from: a */
    public boolean m71962a(ConstraintAnchor constraintAnchor, int i, Strength strength, int i2) {
        return m71963a(constraintAnchor, i, -1, strength, i2, false);
    }

    /* renamed from: a */
    public boolean m71963a(ConstraintAnchor constraintAnchor, int i, int i2, Strength strength, int i3, boolean z) {
        if (constraintAnchor == null) {
            this.f708f = null;
            this.f709g = 0;
            this.f710h = -1;
            this.f713m = Strength.NONE;
            this.f715o = 2;
            return true;
        } else if (!z && !m71966a(constraintAnchor)) {
            return false;
        } else {
            this.f708f = constraintAnchor;
            if (i > 0) {
                this.f709g = i;
            } else {
                this.f709g = 0;
            }
            this.f710h = i2;
            this.f713m = strength;
            this.f715o = i3;
            return true;
        }
    }

    /* renamed from: a */
    public boolean m71964a(ConstraintAnchor constraintAnchor, int i, int i2) {
        return m71963a(constraintAnchor, i, -1, Strength.STRONG, i2, false);
    }

    /* renamed from: a */
    public boolean m71965a(ConstraintAnchor constraintAnchor, int i) {
        return m71963a(constraintAnchor, i, -1, Strength.STRONG, 0, false);
    }

    /* renamed from: k */
    public boolean m71945k() {
        return this.f708f != null;
    }

    /* renamed from: a */
    public boolean m71966a(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type d = constraintAnchor.m71952d();
        Type type = this.f707e;
        if (d == type) {
            return type != Type.BASELINE || (constraintAnchor.m71955c().m71884ai() && m71955c().m71884ai());
        }
        switch (this.f707e) {
            case CENTER:
                return (d == Type.BASELINE || d == Type.CENTER_X || d == Type.CENTER_Y) ? false : true;
            case LEFT:
            case RIGHT:
                boolean z = d == Type.LEFT || d == Type.RIGHT;
                return constraintAnchor.m71955c() instanceof C0290f ? z || d == Type.CENTER_X : z;
            case TOP:
            case BOTTOM:
                boolean z2 = d == Type.TOP || d == Type.BOTTOM;
                return constraintAnchor.m71955c() instanceof C0290f ? z2 || d == Type.CENTER_Y : z2;
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return false;
            default:
                throw new AssertionError(this.f707e.name());
        }
    }

    /* renamed from: l */
    public boolean m71944l() {
        switch (this.f707e) {
            case CENTER:
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return false;
            case LEFT:
            case RIGHT:
            case TOP:
            case BOTTOM:
                return true;
            default:
                throw new AssertionError(this.f707e.name());
        }
    }

    /* renamed from: b */
    public boolean m71956b(ConstraintAnchor constraintAnchor) {
        Type d = constraintAnchor.m71952d();
        if (d == this.f707e) {
            return true;
        }
        switch (this.f707e) {
            case CENTER:
                return d != Type.BASELINE;
            case LEFT:
            case RIGHT:
            case CENTER_X:
                return d == Type.LEFT || d == Type.RIGHT || d == Type.CENTER_X;
            case TOP:
            case BOTTOM:
            case BASELINE:
            case CENTER_Y:
                return d == Type.TOP || d == Type.BOTTOM || d == Type.CENTER_Y || d == Type.BASELINE;
            case NONE:
                return false;
            default:
                throw new AssertionError(this.f707e.name());
        }
    }

    /* renamed from: a */
    public void m71967a(Strength strength) {
        if (m71945k()) {
            this.f713m = strength;
        }
    }

    /* renamed from: b */
    public void m71957b(int i) {
        if (m71945k()) {
            this.f709g = i;
        }
    }

    /* renamed from: c */
    public void m71954c(int i) {
        if (m71945k()) {
            this.f710h = i;
        }
    }

    /* renamed from: m */
    public boolean m71943m() {
        switch (this.f707e) {
            case CENTER:
            case LEFT:
            case RIGHT:
            case CENTER_X:
                return false;
            case TOP:
            case BOTTOM:
            case BASELINE:
            case CENTER_Y:
            case NONE:
                return true;
            default:
                throw new AssertionError(this.f707e.name());
        }
    }

    public String toString() {
        return this.f706d.m71934F() + C16737c.f52579I + this.f707e.toString();
    }

    /* renamed from: n */
    public int m71942n() {
        switch (this.f707e) {
            case CENTER:
                return 3;
            case LEFT:
            case RIGHT:
                return 1;
            case TOP:
            case BOTTOM:
                return 0;
            case BASELINE:
                return 2;
            case CENTER_X:
                return 0;
            case CENTER_Y:
                return 1;
            case NONE:
                return 0;
            default:
                throw new AssertionError(this.f707e.name());
        }
    }

    /* renamed from: o */
    public int m71941o() {
        switch (this.f707e) {
            case CENTER:
            case LEFT:
            case RIGHT:
            case TOP:
            case BOTTOM:
                return 2;
            case BASELINE:
                return 1;
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return 0;
            default:
                throw new AssertionError(this.f707e.name());
        }
    }

    /* renamed from: c */
    public boolean m71953c(ConstraintAnchor constraintAnchor) {
        if (this.f707e == Type.CENTER) {
            return false;
        }
        if (this.f707e == constraintAnchor.m71952d()) {
            return true;
        }
        switch (this.f707e) {
            case CENTER:
            case BASELINE:
            case NONE:
                return false;
            case LEFT:
                int i = C02811.f716a[constraintAnchor.m71952d().ordinal()];
                return i == 3 || i == 7;
            case RIGHT:
                int i2 = C02811.f716a[constraintAnchor.m71952d().ordinal()];
                return i2 == 2 || i2 == 7;
            case TOP:
                int i3 = C02811.f716a[constraintAnchor.m71952d().ordinal()];
                return i3 == 5 || i3 == 8;
            case BOTTOM:
                int i4 = C02811.f716a[constraintAnchor.m71952d().ordinal()];
                return i4 == 4 || i4 == 8;
            case CENTER_X:
                int i5 = C02811.f716a[constraintAnchor.m71952d().ordinal()];
                return i5 == 2 || i5 == 3;
            case CENTER_Y:
                int i6 = C02811.f716a[constraintAnchor.m71952d().ordinal()];
                return i6 == 4 || i6 == 5;
            default:
                throw new AssertionError(this.f707e.name());
        }
    }

    /* renamed from: a */
    public boolean m71960a(ConstraintWidget constraintWidget, ConstraintAnchor constraintAnchor) {
        return m71961a(constraintWidget);
    }

    /* renamed from: a */
    public boolean m71961a(ConstraintWidget constraintWidget) {
        if (m71959a(constraintWidget, new HashSet<>())) {
            return false;
        }
        ConstraintWidget B = m71955c().m71938B();
        return B == constraintWidget || constraintWidget.m71938B() == B;
    }

    /* renamed from: a */
    private boolean m71959a(ConstraintWidget constraintWidget, HashSet<ConstraintWidget> hashSet) {
        if (hashSet.contains(constraintWidget)) {
            return false;
        }
        hashSet.add(constraintWidget);
        if (constraintWidget == m71955c()) {
            return true;
        }
        ArrayList<ConstraintAnchor> al = constraintWidget.mo71749al();
        int size = al.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = al.get(i);
            if (constraintAnchor.m71956b(this) && constraintAnchor.m71945k() && m71959a(constraintAnchor.m71949g().m71955c(), hashSet)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final ConstraintAnchor m71940p() {
        switch (this.f707e) {
            case CENTER:
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return null;
            case LEFT:
                return this.f706d.f761N;
            case RIGHT:
                return this.f706d.f759L;
            case TOP:
                return this.f706d.f762O;
            case BOTTOM:
                return this.f706d.f760M;
            default:
                throw new AssertionError(this.f707e.name());
        }
    }
}
