package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.c;
import androidx.constraintlayout.solver.widgets.m.i;
import androidx.constraintlayout.solver.widgets.m.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintAnchor {
    private static final boolean j = false;
    private static final int k = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f482b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f483c;

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintWidget f484d;
    public final Type e;
    public ConstraintAnchor f;
    SolverVariable i;

    /* renamed from: a  reason: collision with root package name */
    private HashSet<ConstraintAnchor> f481a = null;
    public int g = 0;
    int h = -1;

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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f485a = new int[Type.values().length];

        static {
            try {
                f485a[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f485a[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f485a[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f485a[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f485a[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f485a[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f485a[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f485a[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f485a[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f484d = constraintWidget;
        this.e = type;
    }

    public void a(int i, ArrayList<o> arrayList, o oVar) {
        HashSet<ConstraintAnchor> hashSet = this.f481a;
        if (hashSet != null) {
            Iterator<ConstraintAnchor> it = hashSet.iterator();
            while (it.hasNext()) {
                i.a(it.next().f484d, i, arrayList, oVar);
            }
        }
    }

    public int b() {
        if (!this.f483c) {
            return 0;
        }
        return this.f482b;
    }

    public int c() {
        ConstraintAnchor constraintAnchor;
        if (this.f484d.O() == 8) {
            return 0;
        }
        if (this.h <= -1 || (constraintAnchor = this.f) == null || constraintAnchor.f484d.O() != 8) {
            return this.g;
        }
        return this.h;
    }

    public final ConstraintAnchor d() {
        switch (a.f485a[this.e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f484d.L;
            case 3:
                return this.f484d.J;
            case 4:
                return this.f484d.M;
            case 5:
                return this.f484d.K;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public ConstraintWidget e() {
        return this.f484d;
    }

    public SolverVariable f() {
        return this.i;
    }

    public ConstraintAnchor g() {
        return this.f;
    }

    public Type h() {
        return this.e;
    }

    public boolean i() {
        HashSet<ConstraintAnchor> hashSet = this.f481a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().d().l()) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        HashSet<ConstraintAnchor> hashSet = this.f481a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean k() {
        return this.f483c;
    }

    public boolean l() {
        return this.f != null;
    }

    public boolean m() {
        switch (a.f485a[this.e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public boolean n() {
        switch (a.f485a[this.e.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 7:
                return false;
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
                return true;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public void o() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor = this.f;
        if (!(constraintAnchor == null || (hashSet = constraintAnchor.f481a) == null)) {
            hashSet.remove(this);
            if (this.f.f481a.size() == 0) {
                this.f.f481a = null;
            }
        }
        this.f481a = null;
        this.f = null;
        this.g = 0;
        this.h = -1;
        this.f483c = false;
        this.f482b = 0;
    }

    public void p() {
        this.f483c = false;
        this.f482b = 0;
    }

    public String toString() {
        return this.f484d.k() + ":" + this.e.toString();
    }

    public boolean b(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type h = constraintAnchor.h();
        Type type = this.e;
        if (h == type) {
            return type != Type.BASELINE || (constraintAnchor.e().S() && e().S());
        }
        switch (a.f485a[type.ordinal()]) {
            case 1:
                return (h == Type.BASELINE || h == Type.CENTER_X || h == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = h == Type.LEFT || h == Type.RIGHT;
                return constraintAnchor.e() instanceof f ? z || h == Type.CENTER_X : z;
            case 4:
            case 5:
                boolean z2 = h == Type.TOP || h == Type.BOTTOM;
                return constraintAnchor.e() instanceof f ? z2 || h == Type.CENTER_Y : z2;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public HashSet<ConstraintAnchor> a() {
        return this.f481a;
    }

    public void a(int i) {
        this.f482b = i;
        this.f483c = true;
    }

    public void c(int i) {
        if (l()) {
            this.g = i;
        }
    }

    public void a(ConstraintAnchor constraintAnchor, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor constraintAnchor2 = this.f;
        if (!(constraintAnchor2 == null || (hashSet = constraintAnchor2.f481a) == null)) {
            hashSet.remove(this);
        }
        ConstraintAnchor constraintAnchor3 = constraintAnchor.f;
        if (constraintAnchor3 != null) {
            this.f = hashMap.get(constraintAnchor.f.f484d).a(constraintAnchor3.h());
        } else {
            this.f = null;
        }
        ConstraintAnchor constraintAnchor4 = this.f;
        if (constraintAnchor4 != null) {
            if (constraintAnchor4.f481a == null) {
                constraintAnchor4.f481a = new HashSet<>();
            }
            this.f.f481a.add(this);
        }
        this.g = constraintAnchor.g;
        this.h = constraintAnchor.h;
    }

    public void b(int i) {
        if (l()) {
            this.h = i;
        }
    }

    public void a(c cVar) {
        SolverVariable solverVariable = this.i;
        if (solverVariable == null) {
            this.i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, (String) null);
        } else {
            solverVariable.c();
        }
    }

    public boolean a(ConstraintAnchor constraintAnchor, int i, int i2, boolean z) {
        if (constraintAnchor == null) {
            o();
            return true;
        } else if (!z && !b(constraintAnchor)) {
            return false;
        } else {
            this.f = constraintAnchor;
            ConstraintAnchor constraintAnchor2 = this.f;
            if (constraintAnchor2.f481a == null) {
                constraintAnchor2.f481a = new HashSet<>();
            }
            HashSet<ConstraintAnchor> hashSet = this.f.f481a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            if (i > 0) {
                this.g = i;
            } else {
                this.g = 0;
            }
            this.h = i2;
            return true;
        }
    }

    public boolean a(ConstraintAnchor constraintAnchor, int i) {
        return a(constraintAnchor, i, -1, false);
    }

    public boolean a(ConstraintAnchor constraintAnchor) {
        Type h = constraintAnchor.h();
        Type type = this.e;
        if (h == type) {
            return true;
        }
        switch (a.f485a[type.ordinal()]) {
            case 1:
                return h != Type.BASELINE;
            case 2:
            case 3:
            case 7:
                return h == Type.LEFT || h == Type.RIGHT || h == Type.CENTER_X;
            case 4:
            case 5:
            case 6:
            case 8:
                return h == Type.TOP || h == Type.BOTTOM || h == Type.CENTER_Y || h == Type.BASELINE;
            case 9:
                return false;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public boolean a(ConstraintWidget constraintWidget, ConstraintAnchor constraintAnchor) {
        return a(constraintWidget);
    }

    public boolean a(ConstraintWidget constraintWidget) {
        if (a(constraintWidget, new HashSet<>())) {
            return false;
        }
        ConstraintWidget D = e().D();
        return D == constraintWidget || constraintWidget.D() == D;
    }

    private boolean a(ConstraintWidget constraintWidget, HashSet<ConstraintWidget> hashSet) {
        if (hashSet.contains(constraintWidget)) {
            return false;
        }
        hashSet.add(constraintWidget);
        if (constraintWidget == e()) {
            return true;
        }
        ArrayList<ConstraintAnchor> f = constraintWidget.f();
        int size = f.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = f.get(i);
            if (constraintAnchor.a(this) && constraintAnchor.l() && a(constraintAnchor.g().e(), hashSet)) {
                return true;
            }
        }
        return false;
    }
}
