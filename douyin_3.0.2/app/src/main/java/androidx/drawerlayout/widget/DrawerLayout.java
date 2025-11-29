package androidx.drawerlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.customview.p034a.ViewDragHelper;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: a */
    public static final int f4389a = 0;

    /* renamed from: b */
    public static final int f4390b = 1;

    /* renamed from: c */
    public static final int f4391c = 2;

    /* renamed from: d */
    public static final int f4392d = 0;

    /* renamed from: e */
    public static final int f4393e = 1;

    /* renamed from: f */
    public static final int f4394f = 2;

    /* renamed from: g */
    public static final int f4395g = 3;

    /* renamed from: i */
    static final boolean f4397i;

    /* renamed from: j */
    private static final String f4398j = "DrawerLayout";

    /* renamed from: l */
    private static final int f4400l = 64;

    /* renamed from: m */
    private static final int f4401m = 10;

    /* renamed from: n */
    private static final int f4402n = -1728053248;

    /* renamed from: o */
    private static final int f4403o = 160;

    /* renamed from: p */
    private static final int f4404p = 400;

    /* renamed from: q */
    private static final boolean f4405q = false;

    /* renamed from: r */
    private static final boolean f4406r = true;

    /* renamed from: s */
    private static final float f4407s = 1.0f;

    /* renamed from: t */
    private static final boolean f4408t;

    /* renamed from: A */
    private final ViewDragHelper f4409A;

    /* renamed from: B */
    private final ViewDragHelper f4410B;

    /* renamed from: C */
    private final C0544e f4411C;

    /* renamed from: D */
    private final C0544e f4412D;

    /* renamed from: E */
    private int f4413E;

    /* renamed from: F */
    private boolean f4414F;

    /* renamed from: G */
    private boolean f4415G;

    /* renamed from: H */
    private int f4416H;

    /* renamed from: I */
    private int f4417I;

    /* renamed from: J */
    private int f4418J;

    /* renamed from: K */
    private int f4419K;

    /* renamed from: L */
    private boolean f4420L;

    /* renamed from: M */
    private boolean f4421M;
    @Nullable

    /* renamed from: N */
    private AbstractC0542c f4422N;

    /* renamed from: O */
    private List<AbstractC0542c> f4423O;

    /* renamed from: P */
    private float f4424P;

    /* renamed from: Q */
    private float f4425Q;

    /* renamed from: R */
    private Drawable f4426R;

    /* renamed from: S */
    private Drawable f4427S;

    /* renamed from: T */
    private Drawable f4428T;

    /* renamed from: U */
    private CharSequence f4429U;

    /* renamed from: V */
    private CharSequence f4430V;

    /* renamed from: W */
    private Object f4431W;

    /* renamed from: aa */
    private boolean f4432aa;

    /* renamed from: ab */
    private Drawable f4433ab;

    /* renamed from: ac */
    private Drawable f4434ac;

    /* renamed from: ad */
    private Drawable f4435ad;

    /* renamed from: ae */
    private Drawable f4436ae;

    /* renamed from: af */
    private final ArrayList<View> f4437af;

    /* renamed from: ag */
    private Rect f4438ag;

    /* renamed from: ah */
    private Matrix f4439ah;

    /* renamed from: u */
    private final C0541b f4440u;

    /* renamed from: v */
    private float f4441v;

    /* renamed from: w */
    private int f4442w;

    /* renamed from: x */
    private int f4443x;

    /* renamed from: y */
    private float f4444y;

    /* renamed from: z */
    private Paint f4445z;

    /* renamed from: k */
    private static final int[] f4399k = {16843828};

    /* renamed from: h */
    static final int[] f4396h = {16842931};

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC0542c {
        /* renamed from: a */
        void mo33536a(@NonNull View view);

        /* renamed from: a */
        void mo33535a(@NonNull View view, float f);

        /* renamed from: b */
        void mo33532b(int i);

        /* renamed from: b */
        void mo33531b(@NonNull View view);
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0543d implements AbstractC0542c {
        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
        /* renamed from: a */
        public void mo33536a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
        /* renamed from: a */
        public void mo33535a(View view, float f) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
        /* renamed from: b */
        public void mo33532b(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0542c
        /* renamed from: b */
        public void mo33531b(View view) {
        }
    }

    static {
        boolean z = true;
        f4397i = Build.VERSION.SDK_INT >= 19;
        if (Build.VERSION.SDK_INT < 21) {
            z = false;
        }
        f4408t = z;
    }

    public DrawerLayout(@NonNull Context context) {
        this(context, null);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4440u = new C0541b();
        this.f4443x = f4402n;
        this.f4445z = new Paint();
        this.f4415G = true;
        this.f4416H = 3;
        this.f4417I = 3;
        this.f4418J = 3;
        this.f4419K = 3;
        this.f4433ab = null;
        this.f4434ac = null;
        this.f4435ad = null;
        this.f4436ae = null;
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.f4442w = (int) ((64.0f * f) + 0.5f);
        float f2 = 400.0f * f;
        this.f4411C = new C0544e(3);
        this.f4412D = new C0544e(5);
        this.f4409A = ViewDragHelper.m34366a(this, 1.0f, this.f4411C);
        this.f4409A.m34376a(1);
        this.f4409A.m34381a(f2);
        this.f4411C.m34227a(this.f4409A);
        this.f4410B = ViewDragHelper.m34366a(this, 1.0f, this.f4412D);
        this.f4410B.m34376a(2);
        this.f4410B.m34381a(f2);
        this.f4412D.m34227a(this.f4410B);
        setFocusableInTouchMode(true);
        ViewCompat.m35228e((View) this, 1);
        ViewCompat.m35291a(this, new C0540a());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.m35329U(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.drawerlayout.widget.DrawerLayout.1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        ((DrawerLayout) view).m34272a(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
                        return windowInsets.consumeSystemWindowInsets();
                    }
                });
                setSystemUiVisibility(1280);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f4399k);
                try {
                    this.f4426R = obtainStyledAttributes.getDrawable(0);
                } finally {
                    obtainStyledAttributes.recycle();
                }
            } else {
                this.f4426R = null;
            }
        }
        this.f4441v = f * 10.0f;
        this.f4437af = new ArrayList<>();
    }

    public void setDrawerElevation(float f) {
        this.f4441v = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m34244g(childAt)) {
                ViewCompat.m35199m(childAt, this.f4441v);
            }
        }
    }

    public float getDrawerElevation() {
        if (f4408t) {
            return this.f4441v;
        }
        return 0.0f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m34272a(Object obj, boolean z) {
        this.f4431W = obj;
        this.f4432aa = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    /* renamed from: a */
    public void m34279a(Drawable drawable, int i) {
        if (!f4408t) {
            if ((i & GravityCompat.f4069b) == 8388611) {
                this.f4433ab = drawable;
            } else if ((i & GravityCompat.f4070c) == 8388613) {
                this.f4434ac = drawable;
            } else if ((i & 3) == 3) {
                this.f4435ad = drawable;
            } else if ((i & 5) == 5) {
                this.f4436ae = drawable;
            } else {
                return;
            }
            m34252e();
            invalidate();
        }
    }

    /* renamed from: a */
    public void m34284a(@DrawableRes int i, int i2) {
        m34279a(ContextCompat.m35941a(getContext(), i), i2);
    }

    public void setScrimColor(@ColorInt int i) {
        this.f4443x = i;
        invalidate();
    }

    @Deprecated
    public void setDrawerListener(AbstractC0542c cVar) {
        AbstractC0542c cVar2 = this.f4422N;
        if (cVar2 != null) {
            m34261b(cVar2);
        }
        if (cVar != null) {
            m34273a(cVar);
        }
        this.f4422N = cVar;
    }

    /* renamed from: a */
    public void m34273a(@NonNull AbstractC0542c cVar) {
        if (cVar != null) {
            if (this.f4423O == null) {
                this.f4423O = new ArrayList();
            }
            this.f4423O.add(cVar);
        }
    }

    /* renamed from: b */
    public void m34261b(@NonNull AbstractC0542c cVar) {
        List<AbstractC0542c> list;
        if (cVar != null && (list = this.f4423O) != null) {
            list.remove(cVar);
        }
    }

    public void setDrawerLockMode(int i) {
        m34268b(i, 3);
        m34268b(i, 5);
    }

    /* renamed from: b */
    public void m34268b(int i, int i2) {
        int a = GravityCompat.m34702a(i2, ViewCompat.m35191p(this));
        if (i2 == 3) {
            this.f4416H = i;
        } else if (i2 == 5) {
            this.f4417I = i;
        } else if (i2 == 8388611) {
            this.f4418J = i;
        } else if (i2 == 8388613) {
            this.f4419K = i;
        }
        if (i != 0) {
            (a == 3 ? this.f4409A : this.f4410B).m34339g();
        }
        switch (i) {
            case 1:
                View c = m34259c(a);
                if (c != null) {
                    m34239i(c);
                    return;
                }
                return;
            case 2:
                View c2 = m34259c(a);
                if (c2 != null) {
                    m34241h(c2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public void m34282a(int i, @NonNull View view) {
        if (m34244g(view)) {
            m34268b(i, ((LayoutParams) view.getLayoutParams()).f4450a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    /* renamed from: a */
    public int m34285a(int i) {
        int p = ViewCompat.m35191p(this);
        if (i == 3) {
            int i2 = this.f4416H;
            if (i2 != 3) {
                return i2;
            }
            int i3 = p == 0 ? this.f4418J : this.f4419K;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        } else if (i == 5) {
            int i4 = this.f4417I;
            if (i4 != 3) {
                return i4;
            }
            int i5 = p == 0 ? this.f4419K : this.f4418J;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        } else if (i == 8388611) {
            int i6 = this.f4418J;
            if (i6 != 3) {
                return i6;
            }
            int i7 = p == 0 ? this.f4416H : this.f4417I;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        } else if (i != 8388613) {
            return 0;
        } else {
            int i8 = this.f4419K;
            if (i8 != 3) {
                return i8;
            }
            int i9 = p == 0 ? this.f4417I : this.f4416H;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public int m34277a(@NonNull View view) {
        if (m34244g(view)) {
            return m34285a(((LayoutParams) view.getLayoutParams()).f4450a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: a */
    public void m34281a(int i, @Nullable CharSequence charSequence) {
        int a = GravityCompat.m34702a(i, ViewCompat.m35191p(this));
        if (a == 3) {
            this.f4429U = charSequence;
        } else if (a == 5) {
            this.f4430V = charSequence;
        }
    }

    @Nullable
    /* renamed from: b */
    public CharSequence m34269b(int i) {
        int a = GravityCompat.m34702a(i, ViewCompat.m35191p(this));
        if (a == 3) {
            return this.f4429U;
        }
        if (a == 5) {
            return this.f4430V;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m34286a(float f, float f2, View view) {
        if (this.f4438ag == null) {
            this.f4438ag = new Rect();
        }
        view.getHitRect(this.f4438ag);
        return this.f4438ag.contains((int) f, (int) f2);
    }

    /* renamed from: a */
    private boolean m34278a(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent b = m34265b(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(b);
            b.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    /* renamed from: b */
    private MotionEvent m34265b(MotionEvent motionEvent, View view) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(getScrollX() - view.getLeft(), getScrollY() - view.getTop());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f4439ah == null) {
                this.f4439ah = new Matrix();
            }
            matrix.invert(this.f4439ah);
            obtain.transform(this.f4439ah);
        }
        return obtain;
    }

    /* renamed from: a */
    void m34283a(int i, int i2, View view) {
        int b = this.f4409A.m34363b();
        int b2 = this.f4410B.m34363b();
        int i3 = 2;
        if (b == 1 || b2 == 1) {
            i3 = 1;
        } else if (!(b == 2 || b2 == 2)) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (layoutParams.f4451b == 0.0f) {
                m34264b(view);
            } else if (layoutParams.f4451b == 1.0f) {
                m34258c(view);
            }
        }
        if (i3 != this.f4413E) {
            this.f4413E = i3;
            List<AbstractC0542c> list = this.f4423O;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f4423O.get(size).mo33532b(i3);
                }
            }
        }
    }

    /* renamed from: b */
    void m34264b(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f4453d & 1) == 1) {
            layoutParams.f4453d = 0;
            List<AbstractC0542c> list = this.f4423O;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f4423O.get(size).mo33531b(view);
                }
            }
            m34256c(view, false);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: c */
    void m34258c(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f4453d & 1) == 0) {
            layoutParams.f4453d = 1;
            List<AbstractC0542c> list = this.f4423O;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f4423O.get(size).mo33536a(view);
                }
            }
            m34256c(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: c */
    private void m34256c(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m34244g(childAt)) && (!z || childAt != view)) {
                ViewCompat.m35228e(childAt, 4);
            } else {
                ViewCompat.m35228e(childAt, 1);
            }
        }
    }

    /* renamed from: a */
    void m34276a(View view, float f) {
        List<AbstractC0542c> list = this.f4423O;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f4423O.get(size).mo33535a(view, f);
            }
        }
    }

    /* renamed from: b */
    void m34263b(View view, float f) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f != layoutParams.f4451b) {
            layoutParams.f4451b = f;
            m34276a(view, f);
        }
    }

    /* renamed from: d */
    float m34253d(View view) {
        return ((LayoutParams) view.getLayoutParams()).f4451b;
    }

    /* renamed from: e */
    int m34250e(View view) {
        return GravityCompat.m34702a(((LayoutParams) view.getLayoutParams()).f4450a, ViewCompat.m35191p(this));
    }

    /* renamed from: a */
    boolean m34275a(View view, int i) {
        return (m34250e(view) & i) == i;
    }

    /* renamed from: a */
    View m34287a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).f4453d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: c */
    void m34257c(View view, float f) {
        float d = m34253d(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (d * width));
        if (!m34275a(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m34263b(view, f);
    }

    /* renamed from: c */
    View m34259c(int i) {
        int a = GravityCompat.m34702a(i, ViewCompat.m35191p(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m34250e(childAt) & 7) == a) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: d */
    static String m34254d(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4415G = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4415G = true;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (!(mode == 1073741824 && mode2 == 1073741824)) {
            if (isInEditMode()) {
                if (mode != Integer.MIN_VALUE && mode == 0) {
                    size = IjkMediaCodecInfo.f34387e;
                }
                if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                    size2 = IjkMediaCodecInfo.f34387e;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        int i3 = 0;
        boolean z = this.f4431W != null && ViewCompat.m35329U(this);
        int p = ViewCompat.m35191p(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int a = GravityCompat.m34702a(layoutParams.f4450a, p);
                    if (ViewCompat.m35329U(childAt)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            WindowInsets windowInsets = (WindowInsets) this.f4431W;
                            if (a == 3) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i3, windowInsets.getSystemWindowInsetBottom());
                            } else if (a == 5) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(i3, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsets);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        WindowInsets windowInsets2 = (WindowInsets) this.f4431W;
                        if (a == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), i3, windowInsets2.getSystemWindowInsetBottom());
                        } else if (a == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(i3, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        layoutParams.leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        layoutParams.topMargin = windowInsets2.getSystemWindowInsetTop();
                        layoutParams.rightMargin = windowInsets2.getSystemWindowInsetRight();
                        layoutParams.bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m34247f(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - layoutParams.leftMargin) - layoutParams.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - layoutParams.topMargin) - layoutParams.bottomMargin, 1073741824));
                } else if (m34244g(childAt)) {
                    if (f4408t) {
                        float P = ViewCompat.m35334P(childAt);
                        float f = this.f4441v;
                        if (P != f) {
                            ViewCompat.m35199m(childAt, f);
                        }
                    }
                    int e = m34250e(childAt) & 7;
                    boolean z4 = e == 3;
                    if ((!z4 || !z2) && (z4 || !z3)) {
                        if (z4) {
                            z2 = true;
                        } else {
                            z3 = true;
                        }
                        childAt.measure(getChildMeasureSpec(i, this.f4442w + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), getChildMeasureSpec(i2, layoutParams.topMargin + layoutParams.bottomMargin, layoutParams.height));
                        i4++;
                        i3 = 0;
                    } else {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m34254d(e) + " but this " + f4398j + " already has a drawer view along that edge");
                    }
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
            i4++;
            i3 = 0;
        }
    }

    /* renamed from: e */
    private void m34252e() {
        if (!f4408t) {
            this.f4427S = m34249f();
            this.f4428T = m34246g();
        }
    }

    /* renamed from: f */
    private Drawable m34249f() {
        int p = ViewCompat.m35191p(this);
        if (p == 0) {
            Drawable drawable = this.f4433ab;
            if (drawable != null) {
                m34266b(drawable, p);
                return this.f4433ab;
            }
        } else {
            Drawable drawable2 = this.f4434ac;
            if (drawable2 != null) {
                m34266b(drawable2, p);
                return this.f4434ac;
            }
        }
        return this.f4435ad;
    }

    /* renamed from: g */
    private Drawable m34246g() {
        int p = ViewCompat.m35191p(this);
        if (p == 0) {
            Drawable drawable = this.f4434ac;
            if (drawable != null) {
                m34266b(drawable, p);
                return this.f4434ac;
            }
        } else {
            Drawable drawable2 = this.f4433ab;
            if (drawable2 != null) {
                m34266b(drawable2, p);
                return this.f4433ab;
            }
        }
        return this.f4436ae;
    }

    /* renamed from: b */
    private boolean m34266b(Drawable drawable, int i) {
        if (drawable == null || !DrawableCompat.m35683b(drawable)) {
            return false;
        }
        DrawableCompat.m35682b(drawable, i);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        int i6;
        this.f4414F = true;
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m34247f(childAt)) {
                    childAt.layout(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.leftMargin + childAt.getMeasuredWidth(), layoutParams.topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m34275a(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.f4451b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i7 - i6) / f3;
                        i5 = i7 - ((int) (layoutParams.f4451b * f3));
                    }
                    boolean z2 = f != layoutParams.f4451b;
                    int i9 = layoutParams.f4450a & 112;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        if (i11 < layoutParams.topMargin) {
                            i11 = layoutParams.topMargin;
                        } else if (i11 + measuredHeight > i10 - layoutParams.bottomMargin) {
                            i11 = (i10 - layoutParams.bottomMargin) - measuredHeight;
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        childAt.layout(i5, layoutParams.topMargin, measuredWidth + i5, layoutParams.topMargin + measuredHeight);
                    } else {
                        int i12 = i4 - i2;
                        childAt.layout(i5, (i12 - layoutParams.bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i12 - layoutParams.bottomMargin);
                    }
                    if (z2) {
                        m34263b(childAt, f);
                    }
                    int i13 = layoutParams.f4451b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i13) {
                        childAt.setVisibility(i13);
                    }
                }
            }
        }
        this.f4414F = false;
        this.f4415G = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f4414F) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((LayoutParams) getChildAt(i).getLayoutParams()).f4451b);
        }
        this.f4444y = f;
        boolean a = this.f4409A.m34364a(true);
        boolean a2 = this.f4410B.m34364a(true);
        if (a || a2) {
            ViewCompat.m35217h(this);
        }
    }

    /* renamed from: m */
    private static boolean m34235m(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f4426R = drawable;
        invalidate();
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f4426R;
    }

    public void setStatusBarBackground(int i) {
        this.f4426R = i != 0 ? ContextCompat.m35941a(getContext(), i) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i) {
        this.f4426R = new ColorDrawable(i);
        invalidate();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m34252e();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (this.f4432aa && this.f4426R != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                Object obj = this.f4431W;
                i = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
            } else {
                i = 0;
            }
            if (i > 0) {
                this.f4426R.setBounds(0, 0, getWidth(), i);
                this.f4426R.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        int height = getHeight();
        boolean f = m34247f(view);
        int width = getWidth();
        int save = canvas.save();
        int i2 = 0;
        if (f) {
            int childCount = getChildCount();
            i = width;
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != view && childAt.getVisibility() == 0 && m34235m(childAt) && m34244g(childAt) && childAt.getHeight() >= height) {
                    if (m34275a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i3) {
                            i3 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < i) {
                            i = left;
                        }
                    }
                }
            }
            canvas.clipRect(i3, 0, i, getHeight());
            i2 = i3;
        } else {
            i = width;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f2 = this.f4444y;
        if (f2 > 0.0f && f) {
            int i5 = this.f4443x;
            this.f4445z.setColor((i5 & ViewCompat.f3798r) | (((int) ((((-16777216) & i5) >>> 24) * f2)) << 24));
            canvas.drawRect(i2, 0.0f, i, getHeight(), this.f4445z);
        } else if (this.f4427S != null && m34275a(view, 3)) {
            int intrinsicWidth = this.f4427S.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.f4409A.m34353c(), 1.0f));
            this.f4427S.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f4427S.setAlpha((int) (max * 255.0f));
            this.f4427S.draw(canvas);
        } else if (this.f4428T != null && m34275a(view, 5)) {
            int intrinsicWidth2 = this.f4428T.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f4410B.m34353c(), 1.0f));
            this.f4428T.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f4428T.setAlpha((int) (max2 * 255.0f));
            this.f4428T.draw(canvas);
        }
        return drawChild;
    }

    /* renamed from: f */
    boolean m34247f(View view) {
        return ((LayoutParams) view.getLayoutParams()).f4450a == 0;
    }

    /* renamed from: g */
    boolean m34244g(View view) {
        int a = GravityCompat.m34702a(((LayoutParams) view.getLayoutParams()).f4450a, ViewCompat.m35191p(view));
        return ((a & 3) == 0 && (a & 5) == 0) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View e;
        int actionMasked = motionEvent.getActionMasked();
        boolean a = this.f4409A.m34372a(motionEvent) | this.f4410B.m34372a(motionEvent);
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f4424P = x;
                this.f4425Q = y;
                z = this.f4444y > 0.0f && (e = this.f4409A.m34343e((int) x, (int) y)) != null && m34247f(e);
                this.f4420L = false;
                this.f4421M = false;
                break;
            case 1:
            case 3:
                m34271a(true);
                this.f4420L = false;
                this.f4421M = false;
                z = false;
                break;
            case 2:
                if (this.f4409A.m34347d(3)) {
                    this.f4411C.m34229a();
                    this.f4412D.m34229a();
                }
                z = false;
                break;
            default:
                z = false;
                break;
        }
        return a || z || m34243h() || this.f4421M;
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f4444y <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (m34286a(x, y, childAt) && !m34247f(childAt) && m34278a(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View a;
        this.f4409A.m34356b(motionEvent);
        this.f4410B.m34356b(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 3) {
            switch (action) {
                case 0:
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.f4424P = x;
                    this.f4425Q = y;
                    this.f4420L = false;
                    this.f4421M = false;
                    break;
                case 1:
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View e = this.f4409A.m34343e((int) x2, (int) y2);
                    if (e != null && m34247f(e)) {
                        float f = x2 - this.f4424P;
                        float f2 = y2 - this.f4425Q;
                        int f3 = this.f4409A.m34342f();
                        if ((f * f) + (f2 * f2) < f3 * f3 && (a = m34287a()) != null) {
                            z = m34277a(a) == 2;
                            m34271a(z);
                            this.f4420L = false;
                            break;
                        }
                    }
                    z = true;
                    m34271a(z);
                    this.f4420L = false;
                    break;
            }
        } else {
            m34271a(true);
            this.f4420L = false;
            this.f4421M = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f4420L = z;
        if (z) {
            m34271a(true);
        }
    }

    /* renamed from: b */
    public void m34270b() {
        m34271a(false);
    }

    /* renamed from: a */
    void m34271a(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (m34244g(childAt) && (!z || layoutParams.f4452c)) {
                int width = childAt.getWidth();
                if (m34275a(childAt, 3)) {
                    z2 |= this.f4409A.m34369a(childAt, -width, childAt.getTop());
                } else {
                    z2 |= this.f4410B.m34369a(childAt, getWidth(), childAt.getTop());
                }
                layoutParams.f4452c = false;
            }
        }
        this.f4411C.m34229a();
        this.f4412D.m34229a();
        if (z2) {
            invalidate();
        }
    }

    /* renamed from: h */
    public void m34241h(@NonNull View view) {
        m34274a(view, true);
    }

    /* renamed from: a */
    public void m34274a(@NonNull View view, boolean z) {
        if (m34244g(view)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.f4415G) {
                layoutParams.f4451b = 1.0f;
                layoutParams.f4453d = 1;
                m34256c(view, true);
            } else if (z) {
                layoutParams.f4453d |= 2;
                if (m34275a(view, 3)) {
                    this.f4409A.m34369a(view, 0, view.getTop());
                } else {
                    this.f4410B.m34369a(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                m34257c(view, 1.0f);
                m34283a(layoutParams.f4450a, 0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: e */
    public void m34251e(int i) {
        m34280a(i, true);
    }

    /* renamed from: a */
    public void m34280a(int i, boolean z) {
        View c = m34259c(i);
        if (c != null) {
            m34274a(c, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m34254d(i));
    }

    /* renamed from: i */
    public void m34239i(@NonNull View view) {
        m34262b(view, true);
    }

    /* renamed from: b */
    public void m34262b(@NonNull View view, boolean z) {
        if (m34244g(view)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.f4415G) {
                layoutParams.f4451b = 0.0f;
                layoutParams.f4453d = 0;
            } else if (z) {
                layoutParams.f4453d |= 4;
                if (m34275a(view, 3)) {
                    this.f4409A.m34369a(view, -view.getWidth(), view.getTop());
                } else {
                    this.f4410B.m34369a(view, getWidth(), view.getTop());
                }
            } else {
                m34257c(view, 0.0f);
                m34283a(layoutParams.f4450a, 0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: f */
    public void m34248f(int i) {
        m34267b(i, true);
    }

    /* renamed from: b */
    public void m34267b(int i, boolean z) {
        View c = m34259c(i);
        if (c != null) {
            m34262b(c, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m34254d(i));
    }

    /* renamed from: j */
    public boolean m34238j(@NonNull View view) {
        if (m34244g(view)) {
            return (((LayoutParams) view.getLayoutParams()).f4453d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: g */
    public boolean m34245g(int i) {
        View c = m34259c(i);
        if (c != null) {
            return m34238j(c);
        }
        return false;
    }

    /* renamed from: k */
    public boolean m34237k(@NonNull View view) {
        if (m34244g(view)) {
            return ((LayoutParams) view.getLayoutParams()).f4451b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: h */
    public boolean m34242h(int i) {
        View c = m34259c(i);
        if (c != null) {
            return m34237k(c);
        }
        return false;
    }

    /* renamed from: h */
    private boolean m34243h() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).f4452c) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!m34244g(childAt)) {
                    this.f4437af.add(childAt);
                } else if (m34238j(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            }
            if (!z) {
                int size = this.f4437af.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view = this.f4437af.get(i4);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i, i2);
                    }
                }
            }
            this.f4437af.clear();
        }
    }

    /* renamed from: i */
    private boolean m34240i() {
        return m34260c() != null;
    }

    /* renamed from: c */
    View m34260c() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m34244g(childAt) && m34237k(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: d */
    void m34255d() {
        if (!this.f4421M) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.f4421M = true;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m34240i()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View c = m34260c();
        if (c != null && m34277a(c) == 0) {
            m34270b();
        }
        return c != null;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View c;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!(savedState.f4454a == 0 || (c = m34259c(savedState.f4454a)) == null)) {
            m34241h(c);
        }
        if (savedState.f4455b != 3) {
            m34268b(savedState.f4455b, 3);
        }
        if (savedState.f4456c != 3) {
            m34268b(savedState.f4456c, 5);
        }
        if (savedState.f4457d != 3) {
            m34268b(savedState.f4457d, GravityCompat.f4069b);
        }
        if (savedState.f4458e != 3) {
            m34268b(savedState.f4458e, GravityCompat.f4070c);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            boolean z = true;
            boolean z2 = layoutParams.f4453d == 1;
            if (layoutParams.f4453d != 2) {
                z = false;
            }
            if (z2 || z) {
                savedState.f4454a = layoutParams.f4450a;
                break;
            }
        }
        savedState.f4455b = this.f4416H;
        savedState.f4456c = this.f4417I;
        savedState.f4457d = this.f4418J;
        savedState.f4458e = this.f4419K;
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (m34287a() != null || m34244g(view)) {
            ViewCompat.m35228e(view, 4);
        } else {
            ViewCompat.m35228e(view, 1);
        }
        if (!f4397i) {
            ViewCompat.m35291a(view, this.f4440u);
        }
    }

    /* renamed from: l */
    static boolean m34236l(View view) {
        return (ViewCompat.m35213i(view) == 4 || ViewCompat.m35213i(view) == 2) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.drawerlayout.widget.DrawerLayout.SavedState.1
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
        int f4454a;

        /* renamed from: b */
        int f4455b;

        /* renamed from: c */
        int f4456c;

        /* renamed from: d */
        int f4457d;

        /* renamed from: e */
        int f4458e;

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4454a = 0;
            this.f4454a = parcel.readInt();
            this.f4455b = parcel.readInt();
            this.f4456c = parcel.readInt();
            this.f4457d = parcel.readInt();
            this.f4458e = parcel.readInt();
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
            this.f4454a = 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f4454a);
            parcel.writeInt(this.f4455b);
            parcel.writeInt(this.f4456c);
            parcel.writeInt(this.f4457d);
            parcel.writeInt(this.f4458e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    /* loaded from: classes.dex */
    public class C0544e extends ViewDragHelper.AbstractC0530a {

        /* renamed from: b */
        private final int f4462b;

        /* renamed from: c */
        private ViewDragHelper f4463c;

        /* renamed from: d */
        private final Runnable f4464d = new Runnable() { // from class: androidx.drawerlayout.widget.DrawerLayout.e.1
            @Override // java.lang.Runnable
            public void run() {
                C0544e.this.m34226b();
            }
        };

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public boolean mo34225b(int i) {
            return false;
        }

        C0544e(int i) {
            this.f4462b = i;
        }

        /* renamed from: a */
        public void m34227a(ViewDragHelper cVar) {
            this.f4463c = cVar;
        }

        /* renamed from: a */
        public void m34229a() {
            DrawerLayout.this.removeCallbacks(this.f4464d);
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public boolean mo10401b(View view, int i) {
            return DrawerLayout.this.m34244g(view) && DrawerLayout.this.m34275a(view, this.f4462b) && DrawerLayout.this.m34277a(view) == 0;
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo15256a(int i) {
            DrawerLayout.this.m34283a(this.f4462b, i, this.f4463c.m34348d());
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo10402a(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = DrawerLayout.this.m34275a(view, 3) ? (i + width) / width : (DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.m34263b(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo15366a(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).f4452c = false;
            m34224c();
        }

        /* renamed from: c */
        private void m34224c() {
            int i = 3;
            if (this.f4462b == 3) {
                i = 5;
            }
            View c = DrawerLayout.this.m34259c(i);
            if (c != null) {
                DrawerLayout.this.m34239i(c);
            }
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo10404a(View view, float f, float f2) {
            int i;
            float d = DrawerLayout.this.m34253d(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m34275a(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && d > 0.5f)) ? 0 : -width;
            } else {
                i = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && d > 0.5f)) {
                    i -= width;
                }
            }
            this.f4463c.m34375a(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo34228a(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f4464d, 160L);
        }

        /* renamed from: b */
        void m34226b() {
            View view;
            int i;
            int c = this.f4463c.m34353c();
            int i2 = 0;
            boolean z = this.f4462b == 3;
            if (z) {
                view = DrawerLayout.this.m34259c(3);
                if (view != null) {
                    i2 = -view.getWidth();
                }
                i = i2 + c;
            } else {
                view = DrawerLayout.this.m34259c(5);
                i = DrawerLayout.this.getWidth() - c;
            }
            if (view == null) {
                return;
            }
            if (((z && view.getLeft() < i) || (!z && view.getLeft() > i)) && DrawerLayout.this.m34277a(view) == 0) {
                this.f4463c.m34369a(view, i, view.getTop());
                ((LayoutParams) view.getLayoutParams()).f4452c = true;
                DrawerLayout.this.invalidate();
                m34224c();
                DrawerLayout.this.m34255d();
            }
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public void mo31827b(int i, int i2) {
            View view;
            if ((i & 1) == 1) {
                view = DrawerLayout.this.m34259c(3);
            } else {
                view = DrawerLayout.this.m34259c(5);
            }
            if (view != null && DrawerLayout.this.m34277a(view) == 0) {
                this.f4463c.m34370a(view, i2);
            }
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public int mo10405a(View view) {
            if (DrawerLayout.this.m34244g(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public int mo10403a(View view, int i, int i2) {
            if (DrawerLayout.this.m34275a(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public int mo10413b(View view, int i, int i2) {
            return view.getTop();
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: e */
        private static final int f4447e = 1;

        /* renamed from: f */
        private static final int f4448f = 2;

        /* renamed from: g */
        private static final int f4449g = 4;

        /* renamed from: a */
        public int f4450a;

        /* renamed from: b */
        float f4451b;

        /* renamed from: c */
        boolean f4452c;

        /* renamed from: d */
        int f4453d;

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4450a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f4396h);
            this.f4450a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4450a = 0;
        }

        public LayoutParams(int i, int i2, int i3) {
            this(i, i2);
            this.f4450a = i3;
        }

        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f4450a = 0;
            this.f4450a = layoutParams.f4450a;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4450a = 0;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4450a = 0;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    /* loaded from: classes.dex */
    class C0540a extends AccessibilityDelegateCompat {

        /* renamed from: b */
        private final Rect f4460b = new Rect();

        C0540a() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            if (DrawerLayout.f4397i) {
                super.onInitializeAccessibilityNodeInfo(view, dVar);
            } else {
                AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m35086a(dVar);
                super.onInitializeAccessibilityNodeInfo(view, a);
                dVar.m35068b(view);
                ViewParent q = ViewCompat.m35189q(view);
                if (q instanceof View) {
                    dVar.m35042e((View) q);
                }
                m34230a(dVar, a);
                a.m34976z();
                m34231a(dVar, (ViewGroup) view);
            }
            dVar.m35065b((CharSequence) DrawerLayout.class.getName());
            dVar.m35053c(false);
            dVar.m35045d(false);
            dVar.m35066b(AccessibilityNodeInfoCompat.C0474a.f3917a);
            dVar.m35066b(AccessibilityNodeInfoCompat.C0474a.f3918b);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View c = DrawerLayout.this.m34260c();
            if (c == null) {
                return true;
            }
            CharSequence b = DrawerLayout.this.m34269b(DrawerLayout.this.m34250e(c));
            if (b == null) {
                return true;
            }
            text.add(b);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f4397i || DrawerLayout.m34236l(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: a */
        private void m34231a(AccessibilityNodeInfoCompat dVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m34236l(childAt)) {
                    dVar.m35058c(childAt);
                }
            }
        }

        /* renamed from: a */
        private void m34230a(AccessibilityNodeInfoCompat dVar, AccessibilityNodeInfoCompat dVar2) {
            Rect rect = this.f4460b;
            dVar2.m35094a(rect);
            dVar.m35069b(rect);
            dVar2.m35059c(rect);
            dVar.m35050d(rect);
            dVar.m35038e(dVar2.m35000m());
            dVar.m35085a(dVar2.m34982v());
            dVar.m35065b(dVar2.m34980w());
            dVar.m35040e(dVar2.m34977y());
            dVar.m35009j(dVar2.m34990r());
            dVar.m35020h(dVar2.m34994p());
            dVar.m35053c(dVar2.m35008k());
            dVar.m35045d(dVar2.m35004l());
            dVar.m35032f(dVar2.m34998n());
            dVar.m35026g(dVar2.m34996o());
            dVar.m35014i(dVar2.m34992q());
            dVar.m35051d(dVar2.m35037f());
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    /* loaded from: classes.dex */
    static final class C0541b extends AccessibilityDelegateCompat {
        C0541b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            if (!DrawerLayout.m34236l(view)) {
                dVar.m35042e((View) null);
            }
        }
    }
}
