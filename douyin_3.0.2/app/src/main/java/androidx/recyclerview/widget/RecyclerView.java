package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.p029h.Preconditions;
import androidx.core.p030os.TraceCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.p031a.AccessibilityEventCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.C0785R;
import androidx.recyclerview.widget.AdapterHelper;
import androidx.recyclerview.widget.ChildHelper;
import androidx.recyclerview.widget.GapWorker;
import androidx.recyclerview.widget.ViewBoundsCheck;
import androidx.recyclerview.widget.ViewInfoStore;
import com.alipay.sdk.util.C1493g;
import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, NestedScrollingChild2 {

    /* renamed from: S */
    public static final int f5994S = 0;

    /* renamed from: T */
    public static final int f5995T = 1;

    /* renamed from: U */
    public static final int f5996U = 2;

    /* renamed from: V */
    static final long f5997V = Long.MAX_VALUE;

    /* renamed from: a */
    static final String f5998a = "RecyclerView";

    /* renamed from: aK */
    private static final int f5999aK = -1;

    /* renamed from: ak */
    static final Interpolator f6000ak;

    /* renamed from: al */
    private static final int[] f6001al = {16843830};

    /* renamed from: am */
    private static final int[] f6002am = {16842987};

    /* renamed from: an */
    private static final boolean f6003an;

    /* renamed from: ao */
    private static final boolean f6004ao;

    /* renamed from: ap */
    private static final String f6005ap = "RV OnLayout";

    /* renamed from: aq */
    private static final String f6006aq = "RV FullInvalidate";

    /* renamed from: ar */
    private static final String f6007ar = "RV PartialInvalidate";

    /* renamed from: as */
    private static final Class<?>[] f6008as;

    /* renamed from: b */
    static final boolean f6009b = false;

    /* renamed from: c */
    static final boolean f6010c = false;

    /* renamed from: d */
    static final boolean f6011d;

    /* renamed from: e */
    static final boolean f6012e;

    /* renamed from: f */
    static final boolean f6013f;

    /* renamed from: g */
    static final boolean f6014g;

    /* renamed from: h */
    static final boolean f6015h = false;

    /* renamed from: i */
    public static final int f6016i = 0;

    /* renamed from: j */
    public static final int f6017j = 1;

    /* renamed from: k */
    static final int f6018k = 1;

    /* renamed from: l */
    public static final int f6019l = -1;

    /* renamed from: m */
    public static final long f6020m = -1;

    /* renamed from: n */
    public static final int f6021n = -1;

    /* renamed from: o */
    public static final int f6022o = 0;

    /* renamed from: p */
    public static final int f6023p = 1;

    /* renamed from: q */
    static final int f6024q = 2000;

    /* renamed from: r */
    static final String f6025r = "RV Scroll";

    /* renamed from: s */
    static final String f6026s = "RV OnBindView";

    /* renamed from: t */
    static final String f6027t = "RV Prefetch";

    /* renamed from: u */
    static final String f6028u = "RV Nested Prefetch";

    /* renamed from: v */
    static final String f6029v = "RV CreateView";

    /* renamed from: A */
    boolean f6030A;

    /* renamed from: B */
    final Runnable f6031B;

    /* renamed from: C */
    final Rect f6032C;

    /* renamed from: D */
    final RectF f6033D;

    /* renamed from: E */
    AbstractC0805a f6034E;
    @VisibleForTesting

    /* renamed from: F */
    AbstractC0811g f6035F;

    /* renamed from: G */
    AbstractC0823n f6036G;

    /* renamed from: H */
    final ArrayList<AbstractC0810f> f6037H;

    /* renamed from: I */
    boolean f6038I;

    /* renamed from: J */
    boolean f6039J;

    /* renamed from: K */
    boolean f6040K;
    @VisibleForTesting

    /* renamed from: L */
    boolean f6041L;

    /* renamed from: M */
    boolean f6042M;

    /* renamed from: N */
    boolean f6043N;

    /* renamed from: O */
    boolean f6044O;

    /* renamed from: P */
    boolean f6045P;

    /* renamed from: Q */
    boolean f6046Q;

    /* renamed from: R */
    ItemAnimator f6047R;

    /* renamed from: W */
    final RunnableC0831t f6048W;

    /* renamed from: aA */
    private int f6049aA;

    /* renamed from: aB */
    private final AccessibilityManager f6050aB;

    /* renamed from: aC */
    private List<AbstractC0816h> f6051aC;

    /* renamed from: aD */
    private int f6052aD;

    /* renamed from: aE */
    private int f6053aE;
    @NonNull

    /* renamed from: aF */
    private EdgeEffectFactory f6054aF;

    /* renamed from: aG */
    private EdgeEffect f6055aG;

    /* renamed from: aH */
    private EdgeEffect f6056aH;

    /* renamed from: aI */
    private EdgeEffect f6057aI;

    /* renamed from: aJ */
    private EdgeEffect f6058aJ;

    /* renamed from: aL */
    private int f6059aL;

    /* renamed from: aM */
    private int f6060aM;

    /* renamed from: aN */
    private VelocityTracker f6061aN;

    /* renamed from: aO */
    private int f6062aO;

    /* renamed from: aP */
    private int f6063aP;

    /* renamed from: aQ */
    private int f6064aQ;

    /* renamed from: aR */
    private int f6065aR;

    /* renamed from: aS */
    private int f6066aS;

    /* renamed from: aT */
    private AbstractC0817i f6067aT;

    /* renamed from: aU */
    private final int f6068aU;

    /* renamed from: aV */
    private final int f6069aV;

    /* renamed from: aW */
    private float f6070aW;

    /* renamed from: aX */
    private float f6071aX;

    /* renamed from: aY */
    private boolean f6072aY;

    /* renamed from: aZ */
    private AbstractC0819k f6073aZ;

    /* renamed from: aa */
    GapWorker f6074aa;

    /* renamed from: ab */
    GapWorker.C0884a f6075ab;

    /* renamed from: ac */
    final C0829r f6076ac;

    /* renamed from: ad */
    boolean f6077ad;

    /* renamed from: ae */
    boolean f6078ae;

    /* renamed from: af */
    boolean f6079af;

    /* renamed from: ag */
    RecyclerViewAccessibilityDelegate f6080ag;

    /* renamed from: ah */
    final int[] f6081ah;

    /* renamed from: ai */
    final int[] f6082ai;
    @VisibleForTesting

    /* renamed from: aj */
    final List<AbstractC0832u> f6083aj;

    /* renamed from: at */
    private final C0824o f6084at;

    /* renamed from: au */
    private SavedState f6085au;

    /* renamed from: av */
    private final Rect f6086av;

    /* renamed from: aw */
    private final ArrayList<AbstractC0818j> f6087aw;

    /* renamed from: ax */
    private AbstractC0818j f6088ax;

    /* renamed from: ay */
    private int f6089ay;

    /* renamed from: az */
    private boolean f6090az;

    /* renamed from: ba */
    private List<AbstractC0819k> f6091ba;

    /* renamed from: bb */
    private ItemAnimator.AbstractC0802b f6092bb;

    /* renamed from: bc */
    private AbstractC0808d f6093bc;

    /* renamed from: bd */
    private final int[] f6094bd;

    /* renamed from: be */
    private NestedScrollingChildHelper f6095be;

    /* renamed from: bf */
    private final int[] f6096bf;

    /* renamed from: bg */
    private final int[] f6097bg;

    /* renamed from: bh */
    private Runnable f6098bh;

    /* renamed from: bi */
    private final ViewInfoStore.AbstractC0850b f6099bi;

    /* renamed from: w */
    final C0822m f6100w;

    /* renamed from: x */
    AdapterHelper f6101x;

    /* renamed from: y */
    ChildHelper f6102y;

    /* renamed from: z */
    final ViewInfoStore f6103z;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Orientation {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0808d {
        /* renamed from: a */
        int mo24107a(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$h */
    /* loaded from: classes.dex */
    public interface AbstractC0816h {
        /* renamed from: a */
        void mo7745a(@NonNull View view);

        /* renamed from: b */
        void mo7744b(@NonNull View view);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0817i {
        /* renamed from: a */
        public abstract boolean mo11805a(int i, int i2);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$j */
    /* loaded from: classes.dex */
    public interface AbstractC0818j {
        /* renamed from: a */
        void mo7828a(boolean z);

        /* renamed from: a */
        boolean mo7829a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        /* renamed from: b */
        void mo7826b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$k */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0819k {
        /* renamed from: a */
        public void mo9905a(@NonNull RecyclerView recyclerView, int i) {
        }

        /* renamed from: a */
        public void mo8132a(@NonNull RecyclerView recyclerView, int i, int i2) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$n */
    /* loaded from: classes.dex */
    public interface AbstractC0823n {
        /* renamed from: a */
        void m32659a(@NonNull AbstractC0832u uVar);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$p */
    /* loaded from: classes.dex */
    public static class C0825p implements AbstractC0818j {
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
        /* renamed from: a */
        public void mo7828a(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
        /* renamed from: a */
        public boolean mo7829a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0818j
        /* renamed from: b */
        public void mo7826b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$s */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0830s {
        @Nullable
        /* renamed from: a */
        public abstract View m32610a(@NonNull C0822m mVar, int i, int i2);
    }

    /* renamed from: i */
    public void mo9907i(@AbstractC0059Px int i, @AbstractC0059Px int i2) {
    }

    /* renamed from: j */
    public void m32904j(@NonNull View view) {
    }

    /* renamed from: k */
    public void m32900k(@NonNull View view) {
    }

    /* renamed from: m */
    public void mo9906m(int i) {
    }

    static {
        f6011d = Build.VERSION.SDK_INT == 18 || Build.VERSION.SDK_INT == 19 || Build.VERSION.SDK_INT == 20;
        f6012e = Build.VERSION.SDK_INT >= 23;
        f6013f = Build.VERSION.SDK_INT >= 16;
        f6014g = Build.VERSION.SDK_INT >= 21;
        f6003an = Build.VERSION.SDK_INT <= 15;
        f6004ao = Build.VERSION.SDK_INT <= 15;
        f6008as = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        f6000ak = new Interpolator() { // from class: androidx.recyclerview.widget.RecyclerView.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
    }

    public RecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6084at = new C0824o();
        this.f6100w = new C0822m();
        this.f6103z = new ViewInfoStore();
        this.f6031B = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                if (RecyclerView.this.f6041L && !RecyclerView.this.isLayoutRequested()) {
                    if (!RecyclerView.this.f6038I) {
                        RecyclerView.this.requestLayout();
                    } else if (RecyclerView.this.f6043N) {
                        RecyclerView.this.f6042M = true;
                    } else {
                        RecyclerView.this.m32918g();
                    }
                }
            }
        };
        this.f6032C = new Rect();
        this.f6086av = new Rect();
        this.f6033D = new RectF();
        this.f6037H = new ArrayList<>();
        this.f6087aw = new ArrayList<>();
        this.f6089ay = 0;
        this.f6045P = false;
        this.f6046Q = false;
        this.f6052aD = 0;
        this.f6053aE = 0;
        this.f6054aF = new EdgeEffectFactory();
        this.f6047R = new DefaultItemAnimator();
        this.f6059aL = 0;
        this.f6060aM = -1;
        this.f6070aW = Float.MIN_VALUE;
        this.f6071aX = Float.MIN_VALUE;
        boolean z = true;
        this.f6072aY = true;
        this.f6048W = new RunnableC0831t();
        this.f6075ab = f6014g ? new GapWorker.C0884a() : null;
        this.f6076ac = new C0829r();
        this.f6077ad = false;
        this.f6078ae = false;
        this.f6092bb = new C0809e();
        this.f6079af = false;
        this.f6094bd = new int[2];
        this.f6096bf = new int[2];
        this.f6081ah = new int[2];
        this.f6097bg = new int[2];
        this.f6082ai = new int[2];
        this.f6083aj = new ArrayList();
        this.f6098bh = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                if (RecyclerView.this.f6047R != null) {
                    RecyclerView.this.f6047R.mo32199a();
                }
                RecyclerView.this.f6079af = false;
            }
        };
        this.f6099bi = new ViewInfoStore.AbstractC0850b() { // from class: androidx.recyclerview.widget.RecyclerView.4
            @Override // androidx.recyclerview.widget.ViewInfoStore.AbstractC0850b
            /* renamed from: a */
            public void mo32276a(AbstractC0832u uVar, @NonNull ItemAnimator.C0803c cVar, @Nullable ItemAnimator.C0803c cVar2) {
                RecyclerView.this.f6100w.m32674c(uVar);
                RecyclerView.this.m32942b(uVar, cVar, cVar2);
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.AbstractC0850b
            /* renamed from: b */
            public void mo32275b(AbstractC0832u uVar, ItemAnimator.C0803c cVar, ItemAnimator.C0803c cVar2) {
                RecyclerView.this.m32962a(uVar, cVar, cVar2);
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.AbstractC0850b
            /* renamed from: c */
            public void mo32274c(AbstractC0832u uVar, @NonNull ItemAnimator.C0803c cVar, @NonNull ItemAnimator.C0803c cVar2) {
                uVar.m32586a(false);
                if (RecyclerView.this.f6045P) {
                    if (RecyclerView.this.f6047R.mo32370a(uVar, uVar, cVar, cVar2)) {
                        RecyclerView.this.m32884t();
                    }
                } else if (RecyclerView.this.f6047R.mo32365c(uVar, cVar, cVar2)) {
                    RecyclerView.this.m32884t();
                }
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.AbstractC0850b
            /* renamed from: a */
            public void mo32277a(AbstractC0832u uVar) {
                RecyclerView.this.f6035F.m32764b(uVar.f6243a, RecyclerView.this.f6100w);
            }
        };
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6002am, i, 0);
            this.f6030A = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        } else {
            this.f6030A = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6066aS = viewConfiguration.getScaledTouchSlop();
        this.f6070aW = ViewConfigurationCompat.m34860a(viewConfiguration, context);
        this.f6071aX = ViewConfigurationCompat.m34858b(viewConfiguration, context);
        this.f6068aU = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6069aV = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f6047R.m32873a(this.f6092bb);
        m32953b();
        m33012F();
        m33013E();
        if (ViewCompat.m35213i(this) == 0) {
            ViewCompat.m35228e((View) this, 1);
        }
        this.f6050aB = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(this));
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C0785R.styleable.RecyclerView, i, 0);
            String string = obtainStyledAttributes2.getString(C0785R.styleable.RecyclerView_layoutManager);
            if (obtainStyledAttributes2.getInt(C0785R.styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
                setDescendantFocusability(262144);
            }
            this.f6040K = obtainStyledAttributes2.getBoolean(C0785R.styleable.RecyclerView_fastScrollEnabled, false);
            if (this.f6040K) {
                m32979a((StateListDrawable) obtainStyledAttributes2.getDrawable(C0785R.styleable.RecyclerView_fastScrollVerticalThumbDrawable), obtainStyledAttributes2.getDrawable(C0785R.styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) obtainStyledAttributes2.getDrawable(C0785R.styleable.RecyclerView_fastScrollHorizontalThumbDrawable), obtainStyledAttributes2.getDrawable(C0785R.styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
            }
            obtainStyledAttributes2.recycle();
            m32980a(context, string, attributeSet, i, 0);
            if (Build.VERSION.SDK_INT >= 21) {
                TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f6001al, i, 0);
                boolean z2 = obtainStyledAttributes3.getBoolean(0, true);
                obtainStyledAttributes3.recycle();
                z = z2;
            }
        } else {
            setDescendantFocusability(262144);
        }
        setNestedScrollingEnabled(z);
    }

    /* renamed from: a */
    String m32996a() {
        return " " + super.toString() + ", adapter:" + this.f6034E + ", layout:" + this.f6035F + ", context:" + getContext();
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: E */
    private void m33013E() {
        if (ViewCompat.m35252b(this) == 0) {
            ViewCompat.m35233d((View) this, 8);
        }
    }

    @Nullable
    public RecyclerViewAccessibilityDelegate getCompatAccessibilityDelegate() {
        return this.f6080ag;
    }

    public void setAccessibilityDelegateCompat(@Nullable RecyclerViewAccessibilityDelegate yVar) {
        this.f6080ag = yVar;
        ViewCompat.m35291a(this, this.f6080ag);
    }

    /* renamed from: a */
    private void m32980a(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        ClassLoader classLoader;
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                String a = m32981a(context, trim);
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = classLoader.loadClass(a).asSubclass(AbstractC0811g.class);
                    Object[] objArr = null;
                    try {
                        constructor = asSubclass.getConstructor(f6008as);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = asSubclass.getConstructor(new Class[0]);
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + a, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((AbstractC0811g) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + a, e3);
                } catch (ClassNotFoundException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + a, e4);
                } catch (IllegalAccessException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + a, e5);
                } catch (InstantiationException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + a, e6);
                } catch (InvocationTargetException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + a, e7);
                }
            }
        }
    }

    /* renamed from: a */
    private String m32981a(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    /* renamed from: F */
    private void m33012F() {
        this.f6102y = new ChildHelper(new ChildHelper.AbstractC0861b() { // from class: androidx.recyclerview.widget.RecyclerView.5
            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: a */
            public int mo32210a() {
                return RecyclerView.this.getChildCount();
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: a */
            public void mo32207a(View view, int i) {
                RecyclerView.this.addView(view, i);
                RecyclerView.this.m32890o(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: a */
            public int mo32208a(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: a */
            public void mo32209a(int i) {
                View childAt = RecyclerView.this.getChildAt(i);
                if (childAt != null) {
                    RecyclerView.this.m32892n(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: b */
            public View mo32204b(int i) {
                return RecyclerView.this.getChildAt(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: b */
            public void mo32205b() {
                int a = mo32210a();
                for (int i = 0; i < a; i++) {
                    View b = mo32204b(i);
                    RecyclerView.this.m32892n(b);
                    b.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: b */
            public AbstractC0832u mo32203b(View view) {
                return RecyclerView.m32924e(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: a */
            public void mo32206a(View view, int i, ViewGroup.LayoutParams layoutParams) {
                AbstractC0832u e = RecyclerView.m32924e(view);
                if (e != null) {
                    if (e.m32565t() || e.m32582c()) {
                        e.m32571n();
                    } else {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + e + RecyclerView.this.m32996a());
                    }
                }
                RecyclerView.this.attachViewToParent(view, i, layoutParams);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: c */
            public void mo32202c(int i) {
                AbstractC0832u e;
                View b = mo32204b(i);
                if (!(b == null || (e = RecyclerView.m32924e(b)) == null)) {
                    if (!e.m32565t() || e.m32582c()) {
                        e.m32584b(256);
                    } else {
                        throw new IllegalArgumentException("called detach on an already detached child " + e + RecyclerView.this.m32996a());
                    }
                }
                RecyclerView.this.detachViewFromParent(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: c */
            public void mo32201c(View view) {
                AbstractC0832u e = RecyclerView.m32924e(view);
                if (e != null) {
                    e.m32588a(RecyclerView.this);
                }
            }

            @Override // androidx.recyclerview.widget.ChildHelper.AbstractC0861b
            /* renamed from: d */
            public void mo32200d(View view) {
                AbstractC0832u e = RecyclerView.m32924e(view);
                if (e != null) {
                    e.m32583b(RecyclerView.this);
                }
            }
        });
    }

    /* renamed from: b */
    void m32953b() {
        this.f6101x = new AdapterHelper(new AdapterHelper.AbstractC0840a() { // from class: androidx.recyclerview.widget.RecyclerView.6
            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0840a
            /* renamed from: a */
            public AbstractC0832u mo32380a(int i) {
                AbstractC0832u a = RecyclerView.this.m32984a(i, true);
                if (a != null && !RecyclerView.this.f6102y.m32227c(a.f6243a)) {
                    return a;
                }
                return null;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0840a
            /* renamed from: a */
            public void mo32379a(int i, int i2) {
                RecyclerView.this.m32987a(i, i2, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f6077ad = true;
                recyclerView.f6076ac.f6198f += i2;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0840a
            /* renamed from: b */
            public void mo32376b(int i, int i2) {
                RecyclerView.this.m32987a(i, i2, false);
                RecyclerView.this.f6077ad = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0840a
            /* renamed from: a */
            public void mo32378a(int i, int i2, Object obj) {
                RecyclerView.this.m32988a(i, i2, obj);
                RecyclerView.this.f6078ae = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0840a
            /* renamed from: a */
            public void mo32377a(AdapterHelper.C0841b bVar) {
                m32877c(bVar);
            }

            /* renamed from: c */
            void m32877c(AdapterHelper.C0841b bVar) {
                int i = bVar.f6366f;
                if (i == 4) {
                    RecyclerView.this.f6035F.mo24147a(RecyclerView.this, bVar.f6367g, bVar.f6369i, bVar.f6368h);
                } else if (i != 8) {
                    switch (i) {
                        case 1:
                            RecyclerView.this.f6035F.mo24149a(RecyclerView.this, bVar.f6367g, bVar.f6369i);
                            return;
                        case 2:
                            RecyclerView.this.f6035F.mo24137b(RecyclerView.this, bVar.f6367g, bVar.f6369i);
                            return;
                        default:
                            return;
                    }
                } else {
                    RecyclerView.this.f6035F.mo24148a(RecyclerView.this, bVar.f6367g, bVar.f6369i, 1);
                }
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0840a
            /* renamed from: b */
            public void mo32375b(AdapterHelper.C0841b bVar) {
                m32877c(bVar);
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0840a
            /* renamed from: c */
            public void mo32374c(int i, int i2) {
                RecyclerView.this.m32912h(i, i2);
                RecyclerView.this.f6077ad = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.AbstractC0840a
            /* renamed from: d */
            public void mo32373d(int i, int i2) {
                RecyclerView.this.m32916g(i, i2);
                RecyclerView.this.f6077ad = true;
            }
        });
    }

    public void setHasFixedSize(boolean z) {
        this.f6039J = z;
    }

    /* renamed from: c */
    public boolean m32939c() {
        return this.f6039J;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f6030A) {
            m32891o();
        }
        this.f6030A = z;
        super.setClipToPadding(z);
        if (this.f6041L) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f6030A;
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        switch (i) {
            case 0:
                break;
            case 1:
                this.f6066aS = viewConfiguration.getScaledPagingTouchSlop();
                return;
            default:
                Log.w(f5998a, "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
                break;
        }
        this.f6066aS = viewConfiguration.getScaledTouchSlop();
    }

    /* renamed from: a */
    public void m32972a(@Nullable AbstractC0805a aVar, boolean z) {
        setLayoutFrozen(false);
        m32971a(aVar, true, z);
        m32933c(true);
        requestLayout();
    }

    public void setAdapter(@Nullable AbstractC0805a aVar) {
        setLayoutFrozen(false);
        m32971a(aVar, false, true);
        m32933c(false);
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m32932d() {
        ItemAnimator itemAnimator = this.f6047R;
        if (itemAnimator != null) {
            itemAnimator.mo32184d();
        }
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            gVar.m32754c(this.f6100w);
            this.f6035F.m32763b(this.f6100w);
        }
        this.f6100w.m32700a();
    }

    /* renamed from: a */
    private void m32971a(@Nullable AbstractC0805a aVar, boolean z, boolean z2) {
        AbstractC0805a aVar2 = this.f6034E;
        if (aVar2 != null) {
            aVar2.unregisterAdapterDataObserver(this.f6084at);
            this.f6034E.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            m32932d();
        }
        this.f6101x.m32405a();
        AbstractC0805a aVar3 = this.f6034E;
        this.f6034E = aVar;
        if (aVar != null) {
            aVar.registerAdapterDataObserver(this.f6084at);
            aVar.onAttachedToRecyclerView(this);
        }
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            gVar.mo11904a(aVar3, this.f6034E);
        }
        this.f6100w.m32690a(aVar3, this.f6034E, z);
        this.f6076ac.f6201i = true;
    }

    @Nullable
    public AbstractC0805a getAdapter() {
        return this.f6034E;
    }

    public void setRecyclerListener(@Nullable AbstractC0823n nVar) {
        this.f6036G = nVar;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            return gVar.m32826F();
        }
        return super.getBaseline();
    }

    /* renamed from: a */
    public void m32968a(@NonNull AbstractC0816h hVar) {
        if (this.f6051aC == null) {
            this.f6051aC = new ArrayList();
        }
        this.f6051aC.add(hVar);
    }

    /* renamed from: b */
    public void m32946b(@NonNull AbstractC0816h hVar) {
        List<AbstractC0816h> list = this.f6051aC;
        if (list != null) {
            list.remove(hVar);
        }
    }

    /* renamed from: e */
    public void m32927e() {
        List<AbstractC0816h> list = this.f6051aC;
        if (list != null) {
            list.clear();
        }
    }

    public void setLayoutManager(@Nullable AbstractC0811g gVar) {
        if (gVar != this.f6035F) {
            m32907j();
            if (this.f6035F != null) {
                ItemAnimator itemAnimator = this.f6047R;
                if (itemAnimator != null) {
                    itemAnimator.mo32184d();
                }
                this.f6035F.m32754c(this.f6100w);
                this.f6035F.m32763b(this.f6100w);
                this.f6100w.m32700a();
                if (this.f6038I) {
                    this.f6035F.m32759b(this, this.f6100w);
                }
                this.f6035F.m32761b((RecyclerView) null);
                this.f6035F = null;
            } else {
                this.f6100w.m32700a();
            }
            this.f6102y.m32238a();
            this.f6035F = gVar;
            if (gVar != null) {
                if (gVar.f6148v == null) {
                    this.f6035F.m32761b(this);
                    if (this.f6038I) {
                        this.f6035F.m32753c(this);
                    }
                } else {
                    throw new IllegalArgumentException("LayoutManager " + gVar + " is already attached to a RecyclerView:" + gVar.f6148v.m32996a());
                }
            }
            this.f6100w.m32684b();
            requestLayout();
        }
    }

    public void setOnFlingListener(@Nullable AbstractC0817i iVar) {
        this.f6067aT = iVar;
    }

    @Nullable
    public AbstractC0817i getOnFlingListener() {
        return this.f6067aT;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f6085au;
        if (savedState2 != null) {
            savedState.m32847a(savedState2);
        } else {
            AbstractC0811g gVar = this.f6035F;
            if (gVar != null) {
                savedState.f6133a = gVar.mo11859g();
            } else {
                savedState.f6133a = null;
            }
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        this.f6085au = (SavedState) parcelable;
        super.onRestoreInstanceState(this.f6085au.getSuperState());
        if (this.f6035F != null && this.f6085au.f6133a != null) {
            this.f6035F.mo11908a(this.f6085au.f6133a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    /* renamed from: e */
    private void m32923e(AbstractC0832u uVar) {
        View view = uVar.f6243a;
        boolean z = view.getParent() == this;
        this.f6100w.m32674c(m32949b(view));
        if (uVar.m32565t()) {
            this.f6102y.m32235a(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.f6102y.m32233a(view, true);
        } else {
            this.f6102y.m32225d(view);
        }
    }

    /* renamed from: a */
    boolean m32977a(View view) {
        m32914h();
        boolean f = this.f6102y.m32221f(view);
        if (f) {
            AbstractC0832u e = m32924e(view);
            this.f6100w.m32674c(e);
            this.f6100w.m32679b(e);
        }
        m32955a(!f);
        return f;
    }

    @Nullable
    public AbstractC0811g getLayoutManager() {
        return this.f6035F;
    }

    @NonNull
    public C0820l getRecycledViewPool() {
        return this.f6100w.m32663g();
    }

    public void setRecycledViewPool(@Nullable C0820l lVar) {
        this.f6100w.m32689a(lVar);
    }

    public void setViewCacheExtension(@Nullable AbstractC0830s sVar) {
        this.f6100w.m32688a(sVar);
    }

    public void setItemViewCacheSize(int i) {
        this.f6100w.m32699a(i);
    }

    public int getScrollState() {
        return this.f6059aL;
    }

    void setScrollState(int i) {
        if (i != this.f6059aL) {
            this.f6059aL = i;
            if (i != 2) {
                m33010H();
            }
            m32893n(i);
        }
    }

    /* renamed from: a */
    public void m32969a(@NonNull AbstractC0810f fVar, int i) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            gVar.mo32535a("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f6037H.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.f6037H.add(fVar);
        } else {
            this.f6037H.add(i, fVar);
        }
        m32882v();
        requestLayout();
    }

    /* renamed from: a */
    public void m32970a(@NonNull AbstractC0810f fVar) {
        m32969a(fVar, -1);
    }

    @NonNull
    /* renamed from: c */
    public AbstractC0810f m32938c(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i >= 0 && i < itemDecorationCount) {
            return this.f6037H.get(i);
        }
        throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.f6037H.size();
    }

    /* renamed from: d */
    public void m32931d(int i) {
        int itemDecorationCount = getItemDecorationCount();
        if (i < 0 || i >= itemDecorationCount) {
            throw new IndexOutOfBoundsException(i + " is an invalid index for size " + itemDecorationCount);
        }
        m32947b(m32938c(i));
    }

    /* renamed from: b */
    public void m32947b(@NonNull AbstractC0810f fVar) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            gVar.mo32535a("Cannot remove item decoration during a scroll  or layout");
        }
        this.f6037H.remove(fVar);
        if (this.f6037H.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m32882v();
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@Nullable AbstractC0808d dVar) {
        if (dVar != this.f6093bc) {
            this.f6093bc = dVar;
            setChildrenDrawingOrderEnabled(this.f6093bc != null);
        }
    }

    @Deprecated
    public void setOnScrollListener(@Nullable AbstractC0819k kVar) {
        this.f6073aZ = kVar;
    }

    /* renamed from: a */
    public void mo9914a(@NonNull AbstractC0819k kVar) {
        if (this.f6091ba == null) {
            this.f6091ba = new ArrayList();
        }
        this.f6091ba.add(kVar);
    }

    /* renamed from: b */
    public void m32944b(@NonNull AbstractC0819k kVar) {
        List<AbstractC0819k> list = this.f6091ba;
        if (list != null) {
            list.remove(kVar);
        }
    }

    /* renamed from: f */
    public void m32922f() {
        List<AbstractC0819k> list = this.f6091ba;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: e */
    public void m32926e(int i) {
        if (!this.f6043N) {
            m32907j();
            AbstractC0811g gVar = this.f6035F;
            if (gVar == null) {
                Log.e(f5998a, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            gVar.mo11864e(i);
            awakenScrollBars();
        }
    }

    /* renamed from: f */
    void m32921f(int i) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            gVar.mo11864e(i);
            awakenScrollBars();
        }
    }

    /* renamed from: g */
    public void m32917g(int i) {
        if (!this.f6043N) {
            AbstractC0811g gVar = this.f6035F;
            if (gVar == null) {
                Log.e(f5998a, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                gVar.mo11900a(this, this.f6076ac, i);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w(f5998a, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar == null) {
            Log.e(f5998a, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.f6043N) {
            boolean h = gVar.mo11857h();
            boolean i3 = this.f6035F.mo7841i();
            if (h || i3) {
                if (!h) {
                    i = 0;
                }
                if (!i3) {
                    i2 = 0;
                }
                m32990a(i, i2, (MotionEvent) null);
            }
        }
    }

    /* renamed from: a */
    void m32986a(int i, int i2, @Nullable int[] iArr) {
        m32914h();
        m32889p();
        TraceCompat.m35485a(f6025r);
        m32966a(this.f6076ac);
        int a = i != 0 ? this.f6035F.mo7754a(i, this.f6100w, this.f6076ac) : 0;
        int b = i2 != 0 ? this.f6035F.mo7750b(i2, this.f6100w, this.f6076ac) : 0;
        TraceCompat.m35486a();
        m33015C();
        m32887q();
        m32955a(false);
        if (iArr != null) {
            iArr[0] = a;
            iArr[1] = b;
        }
    }

    /* renamed from: g */
    void m32918g() {
        if (!this.f6041L || this.f6045P) {
            TraceCompat.m35485a(f6006aq);
            m32883u();
            TraceCompat.m35486a();
        } else if (this.f6101x.m32389d()) {
            if (this.f6101x.m32404a(4) && !this.f6101x.m32404a(11)) {
                TraceCompat.m35485a(f6007ar);
                m32914h();
                m32889p();
                this.f6101x.m32397b();
                if (!this.f6042M) {
                    if (m33011G()) {
                        m32883u();
                    } else {
                        this.f6101x.m32393c();
                    }
                }
                m32955a(true);
                m32887q();
                TraceCompat.m35486a();
            } else if (this.f6101x.m32389d()) {
                TraceCompat.m35485a(f6006aq);
                m32883u();
                TraceCompat.m35486a();
            }
        }
    }

    /* renamed from: G */
    private boolean m33011G() {
        int b = this.f6102y.m32232b();
        for (int i = 0; i < b; i++) {
            AbstractC0832u e = m32924e(this.f6102y.m32231b(i));
            if (!(e == null || e.m32582c() || !e.m32596B())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009b, code lost:
        if (r0 != 0) goto L_0x00a0;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean m32990a(int r19, int r20, android.view.MotionEvent r21) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r18.m32918g()
            androidx.recyclerview.widget.RecyclerView$a r0 = r7.f6034E
            r11 = 1
            r12 = 0
            if (r0 == 0) goto L_0x0025
            int[] r0 = r7.f6082ai
            r7.m32986a(r8, r9, r0)
            int[] r0 = r7.f6082ai
            r1 = r0[r12]
            r0 = r0[r11]
            int r2 = r8 - r1
            int r3 = r9 - r0
            r6 = r0
            r15 = r1
            r13 = r2
            r14 = r3
            goto L_0x0029
        L_0x0025:
            r6 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L_0x0029:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$f> r0 = r7.f6037H
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0034
            r18.invalidate()
        L_0x0034:
            int[] r5 = r7.f6096bf
            r16 = 0
            r0 = r18
            r1 = r15
            r2 = r6
            r3 = r13
            r4 = r14
            r17 = r6
            r6 = r16
            boolean r0 = r0.mo32991a(r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x0076
            int r0 = r7.f6064aQ
            int[] r1 = r7.f6096bf
            r2 = r1[r12]
            int r0 = r0 - r2
            r7.f6064aQ = r0
            int r0 = r7.f6065aR
            r2 = r1[r11]
            int r0 = r0 - r2
            r7.f6065aR = r0
            if (r10 == 0) goto L_0x0063
            r0 = r1[r12]
            float r0 = (float) r0
            r1 = r1[r11]
            float r1 = (float) r1
            r10.offsetLocation(r0, r1)
        L_0x0063:
            int[] r0 = r7.f6097bg
            r1 = r0[r12]
            int[] r2 = r7.f6096bf
            r3 = r2[r12]
            int r1 = r1 + r3
            r0[r12] = r1
            r1 = r0[r11]
            r2 = r2[r11]
            int r1 = r1 + r2
            r0[r11] = r1
            goto L_0x0097
        L_0x0076:
            int r0 = r18.getOverScrollMode()
            r1 = 2
            if (r0 == r1) goto L_0x0097
            if (r10 == 0) goto L_0x0094
            r0 = 8194(0x2002, float:1.1482E-41)
            boolean r0 = androidx.core.view.MotionEventCompat.m34642e(r10, r0)
            if (r0 != 0) goto L_0x0094
            float r0 = r21.getX()
            float r1 = (float) r13
            float r2 = r21.getY()
            float r3 = (float) r14
            r7.m32994a(r0, r1, r2, r3)
        L_0x0094:
            r18.m32930d(r19, r20)
        L_0x0097:
            if (r15 != 0) goto L_0x009e
            r0 = r17
            if (r0 == 0) goto L_0x00a3
            goto L_0x00a0
        L_0x009e:
            r0 = r17
        L_0x00a0:
            r7.m32905j(r15, r0)
        L_0x00a3:
            boolean r1 = r18.awakenScrollBars()
            if (r1 != 0) goto L_0x00ac
            r18.invalidate()
        L_0x00ac:
            if (r15 != 0) goto L_0x00b0
            if (r0 == 0) goto L_0x00b1
        L_0x00b0:
            r12 = 1
        L_0x00b1:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m32990a(int, int, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null && gVar.mo11857h()) {
            return this.f6035F.mo11871c(this.f6076ac);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null && gVar.mo11857h()) {
            return this.f6035F.mo11862e(this.f6076ac);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null && gVar.mo11857h()) {
            return this.f6035F.mo11858g(this.f6076ac);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null && gVar.mo7841i()) {
            return this.f6035F.mo11866d(this.f6076ac);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null && gVar.mo7841i()) {
            return this.f6035F.mo11860f(this.f6076ac);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null && gVar.mo7841i()) {
            return this.f6035F.mo11856h(this.f6076ac);
        }
        return 0;
    }

    /* renamed from: h */
    void m32914h() {
        this.f6089ay++;
        if (this.f6089ay == 1 && !this.f6043N) {
            this.f6042M = false;
        }
    }

    /* renamed from: a */
    void m32955a(boolean z) {
        if (this.f6089ay < 1) {
            this.f6089ay = 1;
        }
        if (!z && !this.f6043N) {
            this.f6042M = false;
        }
        if (this.f6089ay == 1) {
            if (z && this.f6042M && !this.f6043N && this.f6035F != null && this.f6034E != null) {
                m32883u();
            }
            if (!this.f6043N) {
                this.f6042M = false;
            }
        }
        this.f6089ay--;
    }

    public void setLayoutFrozen(boolean z) {
        if (z != this.f6043N) {
            m32941b("Do not setLayoutFrozen in layout or scroll");
            if (!z) {
                this.f6043N = false;
                if (!(!this.f6042M || this.f6035F == null || this.f6034E == null)) {
                    requestLayout();
                }
                this.f6042M = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f6043N = true;
            this.f6090az = true;
            m32907j();
        }
    }

    /* renamed from: i */
    public boolean m32910i() {
        return this.f6043N;
    }

    /* renamed from: b */
    public void m32951b(@AbstractC0059Px int i, @AbstractC0059Px int i2) {
        m32989a(i, i2, (Interpolator) null);
    }

    /* renamed from: a */
    public void m32989a(@AbstractC0059Px int i, @AbstractC0059Px int i2, @Nullable Interpolator interpolator) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar == null) {
            Log.e(f5998a, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.f6043N) {
            if (!gVar.mo11857h()) {
                i = 0;
            }
            if (!this.f6035F.mo7841i()) {
                i2 = 0;
            }
            if (i != 0 || i2 != 0) {
                this.f6048W.m32603a(i, i2, interpolator);
            }
        }
    }

    /* renamed from: c */
    public boolean m32937c(int i, int i2) {
        AbstractC0811g gVar = this.f6035F;
        int i3 = 0;
        if (gVar == null) {
            Log.e(f5998a, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.f6043N) {
            return false;
        } else {
            boolean h = gVar.mo11857h();
            boolean i4 = this.f6035F.mo7841i();
            if (!h || Math.abs(i) < this.f6068aU) {
                i = 0;
            }
            if (!i4 || Math.abs(i2) < this.f6068aU) {
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return false;
            }
            float f = i;
            float f2 = i2;
            if (!dispatchNestedPreFling(f, f2)) {
                boolean z = h || i4;
                dispatchNestedFling(f, f2, z);
                AbstractC0817i iVar = this.f6067aT;
                if (iVar != null && iVar.mo11805a(i, i2)) {
                    return true;
                }
                if (z) {
                    if (h) {
                        i3 = 1;
                    }
                    if (i4) {
                        i3 |= 2;
                    }
                    mo32992a(i3, 1);
                    int i5 = this.f6069aV;
                    int max = Math.max(-i5, Math.min(i, i5));
                    int i6 = this.f6069aV;
                    this.f6048W.m32607a(max, Math.max(-i6, Math.min(i2, i6)));
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: j */
    public void m32907j() {
        setScrollState(0);
        m33010H();
    }

    /* renamed from: H */
    private void m33010H() {
        this.f6048W.m32602b();
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            gVar.m32808Y();
        }
    }

    public int getMinFlingVelocity() {
        return this.f6068aU;
    }

    public int getMaxFlingVelocity() {
        return this.f6069aV;
    }

    /* renamed from: a */
    private void m32994a(float f, float f2, float f3, float f4) {
        boolean z = true;
        if (f2 < 0.0f) {
            m32903k();
            EdgeEffectCompat.m34478a(this.f6055aG, (-f2) / getWidth(), 1.0f - (f3 / getHeight()));
            z = true;
        } else if (f2 > 0.0f) {
            m32899l();
            EdgeEffectCompat.m34478a(this.f6057aI, f2 / getWidth(), f3 / getHeight());
            z = true;
        } else {
            z = false;
        }
        if (f4 < 0.0f) {
            m32896m();
            EdgeEffectCompat.m34478a(this.f6056aH, (-f4) / getHeight(), f / getWidth());
        } else if (f4 > 0.0f) {
            m32894n();
            EdgeEffectCompat.m34478a(this.f6058aJ, f4 / getHeight(), 1.0f - (f / getWidth()));
        }
        if (z || f2 != 0.0f || f4 != 0.0f) {
            ViewCompat.m35217h(this);
        }
    }

    /* renamed from: I */
    private void m33009I() {
        boolean z;
        EdgeEffect edgeEffect = this.f6055aG;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.f6055aG.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f6056aH;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.f6056aH.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6057aI;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.f6057aI.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6058aJ;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.f6058aJ.isFinished();
        }
        if (z) {
            ViewCompat.m35217h(this);
        }
    }

    /* renamed from: d */
    void m32930d(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.f6055aG;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.f6055aG.onRelease();
            z = this.f6055aG.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f6057aI;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f6057aI.onRelease();
            z |= this.f6057aI.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f6056aH;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.f6056aH.onRelease();
            z |= this.f6056aH.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f6058aJ;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.f6058aJ.onRelease();
            z |= this.f6058aJ.isFinished();
        }
        if (z) {
            ViewCompat.m35217h(this);
        }
    }

    /* renamed from: e */
    void m32925e(int i, int i2) {
        if (i < 0) {
            m32903k();
            this.f6055aG.onAbsorb(-i);
        } else if (i > 0) {
            m32899l();
            this.f6057aI.onAbsorb(i);
        }
        if (i2 < 0) {
            m32896m();
            this.f6056aH.onAbsorb(-i2);
        } else if (i2 > 0) {
            m32894n();
            this.f6058aJ.onAbsorb(i2);
        }
        if (i != 0 || i2 != 0) {
            ViewCompat.m35217h(this);
        }
    }

    /* renamed from: k */
    void m32903k() {
        if (this.f6055aG == null) {
            this.f6055aG = this.f6054aF.m32876a(this, 0);
            if (this.f6030A) {
                this.f6055aG.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                this.f6055aG.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    /* renamed from: l */
    void m32899l() {
        if (this.f6057aI == null) {
            this.f6057aI = this.f6054aF.m32876a(this, 2);
            if (this.f6030A) {
                this.f6057aI.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                this.f6057aI.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    /* renamed from: m */
    void m32896m() {
        if (this.f6056aH == null) {
            this.f6056aH = this.f6054aF.m32876a(this, 1);
            if (this.f6030A) {
                this.f6056aH.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                this.f6056aH.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    /* renamed from: n */
    void m32894n() {
        if (this.f6058aJ == null) {
            this.f6058aJ = this.f6054aF.m32876a(this, 3);
            if (this.f6030A) {
                this.f6058aJ.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                this.f6058aJ.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    /* renamed from: o */
    void m32891o() {
        this.f6058aJ = null;
        this.f6056aH = null;
        this.f6057aI = null;
        this.f6055aG = null;
    }

    public void setEdgeEffectFactory(@NonNull EdgeEffectFactory edgeEffectFactory) {
        Preconditions.m35564a(edgeEffectFactory);
        this.f6054aF = edgeEffectFactory;
        m32891o();
    }

    @NonNull
    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.f6054aF;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View view2;
        boolean z;
        View d = this.f6035F.m32750d(view, i);
        if (d != null) {
            return d;
        }
        boolean z2 = this.f6034E != null && this.f6035F != null && !m32885s() && !this.f6043N;
        FocusFinder instance = FocusFinder.getInstance();
        if (!z2 || !(i == 2 || i == 1)) {
            View findNextFocus = instance.findNextFocus(this, view, i);
            if (findNextFocus != null || !z2) {
                view2 = findNextFocus;
            } else {
                m32918g();
                if (m32935c(view) == null) {
                    return null;
                }
                m32914h();
                view2 = this.f6035F.mo11906a(view, i, this.f6100w, this.f6076ac);
                m32955a(false);
            }
        } else {
            if (this.f6035F.mo7841i()) {
                int i2 = i == 2 ? TsExtractor.f14780n : 33;
                z = instance.findNextFocus(this, view, i2) == null;
                if (f6003an) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.f6035F.mo11857h()) {
                int i3 = (this.f6035F.m32828D() == 1) ^ (i == 2) ? 66 : 17;
                z = instance.findNextFocus(this, view, i3) == null;
                if (f6003an) {
                    i = i3;
                }
            }
            if (z) {
                m32918g();
                if (m32935c(view) == null) {
                    return null;
                }
                m32914h();
                this.f6035F.mo11906a(view, i, this.f6100w, this.f6076ac);
                m32955a(false);
            }
            view2 = instance.findNextFocus(this, view, i);
        }
        if (view2 == null || view2.hasFocusable()) {
            return m32974a(view, view2, i) ? view2 : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        m32975a(view2, (View) null);
        return view;
    }

    /* renamed from: a */
    private boolean m32974a(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || m32935c(view2) == null) {
            return false;
        }
        if (view == null || m32935c(view) == null) {
            return true;
        }
        this.f6032C.set(0, 0, view.getWidth(), view.getHeight());
        this.f6086av.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f6032C);
        offsetDescendantRectToMyCoords(view2, this.f6086av);
        char c = 65535;
        int i3 = this.f6035F.m32828D() == 1 ? -1 : 1;
        if ((this.f6032C.left < this.f6086av.left || this.f6032C.right <= this.f6086av.left) && this.f6032C.right < this.f6086av.right) {
            i2 = 1;
        } else {
            i2 = ((this.f6032C.right > this.f6086av.right || this.f6032C.left >= this.f6086av.right) && this.f6032C.left > this.f6086av.left) ? -1 : 0;
        }
        if ((this.f6032C.top < this.f6086av.top || this.f6032C.bottom <= this.f6086av.top) && this.f6032C.bottom < this.f6086av.bottom) {
            c = 1;
        } else if ((this.f6032C.bottom <= this.f6086av.bottom && this.f6032C.top < this.f6086av.bottom) || this.f6032C.top <= this.f6086av.top) {
            c = 0;
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return c < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return c > 0;
        }
        switch (i) {
            case 1:
                return c < 0 || (c == 0 && i2 * i3 <= 0);
            case 2:
                return c > 0 || (c == 0 && i2 * i3 >= 0);
            default:
                throw new IllegalArgumentException("Invalid direction: " + i + m32996a());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f6035F.m32775a(this, this.f6076ac, view, view2) && view2 != null) {
            m32975a(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    /* renamed from: a */
    private void m32975a(@NonNull View view, @Nullable View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f6032C.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f6131f) {
                Rect rect = layoutParams2.f6130e;
                this.f6032C.left -= rect.left;
                this.f6032C.right += rect.right;
                this.f6032C.top -= rect.top;
                this.f6032C.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f6032C);
            offsetRectIntoDescendantCoords(view, this.f6032C);
        }
        this.f6035F.m32777a(this, view, this.f6032C, !this.f6041L, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.f6035F.m32778a(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar == null || !gVar.mo11899a(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (m32885s()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        if (r0 >= 30.0f) goto L_0x0054;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() {
        /*
            r4 = this;
            super.onAttachedToWindow()
            r0 = 0
            r4.f6052aD = r0
            r1 = 1
            r4.f6038I = r1
            boolean r2 = r4.f6041L
            if (r2 == 0) goto L_0x0014
            boolean r2 = r4.isLayoutRequested()
            if (r2 != 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            r4.f6041L = r1
            androidx.recyclerview.widget.RecyclerView$g r1 = r4.f6035F
            if (r1 == 0) goto L_0x001e
            r1.m32753c(r4)
        L_0x001e:
            r4.f6079af = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f6014g
            if (r0 == 0) goto L_0x0069
            java.lang.ThreadLocal<androidx.recyclerview.widget.l> r0 = androidx.recyclerview.widget.GapWorker.f6630a
            java.lang.Object r0 = r0.get()
            androidx.recyclerview.widget.l r0 = (androidx.recyclerview.widget.GapWorker) r0
            r4.f6074aa = r0
            androidx.recyclerview.widget.l r0 = r4.f6074aa
            if (r0 != 0) goto L_0x0064
            androidx.recyclerview.widget.l r0 = new androidx.recyclerview.widget.l
            r0.<init>()
            r4.f6074aa = r0
            android.view.Display r0 = androidx.core.view.ViewCompat.m35267al(r4)
            r1 = 1114636288(0x42700000, float:60.0)
            boolean r2 = r4.isInEditMode()
            if (r2 != 0) goto L_0x0052
            if (r0 == 0) goto L_0x0052
            float r0 = r0.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0052
            goto L_0x0054
        L_0x0052:
            r0 = 1114636288(0x42700000, float:60.0)
        L_0x0054:
            androidx.recyclerview.widget.l r1 = r4.f6074aa
            r2 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r2 = r2 / r0
            long r2 = (long) r2
            r1.f6634d = r2
            java.lang.ThreadLocal<androidx.recyclerview.widget.l> r0 = androidx.recyclerview.widget.GapWorker.f6630a
            androidx.recyclerview.widget.l r1 = r4.f6074aa
            r0.set(r1)
        L_0x0064:
            androidx.recyclerview.widget.l r0 = r4.f6074aa
            r0.m32126a(r4)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        GapWorker lVar;
        super.onDetachedFromWindow();
        ItemAnimator itemAnimator = this.f6047R;
        if (itemAnimator != null) {
            itemAnimator.mo32184d();
        }
        m32907j();
        this.f6038I = false;
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            gVar.m32759b(this, this.f6100w);
        }
        this.f6083aj.clear();
        removeCallbacks(this.f6098bh);
        this.f6103z.m32290b();
        if (f6014g && (lVar = this.f6074aa) != null) {
            lVar.m32119b(this);
            this.f6074aa = null;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f6038I;
    }

    /* renamed from: a */
    void m32956a(String str) {
        if (m32885s()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + m32996a());
        }
        throw new IllegalStateException(str + m32996a());
    }

    /* renamed from: b */
    void m32941b(String str) {
        if (m32885s()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m32996a());
            }
            throw new IllegalStateException(str);
        } else if (this.f6053aE > 0) {
            Log.w(f5998a, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m32996a()));
        }
    }

    /* renamed from: a */
    public void m32967a(@NonNull AbstractC0818j jVar) {
        this.f6087aw.add(jVar);
    }

    /* renamed from: b */
    public void m32945b(@NonNull AbstractC0818j jVar) {
        this.f6087aw.remove(jVar);
        if (this.f6088ax == jVar) {
            this.f6088ax = null;
        }
    }

    /* renamed from: a */
    private boolean m32978a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.f6088ax = null;
        }
        int size = this.f6087aw.size();
        for (int i = 0; i < size; i++) {
            AbstractC0818j jVar = this.f6087aw.get(i);
            if (jVar.mo7829a(this, motionEvent) && action != 3) {
                this.f6088ax = jVar;
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private boolean m32950b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        AbstractC0818j jVar = this.f6088ax;
        if (jVar != null) {
            if (action == 0) {
                this.f6088ax = null;
            } else {
                jVar.mo7826b(this, motionEvent);
                if (action == 3 || action == 1) {
                    this.f6088ax = null;
                }
                return true;
            }
        }
        if (action != 0) {
            int size = this.f6087aw.size();
            for (int i = 0; i < size; i++) {
                AbstractC0818j jVar2 = this.f6087aw.get(i);
                if (jVar2.mo7829a(this, motionEvent)) {
                    this.f6088ax = jVar2;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f6043N) {
            return false;
        }
        if (m32978a(motionEvent)) {
            m33007K();
            return true;
        }
        AbstractC0811g gVar = this.f6035F;
        if (gVar == null) {
            return false;
        }
        boolean h = gVar.mo11857h();
        boolean i = this.f6035F.mo7841i();
        if (this.f6061aN == null) {
            this.f6061aN = VelocityTracker.obtain();
        }
        this.f6061aN.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        switch (actionMasked) {
            case 0:
                if (this.f6090az) {
                    this.f6090az = false;
                }
                this.f6060aM = motionEvent.getPointerId(0);
                int x = (int) (motionEvent.getX() + 0.5f);
                this.f6064aQ = x;
                this.f6062aO = x;
                int y = (int) (motionEvent.getY() + 0.5f);
                this.f6065aR = y;
                this.f6063aP = y;
                if (this.f6059aL == 2) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                }
                int[] iArr = this.f6097bg;
                iArr[1] = 0;
                iArr[0] = 0;
                int i2 = h ? 1 : 0;
                if (i) {
                    i2 |= 2;
                }
                mo32992a(i2, 0);
                break;
            case 1:
                this.f6061aN.clear();
                mo32993a(0);
                break;
            case 2:
                int findPointerIndex = motionEvent.findPointerIndex(this.f6060aM);
                if (findPointerIndex >= 0) {
                    int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.f6059aL != 1) {
                        int i3 = x2 - this.f6062aO;
                        int i4 = y2 - this.f6063aP;
                        if (!h || Math.abs(i3) <= this.f6066aS) {
                            z = false;
                        } else {
                            this.f6064aQ = x2;
                            z = true;
                        }
                        if (i && Math.abs(i4) > this.f6066aS) {
                            this.f6065aR = y2;
                            z = true;
                        }
                        if (z) {
                            setScrollState(1);
                            break;
                        }
                    }
                } else {
                    Log.e(f5998a, "Error processing scroll; pointer index for id " + this.f6060aM + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                break;
            case 3:
                m33007K();
                break;
            case 5:
                this.f6060aM = motionEvent.getPointerId(actionIndex);
                int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f6064aQ = x3;
                this.f6062aO = x3;
                int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f6065aR = y3;
                this.f6063aP = y3;
                break;
            case 6:
                m32936c(motionEvent);
                break;
        }
        return this.f6059aL == 1;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.f6087aw.size();
        for (int i = 0; i < size; i++) {
            this.f6087aw.get(i).mo7828a(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: J */
    private void m33008J() {
        VelocityTracker velocityTracker = this.f6061aN;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        mo32993a(0);
        m33009I();
    }

    /* renamed from: K */
    private void m33007K() {
        m33008J();
        setScrollState(0);
    }

    /* renamed from: c */
    private void m32936c(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6060aM) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f6060aM = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.f6064aQ = x;
            this.f6062aO = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.f6065aR = y;
            this.f6063aP = y;
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        if (this.f6035F != null && !this.f6043N && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.f6035F.mo7841i() ? -motionEvent.getAxisValue(9) : 0.0f;
                f = this.f6035F.mo11857h() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue = motionEvent.getAxisValue(26);
                if (this.f6035F.mo7841i()) {
                    f2 = -axisValue;
                    f = 0.0f;
                } else if (this.f6035F.mo11857h()) {
                    f = axisValue;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    f = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f = 0.0f;
            }
            if (!(f2 == 0.0f && f == 0.0f)) {
                m32990a((int) (f * this.f6070aW), (int) (f2 * this.f6071aX), motionEvent);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar == null) {
            m32920f(i, i2);
            return;
        }
        boolean z = false;
        if (gVar.mo32511e()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f6035F.mo24152a(this.f6100w, this.f6076ac, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (!z && this.f6034E != null) {
                if (this.f6076ac.f6199g == 1) {
                    m32999S();
                }
                this.f6035F.m32752d(i, i2);
                this.f6076ac.f6204l = true;
                m32998T();
                this.f6035F.m32747e(i, i2);
                if (this.f6035F.mo32722s()) {
                    this.f6035F.m32752d(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    this.f6076ac.f6204l = true;
                    m32998T();
                    this.f6035F.m32747e(i, i2);
                }
            }
        } else if (this.f6039J) {
            this.f6035F.mo24152a(this.f6100w, this.f6076ac, i, i2);
        } else {
            if (this.f6044O) {
                m32914h();
                m32889p();
                m33004N();
                m32887q();
                if (this.f6076ac.f6206n) {
                    this.f6076ac.f6202j = true;
                } else {
                    this.f6101x.m32385e();
                    this.f6076ac.f6202j = false;
                }
                this.f6044O = false;
                m32955a(false);
            } else if (this.f6076ac.f6206n) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            AbstractC0805a aVar = this.f6034E;
            if (aVar != null) {
                this.f6076ac.f6200h = aVar.getItemCount();
            } else {
                this.f6076ac.f6200h = 0;
            }
            m32914h();
            this.f6035F.mo24152a(this.f6100w, this.f6076ac, i, i2);
            m32955a(false);
            this.f6076ac.f6202j = false;
        }
    }

    /* renamed from: f */
    void m32920f(int i, int i2) {
        setMeasuredDimension(AbstractC0811g.m32806a(i, getPaddingLeft() + getPaddingRight(), ViewCompat.m35346D(this)), AbstractC0811g.m32806a(i2, getPaddingTop() + getPaddingBottom(), ViewCompat.m35345E(this)));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            m32891o();
        }
    }

    public void setItemAnimator(@Nullable ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.f6047R;
        if (itemAnimator2 != null) {
            itemAnimator2.mo32184d();
            this.f6047R.m32873a((ItemAnimator.AbstractC0802b) null);
        }
        this.f6047R = itemAnimator;
        ItemAnimator itemAnimator3 = this.f6047R;
        if (itemAnimator3 != null) {
            itemAnimator3.m32873a(this.f6092bb);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public void m32889p() {
        this.f6052aD++;
    }

    /* renamed from: q */
    void m32887q() {
        m32940b(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32940b(boolean z) {
        this.f6052aD--;
        if (this.f6052aD < 1) {
            this.f6052aD = 0;
            if (z) {
                m33006L();
                m33014D();
            }
        }
    }

    /* renamed from: r */
    boolean m32886r() {
        AccessibilityManager accessibilityManager = this.f6050aB;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* renamed from: L */
    private void m33006L() {
        int i = this.f6049aA;
        this.f6049aA = 0;
        if (i != 0 && m32886r()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(2048);
            AccessibilityEventCompat.m35139b(obtain, i);
            sendAccessibilityEventUnchecked(obtain);
        }
    }

    /* renamed from: s */
    public boolean m32885s() {
        return this.f6052aD > 0;
    }

    /* renamed from: a */
    boolean m32973a(AccessibilityEvent accessibilityEvent) {
        if (!m32885s()) {
            return false;
        }
        int c = accessibilityEvent != null ? AccessibilityEventCompat.m35138c(accessibilityEvent) : 0;
        if (c == 0) {
            c = 0;
        }
        this.f6049aA = c | this.f6049aA;
        return true;
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!m32973a(accessibilityEvent)) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }

    @Nullable
    public ItemAnimator getItemAnimator() {
        return this.f6047R;
    }

    /* renamed from: t */
    void m32884t() {
        if (!this.f6079af && this.f6038I) {
            ViewCompat.m35285a(this, this.f6098bh);
            this.f6079af = true;
        }
    }

    /* renamed from: M */
    private boolean m33005M() {
        return this.f6047R != null && this.f6035F.mo28430d();
    }

    /* renamed from: N */
    private void m33004N() {
        if (this.f6045P) {
            this.f6101x.m32405a();
            if (this.f6046Q) {
                this.f6035F.mo24151a(this);
            }
        }
        if (m33005M()) {
            this.f6101x.m32397b();
        } else {
            this.f6101x.m32385e();
        }
        boolean z = false;
        boolean z2 = this.f6077ad || this.f6078ae;
        this.f6076ac.f6205m = this.f6041L && this.f6047R != null && (this.f6045P || z2 || this.f6035F.f6152z) && (!this.f6045P || this.f6034E.hasStableIds());
        C0829r rVar = this.f6076ac;
        if (rVar.f6205m && z2 && !this.f6045P && m33005M()) {
            z = true;
        }
        rVar.f6206n = z;
    }

    /* renamed from: u */
    void m32883u() {
        if (this.f6034E == null) {
            Log.e(f5998a, "No adapter attached; skipping layout");
        } else if (this.f6035F == null) {
            Log.e(f5998a, "No layout manager attached; skipping layout");
        } else {
            C0829r rVar = this.f6076ac;
            rVar.f6204l = false;
            if (rVar.f6199g == 1) {
                m32999S();
                this.f6035F.m32740f(this);
                m32998T();
            } else if (!this.f6101x.m32383f() && this.f6035F.m32822J() == getWidth() && this.f6035F.m32821K() == getHeight()) {
                this.f6035F.m32740f(this);
            } else {
                this.f6035F.m32740f(this);
                m32998T();
            }
            m32997U();
        }
    }

    /* renamed from: O */
    private void m33003O() {
        int i;
        AbstractC0832u uVar = null;
        View focusedChild = (!this.f6072aY || !hasFocus() || this.f6034E == null) ? null : getFocusedChild();
        if (focusedChild != null) {
            uVar = m32929d(focusedChild);
        }
        if (uVar == null) {
            m33002P();
            return;
        }
        this.f6076ac.f6208p = this.f6034E.hasStableIds() ? uVar.m32577h() : -1L;
        C0829r rVar = this.f6076ac;
        if (this.f6045P) {
            i = -1;
        } else {
            i = uVar.m32566s() ? uVar.f6246d : uVar.m32579f();
        }
        rVar.f6207o = i;
        this.f6076ac.f6209q = m32888p(uVar.f6243a);
    }

    /* renamed from: P */
    private void m33002P() {
        C0829r rVar = this.f6076ac;
        rVar.f6208p = -1L;
        rVar.f6207o = -1;
        rVar.f6209q = -1;
    }

    @Nullable
    /* renamed from: Q */
    private View m33001Q() {
        AbstractC0832u j;
        int i = this.f6076ac.f6207o != -1 ? this.f6076ac.f6207o : 0;
        int i2 = this.f6076ac.m32613i();
        for (int i3 = i; i3 < i2; i3++) {
            AbstractC0832u j2 = m32906j(i3);
            if (j2 == null) {
                break;
            } else if (j2.f6243a.hasFocusable()) {
                return j2.f6243a;
            }
        }
        int min = Math.min(i2, i);
        while (true) {
            min--;
            if (min < 0 || (j = m32906j(min)) == null) {
                return null;
            }
            if (j.f6243a.hasFocusable()) {
                return j.f6243a;
            }
        }
    }

    /* renamed from: R */
    private void m33000R() {
        View view;
        if (this.f6072aY && this.f6034E != null && hasFocus() && getDescendantFocusability() != 393216) {
            if (getDescendantFocusability() != 131072 || !isFocused()) {
                if (!isFocused()) {
                    View focusedChild = getFocusedChild();
                    if (!f6004ao || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                        if (!this.f6102y.m32227c(focusedChild)) {
                            return;
                        }
                    } else if (this.f6102y.m32232b() == 0) {
                        requestFocus();
                        return;
                    }
                }
                View view2 = null;
                AbstractC0832u a = (this.f6076ac.f6208p == -1 || !this.f6034E.hasStableIds()) ? null : m32983a(this.f6076ac.f6208p);
                if (a != null && !this.f6102y.m32227c(a.f6243a) && a.f6243a.hasFocusable()) {
                    view2 = a.f6243a;
                } else if (this.f6102y.m32232b() > 0) {
                    view2 = m33001Q();
                }
                if (view2 != null) {
                    if (this.f6076ac.f6209q == -1 || (view = view2.findViewById(this.f6076ac.f6209q)) == null || !view.isFocusable()) {
                        view = view2;
                    }
                    view.requestFocus();
                }
            }
        }
    }

    /* renamed from: p */
    private int m32888p(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    /* renamed from: a */
    final void m32966a(C0829r rVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f6048W.f6213a;
            rVar.f6210r = overScroller.getFinalX() - overScroller.getCurrX();
            rVar.f6211s = overScroller.getFinalY() - overScroller.getCurrY();
            return;
        }
        rVar.f6210r = 0;
        rVar.f6211s = 0;
    }

    /* renamed from: S */
    private void m32999S() {
        boolean z = true;
        this.f6076ac.m32625a(1);
        m32966a(this.f6076ac);
        this.f6076ac.f6204l = false;
        m32914h();
        this.f6103z.m32297a();
        m32889p();
        m33004N();
        m33003O();
        C0829r rVar = this.f6076ac;
        if (!rVar.f6205m || !this.f6078ae) {
            z = false;
        }
        rVar.f6203k = z;
        this.f6078ae = false;
        this.f6077ad = false;
        C0829r rVar2 = this.f6076ac;
        rVar2.f6202j = rVar2.f6206n;
        this.f6076ac.f6200h = this.f6034E.getItemCount();
        m32954a(this.f6094bd);
        if (this.f6076ac.f6205m) {
            int b = this.f6102y.m32232b();
            for (int i = 0; i < b; i++) {
                AbstractC0832u e = m32924e(this.f6102y.m32231b(i));
                if (!e.m32582c() && (!e.m32569p() || this.f6034E.hasStableIds())) {
                    this.f6103z.m32292a(e, this.f6047R.m32871a(this.f6076ac, e, ItemAnimator.m32866e(e), e.m32562w()));
                    if (this.f6076ac.f6203k && e.m32596B() && !e.m32566s() && !e.m32582c() && !e.m32569p()) {
                        this.f6103z.m32295a(m32965a(e), e);
                    }
                }
            }
        }
        if (this.f6076ac.f6206n) {
            m32880x();
            boolean z2 = this.f6076ac.f6201i;
            C0829r rVar3 = this.f6076ac;
            rVar3.f6201i = false;
            this.f6035F.mo7748c(this.f6100w, rVar3);
            this.f6076ac.f6201i = z2;
            for (int i2 = 0; i2 < this.f6102y.m32232b(); i2++) {
                AbstractC0832u e2 = m32924e(this.f6102y.m32231b(i2));
                if (!e2.m32582c() && !this.f6103z.m32285d(e2)) {
                    int e3 = ItemAnimator.m32866e(e2);
                    boolean a = e2.m32593a(8192);
                    if (!a) {
                        e3 |= 4096;
                    }
                    ItemAnimator.C0803c a2 = this.f6047R.m32871a(this.f6076ac, e2, e3, e2.m32562w());
                    if (a) {
                        m32963a(e2, a2);
                    } else {
                        this.f6103z.m32288b(e2, a2);
                    }
                }
            }
            m32879y();
        } else {
            m32879y();
        }
        m32887q();
        m32955a(false);
        this.f6076ac.f6199g = 2;
    }

    /* renamed from: T */
    private void m32998T() {
        m32914h();
        m32889p();
        this.f6076ac.m32625a(6);
        this.f6101x.m32385e();
        this.f6076ac.f6200h = this.f6034E.getItemCount();
        C0829r rVar = this.f6076ac;
        rVar.f6198f = 0;
        rVar.f6202j = false;
        this.f6035F.mo7748c(this.f6100w, rVar);
        C0829r rVar2 = this.f6076ac;
        rVar2.f6201i = false;
        this.f6085au = null;
        rVar2.f6205m = rVar2.f6205m && this.f6047R != null;
        this.f6076ac.f6199g = 4;
        m32887q();
        m32955a(false);
    }

    /* renamed from: U */
    private void m32997U() {
        this.f6076ac.m32625a(4);
        m32914h();
        m32889p();
        C0829r rVar = this.f6076ac;
        rVar.f6199g = 1;
        if (rVar.f6205m) {
            for (int b = this.f6102y.m32232b() - 1; b >= 0; b--) {
                AbstractC0832u e = m32924e(this.f6102y.m32231b(b));
                if (!e.m32582c()) {
                    long a = m32965a(e);
                    ItemAnimator.C0803c a2 = this.f6047R.m32872a(this.f6076ac, e);
                    AbstractC0832u a3 = this.f6103z.m32296a(a);
                    if (a3 == null || a3.m32582c()) {
                        this.f6103z.m32286c(e, a2);
                    } else {
                        boolean a4 = this.f6103z.m32294a(a3);
                        boolean a5 = this.f6103z.m32294a(e);
                        if (!a4 || a3 != e) {
                            ItemAnimator.C0803c b2 = this.f6103z.m32289b(a3);
                            this.f6103z.m32286c(e, a2);
                            ItemAnimator.C0803c c = this.f6103z.m32287c(e);
                            if (b2 == null) {
                                m32982a(a, e, a3);
                            } else {
                                m32961a(a3, e, b2, c, a4, a5);
                            }
                        } else {
                            this.f6103z.m32286c(e, a2);
                        }
                    }
                }
            }
            this.f6103z.m32291a(this.f6099bi);
        }
        this.f6035F.m32763b(this.f6100w);
        C0829r rVar2 = this.f6076ac;
        rVar2.f6197e = rVar2.f6200h;
        this.f6045P = false;
        this.f6046Q = false;
        C0829r rVar3 = this.f6076ac;
        rVar3.f6205m = false;
        rVar3.f6206n = false;
        this.f6035F.f6152z = false;
        if (this.f6100w.f6168b != null) {
            this.f6100w.f6168b.clear();
        }
        if (this.f6035F.f6138D) {
            AbstractC0811g gVar = this.f6035F;
            gVar.f6137C = 0;
            gVar.f6138D = false;
            this.f6100w.m32684b();
        }
        this.f6035F.mo11902a(this.f6076ac);
        m32887q();
        m32955a(false);
        this.f6103z.m32297a();
        int[] iArr = this.f6094bd;
        if (m32901k(iArr[0], iArr[1])) {
            m32905j(0, 0);
        }
        m33000R();
        m33002P();
    }

    /* renamed from: a */
    private void m32982a(long j, AbstractC0832u uVar, AbstractC0832u uVar2) {
        int b = this.f6102y.m32232b();
        for (int i = 0; i < b; i++) {
            AbstractC0832u e = m32924e(this.f6102y.m32231b(i));
            if (e != uVar && m32965a(e) == j) {
                AbstractC0805a aVar = this.f6034E;
                if (aVar == null || !aVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + e + " \n View Holder 2:" + uVar + m32996a());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + e + " \n View Holder 2:" + uVar + m32996a());
            }
        }
        Log.e(f5998a, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + uVar2 + " cannot be found but it is necessary for " + uVar + m32996a());
    }

    /* renamed from: a */
    void m32963a(AbstractC0832u uVar, ItemAnimator.C0803c cVar) {
        uVar.m32592a(0, 8192);
        if (this.f6076ac.f6203k && uVar.m32596B() && !uVar.m32566s() && !uVar.m32582c()) {
            this.f6103z.m32295a(m32965a(uVar), uVar);
        }
        this.f6103z.m32292a(uVar, cVar);
    }

    /* renamed from: a */
    private void m32954a(int[] iArr) {
        int b = this.f6102y.m32232b();
        if (b == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < b; i3++) {
            AbstractC0832u e = m32924e(this.f6102y.m32231b(i3));
            if (!e.m32582c()) {
                int e2 = e.m32580e();
                if (e2 < i) {
                    i = e2;
                }
                if (e2 > i2) {
                    i2 = e2;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* renamed from: k */
    private boolean m32901k(int i, int i2) {
        m32954a(this.f6094bd);
        int[] iArr = this.f6094bd;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z) {
        AbstractC0832u e = m32924e(view);
        if (e != null) {
            if (e.m32565t()) {
                e.m32571n();
            } else if (!e.m32582c()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + e + m32996a());
            }
        }
        view.clearAnimation();
        m32892n(view);
        super.removeDetachedView(view, z);
    }

    /* renamed from: a */
    long m32965a(AbstractC0832u uVar) {
        return this.f6034E.hasStableIds() ? uVar.m32577h() : uVar.f6245c;
    }

    /* renamed from: a */
    void m32962a(@NonNull AbstractC0832u uVar, @Nullable ItemAnimator.C0803c cVar, @NonNull ItemAnimator.C0803c cVar2) {
        uVar.m32586a(false);
        if (this.f6047R.mo32367b(uVar, cVar, cVar2)) {
            m32884t();
        }
    }

    /* renamed from: b */
    void m32942b(@NonNull AbstractC0832u uVar, @NonNull ItemAnimator.C0803c cVar, @Nullable ItemAnimator.C0803c cVar2) {
        m32923e(uVar);
        uVar.m32586a(false);
        if (this.f6047R.mo32371a(uVar, cVar, cVar2)) {
            m32884t();
        }
    }

    /* renamed from: a */
    private void m32961a(@NonNull AbstractC0832u uVar, @NonNull AbstractC0832u uVar2, @NonNull ItemAnimator.C0803c cVar, @NonNull ItemAnimator.C0803c cVar2, boolean z, boolean z2) {
        uVar.m32586a(false);
        if (z) {
            m32923e(uVar);
        }
        if (uVar != uVar2) {
            if (z2) {
                m32923e(uVar2);
            }
            uVar.f6250h = uVar2;
            m32923e(uVar);
            this.f6100w.m32674c(uVar);
            uVar2.m32586a(false);
            uVar2.f6251i = uVar;
        }
        if (this.f6047R.mo32370a(uVar, uVar2, cVar, cVar2)) {
            m32884t();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TraceCompat.m35485a(f6005ap);
        m32883u();
        TraceCompat.m35486a();
        this.f6041L = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f6089ay != 0 || this.f6043N) {
            this.f6042M = true;
        } else {
            super.requestLayout();
        }
    }

    /* renamed from: v */
    void m32882v() {
        int c = this.f6102y.m32229c();
        for (int i = 0; i < c; i++) {
            ((LayoutParams) this.f6102y.m32226d(i).getLayoutParams()).f6131f = true;
        }
        this.f6100w.m32660j();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        boolean z2;
        super.draw(canvas);
        int size = this.f6037H.size();
        boolean z3 = false;
        for (int i = 0; i < size; i++) {
            this.f6037H.get(i).mo32099b(canvas, this, this.f6076ac);
        }
        EdgeEffect edgeEffect = this.f6055aG;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f6030A ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f6055aG;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f6056aH;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f6030A) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f6056aH;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f6057aI;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f6030A ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f6057aI;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f6058aJ;
        if (edgeEffect7 == null || edgeEffect7.isFinished()) {
            z2 = z;
        } else {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f6030A) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f6058aJ;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 = z3 | z;
            canvas.restoreToCount(save4);
        }
        if (!z2 && this.f6047R != null && this.f6037H.size() > 0 && this.f6047R.mo32190b()) {
            z2 = true;
        }
        if (z2) {
            ViewCompat.m35217h(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f6037H.size();
        for (int i = 0; i < size; i++) {
            this.f6037H.get(i).mo9188a(canvas, this, this.f6076ac);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.f6035F.mo32547a((LayoutParams) layoutParams);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            return gVar.mo6856a();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m32996a());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            return gVar.mo32554a(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m32996a());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            return gVar.mo32549a(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m32996a());
    }

    /* renamed from: w */
    public boolean m32881w() {
        ItemAnimator itemAnimator = this.f6047R;
        return itemAnimator != null && itemAnimator.mo32190b();
    }

    /* renamed from: x */
    void m32880x() {
        int c = this.f6102y.m32229c();
        for (int i = 0; i < c; i++) {
            AbstractC0832u e = m32924e(this.f6102y.m32226d(i));
            if (!e.m32582c()) {
                e.m32585b();
            }
        }
    }

    /* renamed from: y */
    void m32879y() {
        int c = this.f6102y.m32229c();
        for (int i = 0; i < c; i++) {
            AbstractC0832u e = m32924e(this.f6102y.m32226d(i));
            if (!e.m32582c()) {
                e.m32594a();
            }
        }
        this.f6100w.m32661i();
    }

    /* renamed from: g */
    void m32916g(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int c = this.f6102y.m32229c();
        if (i < i2) {
            i5 = i;
            i4 = i2;
            i3 = -1;
        } else {
            i4 = i;
            i5 = i2;
            i3 = 1;
        }
        for (int i6 = 0; i6 < c; i6++) {
            AbstractC0832u e = m32924e(this.f6102y.m32226d(i6));
            if (e != null && e.f6245c >= i5 && e.f6245c <= i4) {
                if (e.f6245c == i) {
                    e.m32590a(i2 - i, false);
                } else {
                    e.m32590a(i3, false);
                }
                this.f6076ac.f6201i = true;
            }
        }
        this.f6100w.m32698a(i, i2);
        requestLayout();
    }

    /* renamed from: h */
    void m32912h(int i, int i2) {
        int c = this.f6102y.m32229c();
        for (int i3 = 0; i3 < c; i3++) {
            AbstractC0832u e = m32924e(this.f6102y.m32226d(i3));
            if (e != null && !e.m32582c() && e.f6245c >= i) {
                e.m32590a(i2, false);
                this.f6076ac.f6201i = true;
            }
        }
        this.f6100w.m32682b(i, i2);
        requestLayout();
    }

    /* renamed from: a */
    void m32987a(int i, int i2, boolean z) {
        int i3 = i + i2;
        int c = this.f6102y.m32229c();
        for (int i4 = 0; i4 < c; i4++) {
            AbstractC0832u e = m32924e(this.f6102y.m32226d(i4));
            if (e != null && !e.m32582c()) {
                if (e.f6245c >= i3) {
                    e.m32590a(-i2, z);
                    this.f6076ac.f6201i = true;
                } else if (e.f6245c >= i) {
                    e.m32591a(i - 1, -i2, z);
                    this.f6076ac.f6201i = true;
                }
            }
        }
        this.f6100w.m32697a(i, i2, z);
        requestLayout();
    }

    /* renamed from: a */
    void m32988a(int i, int i2, Object obj) {
        int c = this.f6102y.m32229c();
        int i3 = i + i2;
        for (int i4 = 0; i4 < c; i4++) {
            View d = this.f6102y.m32226d(i4);
            AbstractC0832u e = m32924e(d);
            if (e != null && !e.m32582c() && e.f6245c >= i && e.f6245c < i3) {
                e.m32584b(2);
                e.m32587a(obj);
                ((LayoutParams) d.getLayoutParams()).f6131f = true;
            }
        }
        this.f6100w.m32676c(i, i2);
    }

    /* renamed from: b */
    boolean m32943b(AbstractC0832u uVar) {
        ItemAnimator itemAnimator = this.f6047R;
        return itemAnimator == null || itemAnimator.mo32195a(uVar, uVar.m32562w());
    }

    /* renamed from: c */
    void m32933c(boolean z) {
        this.f6046Q = z | this.f6046Q;
        this.f6045P = true;
        m32878z();
    }

    /* renamed from: z */
    void m32878z() {
        int c = this.f6102y.m32229c();
        for (int i = 0; i < c; i++) {
            AbstractC0832u e = m32924e(this.f6102y.m32226d(i));
            if (e != null && !e.m32582c()) {
                e.m32584b(6);
            }
        }
        m32882v();
        this.f6100w.m32662h();
    }

    /* renamed from: A */
    public void m33017A() {
        if (this.f6037H.size() != 0) {
            AbstractC0811g gVar = this.f6035F;
            if (gVar != null) {
                gVar.mo32535a("Cannot invalidate item decorations during a scroll or layout");
            }
            m32882v();
            requestLayout();
        }
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f6072aY;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f6072aY = z;
    }

    /* renamed from: b */
    public AbstractC0832u m32949b(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m32924e(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
        return r3;
     */
    @androidx.annotation.Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m32935c(@androidx.annotation.NonNull android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L_0x0004:
            if (r0 == 0) goto L_0x0014
            if (r0 == r2) goto L_0x0014
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L_0x0014
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L_0x0004
        L_0x0014:
            if (r0 != r2) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r3 = 0
        L_0x0018:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m32935c(android.view.View):android.view.View");
    }

    @Nullable
    /* renamed from: d */
    public AbstractC0832u m32929d(@NonNull View view) {
        View c = m32935c(view);
        if (c == null) {
            return null;
        }
        return m32949b(c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static AbstractC0832u m32924e(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f6129d;
    }

    @Deprecated
    /* renamed from: f */
    public int m32919f(@NonNull View view) {
        return m32915g(view);
    }

    /* renamed from: g */
    public int m32915g(@NonNull View view) {
        AbstractC0832u e = m32924e(view);
        if (e != null) {
            return e.m32579f();
        }
        return -1;
    }

    /* renamed from: h */
    public int m32911h(@NonNull View view) {
        AbstractC0832u e = m32924e(view);
        if (e != null) {
            return e.m32580e();
        }
        return -1;
    }

    /* renamed from: i */
    public long m32908i(@NonNull View view) {
        AbstractC0832u e;
        AbstractC0805a aVar = this.f6034E;
        if (aVar == null || !aVar.hasStableIds() || (e = m32924e(view)) == null) {
            return -1L;
        }
        return e.m32577h();
    }

    @Nullable
    @Deprecated
    /* renamed from: h */
    public AbstractC0832u m32913h(int i) {
        return m32984a(i, false);
    }

    @Nullable
    /* renamed from: i */
    public AbstractC0832u m32909i(int i) {
        return m32984a(i, false);
    }

    @Nullable
    /* renamed from: j */
    public AbstractC0832u m32906j(int i) {
        AbstractC0832u uVar = null;
        if (this.f6045P) {
            return null;
        }
        int c = this.f6102y.m32229c();
        for (int i2 = 0; i2 < c; i2++) {
            AbstractC0832u e = m32924e(this.f6102y.m32226d(i2));
            if (e != null && !e.m32566s() && m32928d(e) == i) {
                if (!this.f6102y.m32227c(e.f6243a)) {
                    return e;
                }
                uVar = e;
            }
        }
        return uVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[SYNTHETIC] */
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.recyclerview.widget.RecyclerView.AbstractC0832u m32984a(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.g r0 = r5.f6102y
            int r0 = r0.m32229c()
            r1 = 0
            r2 = 0
        L_0x0008:
            if (r2 >= r0) goto L_0x003a
            androidx.recyclerview.widget.g r3 = r5.f6102y
            android.view.View r3 = r3.m32226d(r2)
            androidx.recyclerview.widget.RecyclerView$u r3 = m32924e(r3)
            if (r3 == 0) goto L_0x0037
            boolean r4 = r3.m32566s()
            if (r4 != 0) goto L_0x0037
            if (r7 == 0) goto L_0x0023
            int r4 = r3.f6245c
            if (r4 == r6) goto L_0x002a
            goto L_0x0037
        L_0x0023:
            int r4 = r3.m32580e()
            if (r4 == r6) goto L_0x002a
            goto L_0x0037
        L_0x002a:
            androidx.recyclerview.widget.g r1 = r5.f6102y
            android.view.View r4 = r3.f6243a
            boolean r1 = r1.m32227c(r4)
            if (r1 == 0) goto L_0x0036
            r1 = r3
            goto L_0x0037
        L_0x0036:
            return r3
        L_0x0037:
            int r2 = r2 + 1
            goto L_0x0008
        L_0x003a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m32984a(int, boolean):androidx.recyclerview.widget.RecyclerView$u");
    }

    /* renamed from: a */
    public AbstractC0832u m32983a(long j) {
        AbstractC0805a aVar = this.f6034E;
        AbstractC0832u uVar = null;
        if (aVar == null || !aVar.hasStableIds()) {
            return null;
        }
        int c = this.f6102y.m32229c();
        for (int i = 0; i < c; i++) {
            AbstractC0832u e = m32924e(this.f6102y.m32226d(i));
            if (e != null && !e.m32566s() && e.m32577h() == j) {
                if (!this.f6102y.m32227c(e.f6243a)) {
                    return e;
                }
                uVar = e;
            }
        }
        return uVar;
    }

    @Nullable
    /* renamed from: a */
    public View m32995a(float f, float f2) {
        for (int b = this.f6102y.m32232b() - 1; b >= 0; b--) {
            View b2 = this.f6102y.m32231b(b);
            float translationX = b2.getTranslationX();
            float translationY = b2.getTranslationY();
            if (f >= b2.getLeft() + translationX && f <= b2.getRight() + translationX && f2 >= b2.getTop() + translationY && f2 <= b2.getBottom() + translationY) {
                return b2;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: k */
    public void m32902k(@AbstractC0059Px int i) {
        int b = this.f6102y.m32232b();
        for (int i2 = 0; i2 < b; i2++) {
            this.f6102y.m32231b(i2).offsetTopAndBottom(i);
        }
    }

    /* renamed from: l */
    public void m32898l(@AbstractC0059Px int i) {
        int b = this.f6102y.m32232b();
        for (int i2 = 0; i2 < b; i2++) {
            this.f6102y.m32231b(i2).offsetLeftAndRight(i);
        }
    }

    /* renamed from: a */
    public void m32976a(@NonNull View view, @NonNull Rect rect) {
        m32948b(view, rect);
    }

    /* renamed from: b */
    static void m32948b(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.f6130e;
        rect.set((view.getLeft() - rect2.left) - layoutParams.leftMargin, (view.getTop() - rect2.top) - layoutParams.topMargin, view.getRight() + rect2.right + layoutParams.rightMargin, view.getBottom() + rect2.bottom + layoutParams.bottomMargin);
    }

    /* renamed from: l */
    Rect m32897l(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f6131f) {
            return layoutParams.f6130e;
        }
        if (this.f6076ac.m32620c() && (layoutParams.m32851f() || layoutParams.m32853d())) {
            return layoutParams.f6130e;
        }
        Rect rect = layoutParams.f6130e;
        rect.set(0, 0, 0, 0);
        int size = this.f6037H.size();
        for (int i = 0; i < size; i++) {
            this.f6032C.set(0, 0, 0, 0);
            this.f6037H.get(i).mo6142a(this.f6032C, view, this, this.f6076ac);
            rect.left += this.f6032C.left;
            rect.top += this.f6032C.top;
            rect.right += this.f6032C.right;
            rect.bottom += this.f6032C.bottom;
        }
        layoutParams.f6131f = false;
        return rect;
    }

    /* renamed from: j */
    void m32905j(int i, int i2) {
        this.f6053aE++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX, scrollY);
        mo9907i(i, i2);
        AbstractC0819k kVar = this.f6073aZ;
        if (kVar != null) {
            kVar.mo8132a(this, i, i2);
        }
        List<AbstractC0819k> list = this.f6091ba;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f6091ba.get(size).mo8132a(this, i, i2);
            }
        }
        this.f6053aE--;
    }

    /* renamed from: n */
    void m32893n(int i) {
        AbstractC0811g gVar = this.f6035F;
        if (gVar != null) {
            gVar.mo7746m(i);
        }
        mo9906m(i);
        AbstractC0819k kVar = this.f6073aZ;
        if (kVar != null) {
            kVar.mo9905a(this, i);
        }
        List<AbstractC0819k> list = this.f6091ba;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f6091ba.get(size).mo9905a(this, i);
            }
        }
    }

    /* renamed from: B */
    public boolean m33016B() {
        return !this.f6041L || this.f6045P || this.f6101x.m32389d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$t */
    /* loaded from: classes.dex */
    public class RunnableC0831t implements Runnable {

        /* renamed from: a */
        OverScroller f6213a;

        /* renamed from: d */
        private int f6216d;

        /* renamed from: e */
        private int f6217e;

        /* renamed from: b */
        Interpolator f6214b = RecyclerView.f6000ak;

        /* renamed from: f */
        private boolean f6218f = false;

        /* renamed from: g */
        private boolean f6219g = false;

        RunnableC0831t() {
            this.f6213a = new OverScroller(RecyclerView.this.getContext(), RecyclerView.f6000ak);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            int i4;
            if (RecyclerView.this.f6035F == null) {
                m32602b();
                return;
            }
            m32599c();
            RecyclerView.this.m32918g();
            OverScroller overScroller = this.f6213a;
            AbstractC0826q qVar = RecyclerView.this.f6035F.f6151y;
            if (overScroller.computeScrollOffset()) {
                int[] iArr = RecyclerView.this.f6081ah;
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i5 = currX - this.f6216d;
                int i6 = currY - this.f6217e;
                this.f6216d = currX;
                this.f6217e = currY;
                if (RecyclerView.this.mo32985a(i5, i6, iArr, (int[]) null, 1)) {
                    i5 -= iArr[0];
                    i6 -= iArr[1];
                }
                if (RecyclerView.this.f6034E != null) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.m32986a(i5, i6, recyclerView.f6082ai);
                    i4 = RecyclerView.this.f6082ai[0];
                    i3 = RecyclerView.this.f6082ai[1];
                    i2 = i5 - i4;
                    i = i6 - i3;
                    if (qVar != null && !qVar.m32643g() && qVar.m32642h()) {
                        int i7 = RecyclerView.this.f6076ac.m32613i();
                        if (i7 == 0) {
                            qVar.m32645f();
                        } else if (qVar.m32641i() >= i7) {
                            qVar.m32648c(i7 - 1);
                            qVar.m32653a(i5 - i2, i6 - i);
                        } else {
                            qVar.m32653a(i5 - i2, i6 - i);
                        }
                    }
                } else {
                    i4 = 0;
                    i3 = 0;
                    i2 = 0;
                    i = 0;
                }
                if (!RecyclerView.this.f6037H.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m32930d(i5, i6);
                }
                if (!RecyclerView.this.mo32991a(i4, i3, i2, i, (int[]) null, 1) && !(i2 == 0 && i == 0)) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i8 = i2 != currX ? i2 < 0 ? -currVelocity : i2 > 0 ? currVelocity : 0 : 0;
                    if (i == currY) {
                        currVelocity = 0;
                    } else if (i < 0) {
                        currVelocity = -currVelocity;
                    } else if (i <= 0) {
                        currVelocity = 0;
                    }
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        RecyclerView.this.m32925e(i8, currVelocity);
                    }
                    if ((i8 != 0 || i2 == currX || overScroller.getFinalX() == 0) && (currVelocity != 0 || i == currY || overScroller.getFinalY() == 0)) {
                        overScroller.abortAnimation();
                    }
                }
                if (!(i4 == 0 && i3 == 0)) {
                    RecyclerView.this.m32905j(i4, i3);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = (i5 == 0 && i6 == 0) || (i5 != 0 && RecyclerView.this.f6035F.mo11857h() && i4 == i5) || (i6 != 0 && RecyclerView.this.f6035F.mo7841i() && i3 == i6);
                if (overScroller.isFinished() || (!z && !RecyclerView.this.mo32952b(1))) {
                    RecyclerView.this.setScrollState(0);
                    if (RecyclerView.f6014g) {
                        RecyclerView.this.f6075ab.m32117a();
                    }
                    RecyclerView.this.mo32993a(1);
                } else {
                    m32609a();
                    if (RecyclerView.this.f6074aa != null) {
                        RecyclerView.this.f6074aa.m32124a(RecyclerView.this, i5, i6);
                    }
                }
            }
            if (qVar != null) {
                if (qVar.m32643g()) {
                    qVar.m32653a(0, 0);
                }
                if (!this.f6219g) {
                    qVar.m32645f();
                }
            }
            m32598d();
        }

        /* renamed from: c */
        private void m32599c() {
            this.f6219g = false;
            this.f6218f = true;
        }

        /* renamed from: d */
        private void m32598d() {
            this.f6218f = false;
            if (this.f6219g) {
                m32609a();
            }
        }

        /* renamed from: a */
        void m32609a() {
            if (this.f6218f) {
                this.f6219g = true;
                return;
            }
            RecyclerView.this.removeCallbacks(this);
            ViewCompat.m35285a(RecyclerView.this, this);
        }

        /* renamed from: a */
        public void m32607a(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f6217e = 0;
            this.f6216d = 0;
            this.f6213a.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m32609a();
        }

        /* renamed from: b */
        public void m32601b(int i, int i2) {
            m32605a(i, i2, 0, 0);
        }

        /* renamed from: a */
        public void m32605a(int i, int i2, int i3, int i4) {
            m32606a(i, i2, m32600b(i, i2, i3, i4));
        }

        /* renamed from: a */
        private float m32608a(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        /* renamed from: b */
        private int m32600b(int i, int i2, int i3, int i4) {
            int i5;
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int sqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int sqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            int width = z ? RecyclerView.this.getWidth() : RecyclerView.this.getHeight();
            int i6 = width / 2;
            float f = width;
            float f2 = i6;
            float a = f2 + (m32608a(Math.min(1.0f, (sqrt2 * 1.0f) / f)) * f2);
            if (sqrt > 0) {
                i5 = Math.round(Math.abs(a / sqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    abs = abs2;
                }
                i5 = (int) (((abs / f) + 1.0f) * 300.0f);
            }
            return Math.min(i5, 2000);
        }

        /* renamed from: a */
        public void m32606a(int i, int i2, int i3) {
            m32604a(i, i2, i3, RecyclerView.f6000ak);
        }

        /* renamed from: a */
        public void m32603a(int i, int i2, Interpolator interpolator) {
            int b = m32600b(i, i2, 0, 0);
            if (interpolator == null) {
                interpolator = RecyclerView.f6000ak;
            }
            m32604a(i, i2, b, interpolator);
        }

        /* renamed from: a */
        public void m32604a(int i, int i2, int i3, Interpolator interpolator) {
            if (this.f6214b != interpolator) {
                this.f6214b = interpolator;
                this.f6213a = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            RecyclerView.this.setScrollState(2);
            this.f6217e = 0;
            this.f6216d = 0;
            this.f6213a.startScroll(0, 0, i, i2, i3);
            if (Build.VERSION.SDK_INT < 23) {
                this.f6213a.computeScrollOffset();
            }
            m32609a();
        }

        /* renamed from: b */
        public void m32602b() {
            RecyclerView.this.removeCallbacks(this);
            this.f6213a.abortAnimation();
        }
    }

    /* renamed from: C */
    void m33015C() {
        int b = this.f6102y.m32232b();
        for (int i = 0; i < b; i++) {
            View b2 = this.f6102y.m32231b(i);
            AbstractC0832u b3 = m32949b(b2);
            if (!(b3 == null || b3.f6251i == null)) {
                View view = b3.f6251i.f6243a;
                int left = b2.getLeft();
                int top2 = b2.getTop();
                if (left != view.getLeft() || top2 != view.getTop()) {
                    view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$o */
    /* loaded from: classes.dex */
    public class C0824o extends AbstractC0807c {
        C0824o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807c
        /* renamed from: a */
        public void mo32658a() {
            RecyclerView.this.m32941b((String) null);
            RecyclerView.this.f6076ac.f6201i = true;
            RecyclerView.this.m32933c(true);
            if (!RecyclerView.this.f6101x.m32389d()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807c
        /* renamed from: a */
        public void mo32656a(int i, int i2, Object obj) {
            RecyclerView.this.m32941b((String) null);
            if (RecyclerView.this.f6101x.m32401a(i, i2, obj)) {
                m32655b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807c
        /* renamed from: b */
        public void mo32654b(int i, int i2) {
            RecyclerView.this.m32941b((String) null);
            if (RecyclerView.this.f6101x.m32395b(i, i2)) {
                m32655b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807c
        /* renamed from: c */
        public void mo28238c(int i, int i2) {
            RecyclerView.this.m32941b((String) null);
            if (RecyclerView.this.f6101x.m32391c(i, i2)) {
                m32655b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0807c
        /* renamed from: a */
        public void mo32657a(int i, int i2, int i3) {
            RecyclerView.this.m32941b((String) null);
            if (RecyclerView.this.f6101x.m32402a(i, i2, i3)) {
                m32655b();
            }
        }

        /* renamed from: b */
        void m32655b() {
            if (!RecyclerView.f6013f || !RecyclerView.this.f6039J || !RecyclerView.this.f6038I) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f6044O = true;
                recyclerView.requestLayout();
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            ViewCompat.m35285a(recyclerView2, recyclerView2.f6031B);
        }
    }

    /* loaded from: classes.dex */
    public static class EdgeEffectFactory {

        /* renamed from: a */
        public static final int f6109a = 0;

        /* renamed from: b */
        public static final int f6110b = 1;

        /* renamed from: c */
        public static final int f6111c = 2;

        /* renamed from: d */
        public static final int f6112d = 3;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface EdgeDirection {
        }

        @NonNull
        /* renamed from: a */
        protected EdgeEffect m32876a(@NonNull RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$l */
    /* loaded from: classes.dex */
    public static class C0820l {

        /* renamed from: b */
        private static final int f6159b = 5;

        /* renamed from: a */
        SparseArray<C0821a> f6160a = new SparseArray<>();

        /* renamed from: c */
        private int f6161c = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.recyclerview.widget.RecyclerView$l$a */
        /* loaded from: classes.dex */
        public static class C0821a {

            /* renamed from: a */
            final ArrayList<AbstractC0832u> f6162a = new ArrayList<>();

            /* renamed from: b */
            int f6163b = 5;

            /* renamed from: c */
            long f6164c = 0;

            /* renamed from: d */
            long f6165d = 0;

            C0821a() {
            }
        }

        /* renamed from: a */
        public void m32715a() {
            for (int i = 0; i < this.f6160a.size(); i++) {
                this.f6160a.valueAt(i).f6162a.clear();
            }
        }

        /* renamed from: a */
        public void m32713a(int i, int i2) {
            C0821a c = m32702c(i);
            c.f6163b = i2;
            ArrayList<AbstractC0832u> arrayList = c.f6162a;
            while (arrayList.size() > i2) {
                arrayList.remove(arrayList.size() - 1);
            }
        }

        /* renamed from: a */
        public int m32714a(int i) {
            return m32702c(i).f6162a.size();
        }

        @Nullable
        /* renamed from: b */
        public AbstractC0832u m32706b(int i) {
            C0821a aVar = this.f6160a.get(i);
            if (aVar == null || aVar.f6162a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC0832u> arrayList = aVar.f6162a;
            return arrayList.remove(arrayList.size() - 1);
        }

        /* renamed from: b */
        int m32707b() {
            int i = 0;
            for (int i2 = 0; i2 < this.f6160a.size(); i2++) {
                ArrayList<AbstractC0832u> arrayList = this.f6160a.valueAt(i2).f6162a;
                if (arrayList != null) {
                    i += arrayList.size();
                }
            }
            return i;
        }

        /* renamed from: a */
        public void m32708a(AbstractC0832u uVar) {
            int i = uVar.m32576i();
            ArrayList<AbstractC0832u> arrayList = m32702c(i).f6162a;
            if (this.f6160a.get(i).f6163b > arrayList.size()) {
                uVar.m32561x();
                arrayList.add(uVar);
            }
        }

        /* renamed from: a */
        long m32710a(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* renamed from: a */
        void m32712a(int i, long j) {
            C0821a c = m32702c(i);
            c.f6164c = m32710a(c.f6164c, j);
        }

        /* renamed from: b */
        void m32705b(int i, long j) {
            C0821a c = m32702c(i);
            c.f6165d = m32710a(c.f6165d, j);
        }

        /* renamed from: a */
        boolean m32711a(int i, long j, long j2) {
            long j3 = m32702c(i).f6164c;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: b */
        boolean m32704b(int i, long j, long j2) {
            long j3 = m32702c(i).f6165d;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: c */
        void m32703c() {
            this.f6161c++;
        }

        /* renamed from: d */
        void m32701d() {
            this.f6161c--;
        }

        /* renamed from: a */
        void m32709a(AbstractC0805a aVar, AbstractC0805a aVar2, boolean z) {
            if (aVar != null) {
                m32701d();
            }
            if (!z && this.f6161c == 0) {
                m32715a();
            }
            if (aVar2 != null) {
                m32703c();
            }
        }

        /* renamed from: c */
        private C0821a m32702c(int i) {
            C0821a aVar = this.f6160a.get(i);
            if (aVar != null) {
                return aVar;
            }
            C0821a aVar2 = new C0821a();
            this.f6160a.put(i, aVar2);
            return aVar2;
        }
    }

    @Nullable
    /* renamed from: m */
    static RecyclerView m32895m(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView m = m32895m(viewGroup.getChildAt(i));
            if (m != null) {
                return m;
            }
        }
        return null;
    }

    /* renamed from: c */
    static void m32934c(@NonNull AbstractC0832u uVar) {
        if (uVar.f6244b != null) {
            RecyclerView recyclerView = uVar.f6244b.get();
            while (recyclerView != null) {
                if (recyclerView != uVar.f6243a) {
                    ViewParent parent = recyclerView.getParent();
                    recyclerView = parent instanceof View ? (View) parent : null;
                } else {
                    return;
                }
            }
            uVar.f6244b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        if (f6014g) {
            return System.nanoTime();
        }
        return 0L;
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$m */
    /* loaded from: classes.dex */
    public final class C0822m {

        /* renamed from: f */
        static final int f6166f = 2;

        /* renamed from: e */
        C0820l f6171e;

        /* renamed from: j */
        private AbstractC0830s f6175j;

        /* renamed from: a */
        final ArrayList<AbstractC0832u> f6167a = new ArrayList<>();

        /* renamed from: b */
        ArrayList<AbstractC0832u> f6168b = null;

        /* renamed from: c */
        final ArrayList<AbstractC0832u> f6169c = new ArrayList<>();

        /* renamed from: h */
        private final List<AbstractC0832u> f6173h = Collections.unmodifiableList(this.f6167a);

        /* renamed from: i */
        private int f6174i = 2;

        /* renamed from: d */
        int f6170d = 2;

        public C0822m() {
        }

        /* renamed from: a */
        public void m32700a() {
            this.f6167a.clear();
            m32673d();
        }

        /* renamed from: a */
        public void m32699a(int i) {
            this.f6174i = i;
            m32684b();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public void m32684b() {
            this.f6170d = this.f6174i + (RecyclerView.this.f6035F != null ? RecyclerView.this.f6035F.f6137C : 0);
            for (int size = this.f6169c.size() - 1; size >= 0 && this.f6169c.size() > this.f6170d; size--) {
                m32672d(size);
            }
        }

        @NonNull
        /* renamed from: c */
        public List<AbstractC0832u> m32678c() {
            return this.f6173h;
        }

        /* renamed from: a */
        boolean m32687a(AbstractC0832u uVar) {
            if (uVar.m32566s()) {
                return RecyclerView.this.f6076ac.m32620c();
            }
            if (uVar.f6245c < 0 || uVar.f6245c >= RecyclerView.this.f6034E.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + uVar + RecyclerView.this.m32996a());
            } else if (RecyclerView.this.f6076ac.m32620c() || RecyclerView.this.f6034E.getItemViewType(uVar.f6245c) == uVar.m32576i()) {
                return !RecyclerView.this.f6034E.hasStableIds() || uVar.m32577h() == RecyclerView.this.f6034E.getItemId(uVar.f6245c);
            } else {
                return false;
            }
        }

        /* renamed from: a */
        private boolean m32686a(@NonNull AbstractC0832u uVar, int i, int i2, long j) {
            uVar.f6240E = RecyclerView.this;
            int i3 = uVar.m32576i();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.f6171e.m32704b(i3, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.f6034E.bindViewHolder(uVar, i);
            this.f6171e.m32705b(uVar.m32576i(), RecyclerView.this.getNanoTime() - nanoTime);
            m32667e(uVar);
            if (!RecyclerView.this.f6076ac.m32620c()) {
                return true;
            }
            uVar.f6249g = i2;
            return true;
        }

        /* renamed from: a */
        public void m32692a(@NonNull View view, int i) {
            LayoutParams layoutParams;
            AbstractC0832u e = RecyclerView.m32924e(view);
            if (e != null) {
                int b = RecyclerView.this.f6101x.m32396b(i);
                if (b < 0 || b >= RecyclerView.this.f6034E.getItemCount()) {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + b + ").state:" + RecyclerView.this.f6076ac.m32613i() + RecyclerView.this.m32996a());
                }
                m32686a(e, b, i, Long.MAX_VALUE);
                ViewGroup.LayoutParams layoutParams2 = e.f6243a.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                    e.f6243a.setLayoutParams(layoutParams);
                } else if (!RecyclerView.this.checkLayoutParams(layoutParams2)) {
                    layoutParams = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams2);
                    e.f6243a.setLayoutParams(layoutParams);
                } else {
                    layoutParams = (LayoutParams) layoutParams2;
                }
                boolean z = true;
                layoutParams.f6131f = true;
                layoutParams.f6129d = e;
                if (e.f6243a.getParent() != null) {
                    z = false;
                }
                layoutParams.f6132g = z;
                return;
            }
            throw new IllegalArgumentException("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter" + RecyclerView.this.m32996a());
        }

        /* renamed from: b */
        public int m32683b(int i) {
            if (i >= 0 && i < RecyclerView.this.f6076ac.m32613i()) {
                return !RecyclerView.this.f6076ac.m32620c() ? i : RecyclerView.this.f6101x.m32396b(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.f6076ac.m32613i() + RecyclerView.this.m32996a());
        }

        @NonNull
        /* renamed from: c */
        public View m32677c(int i) {
            return m32696a(i, false);
        }

        /* renamed from: a */
        View m32696a(int i, boolean z) {
            return m32695a(i, z, Long.MAX_VALUE).f6243a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:96:0x020c  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x021a  */
        @androidx.annotation.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.recyclerview.widget.RecyclerView.AbstractC0832u m32695a(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 629
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.C0822m.m32695a(int, boolean, long):androidx.recyclerview.widget.RecyclerView$u");
        }

        /* renamed from: e */
        private void m32667e(AbstractC0832u uVar) {
            if (RecyclerView.this.m32886r()) {
                View view = uVar.f6243a;
                if (ViewCompat.m35213i(view) == 0) {
                    ViewCompat.m35228e(view, 1);
                }
                if (!ViewCompat.m35235d(view)) {
                    uVar.m32584b(16384);
                    ViewCompat.m35291a(view, RecyclerView.this.f6080ag.m31956b());
                }
            }
        }

        /* renamed from: f */
        private void m32664f(AbstractC0832u uVar) {
            if (uVar.f6243a instanceof ViewGroup) {
                m32691a((ViewGroup) uVar.f6243a, false);
            }
        }

        /* renamed from: a */
        private void m32691a(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m32691a((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                    return;
                }
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }

        /* renamed from: a */
        public void m32693a(@NonNull View view) {
            AbstractC0832u e = RecyclerView.m32924e(view);
            if (e.m32565t()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (e.m32575j()) {
                e.m32574k();
            } else if (e.m32573l()) {
                e.m32572m();
            }
            m32679b(e);
        }

        /* renamed from: b */
        void m32680b(View view) {
            m32679b(RecyclerView.m32924e(view));
        }

        /* renamed from: d */
        void m32673d() {
            for (int size = this.f6169c.size() - 1; size >= 0; size--) {
                m32672d(size);
            }
            this.f6169c.clear();
            if (RecyclerView.f6014g) {
                RecyclerView.this.f6075ab.m32117a();
            }
        }

        /* renamed from: d */
        void m32672d(int i) {
            m32685a(this.f6169c.get(i), true);
            this.f6169c.remove(i);
        }

        /* renamed from: b */
        void m32679b(AbstractC0832u uVar) {
            boolean z;
            boolean z2 = false;
            if (uVar.m32575j() || uVar.f6243a.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(uVar.m32575j());
                sb.append(" isAttached:");
                if (uVar.f6243a.getParent() != null) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(RecyclerView.this.m32996a());
                throw new IllegalArgumentException(sb.toString());
            } else if (uVar.m32565t()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + uVar + RecyclerView.this.m32996a());
            } else if (!uVar.m32582c()) {
                boolean A = uVar.m32597A();
                if ((RecyclerView.this.f6034E != null && A && RecyclerView.this.f6034E.onFailedToRecycleView(uVar)) || uVar.m32560y()) {
                    if (this.f6170d <= 0 || uVar.m32593a(526)) {
                        z = false;
                    } else {
                        int size = this.f6169c.size();
                        if (size >= this.f6170d && size > 0) {
                            m32672d(0);
                            size--;
                        }
                        if (RecyclerView.f6014g && size > 0 && !RecyclerView.this.f6075ab.m32116a(uVar.f6245c)) {
                            int i = size - 1;
                            while (i >= 0) {
                                if (!RecyclerView.this.f6075ab.m32116a(this.f6169c.get(i).f6245c)) {
                                    break;
                                }
                                i--;
                            }
                            size = i + 1;
                        }
                        this.f6169c.add(size, uVar);
                        z = true;
                    }
                    if (!z) {
                        m32685a(uVar, true);
                        z2 = true;
                    }
                } else {
                    z = false;
                }
                RecyclerView.this.f6103z.m32282g(uVar);
                if (!z && !z2 && A) {
                    uVar.f6240E = null;
                }
            } else {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m32996a());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m32685a(@NonNull AbstractC0832u uVar, boolean z) {
            RecyclerView.m32934c(uVar);
            if (uVar.m32593a(16384)) {
                uVar.m32592a(0, 16384);
                ViewCompat.m35291a(uVar.f6243a, (AccessibilityDelegateCompat) null);
            }
            if (z) {
                m32670d(uVar);
            }
            uVar.f6240E = null;
            m32663g().m32708a(uVar);
        }

        /* renamed from: c */
        void m32675c(View view) {
            AbstractC0832u e = RecyclerView.m32924e(view);
            e.f6237B = null;
            e.f6238C = false;
            e.m32572m();
            m32679b(e);
        }

        /* renamed from: d */
        void m32671d(View view) {
            AbstractC0832u e = RecyclerView.m32924e(view);
            if (!e.m32593a(12) && e.m32596B() && !RecyclerView.this.m32943b(e)) {
                if (this.f6168b == null) {
                    this.f6168b = new ArrayList<>();
                }
                e.m32589a(this, true);
                this.f6168b.add(e);
            } else if (!e.m32569p() || e.m32566s() || RecyclerView.this.f6034E.hasStableIds()) {
                e.m32589a(this, false);
                this.f6167a.add(e);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m32996a());
            }
        }

        /* renamed from: c */
        void m32674c(AbstractC0832u uVar) {
            if (uVar.f6238C) {
                this.f6168b.remove(uVar);
            } else {
                this.f6167a.remove(uVar);
            }
            uVar.f6237B = null;
            uVar.f6238C = false;
            uVar.m32572m();
        }

        /* renamed from: e */
        int m32669e() {
            return this.f6167a.size();
        }

        /* renamed from: e */
        View m32668e(int i) {
            return this.f6167a.get(i).f6243a;
        }

        /* renamed from: f */
        void m32666f() {
            this.f6167a.clear();
            ArrayList<AbstractC0832u> arrayList = this.f6168b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: f */
        AbstractC0832u m32665f(int i) {
            int size;
            int b;
            ArrayList<AbstractC0832u> arrayList = this.f6168b;
            if (arrayList == null || (size = arrayList.size()) == 0) {
                return null;
            }
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0832u uVar = this.f6168b.get(i2);
                if (!uVar.m32573l() && uVar.m32580e() == i) {
                    uVar.m32584b(32);
                    return uVar;
                }
            }
            if (RecyclerView.this.f6034E.hasStableIds() && (b = RecyclerView.this.f6101x.m32396b(i)) > 0 && b < RecyclerView.this.f6034E.getItemCount()) {
                long itemId = RecyclerView.this.f6034E.getItemId(b);
                for (int i3 = 0; i3 < size; i3++) {
                    AbstractC0832u uVar2 = this.f6168b.get(i3);
                    if (!uVar2.m32573l() && uVar2.m32577h() == itemId) {
                        uVar2.m32584b(32);
                        return uVar2;
                    }
                }
            }
            return null;
        }

        /* renamed from: b */
        AbstractC0832u m32681b(int i, boolean z) {
            View c;
            int size = this.f6167a.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0832u uVar = this.f6167a.get(i2);
                if (!uVar.m32573l() && uVar.m32580e() == i && !uVar.m32569p() && (RecyclerView.this.f6076ac.f6202j || !uVar.m32566s())) {
                    uVar.m32584b(32);
                    return uVar;
                }
            }
            if (z || (c = RecyclerView.this.f6102y.m32228c(i)) == null) {
                int size2 = this.f6169c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC0832u uVar2 = this.f6169c.get(i3);
                    if (!uVar2.m32569p() && uVar2.m32580e() == i) {
                        if (!z) {
                            this.f6169c.remove(i3);
                        }
                        return uVar2;
                    }
                }
                return null;
            }
            AbstractC0832u e = RecyclerView.m32924e(c);
            RecyclerView.this.f6102y.m32223e(c);
            int b = RecyclerView.this.f6102y.m32230b(c);
            if (b != -1) {
                RecyclerView.this.f6102y.m32224e(b);
                m32671d(c);
                e.m32584b(8224);
                return e;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + e + RecyclerView.this.m32996a());
        }

        /* renamed from: a */
        AbstractC0832u m32694a(long j, int i, boolean z) {
            for (int size = this.f6167a.size() - 1; size >= 0; size--) {
                AbstractC0832u uVar = this.f6167a.get(size);
                if (uVar.m32577h() == j && !uVar.m32573l()) {
                    if (i == uVar.m32576i()) {
                        uVar.m32584b(32);
                        if (uVar.m32566s() && !RecyclerView.this.f6076ac.m32620c()) {
                            uVar.m32592a(2, 14);
                        }
                        return uVar;
                    } else if (!z) {
                        this.f6167a.remove(size);
                        RecyclerView.this.removeDetachedView(uVar.f6243a, false);
                        m32675c(uVar.f6243a);
                    }
                }
            }
            int size2 = this.f6169c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC0832u uVar2 = this.f6169c.get(size2);
                if (uVar2.m32577h() == j) {
                    if (i == uVar2.m32576i()) {
                        if (!z) {
                            this.f6169c.remove(size2);
                        }
                        return uVar2;
                    } else if (!z) {
                        m32672d(size2);
                        return null;
                    }
                }
            }
        }

        /* renamed from: d */
        void m32670d(@NonNull AbstractC0832u uVar) {
            if (RecyclerView.this.f6036G != null) {
                RecyclerView.this.f6036G.m32659a(uVar);
            }
            if (RecyclerView.this.f6034E != null) {
                RecyclerView.this.f6034E.onViewRecycled(uVar);
            }
            if (RecyclerView.this.f6076ac != null) {
                RecyclerView.this.f6103z.m32282g(uVar);
            }
        }

        /* renamed from: a */
        void m32690a(AbstractC0805a aVar, AbstractC0805a aVar2, boolean z) {
            m32700a();
            m32663g().m32709a(aVar, aVar2, z);
        }

        /* renamed from: a */
        void m32698a(int i, int i2) {
            int i3;
            int i4;
            int i5;
            if (i < i2) {
                i5 = i;
                i4 = i2;
                i3 = -1;
            } else {
                i4 = i;
                i5 = i2;
                i3 = 1;
            }
            int size = this.f6169c.size();
            for (int i6 = 0; i6 < size; i6++) {
                AbstractC0832u uVar = this.f6169c.get(i6);
                if (uVar != null && uVar.f6245c >= i5 && uVar.f6245c <= i4) {
                    if (uVar.f6245c == i) {
                        uVar.m32590a(i2 - i, false);
                    } else {
                        uVar.m32590a(i3, false);
                    }
                }
            }
        }

        /* renamed from: b */
        void m32682b(int i, int i2) {
            int size = this.f6169c.size();
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC0832u uVar = this.f6169c.get(i3);
                if (uVar != null && uVar.f6245c >= i) {
                    uVar.m32590a(i2, true);
                }
            }
        }

        /* renamed from: a */
        void m32697a(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f6169c.size() - 1; size >= 0; size--) {
                AbstractC0832u uVar = this.f6169c.get(size);
                if (uVar != null) {
                    if (uVar.f6245c >= i3) {
                        uVar.m32590a(-i2, z);
                    } else if (uVar.f6245c >= i) {
                        uVar.m32584b(8);
                        m32672d(size);
                    }
                }
            }
        }

        /* renamed from: a */
        void m32688a(AbstractC0830s sVar) {
            this.f6175j = sVar;
        }

        /* renamed from: a */
        void m32689a(C0820l lVar) {
            C0820l lVar2 = this.f6171e;
            if (lVar2 != null) {
                lVar2.m32701d();
            }
            this.f6171e = lVar;
            if (this.f6171e != null && RecyclerView.this.getAdapter() != null) {
                this.f6171e.m32703c();
            }
        }

        /* renamed from: g */
        C0820l m32663g() {
            if (this.f6171e == null) {
                this.f6171e = new C0820l();
            }
            return this.f6171e;
        }

        /* renamed from: c */
        void m32676c(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f6169c.size() - 1; size >= 0; size--) {
                AbstractC0832u uVar = this.f6169c.get(size);
                if (uVar != null && (i3 = uVar.f6245c) >= i && i3 < i4) {
                    uVar.m32584b(2);
                    m32672d(size);
                }
            }
        }

        /* renamed from: h */
        void m32662h() {
            int size = this.f6169c.size();
            for (int i = 0; i < size; i++) {
                AbstractC0832u uVar = this.f6169c.get(i);
                if (uVar != null) {
                    uVar.m32584b(6);
                    uVar.m32587a((Object) null);
                }
            }
            if (RecyclerView.this.f6034E == null || !RecyclerView.this.f6034E.hasStableIds()) {
                m32673d();
            }
        }

        /* renamed from: i */
        void m32661i() {
            int size = this.f6169c.size();
            for (int i = 0; i < size; i++) {
                this.f6169c.get(i).m32594a();
            }
            int size2 = this.f6167a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f6167a.get(i2).m32594a();
            }
            ArrayList<AbstractC0832u> arrayList = this.f6168b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f6168b.get(i3).m32594a();
                }
            }
        }

        /* renamed from: j */
        void m32660j() {
            int size = this.f6169c.size();
            for (int i = 0; i < size; i++) {
                LayoutParams layoutParams = (LayoutParams) this.f6169c.get(i).f6243a.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.f6131f = true;
                }
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0805a<VH extends AbstractC0832u> {
        private final C0806b mObservable = new C0806b();
        private boolean mHasStableIds = false;

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(@NonNull VH vh, int i);

        @NonNull
        public abstract VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(@NonNull VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(@NonNull VH vh) {
        }

        public void onViewDetachedFromWindow(@NonNull VH vh) {
        }

        public void onViewRecycled(@NonNull VH vh) {
        }

        public void onBindViewHolder(@NonNull VH vh, int i, @NonNull List<Object> list) {
            onBindViewHolder(vh, i);
        }

        @NonNull
        public final VH createViewHolder(@NonNull ViewGroup viewGroup, int i) {
            try {
                TraceCompat.m35485a(RecyclerView.f6029v);
                VH onCreateViewHolder = onCreateViewHolder(viewGroup, i);
                if (onCreateViewHolder.f6243a.getParent() == null) {
                    onCreateViewHolder.f6248f = i;
                    return onCreateViewHolder;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                TraceCompat.m35486a();
            }
        }

        public final void bindViewHolder(@NonNull VH vh, int i) {
            vh.f6245c = i;
            if (hasStableIds()) {
                vh.f6247e = getItemId(i);
            }
            vh.m32592a(1, 519);
            TraceCompat.m35485a(RecyclerView.f6026s);
            onBindViewHolder(vh, i, vh.m32562w());
            vh.m32563v();
            ViewGroup.LayoutParams layoutParams = vh.f6243a.getLayoutParams();
            if (layoutParams instanceof LayoutParams) {
                ((LayoutParams) layoutParams).f6131f = true;
            }
            TraceCompat.m35486a();
        }

        public void setHasStableIds(boolean z) {
            if (!hasObservers()) {
                this.mHasStableIds = z;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final boolean hasObservers() {
            return this.mObservable.m32843a();
        }

        public void registerAdapterDataObserver(@NonNull AbstractC0807c cVar) {
            this.mObservable.registerObserver(cVar);
        }

        public void unregisterAdapterDataObserver(@NonNull AbstractC0807c cVar) {
            this.mObservable.unregisterObserver(cVar);
        }

        public final void notifyDataSetChanged() {
            this.mObservable.m32840b();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.m32842a(i, 1);
        }

        public final void notifyItemChanged(int i, @Nullable Object obj) {
            this.mObservable.m32841a(i, 1, obj);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.m32842a(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2, @Nullable Object obj) {
            this.mObservable.m32841a(i, i2, obj);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.m32839b(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.m32837d(i, i2);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.m32839b(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.m32838c(i, 1);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.m32838c(i, i2);
        }
    }

    /* renamed from: n */
    void m32892n(View view) {
        AbstractC0832u e = m32924e(view);
        m32900k(view);
        AbstractC0805a aVar = this.f6034E;
        if (!(aVar == null || e == null)) {
            aVar.onViewDetachedFromWindow(e);
        }
        List<AbstractC0816h> list = this.f6051aC;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f6051aC.get(size).mo7744b(view);
            }
        }
    }

    /* renamed from: o */
    void m32890o(View view) {
        AbstractC0832u e = m32924e(view);
        m32904j(view);
        AbstractC0805a aVar = this.f6034E;
        if (!(aVar == null || e == null)) {
            aVar.onViewAttachedToWindow(e);
        }
        List<AbstractC0816h> list = this.f6051aC;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f6051aC.get(size).mo7745a(view);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0811g {

        /* renamed from: C */
        int f6137C;

        /* renamed from: D */
        boolean f6138D;

        /* renamed from: e */
        private int f6143e;

        /* renamed from: f */
        private int f6144f;

        /* renamed from: g */
        private int f6145g;

        /* renamed from: h */
        private int f6146h;

        /* renamed from: u */
        ChildHelper f6147u;

        /* renamed from: v */
        RecyclerView f6148v;
        @Nullable

        /* renamed from: y */
        AbstractC0826q f6151y;

        /* renamed from: a */
        private final ViewBoundsCheck.AbstractC0839b f6139a = new ViewBoundsCheck.AbstractC0839b() { // from class: androidx.recyclerview.widget.RecyclerView.g.1
            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: a */
            public int mo32412a() {
                return AbstractC0811g.this.m32825G();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: b */
            public View mo32409b() {
                return AbstractC0811g.this.f6148v;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: a */
            public View mo32411a(int i) {
                return AbstractC0811g.this.m32732j(i);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: c */
            public int mo32407c() {
                return AbstractC0811g.this.m32820L();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: d */
            public int mo32406d() {
                return AbstractC0811g.this.m32822J() - AbstractC0811g.this.m32818N();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: a */
            public int mo32410a(View view) {
                return AbstractC0811g.this.m32726o(view) - ((LayoutParams) view.getLayoutParams()).leftMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: b */
            public int mo32408b(View view) {
                return AbstractC0811g.this.m32724q(view) + ((LayoutParams) view.getLayoutParams()).rightMargin;
            }
        };

        /* renamed from: b */
        private final ViewBoundsCheck.AbstractC0839b f6140b = new ViewBoundsCheck.AbstractC0839b() { // from class: androidx.recyclerview.widget.RecyclerView.g.2
            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: a */
            public int mo32412a() {
                return AbstractC0811g.this.m32825G();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: b */
            public View mo32409b() {
                return AbstractC0811g.this.f6148v;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: a */
            public View mo32411a(int i) {
                return AbstractC0811g.this.m32732j(i);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: c */
            public int mo32407c() {
                return AbstractC0811g.this.m32819M();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: d */
            public int mo32406d() {
                return AbstractC0811g.this.m32821K() - AbstractC0811g.this.m32817O();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: a */
            public int mo32410a(View view) {
                return AbstractC0811g.this.m32725p(view) - ((LayoutParams) view.getLayoutParams()).topMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.AbstractC0839b
            /* renamed from: b */
            public int mo32408b(View view) {
                return AbstractC0811g.this.m32723r(view) + ((LayoutParams) view.getLayoutParams()).bottomMargin;
            }
        };

        /* renamed from: w */
        ViewBoundsCheck f6149w = new ViewBoundsCheck(this.f6139a);

        /* renamed from: x */
        ViewBoundsCheck f6150x = new ViewBoundsCheck(this.f6140b);

        /* renamed from: z */
        boolean f6152z = false;

        /* renamed from: A */
        boolean f6135A = false;

        /* renamed from: B */
        boolean f6136B = false;

        /* renamed from: c */
        private boolean f6141c = true;

        /* renamed from: d */
        private boolean f6142d = true;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$g$a */
        /* loaded from: classes.dex */
        public interface AbstractC0814a {
            /* renamed from: b */
            void mo32113b(int i, int i2);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$g$b */
        /* loaded from: classes.dex */
        public static class C0815b {

            /* renamed from: a */
            public int f6155a;

            /* renamed from: b */
            public int f6156b;

            /* renamed from: c */
            public boolean f6157c;

            /* renamed from: d */
            public boolean f6158d;
        }

        /* renamed from: F */
        public int m32826F() {
            return -1;
        }

        /* renamed from: a */
        public int mo7754a(int i, C0822m mVar, C0829r rVar) {
            return 0;
        }

        @Nullable
        /* renamed from: a */
        public View mo11906a(@NonNull View view, int i, @NonNull C0822m mVar, @NonNull C0829r rVar) {
            return null;
        }

        /* renamed from: a */
        public abstract LayoutParams mo6856a();

        /* renamed from: a */
        public void mo32556a(int i, int i2, C0829r rVar, AbstractC0814a aVar) {
        }

        /* renamed from: a */
        public void mo32801a(int i, AbstractC0814a aVar) {
        }

        /* renamed from: a */
        public void mo11908a(Parcelable parcelable) {
        }

        /* renamed from: a */
        public void mo11904a(@Nullable AbstractC0805a aVar, @Nullable AbstractC0805a aVar2) {
        }

        /* renamed from: a */
        public void mo11902a(C0829r rVar) {
        }

        /* renamed from: a */
        public void mo24151a(@NonNull RecyclerView recyclerView) {
        }

        /* renamed from: a */
        public void mo24149a(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: a */
        public void mo24148a(@NonNull RecyclerView recyclerView, int i, int i2, int i3) {
        }

        /* renamed from: a */
        public boolean mo32547a(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        /* renamed from: a */
        public boolean m32782a(@NonNull C0822m mVar, @NonNull C0829r rVar, @NonNull View view, int i, @Nullable Bundle bundle) {
            return false;
        }

        /* renamed from: a */
        public boolean mo11899a(@NonNull RecyclerView recyclerView, @NonNull ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        /* renamed from: b */
        public int mo7750b(int i, C0822m mVar, C0829r rVar) {
            return 0;
        }

        /* renamed from: b */
        public void mo24137b(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: c */
        public int mo11871c(@NonNull C0829r rVar) {
            return 0;
        }

        /* renamed from: c */
        public void mo24131c(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: d */
        public int m32749d(@NonNull C0822m mVar, @NonNull C0829r rVar) {
            return 0;
        }

        /* renamed from: d */
        public int mo11866d(@NonNull C0829r rVar) {
            return 0;
        }

        @Nullable
        /* renamed from: d */
        public View m32750d(@NonNull View view, int i) {
            return null;
        }

        @CallSuper
        /* renamed from: d */
        public void mo7747d(RecyclerView recyclerView) {
        }

        /* renamed from: d */
        public boolean mo28430d() {
            return false;
        }

        /* renamed from: e */
        public int mo11862e(@NonNull C0829r rVar) {
            return 0;
        }

        /* renamed from: e */
        public void mo11864e(int i) {
        }

        @Deprecated
        /* renamed from: e */
        public void m32744e(RecyclerView recyclerView) {
        }

        /* renamed from: e */
        public boolean m32745e(@NonNull C0822m mVar, @NonNull C0829r rVar) {
            return false;
        }

        /* renamed from: f */
        public int mo11860f(@NonNull C0829r rVar) {
            return 0;
        }

        /* renamed from: g */
        public int mo11858g(@NonNull C0829r rVar) {
            return 0;
        }

        @Nullable
        /* renamed from: g */
        public Parcelable mo11859g() {
            return null;
        }

        /* renamed from: h */
        public int mo11856h(@NonNull C0829r rVar) {
            return 0;
        }

        /* renamed from: h */
        public boolean mo11857h() {
            return false;
        }

        /* renamed from: i */
        public boolean mo7841i() {
            return false;
        }

        /* renamed from: m */
        public void mo7746m(int i) {
        }

        /* renamed from: s */
        boolean mo32722s() {
            return false;
        }

        /* renamed from: b */
        void m32761b(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f6148v = null;
                this.f6147u = null;
                this.f6145g = 0;
                this.f6146h = 0;
            } else {
                this.f6148v = recyclerView;
                this.f6147u = recyclerView.f6102y;
                this.f6145g = recyclerView.getWidth();
                this.f6146h = recyclerView.getHeight();
            }
            this.f6143e = 1073741824;
            this.f6144f = 1073741824;
        }

        /* renamed from: d */
        void m32752d(int i, int i2) {
            this.f6145g = View.MeasureSpec.getSize(i);
            this.f6143e = View.MeasureSpec.getMode(i);
            if (this.f6143e == 0 && !RecyclerView.f6012e) {
                this.f6145g = 0;
            }
            this.f6146h = View.MeasureSpec.getSize(i2);
            this.f6144f = View.MeasureSpec.getMode(i2);
            if (this.f6144f == 0 && !RecyclerView.f6012e) {
                this.f6146h = 0;
            }
        }

        /* renamed from: e */
        void m32747e(int i, int i2) {
            int G = m32825G();
            if (G == 0) {
                this.f6148v.m32920f(i, i2);
                return;
            }
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MIN_VALUE;
            for (int i7 = 0; i7 < G; i7++) {
                View j = m32732j(i7);
                Rect rect = this.f6148v.f6032C;
                m32790a(j, rect);
                if (rect.left < i3) {
                    i3 = rect.left;
                }
                if (rect.right > i5) {
                    i5 = rect.right;
                }
                if (rect.top < i4) {
                    i4 = rect.top;
                }
                if (rect.bottom > i6) {
                    i6 = rect.bottom;
                }
            }
            this.f6148v.f6032C.set(i3, i4, i5, i6);
            mo32553a(this.f6148v.f6032C, i, i2);
        }

        /* renamed from: a */
        public void mo32553a(Rect rect, int i, int i2) {
            mo28425g(m32806a(i, rect.width() + m32820L() + m32818N(), m32810W()), m32806a(i2, rect.height() + m32819M() + m32817O(), m32809X()));
        }

        /* renamed from: y */
        public void m32717y() {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* renamed from: b */
        public void m32757b(String str) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                recyclerView.m32956a(str);
            }
        }

        /* renamed from: a */
        public static int m32806a(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* renamed from: a */
        public void mo32535a(String str) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                recyclerView.m32941b(str);
            }
        }

        @Deprecated
        /* renamed from: e */
        public void m32743e(boolean z) {
            this.f6136B = z;
        }

        /* renamed from: e */
        public boolean mo32511e() {
            return this.f6136B;
        }

        /* renamed from: f */
        public final void m32739f(boolean z) {
            if (z != this.f6142d) {
                this.f6142d = z;
                this.f6137C = 0;
                RecyclerView recyclerView = this.f6148v;
                if (recyclerView != null) {
                    recyclerView.f6100w.m32684b();
                }
            }
        }

        /* renamed from: z */
        public final boolean m32716z() {
            return this.f6142d;
        }

        /* renamed from: c */
        void m32753c(RecyclerView recyclerView) {
            this.f6135A = true;
            mo7747d(recyclerView);
        }

        /* renamed from: b */
        void m32759b(RecyclerView recyclerView, C0822m mVar) {
            this.f6135A = false;
            mo11901a(recyclerView, mVar);
        }

        /* renamed from: A */
        public boolean m32831A() {
            return this.f6135A;
        }

        /* renamed from: a */
        public void m32774a(Runnable runnable) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                ViewCompat.m35285a(recyclerView, runnable);
            }
        }

        /* renamed from: b */
        public boolean m32758b(Runnable runnable) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        @CallSuper
        /* renamed from: a */
        public void mo11901a(RecyclerView recyclerView, C0822m mVar) {
            m32744e(recyclerView);
        }

        /* renamed from: B */
        public boolean m32830B() {
            RecyclerView recyclerView = this.f6148v;
            return recyclerView != null && recyclerView.f6030A;
        }

        /* renamed from: c */
        public void mo7748c(C0822m mVar, C0829r rVar) {
            Log.e(RecyclerView.f5998a, "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        /* renamed from: a */
        public LayoutParams mo32549a(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new LayoutParams(layoutParams);
        }

        /* renamed from: a */
        public LayoutParams mo32554a(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        /* renamed from: a */
        public void mo11900a(RecyclerView recyclerView, C0829r rVar, int i) {
            Log.e(RecyclerView.f5998a, "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* renamed from: a */
        public void m32779a(AbstractC0826q qVar) {
            AbstractC0826q qVar2 = this.f6151y;
            if (!(qVar2 == null || qVar == qVar2 || !qVar2.m32642h())) {
                this.f6151y.m32645f();
            }
            this.f6151y = qVar;
            this.f6151y.m32650a(this.f6148v, this);
        }

        /* renamed from: C */
        public boolean m32829C() {
            AbstractC0826q qVar = this.f6151y;
            return qVar != null && qVar.m32642h();
        }

        /* renamed from: D */
        public int m32828D() {
            return ViewCompat.m35191p(this.f6148v);
        }

        /* renamed from: a */
        public void m32798a(View view) {
            if (this.f6148v.f6047R != null) {
                this.f6148v.f6047R.mo32183d(RecyclerView.m32924e(view));
            }
        }

        /* renamed from: b */
        public void m32770b(View view) {
            m32797a(view, -1);
        }

        /* renamed from: a */
        public void m32797a(View view, int i) {
            m32791a(view, i, true);
        }

        /* renamed from: c */
        public void m32756c(View view) {
            m32769b(view, -1);
        }

        /* renamed from: b */
        public void m32769b(View view, int i) {
            m32791a(view, i, false);
        }

        /* renamed from: a */
        private void m32791a(View view, int i, boolean z) {
            AbstractC0832u e = RecyclerView.m32924e(view);
            if (z || e.m32566s()) {
                this.f6148v.f6103z.m32284e(e);
            } else {
                this.f6148v.f6103z.m32283f(e);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (e.m32573l() || e.m32575j()) {
                if (e.m32575j()) {
                    e.m32574k();
                } else {
                    e.m32572m();
                }
                this.f6147u.m32235a(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f6148v) {
                int b = this.f6147u.m32230b(view);
                if (i == -1) {
                    i = this.f6147u.m32232b();
                }
                if (b == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f6148v.indexOfChild(view) + this.f6148v.m32996a());
                } else if (b != i) {
                    this.f6148v.f6035F.m32742f(b, i);
                }
            } else {
                this.f6147u.m32234a(view, i, false);
                layoutParams.f6131f = true;
                AbstractC0826q qVar = this.f6151y;
                if (qVar != null && qVar.m32642h()) {
                    this.f6151y.m32649b(view);
                }
            }
            if (layoutParams.f6132g) {
                e.f6243a.invalidate();
                layoutParams.f6132g = false;
            }
        }

        /* renamed from: d */
        public void m32751d(View view) {
            this.f6147u.m32236a(view);
        }

        /* renamed from: h */
        public void m32736h(int i) {
            if (m32732j(i) != null) {
                this.f6147u.m32237a(i);
            }
        }

        /* renamed from: E */
        public void m32827E() {
            for (int G = m32825G() - 1; G >= 0; G--) {
                this.f6147u.m32237a(G);
            }
        }

        /* renamed from: e */
        public int m32746e(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).m32849h();
        }

        /* renamed from: f */
        public int m32741f(@NonNull View view) {
            return RecyclerView.m32924e(view).m32576i();
        }

        @Nullable
        /* renamed from: g */
        public View m32738g(@NonNull View view) {
            View c;
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView == null || (c = recyclerView.m32935c(view)) == null || this.f6147u.m32227c(c)) {
                return null;
            }
            return c;
        }

        @Nullable
        /* renamed from: c */
        public View mo11873c(int i) {
            int G = m32825G();
            for (int i2 = 0; i2 < G; i2++) {
                View j = m32732j(i2);
                AbstractC0832u e = RecyclerView.m32924e(j);
                if (e != null && e.m32580e() == i && !e.m32582c() && (this.f6148v.f6076ac.m32620c() || !e.m32566s())) {
                    return j;
                }
            }
            return null;
        }

        /* renamed from: h */
        public void m32735h(@NonNull View view) {
            int b = this.f6147u.m32230b(view);
            if (b >= 0) {
                m32802a(b, view);
            }
        }

        /* renamed from: i */
        public void m32734i(int i) {
            m32802a(i, m32732j(i));
        }

        /* renamed from: a */
        private void m32802a(int i, @NonNull View view) {
            this.f6147u.m32224e(i);
        }

        /* renamed from: a */
        public void m32792a(@NonNull View view, int i, LayoutParams layoutParams) {
            AbstractC0832u e = RecyclerView.m32924e(view);
            if (e.m32566s()) {
                this.f6148v.f6103z.m32284e(e);
            } else {
                this.f6148v.f6103z.m32283f(e);
            }
            this.f6147u.m32235a(view, i, layoutParams, e.m32566s());
        }

        /* renamed from: c */
        public void m32755c(@NonNull View view, int i) {
            m32792a(view, i, (LayoutParams) view.getLayoutParams());
        }

        /* renamed from: i */
        public void m32733i(@NonNull View view) {
            m32755c(view, -1);
        }

        /* renamed from: j */
        public void m32731j(@NonNull View view) {
            this.f6148v.removeDetachedView(view, false);
        }

        /* renamed from: f */
        public void m32742f(int i, int i2) {
            View j = m32732j(i);
            if (j != null) {
                m32734i(i);
                m32755c(j, i2);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.f6148v.toString());
        }

        /* renamed from: a */
        public void m32788a(@NonNull View view, @NonNull C0822m mVar) {
            m32784a(mVar, this.f6147u.m32230b(view), view);
        }

        /* renamed from: a */
        public void m32800a(int i, @NonNull C0822m mVar) {
            m32784a(mVar, i, m32732j(i));
        }

        /* renamed from: b */
        public void m32764b(@NonNull View view, @NonNull C0822m mVar) {
            m32751d(view);
            mVar.m32693a(view);
        }

        /* renamed from: b */
        public void m32771b(int i, @NonNull C0822m mVar) {
            View j = m32732j(i);
            m32736h(i);
            mVar.m32693a(j);
        }

        /* renamed from: G */
        public int m32825G() {
            ChildHelper gVar = this.f6147u;
            if (gVar != null) {
                return gVar.m32232b();
            }
            return 0;
        }

        @Nullable
        /* renamed from: j */
        public View m32732j(int i) {
            ChildHelper gVar = this.f6147u;
            if (gVar != null) {
                return gVar.m32231b(i);
            }
            return null;
        }

        /* renamed from: H */
        public int m32824H() {
            return this.f6143e;
        }

        /* renamed from: I */
        public int m32823I() {
            return this.f6144f;
        }

        @AbstractC0059Px
        /* renamed from: J */
        public int m32822J() {
            return this.f6145g;
        }

        @AbstractC0059Px
        /* renamed from: K */
        public int m32821K() {
            return this.f6146h;
        }

        @AbstractC0059Px
        /* renamed from: L */
        public int m32820L() {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        @AbstractC0059Px
        /* renamed from: M */
        public int m32819M() {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        @AbstractC0059Px
        /* renamed from: N */
        public int m32818N() {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        @AbstractC0059Px
        /* renamed from: O */
        public int m32817O() {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        @AbstractC0059Px
        /* renamed from: P */
        public int m32816P() {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                return ViewCompat.m35179w(recyclerView);
            }
            return 0;
        }

        @AbstractC0059Px
        /* renamed from: Q */
        public int m32815Q() {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                return ViewCompat.m35178x(recyclerView);
            }
            return 0;
        }

        /* renamed from: R */
        public boolean m32814R() {
            RecyclerView recyclerView = this.f6148v;
            return recyclerView != null && recyclerView.isFocused();
        }

        /* renamed from: S */
        public boolean m32813S() {
            RecyclerView recyclerView = this.f6148v;
            return recyclerView != null && recyclerView.hasFocus();
        }

        @Nullable
        /* renamed from: T */
        public View m32812T() {
            View focusedChild;
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f6147u.m32227c(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* renamed from: U */
        public int mo28462U() {
            RecyclerView recyclerView = this.f6148v;
            AbstractC0805a adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        /* renamed from: k */
        public void mo32503k(@AbstractC0059Px int i) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                recyclerView.m32898l(i);
            }
        }

        /* renamed from: l */
        public void mo32501l(@AbstractC0059Px int i) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null) {
                recyclerView.m32902k(i);
            }
        }

        /* renamed from: k */
        public void m32730k(@NonNull View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.f6148v;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.f6148v.m32996a());
            }
            AbstractC0832u e = RecyclerView.m32924e(view);
            e.m32584b(128);
            this.f6148v.f6103z.m32282g(e);
        }

        /* renamed from: l */
        public void m32729l(@NonNull View view) {
            AbstractC0832u e = RecyclerView.m32924e(view);
            e.m32570o();
            e.m32561x();
            e.m32584b(4);
        }

        /* renamed from: a */
        public void mo28459a(@NonNull C0822m mVar) {
            for (int G = m32825G() - 1; G >= 0; G--) {
                m32784a(mVar, G, m32732j(G));
            }
        }

        /* renamed from: a */
        private void m32784a(C0822m mVar, int i, View view) {
            AbstractC0832u e = RecyclerView.m32924e(view);
            if (!e.m32582c()) {
                if (!e.m32569p() || e.m32566s() || this.f6148v.f6034E.hasStableIds()) {
                    m32734i(i);
                    mVar.m32671d(view);
                    this.f6148v.f6103z.m32281h(e);
                    return;
                }
                m32736h(i);
                mVar.m32679b(e);
            }
        }

        /* renamed from: b */
        void m32763b(C0822m mVar) {
            int e = mVar.m32669e();
            for (int i = e - 1; i >= 0; i--) {
                View e2 = mVar.m32668e(i);
                AbstractC0832u e3 = RecyclerView.m32924e(e2);
                if (!e3.m32582c()) {
                    e3.m32586a(false);
                    if (e3.m32565t()) {
                        this.f6148v.removeDetachedView(e2, false);
                    }
                    if (this.f6148v.f6047R != null) {
                        this.f6148v.f6047R.mo32183d(e3);
                    }
                    e3.m32586a(true);
                    mVar.m32675c(e2);
                }
            }
            mVar.m32666f();
            if (e > 0) {
                this.f6148v.invalidate();
            }
        }

        /* renamed from: a */
        public void m32796a(@NonNull View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect l = this.f6148v.m32897l(view);
            int i3 = i + l.left + l.right;
            int i4 = i2 + l.top + l.bottom;
            int a = m32805a(m32822J(), m32824H(), m32820L() + m32818N() + i3, layoutParams.width, mo11857h());
            int a2 = m32805a(m32821K(), m32823I(), m32819M() + m32817O() + i4, layoutParams.height, mo7841i());
            if (m32766b(view, a, a2, layoutParams)) {
                view.measure(a, a2);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m32794a(View view, int i, int i2, LayoutParams layoutParams) {
            return !this.f6141c || !m32772b(view.getMeasuredWidth(), i, layoutParams.width) || !m32772b(view.getMeasuredHeight(), i2, layoutParams.height);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public boolean m32766b(View view, int i, int i2, LayoutParams layoutParams) {
            return view.isLayoutRequested() || !this.f6141c || !m32772b(view.getWidth(), i, layoutParams.width) || !m32772b(view.getHeight(), i2, layoutParams.height);
        }

        /* renamed from: V */
        public boolean m32811V() {
            return this.f6141c;
        }

        /* renamed from: g */
        public void m32737g(boolean z) {
            this.f6141c = z;
        }

        /* renamed from: b */
        private static boolean m32772b(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        /* renamed from: b */
        public void m32768b(@NonNull View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect l = this.f6148v.m32897l(view);
            int i3 = i + l.left + l.right;
            int i4 = i2 + l.top + l.bottom;
            int a = m32805a(m32822J(), m32824H(), m32820L() + m32818N() + layoutParams.leftMargin + layoutParams.rightMargin + i3, layoutParams.width, mo11857h());
            int a2 = m32805a(m32821K(), m32823I(), m32819M() + m32817O() + layoutParams.topMargin + layoutParams.bottomMargin + i4, layoutParams.height, mo7841i());
            if (m32766b(view, a, a2, layoutParams)) {
                view.measure(a, a2);
            }
        }

        @Deprecated
        /* renamed from: a */
        public static int m32804a(int i, int i2, int i3, boolean z) {
            int i4 = i - i2;
            int i5 = 0;
            int max = Math.max(0, i4);
            if (z) {
                if (i3 >= 0) {
                    max = i3;
                    i5 = 1073741824;
                } else {
                    max = 0;
                }
            } else if (i3 >= 0) {
                max = i3;
                i5 = 1073741824;
            } else if (i3 == -1) {
                i5 = 1073741824;
            } else if (i3 == -2) {
                i5 = Integer.MIN_VALUE;
            } else {
                max = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(max, i5);
        }

        /* renamed from: a */
        public static int m32805a(int i, int i2, int i3, int i4, boolean z) {
            int i5 = i - i3;
            i2 = 0;
            int max = Math.max(0, i5);
            if (z) {
                if (i4 >= 0) {
                    max = i4;
                    i2 = 1073741824;
                } else if (i4 == -1) {
                    if (i2 != Integer.MIN_VALUE) {
                        if (i2 == 0) {
                            i2 = 0;
                            max = 0;
                        } else if (i2 != 1073741824) {
                            i2 = 0;
                            max = 0;
                        }
                    }
                    max = max;
                } else {
                    if (i4 == -2) {
                        max = 0;
                    }
                    max = 0;
                }
            } else if (i4 >= 0) {
                max = i4;
                i2 = 1073741824;
            } else if (i4 == -1) {
                i2 = i2;
            } else {
                if (i4 == -2) {
                    if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                        i2 = Integer.MIN_VALUE;
                    }
                }
                max = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(max, i2);
        }

        /* renamed from: m */
        public int m32728m(@NonNull View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f6130e;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* renamed from: n */
        public int m32727n(@NonNull View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f6130e;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* renamed from: a */
        public void m32795a(@NonNull View view, int i, int i2, int i3, int i4) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f6130e;
            view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
        }

        /* renamed from: b */
        public void m32767b(@NonNull View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.f6130e;
            view.layout(i + rect.left + layoutParams.leftMargin, i2 + rect.top + layoutParams.topMargin, (i3 - rect.right) - layoutParams.rightMargin, (i4 - rect.bottom) - layoutParams.bottomMargin);
        }

        /* renamed from: a */
        public void m32787a(@NonNull View view, boolean z, @NonNull Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).f6130e;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (!(this.f6148v == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
                RectF rectF = this.f6148v.f6033D;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* renamed from: a */
        public void m32790a(@NonNull View view, @NonNull Rect rect) {
            RecyclerView.m32948b(view, rect);
        }

        /* renamed from: o */
        public int m32726o(@NonNull View view) {
            return view.getLeft() - m32719u(view);
        }

        /* renamed from: p */
        public int m32725p(@NonNull View view) {
            return view.getTop() - m32721s(view);
        }

        /* renamed from: q */
        public int m32724q(@NonNull View view) {
            return view.getRight() + m32718v(view);
        }

        /* renamed from: r */
        public int m32723r(@NonNull View view) {
            return view.getBottom() + m32720t(view);
        }

        /* renamed from: b */
        public void m32765b(@NonNull View view, @NonNull Rect rect) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m32897l(view));
            }
        }

        /* renamed from: s */
        public int m32721s(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f6130e.top;
        }

        /* renamed from: t */
        public int m32720t(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f6130e.bottom;
        }

        /* renamed from: u */
        public int m32719u(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f6130e.left;
        }

        /* renamed from: v */
        public int m32718v(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f6130e.right;
        }

        /* renamed from: b */
        private int[] m32760b(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            int[] iArr = new int[2];
            int L = m32820L();
            int M = m32819M();
            int J = m32822J() - m32818N();
            int K = m32821K() - m32817O();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top2 = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top2;
            int i = left - L;
            int min = Math.min(0, i);
            int i2 = top2 - M;
            int min2 = Math.min(0, i2);
            int i3 = width - J;
            int max = Math.max(0, i3);
            int max2 = Math.max(0, height - K);
            if (m32828D() != 1) {
                max = min != 0 ? min : Math.min(i, max);
            } else if (max == 0) {
                max = Math.max(min, i3);
            }
            if (min2 == 0) {
                min2 = Math.min(i2, max2);
            }
            iArr[0] = max;
            iArr[1] = min2;
            return iArr;
        }

        /* renamed from: a */
        public boolean m32778a(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z) {
            return m32777a(recyclerView, view, rect, z, false);
        }

        /* renamed from: a */
        public boolean m32777a(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z, boolean z2) {
            int[] b = m32760b(recyclerView, view, rect, z);
            int i = b[0];
            int i2 = b[1];
            if ((z2 && !m32748d(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.m32951b(i, i2);
            }
            return true;
        }

        /* renamed from: a */
        public boolean m32786a(@NonNull View view, boolean z, boolean z2) {
            boolean z3 = this.f6149w.m32419a(view, 24579) && this.f6150x.m32419a(view, 24579);
            return z ? z3 : !z3;
        }

        /* renamed from: d */
        private boolean m32748d(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int L = m32820L();
            int M = m32819M();
            int J = m32822J() - m32818N();
            int K = m32821K() - m32817O();
            Rect rect = this.f6148v.f6032C;
            m32790a(focusedChild, rect);
            return rect.left - i < J && rect.right - i > L && rect.top - i2 < K && rect.bottom - i2 > M;
        }

        @Deprecated
        /* renamed from: a */
        public boolean m32776a(@NonNull RecyclerView recyclerView, @NonNull View view, @Nullable View view2) {
            return m32829C() || recyclerView.m32885s();
        }

        /* renamed from: a */
        public boolean m32775a(@NonNull RecyclerView recyclerView, @NonNull C0829r rVar, @NonNull View view, @Nullable View view2) {
            return m32776a(recyclerView, view, view2);
        }

        /* renamed from: a */
        public void mo24147a(@NonNull RecyclerView recyclerView, int i, int i2, @Nullable Object obj) {
            mo24131c(recyclerView, i, i2);
        }

        /* renamed from: a */
        public void mo24152a(@NonNull C0822m mVar, @NonNull C0829r rVar, int i, int i2) {
            this.f6148v.m32920f(i, i2);
        }

        /* renamed from: g */
        public void mo28425g(int i, int i2) {
            this.f6148v.setMeasuredDimension(i, i2);
        }

        @AbstractC0059Px
        /* renamed from: W */
        public int m32810W() {
            return ViewCompat.m35346D(this.f6148v);
        }

        @AbstractC0059Px
        /* renamed from: X */
        public int m32809X() {
            return ViewCompat.m35345E(this.f6148v);
        }

        /* renamed from: Y */
        void m32808Y() {
            AbstractC0826q qVar = this.f6151y;
            if (qVar != null) {
                qVar.m32645f();
            }
        }

        /* renamed from: b */
        void m32762b(AbstractC0826q qVar) {
            if (this.f6151y == qVar) {
                this.f6151y = null;
            }
        }

        /* renamed from: c */
        public void m32754c(@NonNull C0822m mVar) {
            for (int G = m32825G() - 1; G >= 0; G--) {
                if (!RecyclerView.m32924e(m32732j(G)).m32582c()) {
                    m32771b(G, mVar);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m32785a(AccessibilityNodeInfoCompat dVar) {
            m32780a(this.f6148v.f6100w, this.f6148v.f6076ac, dVar);
        }

        /* renamed from: a */
        public void m32780a(@NonNull C0822m mVar, @NonNull C0829r rVar, @NonNull AccessibilityNodeInfoCompat dVar) {
            if (this.f6148v.canScrollVertically(-1) || this.f6148v.canScrollHorizontally(-1)) {
                dVar.m35051d(8192);
                dVar.m35001l(true);
            }
            if (this.f6148v.canScrollVertically(1) || this.f6148v.canScrollHorizontally(1)) {
                dVar.m35051d(4096);
                dVar.m35001l(true);
            }
            dVar.m35064b(AccessibilityNodeInfoCompat.C0475b.m34969a(mo32545a(mVar, rVar), mo32526b(mVar, rVar), m32745e(mVar, rVar), m32749d(mVar, rVar)));
        }

        /* renamed from: a */
        public void mo32548a(@NonNull AccessibilityEvent accessibilityEvent) {
            m32781a(this.f6148v.f6100w, this.f6148v.f6076ac, accessibilityEvent);
        }

        /* renamed from: a */
        public void m32781a(@NonNull C0822m mVar, @NonNull C0829r rVar, @NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z = true;
                if (!recyclerView.canScrollVertically(1) && !this.f6148v.canScrollVertically(-1) && !this.f6148v.canScrollHorizontally(-1) && !this.f6148v.canScrollHorizontally(1)) {
                    z = false;
                }
                accessibilityEvent.setScrollable(z);
                if (this.f6148v.f6034E != null) {
                    accessibilityEvent.setItemCount(this.f6148v.f6034E.getItemCount());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m32789a(View view, AccessibilityNodeInfoCompat dVar) {
            AbstractC0832u e = RecyclerView.m32924e(view);
            if (e != null && !e.m32566s() && !this.f6147u.m32227c(e.f6243a)) {
                mo32544a(this.f6148v.f6100w, this.f6148v.f6076ac, view, dVar);
            }
        }

        /* renamed from: a */
        public void mo32544a(@NonNull C0822m mVar, @NonNull C0829r rVar, @NonNull View view, @NonNull AccessibilityNodeInfoCompat dVar) {
            dVar.m35055c(AccessibilityNodeInfoCompat.C0476c.m34963a(mo7841i() ? m32746e(view) : 0, 1, mo11857h() ? m32746e(view) : 0, 1, false, false));
        }

        /* renamed from: Z */
        public void m32807Z() {
            this.f6152z = true;
        }

        /* renamed from: a */
        public int mo32545a(@NonNull C0822m mVar, @NonNull C0829r rVar) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView == null || recyclerView.f6034E == null || !mo7841i()) {
                return 1;
            }
            return this.f6148v.f6034E.getItemCount();
        }

        /* renamed from: b */
        public int mo32526b(@NonNull C0822m mVar, @NonNull C0829r rVar) {
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView == null || recyclerView.f6034E == null || !mo11857h()) {
                return 1;
            }
            return this.f6148v.f6034E.getItemCount();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m32803a(int i, @Nullable Bundle bundle) {
            return m32783a(this.f6148v.f6100w, this.f6148v.f6076ac, i, bundle);
        }

        /* renamed from: a */
        public boolean m32783a(@NonNull C0822m mVar, @NonNull C0829r rVar, int i, @Nullable Bundle bundle) {
            int i2;
            int i3;
            RecyclerView recyclerView = this.f6148v;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                i3 = recyclerView.canScrollVertically(1) ? (m32821K() - m32819M()) - m32817O() : 0;
                i2 = this.f6148v.canScrollHorizontally(1) ? (m32822J() - m32820L()) - m32818N() : 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                i3 = recyclerView.canScrollVertically(-1) ? -((m32821K() - m32819M()) - m32817O()) : 0;
                i2 = this.f6148v.canScrollHorizontally(-1) ? -((m32822J() - m32820L()) - m32818N()) : 0;
            }
            if (i3 == 0 && i2 == 0) {
                return false;
            }
            this.f6148v.m32951b(i2, i3);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public boolean m32793a(@NonNull View view, int i, @Nullable Bundle bundle) {
            return m32782a(this.f6148v.f6100w, this.f6148v.f6076ac, view, i, bundle);
        }

        /* renamed from: a */
        public static C0815b m32799a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
            C0815b bVar = new C0815b();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0785R.styleable.RecyclerView, i, i2);
            bVar.f6155a = obtainStyledAttributes.getInt(C0785R.styleable.RecyclerView_android_orientation, 1);
            bVar.f6156b = obtainStyledAttributes.getInt(C0785R.styleable.RecyclerView_spanCount, 1);
            bVar.f6157c = obtainStyledAttributes.getBoolean(C0785R.styleable.RecyclerView_reverseLayout, false);
            bVar.f6158d = obtainStyledAttributes.getBoolean(C0785R.styleable.RecyclerView_stackFromEnd, false);
            obtainStyledAttributes.recycle();
            return bVar;
        }

        /* renamed from: f */
        void m32740f(RecyclerView recyclerView) {
            m32752d(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: aa */
        public boolean m32773aa() {
            int G = m32825G();
            for (int i = 0; i < G; i++) {
                ViewGroup.LayoutParams layoutParams = m32732j(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0810f {
        @Deprecated
        /* renamed from: a */
        public void m32834a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        @Deprecated
        /* renamed from: b */
        public void m32832b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        /* renamed from: a */
        public void mo9188a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull C0829r rVar) {
            m32834a(canvas, recyclerView);
        }

        /* renamed from: b */
        public void mo32099b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull C0829r rVar) {
            m32832b(canvas, recyclerView);
        }

        @Deprecated
        /* renamed from: a */
        public void m32833a(@NonNull Rect rect, int i, @NonNull RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* renamed from: a */
        public void mo6142a(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull C0829r rVar) {
            m32833a(rect, ((LayoutParams) view.getLayoutParams()).m32849h(), recyclerView);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$u */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0832u {

        /* renamed from: F */
        private static final List<Object> f6220F = Collections.emptyList();

        /* renamed from: j */
        static final int f6221j = 1;

        /* renamed from: k */
        static final int f6222k = 2;

        /* renamed from: l */
        static final int f6223l = 4;

        /* renamed from: m */
        static final int f6224m = 8;

        /* renamed from: n */
        static final int f6225n = 16;

        /* renamed from: o */
        static final int f6226o = 32;

        /* renamed from: p */
        static final int f6227p = 128;

        /* renamed from: q */
        static final int f6228q = 256;

        /* renamed from: r */
        static final int f6229r = 512;

        /* renamed from: s */
        static final int f6230s = 1024;

        /* renamed from: t */
        static final int f6231t = 2048;

        /* renamed from: u */
        static final int f6232u = 4096;

        /* renamed from: v */
        static final int f6233v = -1;

        /* renamed from: w */
        static final int f6234w = 8192;

        /* renamed from: x */
        static final int f6235x = 16384;

        /* renamed from: E */
        RecyclerView f6240E;
        @NonNull

        /* renamed from: a */
        public final View f6243a;

        /* renamed from: b */
        WeakReference<RecyclerView> f6244b;

        /* renamed from: y */
        int f6252y;

        /* renamed from: c */
        int f6245c = -1;

        /* renamed from: d */
        int f6246d = -1;

        /* renamed from: e */
        long f6247e = -1;

        /* renamed from: f */
        int f6248f = -1;

        /* renamed from: g */
        int f6249g = -1;

        /* renamed from: h */
        AbstractC0832u f6250h = null;

        /* renamed from: i */
        AbstractC0832u f6251i = null;

        /* renamed from: z */
        List<Object> f6253z = null;

        /* renamed from: A */
        List<Object> f6236A = null;

        /* renamed from: G */
        private int f6241G = 0;

        /* renamed from: B */
        C0822m f6237B = null;

        /* renamed from: C */
        boolean f6238C = false;

        /* renamed from: H */
        private int f6242H = 0;
        @VisibleForTesting

        /* renamed from: D */
        int f6239D = -1;

        public AbstractC0832u(@NonNull View view) {
            if (view != null) {
                this.f6243a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        /* renamed from: a */
        void m32591a(int i, int i2, boolean z) {
            m32584b(8);
            m32590a(i2, z);
            this.f6245c = i;
        }

        /* renamed from: a */
        void m32590a(int i, boolean z) {
            if (this.f6246d == -1) {
                this.f6246d = this.f6245c;
            }
            if (this.f6249g == -1) {
                this.f6249g = this.f6245c;
            }
            if (z) {
                this.f6249g += i;
            }
            this.f6245c += i;
            if (this.f6243a.getLayoutParams() != null) {
                ((LayoutParams) this.f6243a.getLayoutParams()).f6131f = true;
            }
        }

        /* renamed from: a */
        void m32594a() {
            this.f6246d = -1;
            this.f6249g = -1;
        }

        /* renamed from: b */
        void m32585b() {
            if (this.f6246d == -1) {
                this.f6246d = this.f6245c;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public boolean m32582c() {
            return (this.f6252y & 128) != 0;
        }

        @Deprecated
        /* renamed from: d */
        public final int m32581d() {
            int i = this.f6249g;
            return i == -1 ? this.f6245c : i;
        }

        /* renamed from: e */
        public final int m32580e() {
            int i = this.f6249g;
            return i == -1 ? this.f6245c : i;
        }

        /* renamed from: f */
        public final int m32579f() {
            RecyclerView recyclerView = this.f6240E;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m32928d(this);
        }

        /* renamed from: g */
        public final int m32578g() {
            return this.f6246d;
        }

        /* renamed from: h */
        public final long m32577h() {
            return this.f6247e;
        }

        /* renamed from: i */
        public final int m32576i() {
            return this.f6248f;
        }

        /* renamed from: j */
        boolean m32575j() {
            return this.f6237B != null;
        }

        /* renamed from: k */
        void m32574k() {
            this.f6237B.m32674c(this);
        }

        /* renamed from: l */
        boolean m32573l() {
            return (this.f6252y & 32) != 0;
        }

        /* renamed from: m */
        void m32572m() {
            this.f6252y &= -33;
        }

        /* renamed from: n */
        void m32571n() {
            this.f6252y &= -257;
        }

        /* renamed from: o */
        void m32570o() {
            this.f6252y &= -129;
        }

        /* renamed from: a */
        void m32589a(C0822m mVar, boolean z) {
            this.f6237B = mVar;
            this.f6238C = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: p */
        public boolean m32569p() {
            return (this.f6252y & 4) != 0;
        }

        /* renamed from: q */
        boolean m32568q() {
            return (this.f6252y & 2) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: r */
        public boolean m32567r() {
            return (this.f6252y & 1) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: s */
        public boolean m32566s() {
            return (this.f6252y & 8) != 0;
        }

        /* renamed from: a */
        boolean m32593a(int i) {
            return (i & this.f6252y) != 0;
        }

        /* renamed from: t */
        boolean m32565t() {
            return (this.f6252y & 256) != 0;
        }

        /* renamed from: u */
        boolean m32564u() {
            return (this.f6252y & 512) != 0 || m32569p();
        }

        /* renamed from: a */
        void m32592a(int i, int i2) {
            this.f6252y = (i & i2) | (this.f6252y & (~i2));
        }

        /* renamed from: b */
        void m32584b(int i) {
            this.f6252y = i | this.f6252y;
        }

        /* renamed from: a */
        void m32587a(Object obj) {
            if (obj == null) {
                m32584b(1024);
            } else if ((1024 & this.f6252y) == 0) {
                m32595C();
                this.f6253z.add(obj);
            }
        }

        /* renamed from: C */
        private void m32595C() {
            if (this.f6253z == null) {
                this.f6253z = new ArrayList();
                this.f6236A = Collections.unmodifiableList(this.f6253z);
            }
        }

        /* renamed from: v */
        void m32563v() {
            List<Object> list = this.f6253z;
            if (list != null) {
                list.clear();
            }
            this.f6252y &= -1025;
        }

        /* renamed from: w */
        List<Object> m32562w() {
            if ((this.f6252y & 1024) != 0) {
                return f6220F;
            }
            List<Object> list = this.f6253z;
            if (list == null || list.size() == 0) {
                return f6220F;
            }
            return this.f6236A;
        }

        /* renamed from: x */
        void m32561x() {
            this.f6252y = 0;
            this.f6245c = -1;
            this.f6246d = -1;
            this.f6247e = -1L;
            this.f6249g = -1;
            this.f6241G = 0;
            this.f6250h = null;
            this.f6251i = null;
            m32563v();
            this.f6242H = 0;
            this.f6239D = -1;
            RecyclerView.m32934c(this);
        }

        /* renamed from: a */
        void m32588a(RecyclerView recyclerView) {
            int i = this.f6239D;
            if (i != -1) {
                this.f6242H = i;
            } else {
                this.f6242H = ViewCompat.m35213i(this.f6243a);
            }
            recyclerView.m32964a(this, 4);
        }

        /* renamed from: b */
        void m32583b(RecyclerView recyclerView) {
            recyclerView.m32964a(this, this.f6242H);
            this.f6242H = 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ViewHolder{" + Integer.toHexString(hashCode()) + " position=" + this.f6245c + " id=" + this.f6247e + ", oldPos=" + this.f6246d + ", pLpos:" + this.f6249g);
            if (m32575j()) {
                sb.append(" scrap ");
                sb.append(this.f6238C ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m32569p()) {
                sb.append(" invalid");
            }
            if (!m32567r()) {
                sb.append(" unbound");
            }
            if (m32568q()) {
                sb.append(" update");
            }
            if (m32566s()) {
                sb.append(" removed");
            }
            if (m32582c()) {
                sb.append(" ignored");
            }
            if (m32565t()) {
                sb.append(" tmpDetached");
            }
            if (!m32560y()) {
                sb.append(" not recyclable(" + this.f6241G + ")");
            }
            if (m32564u()) {
                sb.append(" undefined adapter position");
            }
            if (this.f6243a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append(C1493g.f10008d);
            return sb.toString();
        }

        /* renamed from: a */
        public final void m32586a(boolean z) {
            this.f6241G = z ? this.f6241G - 1 : this.f6241G + 1;
            int i = this.f6241G;
            if (i < 0) {
                this.f6241G = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z && i == 1) {
                this.f6252y |= 16;
            } else if (z && this.f6241G == 0) {
                this.f6252y &= -17;
            }
        }

        /* renamed from: y */
        public final boolean m32560y() {
            return (this.f6252y & 16) == 0 && !ViewCompat.m35221g(this.f6243a);
        }

        /* renamed from: z */
        boolean m32559z() {
            return (this.f6252y & 16) != 0;
        }

        /* renamed from: A */
        boolean m32597A() {
            return (this.f6252y & 16) == 0 && ViewCompat.m35221g(this.f6243a);
        }

        /* renamed from: B */
        boolean m32596B() {
            return (this.f6252y & 2) != 0;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    boolean m32964a(AbstractC0832u uVar, int i) {
        if (m32885s()) {
            uVar.f6239D = i;
            this.f6083aj.add(uVar);
            return false;
        }
        ViewCompat.m35228e(uVar.f6243a, i);
        return true;
    }

    /* renamed from: D */
    void m33014D() {
        int i;
        for (int size = this.f6083aj.size() - 1; size >= 0; size--) {
            AbstractC0832u uVar = this.f6083aj.get(size);
            if (uVar.f6243a.getParent() == this && !uVar.m32582c() && (i = uVar.f6239D) != -1) {
                ViewCompat.m35228e(uVar.f6243a, i);
                uVar.f6239D = -1;
            }
        }
        this.f6083aj.clear();
    }

    /* renamed from: d */
    int m32928d(AbstractC0832u uVar) {
        if (uVar.m32593a(524) || !uVar.m32567r()) {
            return -1;
        }
        return this.f6101x.m32392c(uVar.f6245c);
    }

    @VisibleForTesting
    /* renamed from: a */
    void m32979a(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m32996a());
        }
        Resources resources = getContext().getResources();
        new FastScroller(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C0785R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(C0785R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(C0785R.dimen.fastscroll_margin));
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m34628a(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m34640a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m34626b(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: a */
    public boolean mo32992a(int i, int i2) {
        return getScrollingChildHelper().m34636a(i, i2);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        getScrollingChildHelper().m34624c();
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: a */
    public void mo32993a(int i) {
        getScrollingChildHelper().m34623c(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m34627b();
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: b */
    public boolean mo32952b(int i) {
        return getScrollingChildHelper().m34637a(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m34635a(i, i2, i3, i4, iArr);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: a */
    public boolean mo32991a(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().m34634a(i, i2, i3, i4, iArr, i5);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m34632a(i, i2, iArr, iArr2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    /* renamed from: a */
    public boolean mo32985a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m34631a(i, i2, iArr, iArr2, i3);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m34638a(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m34639a(f, f2);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: d */
        AbstractC0832u f6129d;

        /* renamed from: e */
        final Rect f6130e = new Rect();

        /* renamed from: f */
        boolean f6131f = true;

        /* renamed from: g */
        boolean f6132g = false;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
        }

        /* renamed from: c */
        public boolean m32854c() {
            return this.f6129d.m32568q();
        }

        /* renamed from: d */
        public boolean m32853d() {
            return this.f6129d.m32569p();
        }

        /* renamed from: e */
        public boolean m32852e() {
            return this.f6129d.m32566s();
        }

        /* renamed from: f */
        public boolean m32851f() {
            return this.f6129d.m32596B();
        }

        @Deprecated
        /* renamed from: g */
        public int m32850g() {
            return this.f6129d.m32581d();
        }

        /* renamed from: h */
        public int m32849h() {
            return this.f6129d.m32580e();
        }

        /* renamed from: i */
        public int m32848i() {
            return this.f6129d.m32579f();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0807c {
        /* renamed from: a */
        public void mo32658a() {
        }

        /* renamed from: a */
        public void mo32657a(int i, int i2, int i3) {
        }

        /* renamed from: a_ */
        public void m32836a_(int i, int i2) {
        }

        /* renamed from: b */
        public void mo32654b(int i, int i2) {
        }

        /* renamed from: c */
        public void mo28238c(int i, int i2) {
        }

        /* renamed from: a */
        public void mo32656a(int i, int i2, @Nullable Object obj) {
            m32836a_(i, i2);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$q */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0826q {

        /* renamed from: b */
        private RecyclerView f6178b;

        /* renamed from: c */
        private AbstractC0811g f6179c;

        /* renamed from: d */
        private boolean f6180d;

        /* renamed from: e */
        private boolean f6181e;

        /* renamed from: f */
        private View f6182f;

        /* renamed from: h */
        private boolean f6184h;

        /* renamed from: a */
        private int f6177a = -1;

        /* renamed from: g */
        private final C0827a f6183g = new C0827a(0, 0);

        /* renamed from: androidx.recyclerview.widget.RecyclerView$q$b */
        /* loaded from: classes.dex */
        public interface AbstractC0828b {
            @Nullable
            /* renamed from: d */
            PointF mo32513d(int i);
        }

        /* renamed from: a */
        protected abstract void mo32034a();

        /* renamed from: a */
        protected abstract void mo32031a(@AbstractC0059Px int i, @AbstractC0059Px int i2, @NonNull C0829r rVar, @NonNull C0827a aVar);

        /* renamed from: a */
        protected abstract void mo28100a(@NonNull View view, @NonNull C0829r rVar, @NonNull C0827a aVar);

        /* renamed from: b */
        protected abstract void mo32028b();

        /* renamed from: a */
        void m32650a(RecyclerView recyclerView, AbstractC0811g gVar) {
            if (this.f6184h) {
                Log.w(RecyclerView.f5998a, "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f6178b = recyclerView;
            this.f6179c = gVar;
            if (this.f6177a != -1) {
                this.f6178b.f6076ac.f6196d = this.f6177a;
                this.f6181e = true;
                this.f6180d = true;
                this.f6182f = m32646e(m32641i());
                mo32034a();
                this.f6178b.f6048W.m32609a();
                this.f6184h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        /* renamed from: c */
        public void m32648c(int i) {
            this.f6177a = i;
        }

        @Nullable
        /* renamed from: d */
        public PointF mo24098d(int i) {
            AbstractC0811g e = m32647e();
            if (e instanceof AbstractC0828b) {
                return ((AbstractC0828b) e).mo32513d(i);
            }
            Log.w(RecyclerView.f5998a, "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + AbstractC0828b.class.getCanonicalName());
            return null;
        }

        @Nullable
        /* renamed from: e */
        public AbstractC0811g m32647e() {
            return this.f6179c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: f */
        public final void m32645f() {
            if (this.f6181e) {
                this.f6181e = false;
                mo32028b();
                this.f6178b.f6076ac.f6196d = -1;
                this.f6182f = null;
                this.f6177a = -1;
                this.f6180d = false;
                this.f6179c.m32762b(this);
                this.f6179c = null;
                this.f6178b = null;
            }
        }

        /* renamed from: g */
        public boolean m32643g() {
            return this.f6180d;
        }

        /* renamed from: h */
        public boolean m32642h() {
            return this.f6181e;
        }

        /* renamed from: i */
        public int m32641i() {
            return this.f6177a;
        }

        /* renamed from: a */
        void m32653a(int i, int i2) {
            PointF d;
            RecyclerView recyclerView = this.f6178b;
            if (!this.f6181e || this.f6177a == -1 || recyclerView == null) {
                m32645f();
            }
            if (!(!this.f6180d || this.f6182f != null || this.f6179c == null || (d = mo24098d(this.f6177a)) == null || (d.x == 0.0f && d.y == 0.0f))) {
                recyclerView.m32986a((int) Math.signum(d.x), (int) Math.signum(d.y), (int[]) null);
            }
            this.f6180d = false;
            View view = this.f6182f;
            if (view != null) {
                if (m32651a(view) == this.f6177a) {
                    mo28100a(this.f6182f, recyclerView.f6076ac, this.f6183g);
                    this.f6183g.m32635a(recyclerView);
                    m32645f();
                } else {
                    Log.e(RecyclerView.f5998a, "Passed over target position while smooth scrolling.");
                    this.f6182f = null;
                }
            }
            if (this.f6181e) {
                mo32031a(i, i2, recyclerView.f6076ac, this.f6183g);
                boolean a = this.f6183g.m32639a();
                this.f6183g.m32635a(recyclerView);
                if (!a) {
                    return;
                }
                if (this.f6181e) {
                    this.f6180d = true;
                    recyclerView.f6048W.m32609a();
                    return;
                }
                m32645f();
            }
        }

        /* renamed from: a */
        public int m32651a(View view) {
            return this.f6178b.m32911h(view);
        }

        /* renamed from: j */
        public int m32640j() {
            return this.f6178b.f6035F.m32825G();
        }

        /* renamed from: e */
        public View m32646e(int i) {
            return this.f6178b.f6035F.mo11873c(i);
        }

        @Deprecated
        /* renamed from: f */
        public void m32644f(int i) {
            this.f6178b.m32926e(i);
        }

        /* renamed from: b */
        protected void m32649b(View view) {
            if (m32651a(view) == m32641i()) {
                this.f6182f = view;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void m32652a(@NonNull PointF pointF) {
            float sqrt = (float) Math.sqrt((pointF.x * pointF.x) + (pointF.y * pointF.y));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$q$a */
        /* loaded from: classes.dex */
        public static class C0827a {

            /* renamed from: a */
            public static final int f6185a = Integer.MIN_VALUE;

            /* renamed from: b */
            private int f6186b;

            /* renamed from: c */
            private int f6187c;

            /* renamed from: d */
            private int f6188d;

            /* renamed from: e */
            private int f6189e;

            /* renamed from: f */
            private Interpolator f6190f;

            /* renamed from: g */
            private boolean f6191g;

            /* renamed from: h */
            private int f6192h;

            public C0827a(@AbstractC0059Px int i, @AbstractC0059Px int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            public C0827a(@AbstractC0059Px int i, @AbstractC0059Px int i2, int i3) {
                this(i, i2, i3, null);
            }

            public C0827a(@AbstractC0059Px int i, @AbstractC0059Px int i2, int i3, @Nullable Interpolator interpolator) {
                this.f6189e = -1;
                this.f6191g = false;
                this.f6192h = 0;
                this.f6186b = i;
                this.f6187c = i2;
                this.f6188d = i3;
                this.f6190f = interpolator;
            }

            /* renamed from: a */
            public void m32638a(int i) {
                this.f6189e = i;
            }

            /* renamed from: a */
            boolean m32639a() {
                return this.f6189e >= 0;
            }

            /* renamed from: a */
            void m32635a(RecyclerView recyclerView) {
                int i = this.f6189e;
                if (i >= 0) {
                    this.f6189e = -1;
                    recyclerView.m32921f(i);
                    this.f6191g = false;
                } else if (this.f6191g) {
                    m32627f();
                    if (this.f6190f != null) {
                        recyclerView.f6048W.m32604a(this.f6186b, this.f6187c, this.f6188d, this.f6190f);
                    } else if (this.f6188d == Integer.MIN_VALUE) {
                        recyclerView.f6048W.m32601b(this.f6186b, this.f6187c);
                    } else {
                        recyclerView.f6048W.m32606a(this.f6186b, this.f6187c, this.f6188d);
                    }
                    this.f6192h++;
                    if (this.f6192h > 10) {
                        Log.e(RecyclerView.f5998a, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f6191g = false;
                } else {
                    this.f6192h = 0;
                }
            }

            /* renamed from: f */
            private void m32627f() {
                if (this.f6190f != null && this.f6188d < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                } else if (this.f6188d < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            @AbstractC0059Px
            /* renamed from: b */
            public int m32634b() {
                return this.f6186b;
            }

            /* renamed from: b */
            public void m32633b(@AbstractC0059Px int i) {
                this.f6191g = true;
                this.f6186b = i;
            }

            @AbstractC0059Px
            /* renamed from: c */
            public int m32632c() {
                return this.f6187c;
            }

            /* renamed from: c */
            public void m32631c(@AbstractC0059Px int i) {
                this.f6191g = true;
                this.f6187c = i;
            }

            /* renamed from: d */
            public int m32630d() {
                return this.f6188d;
            }

            /* renamed from: d */
            public void m32629d(int i) {
                this.f6191g = true;
                this.f6188d = i;
            }

            @Nullable
            /* renamed from: e */
            public Interpolator m32628e() {
                return this.f6190f;
            }

            /* renamed from: a */
            public void m32636a(@Nullable Interpolator interpolator) {
                this.f6191g = true;
                this.f6190f = interpolator;
            }

            /* renamed from: a */
            public void m32637a(@AbstractC0059Px int i, @AbstractC0059Px int i2, int i3, @Nullable Interpolator interpolator) {
                this.f6186b = i;
                this.f6187c = i2;
                this.f6188d = i3;
                this.f6190f = interpolator;
                this.f6191g = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.RecyclerView$b */
    /* loaded from: classes.dex */
    public static class C0806b extends Observable<AbstractC0807c> {
        C0806b() {
        }

        /* renamed from: a */
        public boolean m32843a() {
            return !this.mObservers.isEmpty();
        }

        /* renamed from: b */
        public void m32840b() {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0807c) this.mObservers.get(size)).mo32658a();
            }
        }

        /* renamed from: a */
        public void m32842a(int i, int i2) {
            m32841a(i, i2, null);
        }

        /* renamed from: a */
        public void m32841a(int i, int i2, @Nullable Object obj) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0807c) this.mObservers.get(size)).mo32656a(i, i2, obj);
            }
        }

        /* renamed from: b */
        public void m32839b(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0807c) this.mObservers.get(size)).mo32654b(i, i2);
            }
        }

        /* renamed from: c */
        public void m32838c(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0807c) this.mObservers.get(size)).mo28238c(i, i2);
            }
        }

        /* renamed from: d */
        public void m32837d(int i, int i2) {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC0807c) this.mObservers.get(size)).mo32657a(i, i2, 1);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.recyclerview.widget.RecyclerView.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        Parcelable f6133a;

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f6133a = parcel.readParcelable(classLoader == null ? AbstractC0811g.class.getClassLoader() : classLoader);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f6133a, 0);
        }

        /* renamed from: a */
        void m32847a(SavedState savedState) {
            this.f6133a = savedState.f6133a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$r */
    /* loaded from: classes.dex */
    public static class C0829r {

        /* renamed from: a */
        static final int f6193a = 1;

        /* renamed from: b */
        static final int f6194b = 2;

        /* renamed from: c */
        static final int f6195c = 4;

        /* renamed from: d */
        int f6196d = -1;

        /* renamed from: e */
        int f6197e = 0;

        /* renamed from: f */
        int f6198f = 0;

        /* renamed from: g */
        int f6199g = 1;

        /* renamed from: h */
        int f6200h = 0;

        /* renamed from: i */
        boolean f6201i = false;

        /* renamed from: j */
        boolean f6202j = false;

        /* renamed from: k */
        boolean f6203k = false;

        /* renamed from: l */
        boolean f6204l = false;

        /* renamed from: m */
        boolean f6205m = false;

        /* renamed from: n */
        boolean f6206n = false;

        /* renamed from: o */
        int f6207o;

        /* renamed from: p */
        long f6208p;

        /* renamed from: q */
        int f6209q;

        /* renamed from: r */
        int f6210r;

        /* renamed from: s */
        int f6211s;

        /* renamed from: t */
        private SparseArray<Object> f6212t;

        /* renamed from: a */
        void m32625a(int i) {
            if ((this.f6199g & i) == 0) {
                throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f6199g));
            }
        }

        /* renamed from: a */
        C0829r m32626a() {
            this.f6196d = -1;
            SparseArray<Object> sparseArray = this.f6212t;
            if (sparseArray != null) {
                sparseArray.clear();
            }
            this.f6200h = 0;
            this.f6201i = false;
            this.f6204l = false;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m32623a(AbstractC0805a aVar) {
            this.f6199g = 1;
            this.f6200h = aVar.getItemCount();
            this.f6202j = false;
            this.f6203k = false;
            this.f6204l = false;
        }

        /* renamed from: b */
        public boolean m32622b() {
            return this.f6204l;
        }

        /* renamed from: c */
        public boolean m32620c() {
            return this.f6202j;
        }

        /* renamed from: d */
        public boolean m32618d() {
            return this.f6206n;
        }

        /* renamed from: e */
        public boolean m32617e() {
            return this.f6205m;
        }

        /* renamed from: b */
        public void m32621b(int i) {
            SparseArray<Object> sparseArray = this.f6212t;
            if (sparseArray != null) {
                sparseArray.remove(i);
            }
        }

        /* renamed from: c */
        public <T> T m32619c(int i) {
            SparseArray<Object> sparseArray = this.f6212t;
            if (sparseArray == null) {
                return null;
            }
            return (T) sparseArray.get(i);
        }

        /* renamed from: a */
        public void m32624a(int i, Object obj) {
            if (this.f6212t == null) {
                this.f6212t = new SparseArray<>();
            }
            this.f6212t.put(i, obj);
        }

        /* renamed from: f */
        public int m32616f() {
            return this.f6196d;
        }

        /* renamed from: g */
        public boolean m32615g() {
            return this.f6196d != -1;
        }

        /* renamed from: h */
        public boolean m32614h() {
            return this.f6201i;
        }

        /* renamed from: i */
        public int m32613i() {
            return this.f6202j ? this.f6197e - this.f6198f : this.f6200h;
        }

        /* renamed from: j */
        public int m32612j() {
            return this.f6210r;
        }

        /* renamed from: k */
        public int m32611k() {
            return this.f6211s;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f6196d + ", mData=" + this.f6212t + ", mItemCount=" + this.f6200h + ", mIsMeasuring=" + this.f6204l + ", mPreviousLayoutItemCount=" + this.f6197e + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f6198f + ", mStructureChanged=" + this.f6201i + ", mInPreLayout=" + this.f6202j + ", mRunSimpleAnimations=" + this.f6205m + ", mRunPredictiveAnimations=" + this.f6206n + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$e */
    /* loaded from: classes.dex */
    private class C0809e implements ItemAnimator.AbstractC0802b {
        C0809e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.AbstractC0802b
        /* renamed from: a */
        public void mo32835a(AbstractC0832u uVar) {
            uVar.m32586a(true);
            if (uVar.f6250h != null && uVar.f6251i == null) {
                uVar.f6250h = null;
            }
            uVar.f6251i = null;
            if (!uVar.m32559z() && !RecyclerView.this.m32977a(uVar.f6243a) && uVar.m32565t()) {
                RecyclerView.this.removeDetachedView(uVar.f6243a, false);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class ItemAnimator {

        /* renamed from: h */
        public static final int f6113h = 2;

        /* renamed from: i */
        public static final int f6114i = 8;

        /* renamed from: j */
        public static final int f6115j = 4;

        /* renamed from: k */
        public static final int f6116k = 2048;

        /* renamed from: l */
        public static final int f6117l = 4096;

        /* renamed from: a */
        private AbstractC0802b f6118a = null;

        /* renamed from: b */
        private ArrayList<AbstractC0801a> f6119b = new ArrayList<>();

        /* renamed from: c */
        private long f6120c = 120;

        /* renamed from: d */
        private long f6121d = 120;

        /* renamed from: e */
        private long f6122e = 250;

        /* renamed from: f */
        private long f6123f = 250;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface AdapterChanges {
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$ItemAnimator$a */
        /* loaded from: classes.dex */
        public interface AbstractC0801a {
            /* renamed from: a */
            void mo28232a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.recyclerview.widget.RecyclerView$ItemAnimator$b */
        /* loaded from: classes.dex */
        public interface AbstractC0802b {
            /* renamed from: a */
            void mo32835a(@NonNull AbstractC0832u uVar);
        }

        /* renamed from: a */
        public abstract void mo32199a();

        /* renamed from: a */
        public abstract boolean mo32371a(@NonNull AbstractC0832u uVar, @NonNull C0803c cVar, @Nullable C0803c cVar2);

        /* renamed from: a */
        public abstract boolean mo32370a(@NonNull AbstractC0832u uVar, @NonNull AbstractC0832u uVar2, @NonNull C0803c cVar, @NonNull C0803c cVar2);

        /* renamed from: b */
        public abstract boolean mo32190b();

        /* renamed from: b */
        public abstract boolean mo32367b(@NonNull AbstractC0832u uVar, @Nullable C0803c cVar, @NonNull C0803c cVar2);

        /* renamed from: c */
        public abstract boolean mo32365c(@NonNull AbstractC0832u uVar, @NonNull C0803c cVar, @NonNull C0803c cVar2);

        /* renamed from: d */
        public abstract void mo32184d();

        /* renamed from: d */
        public abstract void mo32183d(@NonNull AbstractC0832u uVar);

        /* renamed from: g */
        public void m32862g(@NonNull AbstractC0832u uVar) {
        }

        /* renamed from: i */
        public void m32858i(@NonNull AbstractC0832u uVar) {
        }

        /* renamed from: j */
        public boolean mo32362j(@NonNull AbstractC0832u uVar) {
            return true;
        }

        /* renamed from: e */
        public long m32867e() {
            return this.f6122e;
        }

        /* renamed from: a */
        public void m32875a(long j) {
            this.f6122e = j;
        }

        /* renamed from: f */
        public long m32865f() {
            return this.f6120c;
        }

        /* renamed from: b */
        public void m32870b(long j) {
            this.f6120c = j;
        }

        /* renamed from: g */
        public long m32863g() {
            return this.f6121d;
        }

        /* renamed from: c */
        public void m32869c(long j) {
            this.f6121d = j;
        }

        /* renamed from: h */
        public long m32861h() {
            return this.f6123f;
        }

        /* renamed from: d */
        public void m32868d(long j) {
            this.f6123f = j;
        }

        /* renamed from: a */
        void m32873a(AbstractC0802b bVar) {
            this.f6118a = bVar;
        }

        @NonNull
        /* renamed from: a */
        public C0803c m32871a(@NonNull C0829r rVar, @NonNull AbstractC0832u uVar, int i, @NonNull List<Object> list) {
            return m32857j().m32856a(uVar);
        }

        @NonNull
        /* renamed from: a */
        public C0803c m32872a(@NonNull C0829r rVar, @NonNull AbstractC0832u uVar) {
            return m32857j().m32856a(uVar);
        }

        /* renamed from: e */
        static int m32866e(AbstractC0832u uVar) {
            int i = uVar.f6252y & 14;
            if (uVar.m32569p()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int g = uVar.m32578g();
            int f = uVar.m32579f();
            return (g == -1 || f == -1 || g == f) ? i : i | 2048;
        }

        /* renamed from: f */
        public final void m32864f(@NonNull AbstractC0832u uVar) {
            m32862g(uVar);
            AbstractC0802b bVar = this.f6118a;
            if (bVar != null) {
                bVar.mo32835a(uVar);
            }
        }

        /* renamed from: h */
        public final void m32860h(@NonNull AbstractC0832u uVar) {
            m32858i(uVar);
        }

        /* renamed from: a */
        public final boolean m32874a(@Nullable AbstractC0801a aVar) {
            boolean b = mo32190b();
            if (aVar != null) {
                if (!b) {
                    aVar.mo28232a();
                } else {
                    this.f6119b.add(aVar);
                }
            }
            return b;
        }

        /* renamed from: a */
        public boolean mo32195a(@NonNull AbstractC0832u uVar, @NonNull List<Object> list) {
            return mo32362j(uVar);
        }

        /* renamed from: i */
        public final void m32859i() {
            int size = this.f6119b.size();
            for (int i = 0; i < size; i++) {
                this.f6119b.get(i).mo28232a();
            }
            this.f6119b.clear();
        }

        @NonNull
        /* renamed from: j */
        public C0803c m32857j() {
            return new C0803c();
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$ItemAnimator$c */
        /* loaded from: classes.dex */
        public static class C0803c {

            /* renamed from: a */
            public int f6124a;

            /* renamed from: b */
            public int f6125b;

            /* renamed from: c */
            public int f6126c;

            /* renamed from: d */
            public int f6127d;

            /* renamed from: e */
            public int f6128e;

            @NonNull
            /* renamed from: a */
            public C0803c m32856a(@NonNull AbstractC0832u uVar) {
                return m32855a(uVar, 0);
            }

            @NonNull
            /* renamed from: a */
            public C0803c m32855a(@NonNull AbstractC0832u uVar, int i) {
                View view = uVar.f6243a;
                this.f6124a = view.getLeft();
                this.f6125b = view.getTop();
                this.f6126c = view.getRight();
                this.f6127d = view.getBottom();
                return this;
            }
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        AbstractC0808d dVar = this.f6093bc;
        if (dVar == null) {
            return super.getChildDrawingOrder(i, i2);
        }
        return dVar.mo24107a(i, i2);
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.f6095be == null) {
            this.f6095be = new NestedScrollingChildHelper(this);
        }
        return this.f6095be;
    }
}
