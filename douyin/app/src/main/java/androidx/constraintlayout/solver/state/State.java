package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.d.b;
import androidx.constraintlayout.solver.state.d.c;
import androidx.constraintlayout.solver.state.d.e;
import androidx.constraintlayout.solver.state.d.f;
import androidx.constraintlayout.solver.state.d.g;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.d;
import androidx.constraintlayout.solver.widgets.h;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class State {
    static final int e = -1;
    static final int f = 0;
    static final int g = 1;
    static final int h = 2;
    public static final Integer i = 0;

    /* renamed from: a  reason: collision with root package name */
    protected HashMap<Object, c> f460a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    protected HashMap<Object, b> f461b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    public final androidx.constraintlayout.solver.state.a f462c = new androidx.constraintlayout.solver.state.a(this);

    /* renamed from: d  reason: collision with root package name */
    private int f463d = 0;

    /* loaded from: classes.dex */
    public enum Chain {
        SPREAD,
        SPREAD_INSIDE,
        PACKED
    }

    /* loaded from: classes.dex */
    public enum Constraint {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BASELINE_TO_BASELINE,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY
    }

    /* loaded from: classes.dex */
    public enum Direction {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    /* loaded from: classes.dex */
    public enum Helper {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        FLOW
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f464a = new int[Helper.values().length];

        static {
            try {
                f464a[Helper.HORIZONTAL_CHAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f464a[Helper.VERTICAL_CHAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f464a[Helper.ALIGN_HORIZONTALLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f464a[Helper.ALIGN_VERTICALLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f464a[Helper.BARRIER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public State() {
        this.f460a.put(i, this.f462c);
    }

    public State a(Dimension dimension) {
        return b(dimension);
    }

    public void b() {
        this.f461b.clear();
    }

    public androidx.constraintlayout.solver.state.a c(Object obj) {
        return new androidx.constraintlayout.solver.state.a(this);
    }

    public State d(Dimension dimension) {
        return c(dimension);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c e(Object obj) {
        return this.f460a.get(obj);
    }

    public e f(Object obj) {
        return a(obj, 1);
    }

    public androidx.constraintlayout.solver.state.a a(Object obj) {
        c cVar = this.f460a.get(obj);
        if (cVar == null) {
            cVar = c(obj);
            this.f460a.put(obj, cVar);
            cVar.a(obj);
        }
        if (cVar instanceof androidx.constraintlayout.solver.state.a) {
            return (androidx.constraintlayout.solver.state.a) cVar;
        }
        return null;
    }

    public int b(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).intValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public State c(Dimension dimension) {
        this.f462c.c(dimension);
        return this;
    }

    public e d(Object obj) {
        return a(obj, 0);
    }

    private String c() {
        StringBuilder sb = new StringBuilder();
        sb.append("__HELPER_KEY_");
        int i2 = this.f463d;
        this.f463d = i2 + 1;
        sb.append(i2);
        sb.append("__");
        return sb.toString();
    }

    public g d(Object... objArr) {
        g gVar = (g) a((Object) null, Helper.VERTICAL_CHAIN);
        gVar.a(objArr);
        return gVar;
    }

    public f c(Object... objArr) {
        f fVar = (f) a((Object) null, Helper.HORIZONTAL_CHAIN);
        fVar.a(objArr);
        return fVar;
    }

    public State b(Dimension dimension) {
        this.f462c.b(dimension);
        return this;
    }

    public b b(Object... objArr) {
        b bVar = (b) a((Object) null, Helper.ALIGN_VERTICALLY);
        bVar.a(objArr);
        return bVar;
    }

    public b a(Object obj, Helper helper) {
        if (obj == null) {
            obj = c();
        }
        b bVar = this.f461b.get(obj);
        if (bVar == null) {
            int i2 = a.f464a[helper.ordinal()];
            if (i2 == 1) {
                bVar = new f(this);
            } else if (i2 == 2) {
                bVar = new g(this);
            } else if (i2 == 3) {
                bVar = new androidx.constraintlayout.solver.state.d.a(this);
            } else if (i2 == 4) {
                bVar = new b(this);
            } else if (i2 != 5) {
                bVar = new b(this, helper);
                this.f461b.put(obj, bVar);
            } else {
                bVar = new c(this);
            }
            this.f461b.put(obj, bVar);
        }
        return bVar;
    }

    public e a(Object obj, int i2) {
        c cVar = this.f460a.get(obj);
        e eVar = cVar;
        if (cVar == null) {
            e eVar2 = new e(this);
            eVar2.a(i2);
            eVar2.a(obj);
            this.f460a.put(obj, eVar2);
            eVar = eVar2;
        }
        return (e) eVar;
    }

    public c a(Object obj, Direction direction) {
        c cVar = (c) a(obj, Helper.BARRIER);
        cVar.a(direction);
        return cVar;
    }

    public androidx.constraintlayout.solver.state.d.a a(Object... objArr) {
        androidx.constraintlayout.solver.state.d.a aVar = (androidx.constraintlayout.solver.state.d.a) a((Object) null, Helper.ALIGN_HORIZONTALLY);
        aVar.a(objArr);
        return aVar;
    }

    public void a() {
        for (Object obj : this.f460a.keySet()) {
            a(obj).n(obj);
        }
    }

    public void a(Object obj, Object obj2) {
        a(obj).n(obj2);
    }

    public void a(d dVar) {
        dVar.o0();
        this.f462c.m().a(this, dVar, 0);
        this.f462c.j().a(this, dVar, 1);
        for (Object obj : this.f461b.keySet()) {
            h b2 = this.f461b.get(obj).b();
            if (b2 != null) {
                c cVar = this.f460a.get(obj);
                if (cVar == null) {
                    cVar = a(obj);
                }
                cVar.a((ConstraintWidget) b2);
            }
        }
        for (Object obj2 : this.f460a.keySet()) {
            c cVar2 = this.f460a.get(obj2);
            if (cVar2 != this.f462c) {
                ConstraintWidget b3 = cVar2.b();
                b3.b((ConstraintWidget) null);
                if (cVar2 instanceof e) {
                    cVar2.a();
                }
                dVar.a(b3);
            } else {
                cVar2.a((ConstraintWidget) dVar);
            }
        }
        for (Object obj3 : this.f461b.keySet()) {
            b bVar = this.f461b.get(obj3);
            if (bVar.b() != null) {
                Iterator<Object> it = bVar.f472c.iterator();
                while (it.hasNext()) {
                    bVar.b().a(this.f460a.get(it.next()).b());
                }
                bVar.a();
            }
        }
        for (Object obj4 : this.f460a.keySet()) {
            this.f460a.get(obj4).a();
        }
    }
}
