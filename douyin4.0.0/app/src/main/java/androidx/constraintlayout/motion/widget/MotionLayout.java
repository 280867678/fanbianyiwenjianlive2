package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.p016a.StopLogic;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Flow;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import androidx.constraintlayout.widget.C0416R;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {

    /* renamed from: J */
    public static final int f2050J = 0;

    /* renamed from: K */
    public static final int f2051K = 1;

    /* renamed from: L */
    public static final int f2052L = 2;

    /* renamed from: M */
    public static final int f2053M = 3;

    /* renamed from: a */
    public static final int f2054a = 0;

    /* renamed from: aP */
    private static final float f2055aP = 1.0E-5f;

    /* renamed from: am */
    private static final boolean f2056am = false;

    /* renamed from: b */
    public static final int f2057b = 1;

    /* renamed from: c */
    public static final int f2058c = 2;

    /* renamed from: d */
    public static final int f2059d = 3;

    /* renamed from: e */
    public static final int f2060e = 4;

    /* renamed from: f */
    public static final int f2061f = 5;

    /* renamed from: g */
    static final String f2062g = "MotionLayout";

    /* renamed from: h */
    public static boolean f2063h = false;

    /* renamed from: s */
    public static final int f2064s = 0;

    /* renamed from: t */
    public static final int f2065t = 1;

    /* renamed from: u */
    public static final int f2066u = 2;

    /* renamed from: w */
    static final int f2067w = 50;

    /* renamed from: A */
    int f2068A;

    /* renamed from: B */
    int f2069B;

    /* renamed from: C */
    int f2070C;

    /* renamed from: E */
    float f2072E;

    /* renamed from: F */
    float f2073F;

    /* renamed from: G */
    long f2074G;

    /* renamed from: H */
    float f2075H;

    /* renamed from: O */
    int f2078O;

    /* renamed from: P */
    int f2079P;

    /* renamed from: Q */
    int f2080Q;

    /* renamed from: R */
    int f2081R;

    /* renamed from: S */
    int f2082S;

    /* renamed from: T */
    int f2083T;

    /* renamed from: U */
    float f2084U;

    /* renamed from: aC */
    private DesignTool f2089aC;

    /* renamed from: aO */
    private C0317f f2101aO;

    /* renamed from: au */
    private long f2113au;

    /* renamed from: av */
    private boolean f2114av;

    /* renamed from: aw */
    private AbstractC0318g f2115aw;

    /* renamed from: ax */
    private float f2116ax;

    /* renamed from: ay */
    private float f2117ay;

    /* renamed from: i */
    MotionScene f2119i;

    /* renamed from: j */
    Interpolator f2120j;

    /* renamed from: x */
    C0313b f2130x;

    /* renamed from: z */
    int f2132z;

    /* renamed from: k */
    float f2121k = 0.0f;

    /* renamed from: an */
    private int f2106an = -1;

    /* renamed from: l */
    int f2122l = -1;

    /* renamed from: ao */
    private int f2107ao = -1;

    /* renamed from: ap */
    private int f2108ap = 0;

    /* renamed from: aq */
    private int f2109aq = 0;

    /* renamed from: ar */
    private boolean f2110ar = true;

    /* renamed from: m */
    HashMap<View, MotionController> f2123m = new HashMap<>();

    /* renamed from: as */
    private long f2111as = 0;

    /* renamed from: at */
    private float f2112at = 1.0f;

    /* renamed from: n */
    float f2124n = 0.0f;

    /* renamed from: o */
    float f2125o = 0.0f;

    /* renamed from: p */
    float f2126p = 0.0f;

    /* renamed from: q */
    boolean f2127q = false;

    /* renamed from: r */
    boolean f2128r = false;

    /* renamed from: v */
    int f2129v = 0;

    /* renamed from: az */
    private boolean f2118az = false;

    /* renamed from: aA */
    private StopLogic f2087aA = new StopLogic();

    /* renamed from: aB */
    private C0312a f2088aB = new C0312a();

    /* renamed from: y */
    boolean f2131y = true;

    /* renamed from: D */
    boolean f2071D = false;

    /* renamed from: aD */
    private boolean f2090aD = false;

    /* renamed from: aE */
    private ArrayList<MotionHelper> f2091aE = null;

    /* renamed from: aF */
    private ArrayList<MotionHelper> f2092aF = null;

    /* renamed from: aG */
    private ArrayList<AbstractC0318g> f2093aG = null;

    /* renamed from: aH */
    private int f2094aH = 0;

    /* renamed from: aI */
    private long f2095aI = -1;

    /* renamed from: aJ */
    private float f2096aJ = 0.0f;

    /* renamed from: aK */
    private int f2097aK = 0;

    /* renamed from: aL */
    private float f2098aL = 0.0f;

    /* renamed from: I */
    boolean f2076I = false;

    /* renamed from: N */
    protected boolean f2077N = false;

    /* renamed from: aM */
    private KeyCache f2099aM = new KeyCache();

    /* renamed from: aN */
    private boolean f2100aN = false;

    /* renamed from: V */
    EnumC0319h f2085V = EnumC0319h.UNDEFINED;

    /* renamed from: W */
    C0314c f2086W = new C0314c();

    /* renamed from: aQ */
    private boolean f2102aQ = false;

    /* renamed from: aR */
    private RectF f2103aR = new RectF();

    /* renamed from: aS */
    private View f2104aS = null;

    /* renamed from: aa */
    ArrayList<Integer> f2105aa = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0315d {
        /* renamed from: a */
        void mo41932a();

        /* renamed from: a */
        void mo41931a(int i);

        /* renamed from: a */
        void mo41930a(int i, float f);

        /* renamed from: a */
        void mo41929a(MotionEvent motionEvent);

        /* renamed from: b */
        float mo41927b(int i);

        /* renamed from: b */
        void mo41928b();

        /* renamed from: c */
        float mo41926c();

        /* renamed from: c */
        float mo41925c(int i);

        /* renamed from: d */
        float mo41924d();
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$g */
    /* loaded from: classes.dex */
    public interface AbstractC0318g {
        /* renamed from: a */
        void mo41466a(MotionLayout motionLayout, int i);

        /* renamed from: a */
        void mo41465a(MotionLayout motionLayout, int i, int i2);

        /* renamed from: a */
        void mo41464a(MotionLayout motionLayout, int i, int i2, float f);

        /* renamed from: a */
        void mo41463a(MotionLayout motionLayout, int i, boolean z, float f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$h */
    /* loaded from: classes.dex */
    public enum EnumC0319h {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* renamed from: a */
    private static boolean m42018a(float f, float f2, float f3) {
        if (f > 0.0f) {
            float f4 = f / f3;
            return f2 + ((f * f4) - (((f3 * f4) * f4) / 2.0f)) > 1.0f;
        }
        float f5 = (-f) / f3;
        return f2 + ((f * f5) + (((f3 * f5) * f5) / 2.0f)) < 0.0f;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38298a(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo38285b(View view, View view2, int i, int i2) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    public MotionLayout(@NonNull Context context) {
        super(context);
        m41996b((AttributeSet) null);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m41996b(attributeSet);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m41996b(attributeSet);
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC0315d m42021a() {
        return C0316e.m41923e();
    }

    /* renamed from: a */
    public void m42012a(int i, boolean z) {
        MotionScene.C0344a e = m41982e(i);
        if (z) {
            e.m41562a(true);
            return;
        }
        if (e == this.f2119i.f2575f) {
            Iterator<MotionScene.C0344a> it = this.f2119i.m41628a(this.f2122l).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MotionScene.C0344a next = it.next();
                if (next.m41537l()) {
                    this.f2119i.f2575f = next;
                    break;
                }
            }
        }
        e.m41562a(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setState(EnumC0319h hVar) {
        if (hVar != EnumC0319h.FINISHED || this.f2122l != -1) {
            EnumC0319h hVar2 = this.f2085V;
            this.f2085V = hVar;
            if (hVar2 == EnumC0319h.MOVING && hVar == EnumC0319h.MOVING) {
                m41960q();
            }
            switch (hVar2) {
                case UNDEFINED:
                case SETUP:
                    if (hVar == EnumC0319h.MOVING) {
                        m41960q();
                    }
                    if (hVar == EnumC0319h.FINISHED) {
                        m41983e();
                        return;
                    }
                    return;
                case MOVING:
                    if (hVar == EnumC0319h.FINISHED) {
                        m41983e();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$e */
    /* loaded from: classes.dex */
    private static class C0316e implements AbstractC0315d {

        /* renamed from: b */
        private static C0316e f2169b = new C0316e();

        /* renamed from: a */
        VelocityTracker f2170a;

        private C0316e() {
        }

        /* renamed from: e */
        public static C0316e m41923e() {
            f2169b.f2170a = VelocityTracker.obtain();
            return f2169b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: a */
        public void mo41932a() {
            VelocityTracker velocityTracker = this.f2170a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2170a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: b */
        public void mo41928b() {
            VelocityTracker velocityTracker = this.f2170a;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: a */
        public void mo41929a(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f2170a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: a */
        public void mo41931a(int i) {
            VelocityTracker velocityTracker = this.f2170a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: a */
        public void mo41930a(int i, float f) {
            VelocityTracker velocityTracker = this.f2170a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i, f);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: c */
        public float mo41926c() {
            VelocityTracker velocityTracker = this.f2170a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: d */
        public float mo41924d() {
            VelocityTracker velocityTracker = this.f2170a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: b */
        public float mo41927b(int i) {
            VelocityTracker velocityTracker = this.f2170a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity(i);
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0315d
        /* renamed from: c */
        public float mo41925c(int i) {
            if (this.f2170a != null) {
                return mo41925c(i);
            }
            return 0.0f;
        }
    }

    /* renamed from: a */
    public void m42014a(int i, int i2) {
        if (!isAttachedToWindow()) {
            if (this.f2101aO == null) {
                this.f2101aO = new C0317f();
            }
            this.f2101aO.m41916b(i);
            this.f2101aO.m41920a(i2);
            return;
        }
        MotionScene sVar = this.f2119i;
        if (sVar != null) {
            this.f2106an = i;
            this.f2107ao = i2;
            sVar.m41626a(i, i2);
            this.f2086W.m41939a(this.f3468ad, this.f2119i.m41594c(i), this.f2119i.m41594c(i2));
            m41975g();
            this.f2125o = 0.0f;
            m42000b();
        }
    }

    public void setTransition(int i) {
        if (this.f2119i != null) {
            MotionScene.C0344a e = m41982e(i);
            int i2 = this.f2122l;
            this.f2106an = e.m41551e();
            this.f2107ao = e.m41554d();
            if (!isAttachedToWindow()) {
                if (this.f2101aO == null) {
                    this.f2101aO = new C0317f();
                }
                this.f2101aO.m41916b(this.f2106an);
                this.f2101aO.m41920a(this.f2107ao);
                return;
            }
            float f = Float.NaN;
            int i3 = this.f2122l;
            float f2 = 0.0f;
            if (i3 == this.f2106an) {
                f = 0.0f;
            } else if (i3 == this.f2107ao) {
                f = 1.0f;
            }
            this.f2119i.m41593c(e);
            this.f2086W.m41939a(this.f3468ad, this.f2119i.m41594c(this.f2106an), this.f2119i.m41594c(this.f2107ao));
            m41975g();
            if (!Float.isNaN(f)) {
                f2 = f;
            }
            this.f2125o = f2;
            if (Float.isNaN(f)) {
                Log.v(f2062g, Debug.m41911a() + " transitionToStart ");
                m42000b();
                return;
            }
            setProgress(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTransition(MotionScene.C0344a aVar) {
        this.f2119i.m41593c(aVar);
        setState(EnumC0319h.SETUP);
        if (this.f2122l == this.f2119i.m41587e()) {
            this.f2125o = 1.0f;
            this.f2124n = 1.0f;
            this.f2126p = 1.0f;
        } else {
            this.f2125o = 0.0f;
            this.f2124n = 0.0f;
            this.f2126p = 0.0f;
        }
        this.f2113au = aVar.m41553d(1) ? -1L : getNanoTime();
        int d = this.f2119i.m41591d();
        int e = this.f2119i.m41587e();
        if (d != this.f2106an || e != this.f2107ao) {
            this.f2106an = d;
            this.f2107ao = e;
            this.f2119i.m41626a(this.f2106an, this.f2107ao);
            this.f2086W.m41939a(this.f3468ad, this.f2119i.m41594c(this.f2106an), this.f2119i.m41594c(this.f2107ao));
            this.f2086W.m41934b(this.f2106an, this.f2107ao);
            this.f2086W.m41944a();
            m41975g();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: a */
    public void mo40692a(int i) {
        if (i != 0) {
            try {
                this.f2119i = new MotionScene(getContext(), this, i);
                if (Build.VERSION.SDK_INT < 19 || isAttachedToWindow()) {
                    this.f2119i.m41602b(this);
                    this.f2086W.m41939a(this.f3468ad, this.f2119i.m41594c(this.f2106an), this.f2119i.m41594c(this.f2107ao));
                    m41975g();
                    this.f2119i.m41610a(m40673j());
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e);
            }
        } else {
            this.f2119i = null;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        if (Build.VERSION.SDK_INT >= 19) {
            return super.isAttachedToWindow();
        }
        return getWindowToken() != null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: a */
    public void mo40691a(int i, int i2, int i3) {
        setState(EnumC0319h.SETUP);
        this.f2122l = i;
        this.f2106an = -1;
        this.f2107ao = -1;
        if (this.f3470af != null) {
            this.f3470af.m40649b(i, i2, i3);
            return;
        }
        MotionScene sVar = this.f2119i;
        if (sVar != null) {
            sVar.m41594c(i).m40534c(this);
        }
    }

    public void setInterpolatedProgress(float f) {
        if (this.f2119i != null) {
            setState(EnumC0319h.MOVING);
            Interpolator f2 = this.f2119i.m41585f();
            if (f2 != null) {
                setProgress(f2.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    /* renamed from: a */
    public void m42019a(float f, float f2) {
        if (!isAttachedToWindow()) {
            if (this.f2101aO == null) {
                this.f2101aO = new C0317f();
            }
            this.f2101aO.m41921a(f);
            this.f2101aO.m41917b(f2);
            return;
        }
        setProgress(f);
        setState(EnumC0319h.MOVING);
        this.f2121k = f2;
        m42020a(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$f */
    /* loaded from: classes.dex */
    public class C0317f {

        /* renamed from: a */
        float f2171a = Float.NaN;

        /* renamed from: b */
        float f2172b = Float.NaN;

        /* renamed from: c */
        int f2173c = -1;

        /* renamed from: d */
        int f2174d = -1;

        /* renamed from: e */
        final String f2175e = "motion.progress";

        /* renamed from: f */
        final String f2176f = "motion.velocity";

        /* renamed from: g */
        final String f2177g = "motion.StartState";

        /* renamed from: h */
        final String f2178h = "motion.EndState";

        C0317f() {
        }

        /* renamed from: a */
        void m41922a() {
            if (!(this.f2173c == -1 && this.f2174d == -1)) {
                int i = this.f2173c;
                if (i == -1) {
                    MotionLayout.this.m41999b(this.f2174d);
                } else {
                    int i2 = this.f2174d;
                    if (i2 == -1) {
                        MotionLayout.this.mo40691a(i, -1, -1);
                    } else {
                        MotionLayout.this.m42014a(i, i2);
                    }
                }
                MotionLayout.this.setState(EnumC0319h.SETUP);
            }
            if (!Float.isNaN(this.f2172b)) {
                MotionLayout.this.m42019a(this.f2171a, this.f2172b);
                this.f2171a = Float.NaN;
                this.f2172b = Float.NaN;
                this.f2173c = -1;
                this.f2174d = -1;
            } else if (!Float.isNaN(this.f2171a)) {
                MotionLayout.this.setProgress(this.f2171a);
            }
        }

        /* renamed from: b */
        public Bundle m41918b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f2171a);
            bundle.putFloat("motion.velocity", this.f2172b);
            bundle.putInt("motion.StartState", this.f2173c);
            bundle.putInt("motion.EndState", this.f2174d);
            return bundle;
        }

        /* renamed from: a */
        public void m41919a(Bundle bundle) {
            this.f2171a = bundle.getFloat("motion.progress");
            this.f2172b = bundle.getFloat("motion.velocity");
            this.f2173c = bundle.getInt("motion.StartState");
            this.f2174d = bundle.getInt("motion.EndState");
        }

        /* renamed from: a */
        public void m41921a(float f) {
            this.f2171a = f;
        }

        /* renamed from: a */
        public void m41920a(int i) {
            this.f2174d = i;
        }

        /* renamed from: b */
        public void m41917b(float f) {
            this.f2172b = f;
        }

        /* renamed from: b */
        public void m41916b(int i) {
            this.f2173c = i;
        }

        /* renamed from: c */
        public void m41915c() {
            this.f2174d = MotionLayout.this.f2107ao;
            this.f2173c = MotionLayout.this.f2106an;
            this.f2172b = MotionLayout.this.getVelocity();
            this.f2171a = MotionLayout.this.getProgress();
        }
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f2101aO == null) {
            this.f2101aO = new C0317f();
        }
        this.f2101aO.m41919a(bundle);
        if (isAttachedToWindow()) {
            this.f2101aO.m41922a();
        }
    }

    public Bundle getTransitionState() {
        if (this.f2101aO == null) {
            this.f2101aO = new C0317f();
        }
        this.f2101aO.m41915c();
        return this.f2101aO.m41918b();
    }

    public void setProgress(float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i < 0 || f > 1.0f) {
            Log.w(f2062g, "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f2101aO == null) {
                this.f2101aO = new C0317f();
            }
            this.f2101aO.m41921a(f);
            return;
        }
        if (i <= 0) {
            this.f2122l = this.f2106an;
            if (this.f2125o == 0.0f) {
                setState(EnumC0319h.FINISHED);
            }
        } else if (f >= 1.0f) {
            this.f2122l = this.f2107ao;
            if (this.f2125o == 1.0f) {
                setState(EnumC0319h.FINISHED);
            }
        } else {
            this.f2122l = -1;
            setState(EnumC0319h.MOVING);
        }
        if (this.f2119i != null) {
            this.f2114av = true;
            this.f2126p = f;
            this.f2124n = f;
            this.f2113au = -1L;
            this.f2111as = -1L;
            this.f2120j = null;
            this.f2127q = true;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m41965l() {
        int childCount = getChildCount();
        this.f2086W.m41935b();
        boolean z = true;
        this.f2127q = true;
        int width = getWidth();
        int height = getHeight();
        int h = this.f2119i.m41581h();
        int i = 0;
        if (h != -1) {
            for (int i2 = 0; i2 < childCount; i2++) {
                MotionController pVar = this.f2123m.get(getChildAt(i2));
                if (pVar != null) {
                    pVar.m41663b(h);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            MotionController pVar2 = this.f2123m.get(getChildAt(i3));
            if (pVar2 != null) {
                this.f2119i.m41614a(pVar2);
                pVar2.m41677a(width, height, this.f2112at, getNanoTime());
            }
        }
        float i4 = this.f2119i.m41579i();
        if (i4 != 0.0f) {
            boolean z2 = ((double) i4) < 0.0d;
            float abs = Math.abs(i4);
            float f = -3.4028235E38f;
            float f2 = Float.MAX_VALUE;
            int i5 = 0;
            float f3 = Float.MAX_VALUE;
            float f4 = -3.4028235E38f;
            while (true) {
                if (i5 >= childCount) {
                    z = false;
                    break;
                }
                MotionController pVar3 = this.f2123m.get(getChildAt(i5));
                if (!Float.isNaN(pVar3.f2515q)) {
                    break;
                }
                float c = pVar3.m41657c();
                float d = pVar3.m41654d();
                float f5 = z2 ? d - c : d + c;
                f3 = Math.min(f3, f5);
                f4 = Math.max(f4, f5);
                i5++;
            }
            if (z) {
                for (int i6 = 0; i6 < childCount; i6++) {
                    MotionController pVar4 = this.f2123m.get(getChildAt(i6));
                    if (!Float.isNaN(pVar4.f2515q)) {
                        f2 = Math.min(f2, pVar4.f2515q);
                        f = Math.max(f, pVar4.f2515q);
                    }
                }
                while (i < childCount) {
                    MotionController pVar5 = this.f2123m.get(getChildAt(i));
                    if (!Float.isNaN(pVar5.f2515q)) {
                        pVar5.f2517s = 1.0f / (1.0f - abs);
                        if (z2) {
                            pVar5.f2516r = abs - (((f - pVar5.f2515q) / (f - f2)) * abs);
                        } else {
                            pVar5.f2516r = abs - (((pVar5.f2515q - f2) * abs) / (f - f2));
                        }
                    }
                    i++;
                }
                return;
            }
            while (i < childCount) {
                MotionController pVar6 = this.f2123m.get(getChildAt(i));
                float c2 = pVar6.m41657c();
                float d2 = pVar6.m41654d();
                float f6 = z2 ? d2 - c2 : d2 + c2;
                pVar6.f2517s = 1.0f / (1.0f - abs);
                pVar6.f2516r = abs - (((f6 - f3) * abs) / (f4 - f3));
                i++;
            }
        }
    }

    /* renamed from: a */
    public void m42016a(int i, float f, float f2) {
        if (this.f2119i != null && this.f2125o != f) {
            this.f2118az = true;
            this.f2111as = getNanoTime();
            this.f2112at = this.f2119i.m41583g() / 1000.0f;
            this.f2126p = f;
            this.f2127q = true;
            switch (i) {
                case 0:
                case 1:
                case 2:
                    if (i == 1) {
                        f = 0.0f;
                    } else if (i == 2) {
                        f = 1.0f;
                    }
                    this.f2087aA.m42035a(this.f2125o, f, f2, this.f2112at, this.f2119i.m41577j(), this.f2119i.m41576k());
                    int i2 = this.f2122l;
                    this.f2126p = f;
                    this.f2122l = i2;
                    this.f2120j = this.f2087aA;
                    break;
                case 4:
                    this.f2088aB.m41958a(f2, this.f2125o, this.f2119i.m41577j());
                    this.f2120j = this.f2088aB;
                    break;
                case 5:
                    if (!m42018a(f2, this.f2125o, this.f2119i.m41577j())) {
                        this.f2087aA.m42035a(this.f2125o, f, f2, this.f2112at, this.f2119i.m41577j(), this.f2119i.m41576k());
                        this.f2121k = 0.0f;
                        int i3 = this.f2122l;
                        this.f2126p = f;
                        this.f2122l = i3;
                        this.f2120j = this.f2087aA;
                        break;
                    } else {
                        this.f2088aB.m41958a(f2, this.f2125o, this.f2119i.m41577j());
                        this.f2120j = this.f2088aB;
                        break;
                    }
            }
            this.f2114av = false;
            this.f2111as = getNanoTime();
            invalidate();
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$a */
    /* loaded from: classes.dex */
    class C0312a extends MotionInterpolator {

        /* renamed from: a */
        float f2136a = 0.0f;

        /* renamed from: b */
        float f2137b = 0.0f;

        /* renamed from: c */
        float f2138c;

        C0312a() {
        }

        /* renamed from: a */
        public void m41958a(float f, float f2, float f3) {
            this.f2136a = f;
            this.f2137b = f2;
            this.f2138c = f3;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator, android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = this.f2136a;
            if (f2 > 0.0f) {
                float f3 = this.f2138c;
                if (f2 / f3 < f) {
                    f = f2 / f3;
                }
                MotionLayout motionLayout = MotionLayout.this;
                float f4 = this.f2136a;
                float f5 = this.f2138c;
                motionLayout.f2121k = f4 - (f5 * f);
                return ((f4 * f) - (((f5 * f) * f) / 2.0f)) + this.f2137b;
            }
            float f6 = this.f2138c;
            if ((-f2) / f6 < f) {
                f = (-f2) / f6;
            }
            MotionLayout motionLayout2 = MotionLayout.this;
            float f7 = this.f2136a;
            float f8 = this.f2138c;
            motionLayout2.f2121k = (f8 * f) + f7;
            return (f7 * f) + (((f8 * f) * f) / 2.0f) + this.f2137b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
        /* renamed from: a */
        public float mo41650a() {
            return MotionLayout.this.f2121k;
        }
    }

    /* renamed from: a */
    void m42020a(float f) {
        if (this.f2119i != null) {
            float f2 = this.f2125o;
            float f3 = this.f2124n;
            if (f2 != f3 && this.f2114av) {
                this.f2125o = f3;
            }
            float f4 = this.f2125o;
            if (f4 != f) {
                this.f2118az = false;
                this.f2126p = f;
                this.f2112at = this.f2119i.m41583g() / 1000.0f;
                setProgress(this.f2126p);
                this.f2120j = this.f2119i.m41585f();
                this.f2114av = false;
                this.f2111as = getNanoTime();
                this.f2127q = true;
                this.f2124n = f4;
                this.f2125o = f4;
                invalidate();
            }
        }
    }

    /* renamed from: m */
    private void m41964m() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            MotionController pVar = this.f2123m.get(childAt);
            if (pVar != null) {
                pVar.m41662b(childAt);
            }
        }
    }

    /* renamed from: b */
    public void m42000b() {
        m42020a(0.0f);
    }

    /* renamed from: c */
    public void m41991c() {
        m42020a(1.0f);
    }

    /* renamed from: b */
    public void m41999b(int i) {
        if (!isAttachedToWindow()) {
            if (this.f2101aO == null) {
                this.f2101aO = new C0317f();
            }
            this.f2101aO.m41920a(i);
            return;
        }
        m41998b(i, -1, -1);
    }

    /* renamed from: b */
    public void m41998b(int i, int i2, int i3) {
        int a;
        MotionScene sVar = this.f2119i;
        if (!(sVar == null || sVar.f2574e == null || (a = this.f2119i.f2574e.m40449a(this.f2122l, i, i2, i3)) == -1)) {
            i = a;
        }
        int i4 = this.f2122l;
        if (i4 != i) {
            if (this.f2106an == i) {
                m42020a(0.0f);
            } else if (this.f2107ao == i) {
                m42020a(1.0f);
            } else {
                this.f2107ao = i;
                if (i4 != -1) {
                    m42014a(i4, i);
                    m42020a(1.0f);
                    this.f2125o = 0.0f;
                    m41991c();
                    return;
                }
                this.f2118az = false;
                this.f2126p = 1.0f;
                this.f2124n = 0.0f;
                this.f2125o = 0.0f;
                this.f2113au = getNanoTime();
                this.f2111as = getNanoTime();
                this.f2114av = false;
                this.f2120j = null;
                this.f2112at = this.f2119i.m41583g() / 1000.0f;
                this.f2106an = -1;
                this.f2119i.m41626a(this.f2106an, this.f2107ao);
                this.f2119i.m41591d();
                int childCount = getChildCount();
                this.f2123m.clear();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    this.f2123m.put(childAt, new MotionController(childAt));
                }
                this.f2127q = true;
                this.f2086W.m41939a(this.f3468ad, null, this.f2119i.m41594c(i));
                m41975g();
                this.f2086W.m41935b();
                m41964m();
                int width = getWidth();
                int height = getHeight();
                for (int i6 = 0; i6 < childCount; i6++) {
                    MotionController pVar = this.f2123m.get(getChildAt(i6));
                    this.f2119i.m41614a(pVar);
                    pVar.m41677a(width, height, this.f2112at, getNanoTime());
                }
                float i7 = this.f2119i.m41579i();
                if (i7 != 0.0f) {
                    float f = Float.MAX_VALUE;
                    float f2 = -3.4028235E38f;
                    for (int i8 = 0; i8 < childCount; i8++) {
                        MotionController pVar2 = this.f2123m.get(getChildAt(i8));
                        float d = pVar2.m41654d() + pVar2.m41657c();
                        f = Math.min(f, d);
                        f2 = Math.max(f2, d);
                    }
                    for (int i9 = 0; i9 < childCount; i9++) {
                        MotionController pVar3 = this.f2123m.get(getChildAt(i9));
                        float c = pVar3.m41657c();
                        float d2 = pVar3.m41654d();
                        pVar3.f2517s = 1.0f / (1.0f - i7);
                        pVar3.f2516r = i7 - ((((c + d2) - f) * i7) / (f2 - f));
                    }
                }
                this.f2124n = 0.0f;
                this.f2125o = 0.0f;
                this.f2127q = true;
                invalidate();
            }
        }
    }

    public float getVelocity() {
        return this.f2121k;
    }

    /* renamed from: a */
    public void m42010a(View view, float f, float f2, float[] fArr, int i) {
        float f3 = this.f2121k;
        float f4 = this.f2125o;
        if (this.f2120j != null) {
            float signum = Math.signum(this.f2126p - f4);
            float interpolation = this.f2120j.getInterpolation(this.f2125o + f2055aP);
            float interpolation2 = this.f2120j.getInterpolation(this.f2125o);
            f3 = (signum * ((interpolation - interpolation2) / f2055aP)) / this.f2112at;
            f4 = interpolation2;
        }
        Interpolator interpolator = this.f2120j;
        if (interpolator instanceof MotionInterpolator) {
            f3 = ((MotionInterpolator) interpolator).mo41650a();
        }
        MotionController pVar = this.f2123m.get(view);
        if ((i & 1) == 0) {
            pVar.m41683a(f4, view.getWidth(), view.getHeight(), f, f2, fArr);
        } else {
            pVar.m41684a(f4, f, f2, fArr);
        }
        if (i < 2) {
            fArr[0] = fArr[0] * f3;
            fArr[1] = fArr[1] * f3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$c */
    /* loaded from: classes.dex */
    public class C0314c {

        /* renamed from: a */
        ConstraintWidgetContainer f2162a = new ConstraintWidgetContainer();

        /* renamed from: b */
        ConstraintWidgetContainer f2163b = new ConstraintWidgetContainer();

        /* renamed from: c */
        ConstraintSet f2164c = null;

        /* renamed from: d */
        ConstraintSet f2165d = null;

        /* renamed from: e */
        int f2166e;

        /* renamed from: f */
        int f2167f;

        C0314c() {
        }

        /* renamed from: a */
        void m41941a(ConstraintWidgetContainer dVar, ConstraintWidgetContainer dVar2) {
            ConstraintWidget constraintWidget;
            ArrayList<ConstraintWidget> ay = dVar.m40748ay();
            HashMap<ConstraintWidget, ConstraintWidget> hashMap = new HashMap<>();
            hashMap.put(dVar, dVar2);
            dVar2.m40748ay().clear();
            dVar2.mo40785a(dVar, hashMap);
            Iterator<ConstraintWidget> it = ay.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                if (next instanceof Barrier) {
                    constraintWidget = new Barrier();
                } else if (next instanceof Guideline) {
                    constraintWidget = new Guideline();
                } else if (next instanceof Flow) {
                    constraintWidget = new Flow();
                } else if (next instanceof Helper) {
                    constraintWidget = new HelperWidget();
                } else {
                    constraintWidget = new ConstraintWidget();
                }
                dVar2.m40746b(constraintWidget);
                hashMap.put(next, constraintWidget);
            }
            Iterator<ConstraintWidget> it2 = ay.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                hashMap.get(next2).mo40785a(next2, hashMap);
            }
        }

        /* renamed from: a */
        void m41939a(ConstraintWidgetContainer dVar, ConstraintSet cVar, ConstraintSet cVar2) {
            this.f2164c = cVar;
            this.f2165d = cVar2;
            this.f2162a = new ConstraintWidgetContainer();
            this.f2163b = new ConstraintWidgetContainer();
            this.f2162a.m40897a(MotionLayout.this.f3468ad.m40871h());
            this.f2163b.m40897a(MotionLayout.this.f3468ad.m40871h());
            this.f2162a.m40750aA();
            this.f2163b.m40750aA();
            m41941a(MotionLayout.this.f3468ad, this.f2162a);
            m41941a(MotionLayout.this.f3468ad, this.f2163b);
            if (MotionLayout.this.f2125o > 0.5d) {
                if (cVar != null) {
                    m41940a(this.f2162a, cVar);
                }
                m41940a(this.f2163b, cVar2);
            } else {
                m41940a(this.f2163b, cVar2);
                if (cVar != null) {
                    m41940a(this.f2162a, cVar);
                }
            }
            this.f2162a.m40868i(MotionLayout.this.m40673j());
            this.f2162a.m40872g();
            this.f2163b.m40868i(MotionLayout.this.m40673j());
            this.f2163b.m40872g();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    this.f2162a.m41106a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    this.f2163b.m41106a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
                if (layoutParams.height == -2) {
                    this.f2162a.m41079b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    this.f2163b.m41079b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            }
        }

        /* renamed from: a */
        private void m41940a(ConstraintWidgetContainer dVar, ConstraintSet cVar) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, dVar);
            sparseArray.put(MotionLayout.this.getId(), dVar);
            Iterator<ConstraintWidget> it = dVar.m40748ay().iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                sparseArray.put(((View) next.m41099aa()).getId(), next);
            }
            Iterator<ConstraintWidget> it2 = dVar.m40748ay().iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                View view = (View) next2.m41099aa();
                cVar.m40584a(view.getId(), layoutParams);
                next2.m41041p(cVar.m40517f(view.getId()));
                next2.m41039q(cVar.m40522e(view.getId()));
                if (view instanceof ConstraintHelper) {
                    cVar.m40569a((ConstraintHelper) view, next2, layoutParams, sparseArray);
                    if (view instanceof androidx.constraintlayout.widget.Barrier) {
                        ((androidx.constraintlayout.widget.Barrier) view).m40701c();
                    }
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                } else {
                    layoutParams.resolveLayoutDirection(0);
                }
                MotionLayout.this.m40680a(false, view, next2, (ConstraintLayout.LayoutParams) layoutParams, sparseArray);
                if (cVar.m40541c(view.getId()) == 1) {
                    next2.m41051k(view.getVisibility());
                } else {
                    next2.m41051k(cVar.m40530d(view.getId()));
                }
            }
            Iterator<ConstraintWidget> it3 = dVar.m40748ay().iterator();
            while (it3.hasNext()) {
                ConstraintWidget next3 = it3.next();
                if (next3 instanceof VirtualLayout) {
                    Helper gVar = (Helper) next3;
                    ((ConstraintHelper) next3.m41099aa()).m40708a(dVar, gVar, sparseArray);
                    ((VirtualLayout) gVar).m40754i();
                }
            }
        }

        /* renamed from: a */
        ConstraintWidget m41942a(ConstraintWidgetContainer dVar, View view) {
            if (dVar.m41099aa() == view) {
                return dVar;
            }
            ArrayList<ConstraintWidget> ay = dVar.m40748ay();
            int size = ay.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = ay.get(i);
                if (constraintWidget.m41099aa() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        /* renamed from: a */
        private void m41936a(String str, ConstraintLayout.LayoutParams layoutParams) {
            StringBuilder sb = new StringBuilder();
            sb.append(" ");
            sb.append(layoutParams.f3519I != -1 ? "SS" : "__");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(sb2);
            sb3.append(layoutParams.f3518H != -1 ? "|SE" : "|__");
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(sb4);
            sb5.append(layoutParams.f3520J != -1 ? "|ES" : "|__");
            String sb6 = sb5.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(sb6);
            sb7.append(layoutParams.f3521K != -1 ? "|EE" : "|__");
            String sb8 = sb7.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(sb8);
            sb9.append(layoutParams.f3573v != -1 ? "|LL" : "|__");
            String sb10 = sb9.toString();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(sb10);
            sb11.append(layoutParams.f3574w != -1 ? "|LR" : "|__");
            String sb12 = sb11.toString();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(sb12);
            sb13.append(layoutParams.f3575x != -1 ? "|RL" : "|__");
            String sb14 = sb13.toString();
            StringBuilder sb15 = new StringBuilder();
            sb15.append(sb14);
            sb15.append(layoutParams.f3576y != -1 ? "|RR" : "|__");
            String sb16 = sb15.toString();
            StringBuilder sb17 = new StringBuilder();
            sb17.append(sb16);
            sb17.append(layoutParams.f3577z != -1 ? "|TT" : "|__");
            String sb18 = sb17.toString();
            StringBuilder sb19 = new StringBuilder();
            sb19.append(sb18);
            sb19.append(layoutParams.f3511A != -1 ? "|TB" : "|__");
            String sb20 = sb19.toString();
            StringBuilder sb21 = new StringBuilder();
            sb21.append(sb20);
            sb21.append(layoutParams.f3512B != -1 ? "|BT" : "|__");
            String sb22 = sb21.toString();
            StringBuilder sb23 = new StringBuilder();
            sb23.append(sb22);
            sb23.append(layoutParams.f3513C != -1 ? "|BB" : "|__");
            String sb24 = sb23.toString();
            Log.v(MotionLayout.f2062g, str + sb24);
        }

        /* renamed from: a */
        private void m41938a(String str, ConstraintWidget constraintWidget) {
            String str2;
            String str3;
            String str4;
            String str5;
            StringBuilder sb = new StringBuilder();
            sb.append(" ");
            if (constraintWidget.f3022U.f2969c != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ExifInterface.f6164ex);
                sb2.append(constraintWidget.f3022U.f2969c.f2968b == ConstraintAnchor.Type.TOP ? ExifInterface.f6164ex : "B");
                str2 = sb2.toString();
            } else {
                str2 = "__";
            }
            sb.append(str2);
            String sb3 = sb.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(sb3);
            if (constraintWidget.f3024W.f2969c != null) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append("B");
                sb5.append(constraintWidget.f3024W.f2969c.f2968b == ConstraintAnchor.Type.TOP ? ExifInterface.f6164ex : "B");
                str3 = sb5.toString();
            } else {
                str3 = "__";
            }
            sb4.append(str3);
            String sb6 = sb4.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(sb6);
            if (constraintWidget.f3021T.f2969c != null) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append("L");
                sb8.append(constraintWidget.f3021T.f2969c.f2968b == ConstraintAnchor.Type.LEFT ? "L" : "R");
                str4 = sb8.toString();
            } else {
                str4 = "__";
            }
            sb7.append(str4);
            String sb9 = sb7.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(sb9);
            if (constraintWidget.f3023V.f2969c != null) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append("R");
                sb11.append(constraintWidget.f3023V.f2969c.f2968b == ConstraintAnchor.Type.LEFT ? "L" : "R");
                str5 = sb11.toString();
            } else {
                str5 = "__";
            }
            sb10.append(str5);
            String sb12 = sb10.toString();
            Log.v(MotionLayout.f2062g, str + sb12 + " ---  " + constraintWidget);
        }

        /* renamed from: a */
        private void m41937a(String str, ConstraintWidgetContainer dVar) {
            String str2 = str + " " + Debug.m41906a((View) dVar.m41099aa());
            Log.v(MotionLayout.f2062g, str2 + "  ========= " + dVar);
            int size = dVar.m40748ay().size();
            for (int i = 0; i < size; i++) {
                String str3 = str2 + "[" + i + "] ";
                ConstraintWidget constraintWidget = dVar.m40748ay().get(i);
                StringBuilder sb = new StringBuilder();
                sb.append("");
                sb.append(constraintWidget.f3022U.f2969c != null ? ExifInterface.f6164ex : "_");
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(sb2);
                sb3.append(constraintWidget.f3024W.f2969c != null ? "B" : "_");
                String sb4 = sb3.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(sb4);
                sb5.append(constraintWidget.f3021T.f2969c != null ? "L" : "_");
                String sb6 = sb5.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(sb6);
                sb7.append(constraintWidget.f3023V.f2969c != null ? "R" : "_");
                String sb8 = sb7.toString();
                View view = (View) constraintWidget.m41099aa();
                String a = Debug.m41906a(view);
                if (view instanceof TextView) {
                    a = a + "(" + ((Object) ((TextView) view).getText()) + ")";
                }
                Log.v(MotionLayout.f2062g, str3 + "  " + a + " " + constraintWidget + " " + sb8);
            }
            Log.v(MotionLayout.f2062g, str2 + " done. ");
        }

        /* renamed from: a */
        public void m41944a() {
            m41943a(MotionLayout.this.f2108ap, MotionLayout.this.f2109aq);
            MotionLayout.this.m41965l();
        }

        /* renamed from: a */
        public void m41943a(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f2082S = mode;
            motionLayout.f2083T = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            if (MotionLayout.this.f2122l == MotionLayout.this.getStartState()) {
                MotionLayout.this.m40683a(this.f2163b, optimizationLevel, i, i2);
                if (this.f2164c != null) {
                    MotionLayout.this.m40683a(this.f2162a, optimizationLevel, i, i2);
                }
            } else {
                if (this.f2164c != null) {
                    MotionLayout.this.m40683a(this.f2162a, optimizationLevel, i, i2);
                }
                MotionLayout.this.m40683a(this.f2163b, optimizationLevel, i, i2);
            }
            if (((MotionLayout.this.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.f2082S = mode;
                motionLayout2.f2083T = mode2;
                if (motionLayout2.f2122l == MotionLayout.this.getStartState()) {
                    MotionLayout.this.m40683a(this.f2163b, optimizationLevel, i, i2);
                    if (this.f2164c != null) {
                        MotionLayout.this.m40683a(this.f2162a, optimizationLevel, i, i2);
                    }
                } else {
                    if (this.f2164c != null) {
                        MotionLayout.this.m40683a(this.f2162a, optimizationLevel, i, i2);
                    }
                    MotionLayout.this.m40683a(this.f2163b, optimizationLevel, i, i2);
                }
                MotionLayout.this.f2078O = this.f2162a.m41142I();
                MotionLayout.this.f2079P = this.f2162a.m41139L();
                MotionLayout.this.f2080Q = this.f2163b.m41142I();
                MotionLayout.this.f2081R = this.f2163b.m41139L();
                MotionLayout motionLayout3 = MotionLayout.this;
                motionLayout3.f2077N = (motionLayout3.f2078O == MotionLayout.this.f2080Q && MotionLayout.this.f2079P == MotionLayout.this.f2081R) ? false : true;
            }
            int i3 = MotionLayout.this.f2078O;
            int i4 = MotionLayout.this.f2079P;
            if (MotionLayout.this.f2082S == Integer.MIN_VALUE || MotionLayout.this.f2082S == 0) {
                i3 = (int) (MotionLayout.this.f2078O + (MotionLayout.this.f2084U * (MotionLayout.this.f2080Q - MotionLayout.this.f2078O)));
            }
            if (MotionLayout.this.f2083T == Integer.MIN_VALUE || MotionLayout.this.f2083T == 0) {
                i4 = (int) (MotionLayout.this.f2079P + (MotionLayout.this.f2084U * (MotionLayout.this.f2081R - MotionLayout.this.f2079P)));
            }
            MotionLayout.this.m40690a(i, i2, i3, i4, this.f2162a.m40892aq() || this.f2163b.m40892aq(), this.f2162a.m40891ar() || this.f2163b.m40891ar());
        }

        /* renamed from: b */
        public void m41935b() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.f2123m.clear();
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                MotionLayout.this.f2123m.put(childAt, new MotionController(childAt));
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                MotionController pVar = MotionLayout.this.f2123m.get(childAt2);
                if (pVar != null) {
                    if (this.f2164c != null) {
                        ConstraintWidget a = m41942a(this.f2162a, childAt2);
                        if (a != null) {
                            pVar.m41670a(a, this.f2164c);
                        } else if (MotionLayout.this.f2129v != 0) {
                            Log.e(MotionLayout.f2062g, Debug.m41911a() + "no widget for  " + Debug.m41906a(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                    if (this.f2165d != null) {
                        ConstraintWidget a2 = m41942a(this.f2163b, childAt2);
                        if (a2 != null) {
                            pVar.m41660b(a2, this.f2165d);
                        } else if (MotionLayout.this.f2129v != 0) {
                            Log.e(MotionLayout.f2062g, Debug.m41911a() + "no widget for  " + Debug.m41906a(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        public void m41934b(int i, int i2) {
            this.f2166e = i;
            this.f2167f = i2;
        }

        /* renamed from: c */
        public boolean m41933c(int i, int i2) {
            return (i == this.f2166e && i2 == this.f2167f) ? false : true;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        MotionScene sVar;
        if (this.f2077N || this.f2122l != -1 || (sVar = this.f2119i) == null || sVar.f2575f == null || this.f2119i.f2575f.m41572a() != 0) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return Debug.m41909a(context, this.f2106an) + "->" + Debug.m41909a(context, this.f2107ao) + " (pos:" + this.f2125o + " Dpos/Dt:" + this.f2121k;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f2119i == null) {
            super.onMeasure(i, i2);
            return;
        }
        boolean z = false;
        boolean z2 = (this.f2108ap == i && this.f2109aq == i2) ? false : true;
        if (this.f2102aQ) {
            this.f2102aQ = false;
            m41987d();
            m41959r();
            z2 = true;
        }
        if (this.f3469ae) {
            z2 = true;
        }
        this.f2108ap = i;
        this.f2109aq = i2;
        int d = this.f2119i.m41591d();
        int e = this.f2119i.m41587e();
        if ((z2 || this.f2086W.m41933c(d, e)) && this.f2106an != -1) {
            super.onMeasure(i, i2);
            this.f2086W.m41939a(this.f3468ad, this.f2119i.m41594c(d), this.f2119i.m41594c(e));
            this.f2086W.m41944a();
            this.f2086W.m41934b(d, e);
        } else {
            z = true;
        }
        if (this.f2077N || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int I = this.f3468ad.m41142I() + getPaddingLeft() + getPaddingRight();
            int L = this.f3468ad.m41139L() + paddingTop;
            int i3 = this.f2082S;
            if (i3 == Integer.MIN_VALUE || i3 == 0) {
                int i4 = this.f2078O;
                I = (int) (i4 + (this.f2084U * (this.f2080Q - i4)));
                requestLayout();
            }
            int i5 = this.f2083T;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.f2079P;
                L = (int) (i6 + (this.f2084U * (this.f2081R - i6)));
                requestLayout();
            }
            setMeasuredDimension(I, L);
        }
        m41962o();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo38294a(View view, View view2, int i, int i2) {
        MotionScene sVar = this.f2119i;
        return (sVar == null || sVar.f2575f == null || this.f2119i.f2575f.m41541j() == null || (this.f2119i.f2575f.m41541j().m41467h() & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38300a(View view, int i) {
        MotionScene sVar = this.f2119i;
        if (sVar != null) {
            float f = this.f2072E;
            float f2 = this.f2075H;
            sVar.m41607b(f / f2, this.f2073F / f2);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo38297a(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (!(!this.f2071D && i == 0 && i2 == 0)) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.f2071D = false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38296a(final View view, int i, int i2, int[] iArr, int i3) {
        TouchResponse j;
        int f;
        MotionScene sVar = this.f2119i;
        if (sVar != null && sVar.f2575f != null && this.f2119i.f2575f.m41537l()) {
            MotionScene.C0344a aVar = this.f2119i.f2575f;
            if (aVar == null || !aVar.m41537l() || (j = aVar.m41541j()) == null || (f = j.m41471f()) == -1 || view.getId() == f) {
                MotionScene sVar2 = this.f2119i;
                if (sVar2 != null && sVar2.m41574m()) {
                    float f2 = this.f2124n;
                    if ((f2 == 1.0f || f2 == 0.0f) && view.canScrollVertically(-1)) {
                        return;
                    }
                }
                if (!(aVar.m41541j() == null || (this.f2119i.f2575f.m41541j().m41467h() & 1) == 0)) {
                    float c = this.f2119i.m41595c(i, i2);
                    if ((this.f2125o <= 0.0f && c < 0.0f) || (this.f2125o >= 1.0f && c > 0.0f)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            view.setNestedScrollingEnabled(false);
                            view.post(new Runnable() { // from class: androidx.constraintlayout.motion.widget.MotionLayout.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    view.setNestedScrollingEnabled(true);
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
                float f3 = this.f2124n;
                long nanoTime = getNanoTime();
                float f4 = i;
                this.f2072E = f4;
                float f5 = i2;
                this.f2073F = f5;
                this.f2075H = (float) ((nanoTime - this.f2074G) * 1.0E-9d);
                this.f2074G = nanoTime;
                this.f2119i.m41629a(f4, f5);
                if (f3 != this.f2124n) {
                    iArr[0] = i;
                    iArr[1] = i2;
                }
                m42001a(false);
                if (iArr[0] != 0 || iArr[1] != 0) {
                    this.f2071D = true;
                }
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$b */
    /* loaded from: classes.dex */
    private class C0313b {

        /* renamed from: u */
        private static final int f2140u = 16;

        /* renamed from: a */
        float[] f2141a;

        /* renamed from: d */
        Path f2144d;

        /* renamed from: p */
        int f2156p;

        /* renamed from: s */
        int f2159s;

        /* renamed from: j */
        final int f2150j = -21965;

        /* renamed from: k */
        final int f2151k = -2067046;

        /* renamed from: l */
        final int f2152l = -13391360;

        /* renamed from: m */
        final int f2153m = 1996488704;

        /* renamed from: n */
        final int f2154n = 10;

        /* renamed from: q */
        Rect f2157q = new Rect();

        /* renamed from: r */
        boolean f2158r = false;

        /* renamed from: e */
        Paint f2145e = new Paint();

        /* renamed from: f */
        Paint f2146f = new Paint();

        /* renamed from: g */
        Paint f2147g = new Paint();

        /* renamed from: h */
        Paint f2148h = new Paint();

        /* renamed from: v */
        private float[] f2161v = new float[8];

        /* renamed from: i */
        Paint f2149i = new Paint();

        /* renamed from: o */
        DashPathEffect f2155o = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);

        /* renamed from: c */
        float[] f2143c = new float[100];

        /* renamed from: b */
        int[] f2142b = new int[50];

        public C0313b() {
            this.f2159s = 1;
            this.f2145e.setAntiAlias(true);
            this.f2145e.setColor(-21965);
            this.f2145e.setStrokeWidth(2.0f);
            this.f2145e.setStyle(Paint.Style.STROKE);
            this.f2146f.setAntiAlias(true);
            this.f2146f.setColor(-2067046);
            this.f2146f.setStrokeWidth(2.0f);
            this.f2146f.setStyle(Paint.Style.STROKE);
            this.f2147g.setAntiAlias(true);
            this.f2147g.setColor(-13391360);
            this.f2147g.setStrokeWidth(2.0f);
            this.f2147g.setStyle(Paint.Style.STROKE);
            this.f2148h.setAntiAlias(true);
            this.f2148h.setColor(-13391360);
            this.f2148h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f2149i.setAntiAlias(true);
            this.f2147g.setPathEffect(this.f2155o);
            if (this.f2158r) {
                this.f2145e.setStrokeWidth(8.0f);
                this.f2149i.setStrokeWidth(8.0f);
                this.f2146f.setStrokeWidth(8.0f);
                this.f2159s = 4;
            }
        }

        /* renamed from: a */
        public void m41951a(Canvas canvas, HashMap<View, MotionController> hashMap, int i, int i2) {
            if (!(hashMap == null || hashMap.size() == 0)) {
                canvas.save();
                if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                    String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f2107ao) + ":" + MotionLayout.this.getProgress();
                    canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f2148h);
                    canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f2145e);
                }
                for (MotionController pVar : hashMap.values()) {
                    int e = pVar.m41653e();
                    if (i2 > 0 && e == 0) {
                        e = 1;
                    }
                    if (e != 0) {
                        this.f2156p = pVar.m41666a(this.f2143c, this.f2142b);
                        if (e >= 1) {
                            int i3 = i / 16;
                            float[] fArr = this.f2141a;
                            if (fArr == null || fArr.length != i3 * 2) {
                                this.f2141a = new float[i3 * 2];
                                this.f2144d = new Path();
                            }
                            int i4 = this.f2159s;
                            canvas.translate(i4, i4);
                            this.f2145e.setColor(1996488704);
                            this.f2149i.setColor(1996488704);
                            this.f2146f.setColor(1996488704);
                            this.f2147g.setColor(1996488704);
                            pVar.m41667a(this.f2141a, i3);
                            m41953a(canvas, e, this.f2156p, pVar);
                            this.f2145e.setColor(-21965);
                            this.f2146f.setColor(-2067046);
                            this.f2149i.setColor(-2067046);
                            this.f2147g.setColor(-13391360);
                            int i5 = this.f2159s;
                            canvas.translate(-i5, -i5);
                            m41953a(canvas, e, this.f2156p, pVar);
                            if (e == 5) {
                                m41952a(canvas, pVar);
                            }
                        }
                    }
                }
                canvas.restore();
            }
        }

        /* renamed from: a */
        public void m41953a(Canvas canvas, int i, int i2, MotionController pVar) {
            if (i == 4) {
                m41946c(canvas);
            }
            if (i == 2) {
                m41949b(canvas);
            }
            if (i == 3) {
                m41945d(canvas);
            }
            m41957a(canvas);
            m41947b(canvas, i, i2, pVar);
        }

        /* renamed from: a */
        private void m41957a(Canvas canvas) {
            canvas.drawLines(this.f2141a, this.f2145e);
        }

        /* renamed from: b */
        private void m41947b(Canvas canvas, int i, int i2, MotionController pVar) {
            int i3;
            int i4;
            float f;
            float f2;
            int i5;
            if (pVar.f2512n != null) {
                i4 = pVar.f2512n.getWidth();
                i3 = pVar.f2512n.getHeight();
            } else {
                i4 = 0;
                i3 = 0;
            }
            for (int i6 = 1; i6 < i2 - 1; i6++) {
                if (i != 4 || this.f2142b[i6 - 1] != 0) {
                    float[] fArr = this.f2143c;
                    int i7 = i6 * 2;
                    float f3 = fArr[i7];
                    float f4 = fArr[i7 + 1];
                    this.f2144d.reset();
                    this.f2144d.moveTo(f3, f4 + 10.0f);
                    this.f2144d.lineTo(f3 + 10.0f, f4);
                    this.f2144d.lineTo(f3, f4 - 10.0f);
                    this.f2144d.lineTo(f3 - 10.0f, f4);
                    this.f2144d.close();
                    int i8 = i6 - 1;
                    pVar.m41680a(i8);
                    if (i == 4) {
                        int[] iArr = this.f2142b;
                        if (iArr[i8] == 1) {
                            m41956a(canvas, f3 - 0.0f, f4 - 0.0f);
                            f2 = f4;
                            f = f3;
                            i5 = 3;
                        } else if (iArr[i8] == 2) {
                            m41948b(canvas, f3 - 0.0f, f4 - 0.0f);
                            f2 = f4;
                            f = f3;
                            i5 = 3;
                        } else if (iArr[i8] == 3) {
                            i5 = 3;
                            f2 = f4;
                            f = f3;
                            m41954a(canvas, f3 - 0.0f, f4 - 0.0f, i4, i3);
                        } else {
                            f2 = f4;
                            f = f3;
                            i5 = 3;
                        }
                        canvas.drawPath(this.f2144d, this.f2149i);
                    } else {
                        f2 = f4;
                        f = f3;
                        i5 = 3;
                    }
                    if (i == 2) {
                        m41956a(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == i5) {
                        m41948b(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 6) {
                        m41954a(canvas, f - 0.0f, f2 - 0.0f, i4, i3);
                    }
                    canvas.drawPath(this.f2144d, this.f2149i);
                }
            }
            float[] fArr2 = this.f2141a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f2146f);
                float[] fArr3 = this.f2141a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f2146f);
            }
        }

        /* renamed from: a */
        private void m41955a(Canvas canvas, float f, float f2, float f3, float f4) {
            canvas.drawRect(f, f2, f3, f4, this.f2147g);
            canvas.drawLine(f, f2, f3, f4, this.f2147g);
        }

        /* renamed from: b */
        private void m41949b(Canvas canvas) {
            float[] fArr = this.f2141a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f2147g);
        }

        /* renamed from: c */
        private void m41946c(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.f2156p; i++) {
                if (this.f2142b[i] == 1) {
                    z = true;
                }
                if (this.f2142b[i] == 2) {
                    z2 = true;
                }
            }
            if (z) {
                m41949b(canvas);
            }
            if (z2) {
                m41945d(canvas);
            }
        }

        /* renamed from: a */
        private void m41956a(Canvas canvas, float f, float f2) {
            float[] fArr = this.f2141a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (hypot * hypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float hypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
            m41950a(str, this.f2148h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.f2157q.width() / 2), -20.0f, this.f2148h);
            canvas.drawLine(f, f2, f10, f11, this.f2147g);
        }

        /* renamed from: a */
        void m41950a(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f2157q);
        }

        /* renamed from: d */
        private void m41945d(Canvas canvas) {
            float[] fArr = this.f2141a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.f2147g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.f2147g);
        }

        /* renamed from: b */
        private void m41948b(Canvas canvas, float f, float f2) {
            float[] fArr = this.f2141a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float min = Math.min(f3, f5);
            float max = Math.max(f4, f6);
            float min2 = f - Math.min(f3, f5);
            float max2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            m41950a(str, this.f2148h);
            canvas.drawText(str, ((min2 / 2.0f) - (this.f2157q.width() / 2)) + min, f2 - 20.0f, this.f2148h);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.f2147g);
            String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            m41950a(str2, this.f2148h);
            canvas.drawText(str2, f + 5.0f, max - ((max2 / 2.0f) - (this.f2157q.height() / 2)), this.f2148h);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.f2147g);
        }

        /* renamed from: a */
        private void m41954a(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) ((((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i)) + 0.5d)) / 100.0f);
            m41950a(str, this.f2148h);
            canvas.drawText(str, ((f / 2.0f) - (this.f2157q.width() / 2)) + 0.0f, f2 - 20.0f, this.f2148h);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.f2147g);
            String str2 = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2)) + 0.5d)) / 100.0f);
            m41950a(str2, this.f2148h);
            canvas.drawText(str2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.f2157q.height() / 2)), this.f2148h);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.f2147g);
        }

        /* renamed from: a */
        private void m41952a(Canvas canvas, MotionController pVar) {
            this.f2144d.reset();
            for (int i = 0; i <= 50; i++) {
                pVar.m41681a(i / 50, this.f2161v, 0);
                Path path = this.f2144d;
                float[] fArr = this.f2161v;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f2144d;
                float[] fArr2 = this.f2161v;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f2144d;
                float[] fArr3 = this.f2161v;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f2144d;
                float[] fArr4 = this.f2161v;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f2144d.close();
            }
            this.f2145e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f2144d, this.f2145e);
            canvas.translate(-2.0f, -2.0f);
            this.f2145e.setColor(SupportMenu.f4723f);
            canvas.drawPath(this.f2144d, this.f2145e);
        }
    }

    /* renamed from: n */
    private void m41963n() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            Log.v(f2062g, " " + Debug.m41911a() + " " + Debug.m41906a((View) this) + " " + Debug.m41909a(getContext(), this.f2122l) + " " + Debug.m41906a(childAt) + childAt.getLeft() + " " + childAt.getTop());
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        long j;
        m42001a(false);
        super.dispatchDraw(canvas);
        if (this.f2119i != null) {
            if ((this.f2129v & 1) == 1 && !isInEditMode()) {
                this.f2094aH++;
                long nanoTime = getNanoTime();
                long j2 = this.f2095aI;
                if (j2 != -1) {
                    if (nanoTime - j2 > 200000000) {
                        this.f2096aJ = ((int) ((this.f2094aH / (((float) j) * 1.0E-9f)) * 100.0f)) / 100.0f;
                        this.f2094aH = 0;
                        this.f2095aI = nanoTime;
                    }
                } else {
                    this.f2095aI = nanoTime;
                }
                Paint paint = new Paint();
                paint.setTextSize(42.0f);
                StringBuilder sb = new StringBuilder();
                sb.append(this.f2096aJ + " fps " + Debug.m41903a(this, this.f2106an) + " -> ");
                sb.append(Debug.m41903a(this, this.f2107ao));
                sb.append(" (progress: ");
                sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
                sb.append(" ) state=");
                int i = this.f2122l;
                sb.append(i == -1 ? "undefined" : Debug.m41903a(this, i));
                String sb2 = sb.toString();
                paint.setColor(ViewCompat.f5179s);
                canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
                paint.setColor(-7864184);
                canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
            }
            if (this.f2129v > 1) {
                if (this.f2130x == null) {
                    this.f2130x = new C0313b();
                }
                this.f2130x.m41951a(canvas, this.f2123m, this.f2119i.m41583g(), this.f2129v);
            }
        }
    }

    /* renamed from: o */
    private void m41962o() {
        boolean z;
        float signum = Math.signum(this.f2126p - this.f2125o);
        long nanoTime = getNanoTime();
        float f = this.f2125o + (!(this.f2120j instanceof StopLogic) ? ((((float) (nanoTime - this.f2113au)) * signum) * 1.0E-9f) / this.f2112at : 0.0f);
        if (this.f2114av) {
            f = this.f2126p;
        }
        int i = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
        if ((i <= 0 || f < this.f2126p) && (signum > 0.0f || f > this.f2126p)) {
            z = false;
        } else {
            f = this.f2126p;
            z = true;
        }
        Interpolator interpolator = this.f2120j;
        if (interpolator != null && !z) {
            if (this.f2118az) {
                f = interpolator.getInterpolation(((float) (nanoTime - this.f2111as)) * 1.0E-9f);
            } else {
                f = interpolator.getInterpolation(f);
            }
        }
        if ((i > 0 && f >= this.f2126p) || (signum <= 0.0f && f <= this.f2126p)) {
            f = this.f2126p;
        }
        this.f2084U = f;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            MotionController pVar = this.f2123m.get(childAt);
            if (pVar != null) {
                pVar.m41674a(childAt, f, nanoTime2, this.f2099aM);
            }
        }
        if (this.f2077N) {
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42001a(boolean z) {
        float f;
        boolean z2;
        float f2;
        int i;
        if (this.f2113au == -1) {
            this.f2113au = getNanoTime();
        }
        float f3 = this.f2125o;
        if (f3 > 0.0f && f3 < 1.0f) {
            this.f2122l = -1;
        }
        boolean z3 = false;
        if (this.f2090aD || (this.f2127q && (z || this.f2126p != this.f2125o))) {
            float signum = Math.signum(this.f2126p - this.f2125o);
            long nanoTime = getNanoTime();
            if (!(this.f2120j instanceof MotionInterpolator)) {
                f = ((((float) (nanoTime - this.f2113au)) * signum) * 1.0E-9f) / this.f2112at;
                this.f2121k = f;
            } else {
                f = 0.0f;
            }
            float f4 = this.f2125o + f;
            if (this.f2114av) {
                f4 = this.f2126p;
            }
            int i2 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
            if ((i2 <= 0 || f4 < this.f2126p) && (signum > 0.0f || f4 > this.f2126p)) {
                z2 = false;
            } else {
                f4 = this.f2126p;
                this.f2127q = false;
                z2 = true;
            }
            this.f2125o = f4;
            this.f2124n = f4;
            this.f2113au = nanoTime;
            Interpolator interpolator = this.f2120j;
            if (interpolator != null && !z2) {
                if (this.f2118az) {
                    float interpolation = interpolator.getInterpolation(((float) (nanoTime - this.f2111as)) * 1.0E-9f);
                    this.f2125o = interpolation;
                    this.f2113au = nanoTime;
                    Interpolator interpolator2 = this.f2120j;
                    if (interpolator2 instanceof MotionInterpolator) {
                        float a = ((MotionInterpolator) interpolator2).mo41650a();
                        this.f2121k = a;
                        if (Math.abs(a) * this.f2112at <= f2055aP) {
                            this.f2127q = false;
                        }
                        if (a > 0.0f && interpolation >= 1.0f) {
                            this.f2125o = 1.0f;
                            this.f2127q = false;
                            interpolation = 1.0f;
                        }
                        if (a >= 0.0f || interpolation > 0.0f) {
                            f4 = interpolation;
                        } else {
                            this.f2125o = 0.0f;
                            this.f2127q = false;
                            f4 = 0.0f;
                        }
                    } else {
                        f4 = interpolation;
                    }
                } else {
                    float interpolation2 = interpolator.getInterpolation(f4);
                    Interpolator interpolator3 = this.f2120j;
                    if (interpolator3 instanceof MotionInterpolator) {
                        this.f2121k = ((MotionInterpolator) interpolator3).mo41650a();
                    } else {
                        this.f2121k = ((interpolator3.getInterpolation(f4 + f) - interpolation2) * signum) / f;
                    }
                    f4 = interpolation2;
                }
            }
            if (Math.abs(this.f2121k) > f2055aP) {
                setState(EnumC0319h.MOVING);
            }
            if ((i2 <= 0 || f4 < this.f2126p) && (signum > 0.0f || f4 > this.f2126p)) {
                f2 = 1.0f;
            } else {
                f4 = this.f2126p;
                this.f2127q = false;
                f2 = 1.0f;
            }
            int i3 = (f4 > f2 ? 1 : (f4 == f2 ? 0 : -1));
            if (i3 >= 0 || f4 <= 0.0f) {
                this.f2127q = false;
                setState(EnumC0319h.FINISHED);
            }
            int childCount = getChildCount();
            this.f2090aD = false;
            long nanoTime2 = getNanoTime();
            this.f2084U = f4;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                MotionController pVar = this.f2123m.get(childAt);
                if (pVar != null) {
                    this.f2090aD = pVar.m41674a(childAt, f4, nanoTime2, this.f2099aM) | this.f2090aD;
                }
            }
            boolean z4 = (i2 > 0 && f4 >= this.f2126p) || (signum <= 0.0f && f4 <= this.f2126p);
            if (!this.f2090aD && !this.f2127q && z4) {
                setState(EnumC0319h.FINISHED);
            }
            if (this.f2077N) {
                requestLayout();
            }
            this.f2090aD = (!z4) | this.f2090aD;
            if (!(f4 > 0.0f || (i = this.f2106an) == -1 || this.f2122l == i)) {
                this.f2122l = i;
                this.f2119i.m41594c(i).m40518e(this);
                setState(EnumC0319h.FINISHED);
                z3 = true;
            }
            if (f4 >= 1.0d) {
                int i5 = this.f2122l;
                int i6 = this.f2107ao;
                if (i5 != i6) {
                    this.f2122l = i6;
                    this.f2119i.m41594c(i6).m40518e(this);
                    setState(EnumC0319h.FINISHED);
                    z3 = true;
                }
            }
            if (this.f2090aD || this.f2127q) {
                invalidate();
            } else if ((i2 > 0 && i3 == 0) || (signum < 0.0f && f4 == 0.0f)) {
                setState(EnumC0319h.FINISHED);
            }
            if ((!this.f2090aD && this.f2127q && i2 > 0 && i3 == 0) || (signum < 0.0f && f4 == 0.0f)) {
                m41987d();
            }
        }
        float f5 = this.f2125o;
        if (f5 >= 1.0f) {
            if (this.f2122l != this.f2107ao) {
                z3 = true;
            }
            this.f2122l = this.f2107ao;
        } else if (f5 <= 0.0f) {
            if (this.f2122l != this.f2106an) {
                z3 = true;
            }
            this.f2122l = this.f2106an;
        }
        this.f2102aQ |= z3;
        if (z3 && !this.f2100aN) {
            requestLayout();
        }
        this.f2124n = this.f2125o;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f2100aN = true;
        try {
            if (this.f2119i == null) {
                super.onLayout(z, i, i2, i3, i4);
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (!(this.f2069B == i5 && this.f2070C == i6)) {
                m41975g();
                m42001a(true);
            }
            this.f2069B = i5;
            this.f2070C = i6;
            this.f2132z = i5;
            this.f2068A = i6;
        } finally {
            this.f2100aN = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: c */
    protected void mo40675c(int i) {
        this.f3470af = null;
    }

    /* renamed from: b */
    private void m41996b(AttributeSet attributeSet) {
        MotionScene sVar;
        f2063h = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416R.styleable.MotionLayout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.MotionLayout_layoutDescription) {
                    this.f2119i = new MotionScene(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == C0416R.styleable.MotionLayout_currentState) {
                    this.f2122l = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == C0416R.styleable.MotionLayout_motionProgress) {
                    this.f2126p = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f2127q = true;
                } else if (index == C0416R.styleable.MotionLayout_applyMotionScene) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == C0416R.styleable.MotionLayout_showPaths) {
                    if (this.f2129v == 0) {
                        this.f2129v = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == C0416R.styleable.MotionLayout_motionDebug) {
                    this.f2129v = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.f2119i == null) {
                Log.e(f2062g, "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.f2119i = null;
            }
        }
        if (this.f2129v != 0) {
            m41961p();
        }
        if (this.f2122l == -1 && (sVar = this.f2119i) != null) {
            this.f2122l = sVar.m41591d();
            this.f2106an = this.f2119i.m41591d();
            this.f2107ao = this.f2119i.m41587e();
        }
    }

    public void setScene(MotionScene sVar) {
        this.f2119i = sVar;
        this.f2119i.m41610a(m40673j());
        m41975g();
    }

    /* renamed from: p */
    private void m41961p() {
        MotionScene sVar = this.f2119i;
        if (sVar == null) {
            Log.e(f2062g, "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int d = sVar.m41591d();
        MotionScene sVar2 = this.f2119i;
        m41997b(d, sVar2.m41594c(sVar2.m41591d()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator<MotionScene.C0344a> it = this.f2119i.m41630a().iterator();
        while (it.hasNext()) {
            MotionScene.C0344a next = it.next();
            if (next == this.f2119i.f2575f) {
                Log.v(f2062g, "CHECK: CURRENT");
            }
            m42003a(next);
            int e = next.m41551e();
            int d2 = next.m41554d();
            String a = Debug.m41909a(getContext(), e);
            String a2 = Debug.m41909a(getContext(), d2);
            if (sparseIntArray.get(e) == d2) {
                Log.e(f2062g, "CHECK: two transitions with the same start and end " + a + "->" + a2);
            }
            if (sparseIntArray2.get(d2) == e) {
                Log.e(f2062g, "CHECK: you can't have reverse transitions" + a + "->" + a2);
            }
            sparseIntArray.put(e, d2);
            sparseIntArray2.put(d2, e);
            if (this.f2119i.m41594c(e) == null) {
                Log.e(f2062g, " no such constraintSetStart " + a);
            }
            if (this.f2119i.m41594c(d2) == null) {
                Log.e(f2062g, " no such constraintSetEnd " + a);
            }
        }
    }

    /* renamed from: b */
    private void m41997b(int i, ConstraintSet cVar) {
        String a = Debug.m41909a(getContext(), i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            if (id == -1) {
                Log.w(f2062g, "CHECK: " + a + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (cVar.m40502k(id) == null) {
                Log.w(f2062g, "CHECK: " + a + " NO CONSTRAINTS for " + Debug.m41906a(childAt));
            }
        }
        int[] b = cVar.m40560b();
        for (int i3 = 0; i3 < b.length; i3++) {
            int i4 = b[i3];
            String a2 = Debug.m41909a(getContext(), i4);
            if (findViewById(b[i3]) == null) {
                Log.w(f2062g, "CHECK: " + a + " NO View matches id " + a2);
            }
            if (cVar.m40522e(i4) == -1) {
                Log.w(f2062g, "CHECK: " + a + "(" + a2 + ") no LAYOUT_HEIGHT");
            }
            if (cVar.m40517f(i4) == -1) {
                Log.w(f2062g, "CHECK: " + a + "(" + a2 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    /* renamed from: a */
    private void m42003a(MotionScene.C0344a aVar) {
        Log.v(f2062g, "CHECK: transition = " + aVar.m41569a(getContext()));
        Log.v(f2062g, "CHECK: transition.setDuration = " + aVar.m41549f());
        if (aVar.m41551e() == aVar.m41554d()) {
            Log.e(f2062g, "CHECK: start and end constraint set should not be the same!");
        }
    }

    public void setDebugMode(int i) {
        this.f2129v = i;
        invalidate();
    }

    /* renamed from: b */
    public void m41992b(boolean z) {
        this.f2129v = z ? 2 : 1;
        invalidate();
    }

    /* renamed from: a */
    private boolean m42017a(float f, float f2, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m42017a(view.getLeft() + f, view.getTop() + f2, viewGroup.getChildAt(i), motionEvent)) {
                    return true;
                }
            }
        }
        this.f2103aR.set(view.getLeft() + f, view.getTop() + f2, f + view.getRight(), f2 + view.getBottom());
        if (motionEvent.getAction() == 0) {
            if (this.f2103aR.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionScene.C0344a aVar;
        TouchResponse j;
        int f;
        RectF a;
        MotionScene sVar = this.f2119i;
        if (sVar != null && this.f2110ar && (aVar = sVar.f2575f) != null && aVar.m41537l() && (j = aVar.m41541j()) != null && ((motionEvent.getAction() != 0 || (a = j.m41483a(this, new RectF())) == null || a.contains(motionEvent.getX(), motionEvent.getY())) && (f = j.m41471f()) != -1)) {
            View view = this.f2104aS;
            if (view == null || view.getId() != f) {
                this.f2104aS = findViewById(f);
            }
            View view2 = this.f2104aS;
            if (view2 != null) {
                this.f2103aR.set(view2.getLeft(), this.f2104aS.getTop(), this.f2104aS.getRight(), this.f2104aS.getBottom());
                if (this.f2103aR.contains(motionEvent.getX(), motionEvent.getY()) && !m42017a(0.0f, 0.0f, this.f2104aS, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionScene sVar = this.f2119i;
        if (sVar == null || !this.f2110ar || !sVar.m41596c()) {
            return super.onTouchEvent(motionEvent);
        }
        MotionScene.C0344a aVar = this.f2119i.f2575f;
        if (aVar != null && !aVar.m41537l()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f2119i.m41619a(motionEvent, getCurrentState(), this);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        MotionScene sVar = this.f2119i;
        if (!(sVar == null || (i = this.f2122l) == -1)) {
            ConstraintSet c = sVar.m41594c(i);
            this.f2119i.m41602b(this);
            if (c != null) {
                c.m40534c(this);
            }
            this.f2106an = this.f2122l;
        }
        m41987d();
        C0317f fVar = this.f2101aO;
        if (fVar != null) {
            fVar.m41922a();
            return;
        }
        MotionScene sVar2 = this.f2119i;
        if (sVar2 != null && sVar2.f2575f != null && this.f2119i.f2575f.m41561b() == 4) {
            m41991c();
            setState(EnumC0319h.SETUP);
            setState(EnumC0319h.MOVING);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        MotionScene sVar = this.f2119i;
        if (sVar != null) {
            sVar.m41610a(m40673j());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m41987d() {
        MotionScene sVar = this.f2119i;
        if (sVar != null) {
            if (sVar.m41601b(this, this.f2122l)) {
                requestLayout();
                return;
            }
            int i = this.f2122l;
            if (i != -1) {
                this.f2119i.m41615a(this, i);
            }
            if (this.f2119i.m41596c()) {
                this.f2119i.m41575l();
            }
        }
    }

    public int getCurrentState() {
        return this.f2122l;
    }

    public float getProgress() {
        return this.f2125o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42015a(int i, float f, float f2, float f3, float[] fArr) {
        String str;
        HashMap<View, MotionController> hashMap = this.f2123m;
        View g = m40674g(i);
        MotionController pVar = hashMap.get(g);
        if (pVar != null) {
            pVar.m41684a(f, f2, f3, fArr);
            float y = g.getY();
            float f4 = this.f2117ay;
            int i2 = ((f - this.f2116ax) > 0.0f ? 1 : ((f - this.f2116ax) == 0.0f ? 0 : -1));
            this.f2116ax = f;
            this.f2117ay = y;
            return;
        }
        if (g == null) {
            str = "" + i;
        } else {
            str = g.getContext().getResources().getResourceName(i);
        }
        Log.w(f2062g, "WARNING could not find view id " + str);
    }

    public long getTransitionTimeMs() {
        MotionScene sVar = this.f2119i;
        if (sVar != null) {
            this.f2112at = sVar.m41583g() / 1000.0f;
        }
        return this.f2112at * 1000.0f;
    }

    public void setTransitionListener(AbstractC0318g gVar) {
        this.f2115aw = gVar;
    }

    /* renamed from: a */
    public void m42009a(AbstractC0318g gVar) {
        if (this.f2093aG == null) {
            this.f2093aG = new ArrayList<>();
        }
        this.f2093aG.add(gVar);
    }

    /* renamed from: b */
    public boolean m41995b(AbstractC0318g gVar) {
        ArrayList<AbstractC0318g> arrayList = this.f2093aG;
        if (arrayList == null) {
            return false;
        }
        return arrayList.remove(gVar);
    }

    /* renamed from: a */
    public void m42011a(int i, boolean z, float f) {
        AbstractC0318g gVar = this.f2115aw;
        if (gVar != null) {
            gVar.mo41463a(this, i, z, f);
        }
        ArrayList<AbstractC0318g> arrayList = this.f2093aG;
        if (arrayList != null) {
            Iterator<AbstractC0318g> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo41463a(this, i, z, f);
            }
        }
    }

    /* renamed from: q */
    private void m41960q() {
        ArrayList<AbstractC0318g> arrayList;
        if ((this.f2115aw != null || ((arrayList = this.f2093aG) != null && !arrayList.isEmpty())) && this.f2098aL != this.f2124n) {
            if (this.f2097aK != -1) {
                AbstractC0318g gVar = this.f2115aw;
                if (gVar != null) {
                    gVar.mo41465a(this, this.f2106an, this.f2107ao);
                }
                ArrayList<AbstractC0318g> arrayList2 = this.f2093aG;
                if (arrayList2 != null) {
                    Iterator<AbstractC0318g> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().mo41465a(this, this.f2106an, this.f2107ao);
                    }
                }
                this.f2076I = true;
            }
            this.f2097aK = -1;
            float f = this.f2124n;
            this.f2098aL = f;
            AbstractC0318g gVar2 = this.f2115aw;
            if (gVar2 != null) {
                gVar2.mo41464a(this, this.f2106an, this.f2107ao, f);
            }
            ArrayList<AbstractC0318g> arrayList3 = this.f2093aG;
            if (arrayList3 != null) {
                Iterator<AbstractC0318g> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    it2.next().mo41464a(this, this.f2106an, this.f2107ao, this.f2124n);
                }
            }
            this.f2076I = true;
        }
    }

    /* renamed from: e */
    protected void m41983e() {
        int i;
        ArrayList<AbstractC0318g> arrayList;
        if ((this.f2115aw != null || ((arrayList = this.f2093aG) != null && !arrayList.isEmpty())) && this.f2097aK == -1) {
            this.f2097aK = this.f2122l;
            if (!this.f2105aa.isEmpty()) {
                ArrayList<Integer> arrayList2 = this.f2105aa;
                i = arrayList2.get(arrayList2.size() - 1).intValue();
            } else {
                i = -1;
            }
            int i2 = this.f2122l;
            if (!(i == i2 || i2 == -1)) {
                this.f2105aa.add(Integer.valueOf(i2));
            }
        }
        m41959r();
    }

    /* renamed from: r */
    private void m41959r() {
        ArrayList<AbstractC0318g> arrayList;
        if (this.f2115aw != null || ((arrayList = this.f2093aG) != null && !arrayList.isEmpty())) {
            this.f2076I = false;
            Iterator<Integer> it = this.f2105aa.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                AbstractC0318g gVar = this.f2115aw;
                if (gVar != null) {
                    gVar.mo41466a(this, next.intValue());
                }
                ArrayList<AbstractC0318g> arrayList2 = this.f2093aG;
                if (arrayList2 != null) {
                    Iterator<AbstractC0318g> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo41466a(this, next.intValue());
                    }
                }
            }
            this.f2105aa.clear();
        }
    }

    public DesignTool getDesignTool() {
        if (this.f2089aC == null) {
            this.f2089aC = new DesignTool(this);
        }
        return this.f2089aC;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f2093aG == null) {
                this.f2093aG = new ArrayList<>();
            }
            this.f2093aG.add(motionHelper);
            if (motionHelper.m42024a()) {
                if (this.f2091aE == null) {
                    this.f2091aE = new ArrayList<>();
                }
                this.f2091aE.add(motionHelper);
            }
            if (motionHelper.m42022b()) {
                if (this.f2092aF == null) {
                    this.f2092aF = new ArrayList<>();
                }
                this.f2092aF.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f2091aE;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f2092aF;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public void setOnShow(float f) {
        ArrayList<MotionHelper> arrayList = this.f2091aE;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f2091aE.get(i).setProgress(f);
            }
        }
    }

    public void setOnHide(float f) {
        ArrayList<MotionHelper> arrayList = this.f2092aF;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f2092aF.get(i).setProgress(f);
            }
        }
    }

    public int[] getConstraintSetIds() {
        MotionScene sVar = this.f2119i;
        if (sVar == null) {
            return null;
        }
        return sVar.m41608b();
    }

    /* renamed from: d */
    public ConstraintSet m41986d(int i) {
        MotionScene sVar = this.f2119i;
        if (sVar == null) {
            return null;
        }
        return sVar.m41594c(i);
    }

    @Deprecated
    /* renamed from: f */
    public void m41979f() {
        Log.e(f2062g, "This method is deprecated. Please call rebuildScene() instead.");
        m41975g();
    }

    /* renamed from: g */
    public void m41975g() {
        this.f2086W.m41944a();
        invalidate();
    }

    /* renamed from: a */
    public void m42013a(int i, ConstraintSet cVar) {
        MotionScene sVar = this.f2119i;
        if (sVar != null) {
            sVar.m41624a(i, cVar);
        }
        m41972h();
        if (this.f2122l == i) {
            cVar.m40534c(this);
        }
    }

    /* renamed from: h */
    public void m41972h() {
        this.f2086W.m41939a(this.f3468ad, this.f2119i.m41594c(this.f2106an), this.f2119i.m41594c(this.f2107ao));
        m41975g();
    }

    public ArrayList<MotionScene.C0344a> getDefinedTransitions() {
        MotionScene sVar = this.f2119i;
        if (sVar == null) {
            return null;
        }
        return sVar.m41630a();
    }

    public int getStartState() {
        return this.f2106an;
    }

    public int getEndState() {
        return this.f2107ao;
    }

    public float getTargetPosition() {
        return this.f2126p;
    }

    public void setTransitionDuration(int i) {
        MotionScene sVar = this.f2119i;
        if (sVar == null) {
            Log.e(f2062g, "MotionScene not defined");
        } else {
            sVar.m41586e(i);
        }
    }

    /* renamed from: e */
    public MotionScene.C0344a m41982e(int i) {
        return this.f2119i.m41606b(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m42002a(String str) {
        MotionScene sVar = this.f2119i;
        if (sVar == null) {
            return 0;
        }
        return sVar.m41598b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public String m41978f(int i) {
        MotionScene sVar = this.f2119i;
        if (sVar == null) {
            return null;
        }
        return sVar.m41584f(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m41988c(boolean z) {
        MotionScene sVar = this.f2119i;
        if (sVar != null) {
            sVar.m41597b(z);
        }
    }

    public void setInteractionEnabled(boolean z) {
        this.f2110ar = z;
    }

    /* renamed from: i */
    public boolean m41969i() {
        return this.f2110ar;
    }

    /* renamed from: a */
    private void m42007a(MotionLayout motionLayout, int i, int i2) {
        AbstractC0318g gVar = this.f2115aw;
        if (gVar != null) {
            gVar.mo41465a(this, i, i2);
        }
        ArrayList<AbstractC0318g> arrayList = this.f2093aG;
        if (arrayList != null) {
            Iterator<AbstractC0318g> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo41465a(motionLayout, i, i2);
            }
        }
    }
}
