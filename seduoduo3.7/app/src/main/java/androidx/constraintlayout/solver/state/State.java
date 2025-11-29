package androidx.constraintlayout.solver.state;

import java.util.HashMap;

/* loaded from: classes.dex */
public class State {

    /* renamed from: a */
    public static final Integer f2241a = 0;

    /* renamed from: b */
    public HashMap<Object, Reference> f2242b = new HashMap<>();

    /* renamed from: c */
    public HashMap<Object, HelperReference> f2243c = new HashMap<>();

    /* renamed from: d */
    public final ConstraintReference f2244d = new ConstraintReference(this);

    /* renamed from: e */
    public int f2245e = 0;

    /* renamed from: androidx.constraintlayout.solver.state.State$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C02041 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2246a = new int[Helper.values().length];

        static {
            try {
                f2246a[Helper.HORIZONTAL_CHAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2246a[Helper.VERTICAL_CHAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2246a[Helper.ALIGN_HORIZONTALLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2246a[Helper.ALIGN_VERTICALLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2246a[Helper.BARRIER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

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

    public State() {
        this.f2242b.put(f2241a, this.f2244d);
    }
}
