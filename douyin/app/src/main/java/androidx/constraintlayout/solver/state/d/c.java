package androidx.constraintlayout.solver.state.d;

import androidx.constraintlayout.solver.state.State;
import androidx.constraintlayout.solver.state.b;
import androidx.constraintlayout.solver.widgets.h;

/* compiled from: BarrierReference.java */
/* loaded from: classes.dex */
public class c extends b {
    private State.Direction e;
    private int f;
    private androidx.constraintlayout.solver.widgets.a g;

    /* compiled from: BarrierReference.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f474a = new int[State.Direction.values().length];

        static {
            try {
                f474a[State.Direction.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f474a[State.Direction.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f474a[State.Direction.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f474a[State.Direction.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f474a[State.Direction.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f474a[State.Direction.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public c(State state) {
        super(state, State.Helper.BARRIER);
    }

    public void a(State.Direction direction) {
        this.e = direction;
    }

    @Override // androidx.constraintlayout.solver.state.b
    public h b() {
        if (this.g == null) {
            this.g = new androidx.constraintlayout.solver.widgets.a();
        }
        return this.g;
    }

    public void a(Object obj) {
        a(this.f470a.b(obj));
    }

    public void a(int i) {
        this.f = i;
    }

    @Override // androidx.constraintlayout.solver.state.b
    public void a() {
        b();
        int i = 0;
        switch (a.f474a[this.e.ordinal()]) {
            case 3:
            case 4:
                i = 1;
                break;
            case 5:
                i = 2;
                break;
            case 6:
                i = 3;
                break;
        }
        this.g.A(i);
        this.g.B(this.f);
    }
}
