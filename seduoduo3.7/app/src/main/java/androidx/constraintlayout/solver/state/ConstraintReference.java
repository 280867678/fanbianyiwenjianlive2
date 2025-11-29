package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.State;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class ConstraintReference implements Reference {

    /* renamed from: a */
    public final State f2195a;

    /* renamed from: b */
    public int f2196b = 0;

    /* renamed from: c */
    public int f2197c = 0;

    /* renamed from: d */
    public float f2198d = 0.5f;

    /* renamed from: e */
    public float f2199e = 0.5f;

    /* renamed from: f */
    public int f2200f = 0;

    /* renamed from: g */
    public int f2201g = 0;

    /* renamed from: h */
    public int f2202h = 0;

    /* renamed from: i */
    public int f2203i = 0;

    /* renamed from: j */
    public int f2204j = 0;

    /* renamed from: k */
    public int f2205k = 0;

    /* renamed from: l */
    public int f2206l = 0;

    /* renamed from: m */
    public int f2207m = 0;

    /* renamed from: n */
    public int f2208n = 0;

    /* renamed from: o */
    public int f2209o = 0;

    /* renamed from: p */
    public int f2210p = 0;

    /* renamed from: q */
    public int f2211q = 0;

    /* renamed from: r */
    public Object f2212r = null;

    /* renamed from: s */
    public Object f2213s = null;

    /* renamed from: t */
    public Object f2214t = null;

    /* renamed from: u */
    public Object f2215u = null;

    /* renamed from: v */
    public Object f2216v = null;

    /* renamed from: w */
    public Object f2217w = null;

    /* renamed from: x */
    public Object f2218x = null;

    /* renamed from: y */
    public Object f2219y = null;

    /* renamed from: z */
    public Object f2220z = null;

    /* renamed from: A */
    public Object f2188A = null;

    /* renamed from: B */
    public Object f2189B = null;

    /* renamed from: C */
    public Object f2190C = null;

    /* renamed from: D */
    public Object f2191D = null;

    /* renamed from: E */
    public State.Constraint f2192E = null;

    /* renamed from: F */
    public Dimension f2193F = Dimension.m40849a(Dimension.f2224b);

    /* renamed from: G */
    public Dimension f2194G = Dimension.m40849a(Dimension.f2224b);

    /* renamed from: androidx.constraintlayout.solver.state.ConstraintReference$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C02031 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2221a = new int[State.Constraint.values().length];

        static {
            try {
                f2221a[State.Constraint.LEFT_TO_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2221a[State.Constraint.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2221a[State.Constraint.RIGHT_TO_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2221a[State.Constraint.RIGHT_TO_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2221a[State.Constraint.START_TO_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2221a[State.Constraint.START_TO_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2221a[State.Constraint.END_TO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2221a[State.Constraint.END_TO_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2221a[State.Constraint.TOP_TO_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2221a[State.Constraint.TOP_TO_BOTTOM.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2221a[State.Constraint.BOTTOM_TO_TOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2221a[State.Constraint.BOTTOM_TO_BOTTOM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2221a[State.Constraint.BASELINE_TO_BASELINE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f2221a[State.Constraint.CENTER_HORIZONTALLY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f2221a[State.Constraint.CENTER_VERTICALLY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* loaded from: classes.dex */
    public interface ConstraintReferenceFactory {
    }

    /* loaded from: classes.dex */
    class IncorrectConstraintException extends Exception {

        /* renamed from: a */
        public final ArrayList<String> f2222a;

        @Override // java.lang.Throwable
        public String toString() {
            return "IncorrectConstraintException: " + this.f2222a.toString();
        }
    }

    public ConstraintReference(State state) {
        this.f2195a = state;
    }
}
