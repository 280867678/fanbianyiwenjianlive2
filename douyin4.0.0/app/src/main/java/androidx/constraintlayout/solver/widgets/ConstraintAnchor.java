package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.p018a.Grouping;
import androidx.constraintlayout.solver.widgets.p018a.WidgetGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: g */
    private static final boolean f2965g = false;

    /* renamed from: k */
    private static final int f2966k = -1;

    /* renamed from: a */
    public final ConstraintWidget f2967a;

    /* renamed from: b */
    public final Type f2968b;

    /* renamed from: c */
    public ConstraintAnchor f2969c;

    /* renamed from: f */
    SolverVariable f2972f;

    /* renamed from: i */
    private int f2974i;

    /* renamed from: j */
    private boolean f2975j;

    /* renamed from: h */
    private HashSet<ConstraintAnchor> f2973h = null;

    /* renamed from: d */
    public int f2970d = 0;

    /* renamed from: e */
    int f2971e = -1;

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
    public void m41177a(int i, ArrayList<WidgetGroup> arrayList, WidgetGroup oVar) {
        HashSet<ConstraintAnchor> hashSet = this.f2973h;
        if (hashSet != null) {
            Iterator<ConstraintAnchor> it = hashSet.iterator();
            while (it.hasNext()) {
                Grouping.m40967a(it.next().f2967a, i, arrayList, oVar);
            }
        }
    }

    /* renamed from: a */
    public HashSet<ConstraintAnchor> m41179a() {
        return this.f2973h;
    }

    /* renamed from: b */
    public boolean m41168b() {
        HashSet<ConstraintAnchor> hashSet = this.f2973h;
        return hashSet != null && hashSet.size() > 0;
    }

    /* renamed from: c */
    public boolean m41165c() {
        HashSet<ConstraintAnchor> hashSet = this.f2973h;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m41151p().m41154m()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m41178a(int i) {
        this.f2974i = i;
        this.f2975j = true;
    }

    /* renamed from: d */
    public int m41163d() {
        if (!this.f2975j) {
            return 0;
        }
        return this.f2974i;
    }

    /* renamed from: e */
    public void m41162e() {
        this.f2975j = false;
        this.f2974i = 0;
    }

    /* renamed from: f */
    public boolean m41161f() {
        return this.f2975j;
    }

    /* renamed from: a */
    public void m41172a(ConstraintAnchor constraintAnchor, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor2 = this.f2969c;
        if (!(constraintAnchor2 == null || (hashSet = constraintAnchor2.f2973h) == null)) {
            hashSet.remove(this);
        }
        ConstraintAnchor constraintAnchor3 = constraintAnchor.f2969c;
        if (constraintAnchor3 != null) {
            this.f2969c = hashMap.get(constraintAnchor.f2969c.f2967a).mo40804a(constraintAnchor3.m41158i());
        } else {
            this.f2969c = null;
        }
        ConstraintAnchor constraintAnchor4 = this.f2969c;
        if (constraintAnchor4 != null) {
            if (constraintAnchor4.f2973h == null) {
                constraintAnchor4.f2973h = new HashSet<>();
            }
            this.f2969c.f2973h.add(this);
        }
        this.f2970d = constraintAnchor.f2970d;
        this.f2971e = constraintAnchor.f2971e;
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f2967a = constraintWidget;
        this.f2968b = type;
    }

    /* renamed from: g */
    public SolverVariable m41160g() {
        return this.f2972f;
    }

    /* renamed from: a */
    public void m41176a(Cache cVar) {
        SolverVariable solverVariable = this.f2972f;
        if (solverVariable == null) {
            this.f2972f = new SolverVariable(SolverVariable.Type.UNRESTRICTED, (String) null);
        } else {
            solverVariable.m41448d();
        }
    }

    /* renamed from: h */
    public ConstraintWidget m41159h() {
        return this.f2967a;
    }

    /* renamed from: i */
    public Type m41158i() {
        return this.f2968b;
    }

    /* renamed from: j */
    public int m41157j() {
        ConstraintAnchor constraintAnchor;
        if (this.f2967a.m41146E() == 8) {
            return 0;
        }
        if (this.f2971e <= -1 || (constraintAnchor = this.f2969c) == null || constraintAnchor.f2967a.m41146E() != 8) {
            return this.f2970d;
        }
        return this.f2971e;
    }

    /* renamed from: k */
    public ConstraintAnchor m41156k() {
        return this.f2969c;
    }

    /* renamed from: l */
    public void m41155l() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.f2969c;
        if (!(constraintAnchor == null || (hashSet = constraintAnchor.f2973h) == null)) {
            hashSet.remove(this);
            if (this.f2969c.f2973h.size() == 0) {
                this.f2969c.f2973h = null;
            }
        }
        this.f2973h = null;
        this.f2969c = null;
        this.f2970d = 0;
        this.f2971e = -1;
        this.f2975j = false;
        this.f2974i = 0;
    }

    /* renamed from: a */
    public boolean m41173a(ConstraintAnchor constraintAnchor, int i, int i2, boolean z) {
        if (constraintAnchor == null) {
            m41155l();
            return true;
        } else if (!z && !m41175a(constraintAnchor)) {
            return false;
        } else {
            this.f2969c = constraintAnchor;
            ConstraintAnchor constraintAnchor2 = this.f2969c;
            if (constraintAnchor2.f2973h == null) {
                constraintAnchor2.f2973h = new HashSet<>();
            }
            HashSet<ConstraintAnchor> hashSet = this.f2969c.f2973h;
            if (hashSet != null) {
                hashSet.add(this);
            }
            if (i > 0) {
                this.f2970d = i;
            } else {
                this.f2970d = 0;
            }
            this.f2971e = i2;
            return true;
        }
    }

    /* renamed from: a */
    public boolean m41174a(ConstraintAnchor constraintAnchor, int i) {
        return m41173a(constraintAnchor, i, -1, false);
    }

    /* renamed from: m */
    public boolean m41154m() {
        return this.f2969c != null;
    }

    /* renamed from: a */
    public boolean m41175a(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type i = constraintAnchor.m41158i();
        Type type = this.f2968b;
        if (i == type) {
            return type != Type.BASELINE || (constraintAnchor.m41159h().m41126Y() && m41159h().m41126Y());
        }
        switch (this.f2968b) {
            case CENTER:
                return (i == Type.BASELINE || i == Type.CENTER_X || i == Type.CENTER_Y) ? false : true;
            case LEFT:
            case RIGHT:
                boolean z = i == Type.LEFT || i == Type.RIGHT;
                return constraintAnchor.m41159h() instanceof Guideline ? z || i == Type.CENTER_X : z;
            case TOP:
            case BOTTOM:
                boolean z2 = i == Type.TOP || i == Type.BOTTOM;
                return constraintAnchor.m41159h() instanceof Guideline ? z2 || i == Type.CENTER_Y : z2;
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return false;
            default:
                throw new AssertionError(this.f2968b.name());
        }
    }

    /* renamed from: n */
    public boolean m41153n() {
        switch (this.f2968b) {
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
                throw new AssertionError(this.f2968b.name());
        }
    }

    /* renamed from: b */
    public boolean m41166b(ConstraintAnchor constraintAnchor) {
        Type i = constraintAnchor.m41158i();
        if (i == this.f2968b) {
            return true;
        }
        switch (this.f2968b) {
            case CENTER:
                return i != Type.BASELINE;
            case LEFT:
            case RIGHT:
            case CENTER_X:
                return i == Type.LEFT || i == Type.RIGHT || i == Type.CENTER_X;
            case TOP:
            case BOTTOM:
            case BASELINE:
            case CENTER_Y:
                return i == Type.TOP || i == Type.BOTTOM || i == Type.CENTER_Y || i == Type.BASELINE;
            case NONE:
                return false;
            default:
                throw new AssertionError(this.f2968b.name());
        }
    }

    /* renamed from: b */
    public void m41167b(int i) {
        if (m41154m()) {
            this.f2970d = i;
        }
    }

    /* renamed from: c */
    public void m41164c(int i) {
        if (m41154m()) {
            this.f2971e = i;
        }
    }

    /* renamed from: o */
    public boolean m41152o() {
        switch (this.f2968b) {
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
                throw new AssertionError(this.f2968b.name());
        }
    }

    public String toString() {
        return this.f2967a.m41145F() + ":" + this.f2968b.toString();
    }

    /* renamed from: a */
    public boolean m41170a(ConstraintWidget constraintWidget, ConstraintAnchor constraintAnchor) {
        return m41171a(constraintWidget);
    }

    /* renamed from: a */
    public boolean m41171a(ConstraintWidget constraintWidget) {
        if (m41169a(constraintWidget, new HashSet<>())) {
            return false;
        }
        ConstraintWidget A = m41159h().m41150A();
        return A == constraintWidget || constraintWidget.m41150A() == A;
    }

    /* renamed from: a */
    private boolean m41169a(ConstraintWidget constraintWidget, HashSet<ConstraintWidget> hashSet) {
        if (hashSet.contains(constraintWidget)) {
            return false;
        }
        hashSet.add(constraintWidget);
        if (constraintWidget == m41159h()) {
            return true;
        }
        ArrayList<ConstraintAnchor> ab = constraintWidget.m41098ab();
        int size = ab.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = ab.get(i);
            if (constraintAnchor.m41166b(this) && constraintAnchor.m41154m() && m41169a(constraintAnchor.m41156k().m41159h(), hashSet)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final ConstraintAnchor m41151p() {
        switch (this.f2968b) {
            case CENTER:
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return null;
            case LEFT:
                return this.f2967a.f3023V;
            case RIGHT:
                return this.f2967a.f3021T;
            case TOP:
                return this.f2967a.f3024W;
            case BOTTOM:
                return this.f2967a.f3022U;
            default:
                throw new AssertionError(this.f2968b.name());
        }
    }
}
