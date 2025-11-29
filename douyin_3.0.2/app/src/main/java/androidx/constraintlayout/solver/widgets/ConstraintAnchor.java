package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: a */
    public static final int f2015a = 0;

    /* renamed from: b */
    public static final int f2016b = 1;

    /* renamed from: c */
    public static final int f2017c = 2;

    /* renamed from: j */
    private static final boolean f2018j = false;

    /* renamed from: l */
    private static final int f2019l = -1;

    /* renamed from: d */
    final ConstraintWidget f2020d;

    /* renamed from: e */
    final Type f2021e;

    /* renamed from: f */
    ConstraintAnchor f2022f;

    /* renamed from: i */
    SolverVariable f2025i;

    /* renamed from: k */
    private ResolutionAnchor f2026k = new ResolutionAnchor(this);

    /* renamed from: g */
    public int f2023g = 0;

    /* renamed from: h */
    int f2024h = -1;

    /* renamed from: m */
    private Strength f2027m = Strength.NONE;

    /* renamed from: n */
    private ConnectionType f2028n = ConnectionType.RELAXED;

    /* renamed from: o */
    private int f2029o = 0;

    /* loaded from: classes.dex */
    public enum ConnectionType {
        RELAXED,
        STRICT
    }

    /* loaded from: classes.dex */
    public enum Strength {
        NONE,
        STRONG,
        WEAK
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

    /* renamed from: a */
    public ResolutionAnchor m37045a() {
        return this.f2026k;
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f2020d = constraintWidget;
        this.f2021e = type;
    }

    /* renamed from: b */
    public SolverVariable m37032b() {
        return this.f2025i;
    }

    /* renamed from: a */
    public void m37043a(Cache cVar) {
        SolverVariable solverVariable = this.f2025i;
        if (solverVariable == null) {
            this.f2025i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, (String) null);
        } else {
            solverVariable.m37155d();
        }
    }

    /* renamed from: c */
    public ConstraintWidget m37029c() {
        return this.f2020d;
    }

    /* renamed from: d */
    public Type m37026d() {
        return this.f2021e;
    }

    /* renamed from: e */
    public int m37025e() {
        ConstraintAnchor constraintAnchor;
        if (this.f2020d.m37005E() == 8) {
            return 0;
        }
        if (this.f2024h <= -1 || (constraintAnchor = this.f2022f) == null || constraintAnchor.f2020d.m37005E() != 8) {
            return this.f2023g;
        }
        return this.f2024h;
    }

    /* renamed from: f */
    public Strength m37024f() {
        return this.f2027m;
    }

    /* renamed from: g */
    public ConstraintAnchor m37023g() {
        return this.f2022f;
    }

    /* renamed from: h */
    public ConnectionType m37022h() {
        return this.f2028n;
    }

    /* renamed from: a */
    public void m37042a(ConnectionType connectionType) {
        this.f2028n = connectionType;
    }

    /* renamed from: i */
    public int m37021i() {
        return this.f2029o;
    }

    /* renamed from: a */
    public void m37044a(int i) {
        this.f2029o = i;
    }

    /* renamed from: j */
    public void m37020j() {
        this.f2022f = null;
        this.f2023g = 0;
        this.f2024h = -1;
        this.f2027m = Strength.STRONG;
        this.f2029o = 0;
        this.f2028n = ConnectionType.RELAXED;
        this.f2026k.mo36745b();
    }

    /* renamed from: a */
    public boolean m37036a(ConstraintAnchor constraintAnchor, int i, Strength strength, int i2) {
        return m37037a(constraintAnchor, i, -1, strength, i2, false);
    }

    /* renamed from: a */
    public boolean m37037a(ConstraintAnchor constraintAnchor, int i, int i2, Strength strength, int i3, boolean z) {
        if (constraintAnchor == null) {
            this.f2022f = null;
            this.f2023g = 0;
            this.f2024h = -1;
            this.f2027m = Strength.NONE;
            this.f2029o = 2;
            return true;
        } else if (!z && !m37040a(constraintAnchor)) {
            return false;
        } else {
            this.f2022f = constraintAnchor;
            if (i > 0) {
                this.f2023g = i;
            } else {
                this.f2023g = 0;
            }
            this.f2024h = i2;
            this.f2027m = strength;
            this.f2029o = i3;
            return true;
        }
    }

    /* renamed from: a */
    public boolean m37038a(ConstraintAnchor constraintAnchor, int i, int i2) {
        return m37037a(constraintAnchor, i, -1, Strength.STRONG, i2, false);
    }

    /* renamed from: a */
    public boolean m37039a(ConstraintAnchor constraintAnchor, int i) {
        return m37037a(constraintAnchor, i, -1, Strength.STRONG, 0, false);
    }

    /* renamed from: k */
    public boolean m37019k() {
        return this.f2022f != null;
    }

    /* renamed from: a */
    public boolean m37040a(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type d = constraintAnchor.m37026d();
        Type type = this.f2021e;
        if (d == type) {
            return type != Type.BASELINE || (constraintAnchor.m37029c().m36952ai() && m37029c().m36952ai());
        }
        switch (this.f2021e) {
            case CENTER:
                return (d == Type.BASELINE || d == Type.CENTER_X || d == Type.CENTER_Y) ? false : true;
            case LEFT:
            case RIGHT:
                boolean z = d == Type.LEFT || d == Type.RIGHT;
                return constraintAnchor.m37029c() instanceof Guideline ? z || d == Type.CENTER_X : z;
            case TOP:
            case BOTTOM:
                boolean z2 = d == Type.TOP || d == Type.BOTTOM;
                return constraintAnchor.m37029c() instanceof Guideline ? z2 || d == Type.CENTER_Y : z2;
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return false;
            default:
                throw new AssertionError(this.f2021e.name());
        }
    }

    /* renamed from: l */
    public boolean m37018l() {
        switch (this.f2021e) {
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
                throw new AssertionError(this.f2021e.name());
        }
    }

    /* renamed from: b */
    public boolean m37030b(ConstraintAnchor constraintAnchor) {
        Type d = constraintAnchor.m37026d();
        if (d == this.f2021e) {
            return true;
        }
        switch (this.f2021e) {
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
                throw new AssertionError(this.f2021e.name());
        }
    }

    /* renamed from: a */
    public void m37041a(Strength strength) {
        if (m37019k()) {
            this.f2027m = strength;
        }
    }

    /* renamed from: b */
    public void m37031b(int i) {
        if (m37019k()) {
            this.f2023g = i;
        }
    }

    /* renamed from: c */
    public void m37028c(int i) {
        if (m37019k()) {
            this.f2024h = i;
        }
    }

    /* renamed from: m */
    public boolean m37017m() {
        switch (this.f2021e) {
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
                throw new AssertionError(this.f2021e.name());
        }
    }

    public String toString() {
        return this.f2020d.m37004F() + ":" + this.f2021e.toString();
    }

    /* renamed from: n */
    public int m37016n() {
        switch (this.f2021e) {
            case CENTER:
                return 3;
            case LEFT:
                return 1;
            case RIGHT:
                return 1;
            case TOP:
                return 0;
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
                throw new AssertionError(this.f2021e.name());
        }
    }

    /* renamed from: o */
    public int m37015o() {
        switch (this.f2021e) {
            case CENTER:
                return 2;
            case LEFT:
                return 2;
            case RIGHT:
                return 2;
            case TOP:
                return 2;
            case BOTTOM:
                return 2;
            case BASELINE:
                return 1;
            case CENTER_X:
                return 0;
            case CENTER_Y:
                return 0;
            case NONE:
                return 0;
            default:
                throw new AssertionError(this.f2021e.name());
        }
    }

    /* renamed from: c */
    public boolean m37027c(ConstraintAnchor constraintAnchor) {
        if (this.f2021e == Type.CENTER) {
            return false;
        }
        if (this.f2021e == constraintAnchor.m37026d()) {
            return true;
        }
        switch (this.f2021e) {
            case CENTER:
            case BASELINE:
            case NONE:
                return false;
            case LEFT:
                int i = C03051.f2030a[constraintAnchor.m37026d().ordinal()];
                return i == 3 || i == 7;
            case RIGHT:
                int i2 = C03051.f2030a[constraintAnchor.m37026d().ordinal()];
                return i2 == 2 || i2 == 7;
            case TOP:
                int i3 = C03051.f2030a[constraintAnchor.m37026d().ordinal()];
                return i3 == 5 || i3 == 8;
            case BOTTOM:
                int i4 = C03051.f2030a[constraintAnchor.m37026d().ordinal()];
                return i4 == 4 || i4 == 8;
            case CENTER_X:
                switch (constraintAnchor.m37026d()) {
                    case LEFT:
                        return true;
                    case RIGHT:
                        return true;
                    default:
                        return false;
                }
            case CENTER_Y:
                switch (constraintAnchor.m37026d()) {
                    case TOP:
                        return true;
                    case BOTTOM:
                        return true;
                    default:
                        return false;
                }
            default:
                throw new AssertionError(this.f2021e.name());
        }
    }

    /* renamed from: a */
    public boolean m37034a(ConstraintWidget constraintWidget, ConstraintAnchor constraintAnchor) {
        return m37035a(constraintWidget);
    }

    /* renamed from: a */
    public boolean m37035a(ConstraintWidget constraintWidget) {
        if (m37033a(constraintWidget, new HashSet<>())) {
            return false;
        }
        ConstraintWidget B = m37029c().m37011B();
        return B == constraintWidget || constraintWidget.m37011B() == B;
    }

    /* renamed from: a */
    private boolean m37033a(ConstraintWidget constraintWidget, HashSet<ConstraintWidget> hashSet) {
        if (hashSet.contains(constraintWidget)) {
            return false;
        }
        hashSet.add(constraintWidget);
        if (constraintWidget == m37029c()) {
            return true;
        }
        ArrayList<ConstraintAnchor> al = constraintWidget.mo36794al();
        int size = al.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = al.get(i);
            if (constraintAnchor.m37030b(this) && constraintAnchor.m37019k() && m37033a(constraintAnchor.m37023g().m37029c(), hashSet)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final ConstraintAnchor m37014p() {
        switch (this.f2021e) {
            case CENTER:
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return null;
            case LEFT:
                return this.f2020d.f2076O;
            case RIGHT:
                return this.f2020d.f2074M;
            case TOP:
                return this.f2020d.f2077P;
            case BOTTOM:
                return this.f2020d.f2075N;
            default:
                throw new AssertionError(this.f2021e.name());
        }
    }
}
