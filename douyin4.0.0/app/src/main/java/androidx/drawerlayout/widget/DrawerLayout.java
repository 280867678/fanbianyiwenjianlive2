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
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.customview.p037a.ViewDragHelper;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: a */
    public static final int f5794a = 0;

    /* renamed from: b */
    public static final int f5795b = 1;

    /* renamed from: c */
    public static final int f5796c = 2;

    /* renamed from: d */
    public static final int f5797d = 0;

    /* renamed from: e */
    public static final int f5798e = 1;

    /* renamed from: f */
    public static final int f5799f = 2;

    /* renamed from: g */
    public static final int f5800g = 3;

    /* renamed from: i */
    static final boolean f5802i;

    /* renamed from: j */
    private static final String f5803j = "DrawerLayout";

    /* renamed from: l */
    private static final int f5805l = 64;

    /* renamed from: m */
    private static final int f5806m = 10;

    /* renamed from: n */
    private static final int f5807n = -1728053248;

    /* renamed from: o */
    private static final int f5808o = 160;

    /* renamed from: p */
    private static final int f5809p = 400;

    /* renamed from: q */
    private static final boolean f5810q = false;

    /* renamed from: r */
    private static final boolean f5811r = true;

    /* renamed from: s */
    private static final float f5812s = 1.0f;

    /* renamed from: t */
    private static final boolean f5813t;

    /* renamed from: A */
    private final ViewDragHelper f5814A;

    /* renamed from: B */
    private final ViewDragHelper f5815B;

    /* renamed from: C */
    private final C0678e f5816C;

    /* renamed from: D */
    private final C0678e f5817D;

    /* renamed from: E */
    private int f5818E;

    /* renamed from: F */
    private boolean f5819F;

    /* renamed from: G */
    private boolean f5820G;

    /* renamed from: H */
    private int f5821H;

    /* renamed from: I */
    private int f5822I;

    /* renamed from: J */
    private int f5823J;

    /* renamed from: K */
    private int f5824K;

    /* renamed from: L */
    private boolean f5825L;

    /* renamed from: M */
    private boolean f5826M;
    @Nullable

    /* renamed from: N */
    private AbstractC0676c f5827N;

    /* renamed from: O */
    private List<AbstractC0676c> f5828O;

    /* renamed from: P */
    private float f5829P;

    /* renamed from: Q */
    private float f5830Q;

    /* renamed from: R */
    private Drawable f5831R;

    /* renamed from: S */
    private Drawable f5832S;

    /* renamed from: T */
    private Drawable f5833T;

    /* renamed from: U */
    private CharSequence f5834U;

    /* renamed from: V */
    private CharSequence f5835V;

    /* renamed from: W */
    private Object f5836W;

    /* renamed from: aa */
    private boolean f5837aa;

    /* renamed from: ab */
    private Drawable f5838ab;

    /* renamed from: ac */
    private Drawable f5839ac;

    /* renamed from: ad */
    private Drawable f5840ad;

    /* renamed from: ae */
    private Drawable f5841ae;

    /* renamed from: af */
    private final ArrayList<View> f5842af;

    /* renamed from: ag */
    private Rect f5843ag;

    /* renamed from: ah */
    private Matrix f5844ah;

    /* renamed from: u */
    private final C0675b f5845u;

    /* renamed from: v */
    private float f5846v;

    /* renamed from: w */
    private int f5847w;

    /* renamed from: x */
    private int f5848x;

    /* renamed from: y */
    private float f5849y;

    /* renamed from: z */
    private Paint f5850z;

    /* renamed from: k */
    private static final int[] f5804k = {16843828};

    /* renamed from: h */
    static final int[] f5801h = {16842931};

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC0676c {
        /* renamed from: a */
        void mo37217a(@NonNull View view);

        /* renamed from: a */
        void mo37216a(@NonNull View view, float f);

        /* renamed from: b */
        void mo37213b(int i);

        /* renamed from: b */
        void mo37212b(@NonNull View view);
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0677d implements AbstractC0676c {
        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
        /* renamed from: a */
        public void mo37217a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
        /* renamed from: a */
        public void mo37216a(View view, float f) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
        /* renamed from: b */
        public void mo37213b(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0676c
        /* renamed from: b */
        public void mo37212b(View view) {
        }
    }

    static {
        boolean z = true;
        f5802i = Build.VERSION.SDK_INT >= 19;
        if (Build.VERSION.SDK_INT < 21) {
            z = false;
        }
        f5813t = z;
    }

    public DrawerLayout(@NonNull Context context) {
        this(context, null);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5845u = new C0675b();
        this.f5848x = f5807n;
        this.f5850z = new Paint();
        this.f5820G = true;
        this.f5821H = 3;
        this.f5822I = 3;
        this.f5823J = 3;
        this.f5824K = 3;
        this.f5838ab = null;
        this.f5839ac = null;
        this.f5840ad = null;
        this.f5841ae = null;
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.f5847w = (int) ((64.0f * f) + 0.5f);
        float f2 = 400.0f * f;
        this.f5816C = new C0678e(3);
        this.f5817D = new C0678e(5);
        this.f5814A = ViewDragHelper.m38070a(this, 1.0f, this.f5816C);
        this.f5814A.m38080a(1);
        this.f5814A.m38085a(f2);
        this.f5816C.m37931a(this.f5814A);
        this.f5815B = ViewDragHelper.m38070a(this, 1.0f, this.f5817D);
        this.f5815B.m38080a(2);
        this.f5815B.m38085a(f2);
        this.f5817D.m37931a(this.f5815B);
        setFocusableInTouchMode(true);
        ViewCompat.m38990e((View) this, 1);
        ViewCompat.m39058a(this, new C0674a());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.m39097U(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.drawerlayout.widget.DrawerLayout.1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        ((DrawerLayout) view).m37976a(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
                        return windowInsets.consumeSystemWindowInsets();
                    }
                });
                setSystemUiVisibility(1280);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f5804k);
                try {
                    this.f5831R = obtainStyledAttributes.getDrawable(0);
                } finally {
                    obtainStyledAttributes.recycle();
                }
            } else {
                this.f5831R = null;
            }
        }
        this.f5846v = f * 10.0f;
        this.f5842af = new ArrayList<>();
    }

    public void setDrawerElevation(float f) {
        this.f5846v = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m37948g(childAt)) {
                ViewCompat.m38961m(childAt, this.f5846v);
            }
        }
    }

    public float getDrawerElevation() {
        if (f5813t) {
            return this.f5846v;
        }
        return 0.0f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m37976a(Object obj, boolean z) {
        this.f5836W = obj;
        this.f5837aa = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    /* renamed from: a */
    public void m37983a(Drawable drawable, int i) {
        if (!f5813t) {
            if ((i & GravityCompat.f5497b) == 8388611) {
                this.f5838ab = drawable;
            } else if ((i & GravityCompat.f5498c) == 8388613) {
                this.f5839ac = drawable;
            } else if ((i & 3) == 3) {
                this.f5840ad = drawable;
            } else if ((i & 5) == 5) {
                this.f5841ae = drawable;
            } else {
                return;
            }
            m37956e();
            invalidate();
        }
    }

    /* renamed from: a */
    public void m37988a(@DrawableRes int i, int i2) {
        m37983a(ContextCompat.m39737a(getContext(), i), i2);
    }

    public void setScrimColor(@ColorInt int i) {
        this.f5848x = i;
        invalidate();
    }

    @Deprecated
    public void setDrawerListener(AbstractC0676c cVar) {
        AbstractC0676c cVar2 = this.f5827N;
        if (cVar2 != null) {
            m37965b(cVar2);
        }
        if (cVar != null) {
            m37977a(cVar);
        }
        this.f5827N = cVar;
    }

    /* renamed from: a */
    public void m37977a(@NonNull AbstractC0676c cVar) {
        if (cVar != null) {
            if (this.f5828O == null) {
                this.f5828O = new ArrayList();
            }
            this.f5828O.add(cVar);
        }
    }

    /* renamed from: b */
    public void m37965b(@NonNull AbstractC0676c cVar) {
        List<AbstractC0676c> list;
        if (cVar != null && (list = this.f5828O) != null) {
            list.remove(cVar);
        }
    }

    public void setDrawerLockMode(int i) {
        m37972b(i, 3);
        m37972b(i, 5);
    }

    /* renamed from: b */
    public void m37972b(int i, int i2) {
        int a = GravityCompat.m38406a(i2, ViewCompat.m38953p(this));
        if (i2 == 3) {
            this.f5821H = i;
        } else if (i2 == 5) {
            this.f5822I = i;
        } else if (i2 == 8388611) {
            this.f5823J = i;
        } else if (i2 == 8388613) {
            this.f5824K = i;
        }
        if (i != 0) {
            (a == 3 ? this.f5814A : this.f5815B).m38043g();
        }
        switch (i) {
            case 1:
                View c = m37963c(a);
                if (c != null) {
                    m37943i(c);
                    return;
                }
                return;
            case 2:
                View c2 = m37963c(a);
                if (c2 != null) {
                    m37945h(c2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public void m37986a(int i, @NonNull View view) {
        if (m37948g(view)) {
            m37972b(i, ((LayoutParams) view.getLayoutParams()).f5855a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    /* renamed from: a */
    public int m37989a(int i) {
        int p = ViewCompat.m38953p(this);
        if (i == 3) {
            int i2 = this.f5821H;
            if (i2 != 3) {
                return i2;
            }
            int i3 = p == 0 ? this.f5823J : this.f5824K;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        } else if (i == 5) {
            int i4 = this.f5822I;
            if (i4 != 3) {
                return i4;
            }
            int i5 = p == 0 ? this.f5824K : this.f5823J;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        } else if (i == 8388611) {
            int i6 = this.f5823J;
            if (i6 != 3) {
                return i6;
            }
            int i7 = p == 0 ? this.f5821H : this.f5822I;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        } else if (i != 8388613) {
            return 0;
        } else {
            int i8 = this.f5824K;
            if (i8 != 3) {
                return i8;
            }
            int i9 = p == 0 ? this.f5822I : this.f5821H;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public int m37981a(@NonNull View view) {
        if (m37948g(view)) {
            return m37989a(((LayoutParams) view.getLayoutParams()).f5855a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: a */
    public void m37985a(int i, @Nullable CharSequence charSequence) {
        int a = GravityCompat.m38406a(i, ViewCompat.m38953p(this));
        if (a == 3) {
            this.f5834U = charSequence;
        } else if (a == 5) {
            this.f5835V = charSequence;
        }
    }

    @Nullable
    /* renamed from: b */
    public CharSequence m37973b(int i) {
        int a = GravityCompat.m38406a(i, ViewCompat.m38953p(this));
        if (a == 3) {
            return this.f5834U;
        }
        if (a == 5) {
            return this.f5835V;
        }
        return null;
    }

    /* renamed from: a */
    private boolean m37990a(float f, float f2, View view) {
        if (this.f5843ag == null) {
            this.f5843ag = new Rect();
        }
        view.getHitRect(this.f5843ag);
        return this.f5843ag.contains((int) f, (int) f2);
    }

    /* renamed from: a */
    private boolean m37982a(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent b = m37969b(motionEvent, view);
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
    private MotionEvent m37969b(MotionEvent motionEvent, View view) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(getScrollX() - view.getLeft(), getScrollY() - view.getTop());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f5844ah == null) {
                this.f5844ah = new Matrix();
            }
            matrix.invert(this.f5844ah);
            obtain.transform(this.f5844ah);
        }
        return obtain;
    }

    /* renamed from: a */
    void m37987a(int i, int i2, View view) {
        int b = this.f5814A.m38067b();
        int b2 = this.f5815B.m38067b();
        int i3 = 2;
        if (b == 1 || b2 == 1) {
            i3 = 1;
        } else if (!(b == 2 || b2 == 2)) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (layoutParams.f5856b == 0.0f) {
                m37968b(view);
            } else if (layoutParams.f5856b == 1.0f) {
                m37962c(view);
            }
        }
        if (i3 != this.f5818E) {
            this.f5818E = i3;
            List<AbstractC0676c> list = this.f5828O;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5828O.get(size).mo37213b(i3);
                }
            }
        }
    }

    /* renamed from: b */
    void m37968b(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f5858d & 1) == 1) {
            layoutParams.f5858d = 0;
            List<AbstractC0676c> list = this.f5828O;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5828O.get(size).mo37212b(view);
                }
            }
            m37960c(view, false);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: c */
    void m37962c(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f5858d & 1) == 0) {
            layoutParams.f5858d = 1;
            List<AbstractC0676c> list = this.f5828O;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f5828O.get(size).mo37217a(view);
                }
            }
            m37960c(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* renamed from: c */
    private void m37960c(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m37948g(childAt)) && (!z || childAt != view)) {
                ViewCompat.m38990e(childAt, 4);
            } else {
                ViewCompat.m38990e(childAt, 1);
            }
        }
    }

    /* renamed from: a */
    void m37980a(View view, float f) {
        List<AbstractC0676c> list = this.f5828O;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f5828O.get(size).mo37216a(view, f);
            }
        }
    }

    /* renamed from: b */
    void m37967b(View view, float f) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f != layoutParams.f5856b) {
            layoutParams.f5856b = f;
            m37980a(view, f);
        }
    }

    /* renamed from: d */
    float m37957d(View view) {
        return ((LayoutParams) view.getLayoutParams()).f5856b;
    }

    /* renamed from: e */
    int m37954e(View view) {
        return GravityCompat.m38406a(((LayoutParams) view.getLayoutParams()).f5855a, ViewCompat.m38953p(this));
    }

    /* renamed from: a */
    boolean m37979a(View view, int i) {
        return (m37954e(view) & i) == i;
    }

    /* renamed from: a */
    View m37991a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).f5858d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: c */
    void m37961c(View view, float f) {
        float d = m37957d(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (d * width));
        if (!m37979a(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m37967b(view, f);
    }

    /* renamed from: c */
    View m37963c(int i) {
        int a = GravityCompat.m38406a(i, ViewCompat.m38953p(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m37954e(childAt) & 7) == a) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: d */
    static String m37958d(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5820G = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5820G = true;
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
                    size = IjkMediaCodecInfo.f37905e;
                }
                if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                    size2 = IjkMediaCodecInfo.f37905e;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        int i3 = 0;
        boolean z = this.f5836W != null && ViewCompat.m39097U(this);
        int p = ViewCompat.m38953p(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int a = GravityCompat.m38406a(layoutParams.f5855a, p);
                    if (ViewCompat.m39097U(childAt)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            WindowInsets windowInsets = (WindowInsets) this.f5836W;
                            if (a == 3) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i3, windowInsets.getSystemWindowInsetBottom());
                            } else if (a == 5) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(i3, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsets);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        WindowInsets windowInsets2 = (WindowInsets) this.f5836W;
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
                if (m37951f(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - layoutParams.leftMargin) - layoutParams.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - layoutParams.topMargin) - layoutParams.bottomMargin, 1073741824));
                } else if (m37948g(childAt)) {
                    if (f5813t) {
                        float P = ViewCompat.m39102P(childAt);
                        float f = this.f5846v;
                        if (P != f) {
                            ViewCompat.m38961m(childAt, f);
                        }
                    }
                    int e = m37954e(childAt) & 7;
                    boolean z4 = e == 3;
                    if ((!z4 || !z2) && (z4 || !z3)) {
                        if (z4) {
                            z2 = true;
                        } else {
                            z3 = true;
                        }
                        childAt.measure(getChildMeasureSpec(i, this.f5847w + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), getChildMeasureSpec(i2, layoutParams.topMargin + layoutParams.bottomMargin, layoutParams.height));
                        i4++;
                        i3 = 0;
                    } else {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m37958d(e) + " but this " + f5803j + " already has a drawer view along that edge");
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
    private void m37956e() {
        if (!f5813t) {
            this.f5832S = m37953f();
            this.f5833T = m37950g();
        }
    }

    /* renamed from: f */
    private Drawable m37953f() {
        int p = ViewCompat.m38953p(this);
        if (p == 0) {
            Drawable drawable = this.f5838ab;
            if (drawable != null) {
                m37970b(drawable, p);
                return this.f5838ab;
            }
        } else {
            Drawable drawable2 = this.f5839ac;
            if (drawable2 != null) {
                m37970b(drawable2, p);
                return this.f5839ac;
            }
        }
        return this.f5840ad;
    }

    /* renamed from: g */
    private Drawable m37950g() {
        int p = ViewCompat.m38953p(this);
        if (p == 0) {
            Drawable drawable = this.f5839ac;
            if (drawable != null) {
                m37970b(drawable, p);
                return this.f5839ac;
            }
        } else {
            Drawable drawable2 = this.f5838ab;
            if (drawable2 != null) {
                m37970b(drawable2, p);
                return this.f5838ab;
            }
        }
        return this.f5841ae;
    }

    /* renamed from: b */
    private boolean m37970b(Drawable drawable, int i) {
        if (drawable == null || !DrawableCompat.m39482b(drawable)) {
            return false;
        }
        DrawableCompat.m39481b(drawable, i);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        int i6;
        this.f5819F = true;
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m37951f(childAt)) {
                    childAt.layout(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.leftMargin + childAt.getMeasuredWidth(), layoutParams.topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m37979a(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.f5856b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i7 - i6) / f3;
                        i5 = i7 - ((int) (layoutParams.f5856b * f3));
                    }
                    boolean z2 = f != layoutParams.f5856b;
                    int i9 = layoutParams.f5855a & 112;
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
                        m37967b(childAt, f);
                    }
                    int i13 = layoutParams.f5856b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i13) {
                        childAt.setVisibility(i13);
                    }
                }
            }
        }
        this.f5819F = false;
        this.f5820G = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f5819F) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((LayoutParams) getChildAt(i).getLayoutParams()).f5856b);
        }
        this.f5849y = f;
        boolean a = this.f5814A.m38068a(true);
        boolean a2 = this.f5815B.m38068a(true);
        if (a || a2) {
            ViewCompat.m38979h(this);
        }
    }

    /* renamed from: m */
    private static boolean m37939m(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.f5831R = drawable;
        invalidate();
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.f5831R;
    }

    public void setStatusBarBackground(int i) {
        this.f5831R = i != 0 ? ContextCompat.m39737a(getContext(), i) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i) {
        this.f5831R = new ColorDrawable(i);
        invalidate();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m37956e();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (this.f5837aa && this.f5831R != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                Object obj = this.f5836W;
                i = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
            } else {
                i = 0;
            }
            if (i > 0) {
                this.f5831R.setBounds(0, 0, getWidth(), i);
                this.f5831R.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        int height = getHeight();
        boolean f = m37951f(view);
        int width = getWidth();
        int save = canvas.save();
        int i2 = 0;
        if (f) {
            int childCount = getChildCount();
            i = width;
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != view && childAt.getVisibility() == 0 && m37939m(childAt) && m37948g(childAt) && childAt.getHeight() >= height) {
                    if (m37979a(childAt, 3)) {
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
        float f2 = this.f5849y;
        if (f2 > 0.0f && f) {
            int i5 = this.f5848x;
            this.f5850z.setColor((i5 & ViewCompat.f5178r) | (((int) ((((-16777216) & i5) >>> 24) * f2)) << 24));
            canvas.drawRect(i2, 0.0f, i, getHeight(), this.f5850z);
        } else if (this.f5832S != null && m37979a(view, 3)) {
            int intrinsicWidth = this.f5832S.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.f5814A.m38057c(), 1.0f));
            this.f5832S.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f5832S.setAlpha((int) (max * 255.0f));
            this.f5832S.draw(canvas);
        } else if (this.f5833T != null && m37979a(view, 5)) {
            int intrinsicWidth2 = this.f5833T.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f5815B.m38057c(), 1.0f));
            this.f5833T.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f5833T.setAlpha((int) (max2 * 255.0f));
            this.f5833T.draw(canvas);
        }
        return drawChild;
    }

    /* renamed from: f */
    boolean m37951f(View view) {
        return ((LayoutParams) view.getLayoutParams()).f5855a == 0;
    }

    /* renamed from: g */
    boolean m37948g(View view) {
        int a = GravityCompat.m38406a(((LayoutParams) view.getLayoutParams()).f5855a, ViewCompat.m38953p(view));
        return ((a & 3) == 0 && (a & 5) == 0) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View e;
        int actionMasked = motionEvent.getActionMasked();
        boolean a = this.f5814A.m38076a(motionEvent) | this.f5815B.m38076a(motionEvent);
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f5829P = x;
                this.f5830Q = y;
                z = this.f5849y > 0.0f && (e = this.f5814A.m38047e((int) x, (int) y)) != null && m37951f(e);
                this.f5825L = false;
                this.f5826M = false;
                break;
            case 1:
            case 3:
                m37975a(true);
                this.f5825L = false;
                this.f5826M = false;
                z = false;
                break;
            case 2:
                if (this.f5814A.m38051d(3)) {
                    this.f5816C.m37933a();
                    this.f5817D.m37933a();
                }
                z = false;
                break;
            default:
                z = false;
                break;
        }
        return a || z || m37947h() || this.f5826M;
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f5849y <= 0.0f) {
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
            if (m37990a(x, y, childAt) && !m37951f(childAt) && m37982a(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View a;
        this.f5814A.m38060b(motionEvent);
        this.f5815B.m38060b(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 3) {
            switch (action) {
                case 0:
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.f5829P = x;
                    this.f5830Q = y;
                    this.f5825L = false;
                    this.f5826M = false;
                    break;
                case 1:
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View e = this.f5814A.m38047e((int) x2, (int) y2);
                    if (e != null && m37951f(e)) {
                        float f = x2 - this.f5829P;
                        float f2 = y2 - this.f5830Q;
                        int f3 = this.f5814A.m38046f();
                        if ((f * f) + (f2 * f2) < f3 * f3 && (a = m37991a()) != null) {
                            z = m37981a(a) == 2;
                            m37975a(z);
                            this.f5825L = false;
                            break;
                        }
                    }
                    z = true;
                    m37975a(z);
                    this.f5825L = false;
                    break;
            }
        } else {
            m37975a(true);
            this.f5825L = false;
            this.f5826M = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f5825L = z;
        if (z) {
            m37975a(true);
        }
    }

    /* renamed from: b */
    public void m37974b() {
        m37975a(false);
    }

    /* renamed from: a */
    void m37975a(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (m37948g(childAt) && (!z || layoutParams.f5857c)) {
                int width = childAt.getWidth();
                if (m37979a(childAt, 3)) {
                    z2 |= this.f5814A.m38073a(childAt, -width, childAt.getTop());
                } else {
                    z2 |= this.f5815B.m38073a(childAt, getWidth(), childAt.getTop());
                }
                layoutParams.f5857c = false;
            }
        }
        this.f5816C.m37933a();
        this.f5817D.m37933a();
        if (z2) {
            invalidate();
        }
    }

    /* renamed from: h */
    public void m37945h(@NonNull View view) {
        m37978a(view, true);
    }

    /* renamed from: a */
    public void m37978a(@NonNull View view, boolean z) {
        if (m37948g(view)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.f5820G) {
                layoutParams.f5856b = 1.0f;
                layoutParams.f5858d = 1;
                m37960c(view, true);
            } else if (z) {
                layoutParams.f5858d |= 2;
                if (m37979a(view, 3)) {
                    this.f5814A.m38073a(view, 0, view.getTop());
                } else {
                    this.f5815B.m38073a(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                m37961c(view, 1.0f);
                m37987a(layoutParams.f5855a, 0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: e */
    public void m37955e(int i) {
        m37984a(i, true);
    }

    /* renamed from: a */
    public void m37984a(int i, boolean z) {
        View c = m37963c(i);
        if (c != null) {
            m37978a(c, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m37958d(i));
    }

    /* renamed from: i */
    public void m37943i(@NonNull View view) {
        m37966b(view, true);
    }

    /* renamed from: b */
    public void m37966b(@NonNull View view, boolean z) {
        if (m37948g(view)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.f5820G) {
                layoutParams.f5856b = 0.0f;
                layoutParams.f5858d = 0;
            } else if (z) {
                layoutParams.f5858d |= 4;
                if (m37979a(view, 3)) {
                    this.f5814A.m38073a(view, -view.getWidth(), view.getTop());
                } else {
                    this.f5815B.m38073a(view, getWidth(), view.getTop());
                }
            } else {
                m37961c(view, 0.0f);
                m37987a(layoutParams.f5855a, 0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    /* renamed from: f */
    public void m37952f(int i) {
        m37971b(i, true);
    }

    /* renamed from: b */
    public void m37971b(int i, boolean z) {
        View c = m37963c(i);
        if (c != null) {
            m37966b(c, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m37958d(i));
    }

    /* renamed from: j */
    public boolean m37942j(@NonNull View view) {
        if (m37948g(view)) {
            return (((LayoutParams) view.getLayoutParams()).f5858d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: g */
    public boolean m37949g(int i) {
        View c = m37963c(i);
        if (c != null) {
            return m37942j(c);
        }
        return false;
    }

    /* renamed from: k */
    public boolean m37941k(@NonNull View view) {
        if (m37948g(view)) {
            return ((LayoutParams) view.getLayoutParams()).f5856b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: h */
    public boolean m37946h(int i) {
        View c = m37963c(i);
        if (c != null) {
            return m37941k(c);
        }
        return false;
    }

    /* renamed from: h */
    private boolean m37947h() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).f5857c) {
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
                if (!m37948g(childAt)) {
                    this.f5842af.add(childAt);
                } else if (m37942j(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            }
            if (!z) {
                int size = this.f5842af.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view = this.f5842af.get(i4);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i, i2);
                    }
                }
            }
            this.f5842af.clear();
        }
    }

    /* renamed from: i */
    private boolean m37944i() {
        return m37964c() != null;
    }

    /* renamed from: c */
    View m37964c() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m37948g(childAt) && m37941k(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: d */
    void m37959d() {
        if (!this.f5826M) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.f5826M = true;
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m37944i()) {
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
        View c = m37964c();
        if (c != null && m37981a(c) == 0) {
            m37974b();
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
        if (!(savedState.f5859a == 0 || (c = m37963c(savedState.f5859a)) == null)) {
            m37945h(c);
        }
        if (savedState.f5860b != 3) {
            m37972b(savedState.f5860b, 3);
        }
        if (savedState.f5861c != 3) {
            m37972b(savedState.f5861c, 5);
        }
        if (savedState.f5862d != 3) {
            m37972b(savedState.f5862d, GravityCompat.f5497b);
        }
        if (savedState.f5863e != 3) {
            m37972b(savedState.f5863e, GravityCompat.f5498c);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            boolean z = true;
            boolean z2 = layoutParams.f5858d == 1;
            if (layoutParams.f5858d != 2) {
                z = false;
            }
            if (z2 || z) {
                savedState.f5859a = layoutParams.f5855a;
                break;
            }
        }
        savedState.f5860b = this.f5821H;
        savedState.f5861c = this.f5822I;
        savedState.f5862d = this.f5823J;
        savedState.f5863e = this.f5824K;
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (m37991a() != null || m37948g(view)) {
            ViewCompat.m38990e(view, 4);
        } else {
            ViewCompat.m38990e(view, 1);
        }
        if (!f5802i) {
            ViewCompat.m39058a(view, this.f5845u);
        }
    }

    /* renamed from: l */
    static boolean m37940l(View view) {
        return (ViewCompat.m38975i(view) == 4 || ViewCompat.m38975i(view) == 2) ? false : true;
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
        int f5859a;

        /* renamed from: b */
        int f5860b;

        /* renamed from: c */
        int f5861c;

        /* renamed from: d */
        int f5862d;

        /* renamed from: e */
        int f5863e;

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5859a = 0;
            this.f5859a = parcel.readInt();
            this.f5860b = parcel.readInt();
            this.f5861c = parcel.readInt();
            this.f5862d = parcel.readInt();
            this.f5863e = parcel.readInt();
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
            this.f5859a = 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f5859a);
            parcel.writeInt(this.f5860b);
            parcel.writeInt(this.f5861c);
            parcel.writeInt(this.f5862d);
            parcel.writeInt(this.f5863e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    /* loaded from: classes.dex */
    public class C0678e extends ViewDragHelper.AbstractC0664a {

        /* renamed from: b */
        private final int f5867b;

        /* renamed from: c */
        private ViewDragHelper f5868c;

        /* renamed from: d */
        private final Runnable f5869d = new Runnable() { // from class: androidx.drawerlayout.widget.DrawerLayout.e.1
            @Override // java.lang.Runnable
            public void run() {
                C0678e.this.m37930b();
            }
        };

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public boolean mo37929b(int i) {
            return false;
        }

        C0678e(int i) {
            this.f5867b = i;
        }

        /* renamed from: a */
        public void m37931a(ViewDragHelper cVar) {
            this.f5868c = cVar;
        }

        /* renamed from: a */
        public void m37933a() {
            DrawerLayout.this.removeCallbacks(this.f5869d);
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public boolean mo12814b(View view, int i) {
            return DrawerLayout.this.m37948g(view) && DrawerLayout.this.m37979a(view, this.f5867b) && DrawerLayout.this.m37981a(view) == 0;
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo17841a(int i) {
            DrawerLayout.this.m37987a(this.f5867b, i, this.f5868c.m38052d());
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo12815a(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = DrawerLayout.this.m37979a(view, 3) ? (i + width) / width : (DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.m37967b(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo17951a(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).f5857c = false;
            m37928c();
        }

        /* renamed from: c */
        private void m37928c() {
            int i = 3;
            if (this.f5867b == 3) {
                i = 5;
            }
            View c = DrawerLayout.this.m37963c(i);
            if (c != null) {
                DrawerLayout.this.m37943i(c);
            }
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo12817a(View view, float f, float f2) {
            int i;
            float d = DrawerLayout.this.m37957d(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m37979a(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && d > 0.5f)) ? 0 : -width;
            } else {
                i = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && d > 0.5f)) {
                    i -= width;
                }
            }
            this.f5868c.m38079a(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo37932a(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f5869d, 160L);
        }

        /* renamed from: b */
        void m37930b() {
            View view;
            int i;
            int c = this.f5868c.m38057c();
            int i2 = 0;
            boolean z = this.f5867b == 3;
            if (z) {
                view = DrawerLayout.this.m37963c(3);
                if (view != null) {
                    i2 = -view.getWidth();
                }
                i = i2 + c;
            } else {
                view = DrawerLayout.this.m37963c(5);
                i = DrawerLayout.this.getWidth() - c;
            }
            if (view == null) {
                return;
            }
            if (((z && view.getLeft() < i) || (!z && view.getLeft() > i)) && DrawerLayout.this.m37981a(view) == 0) {
                this.f5868c.m38073a(view, i, view.getTop());
                ((LayoutParams) view.getLayoutParams()).f5857c = true;
                DrawerLayout.this.invalidate();
                m37928c();
                DrawerLayout.this.m37959d();
            }
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public void mo35813b(int i, int i2) {
            View view;
            if ((i & 1) == 1) {
                view = DrawerLayout.this.m37963c(3);
            } else {
                view = DrawerLayout.this.m37963c(5);
            }
            if (view != null && DrawerLayout.this.m37981a(view) == 0) {
                this.f5868c.m38074a(view, i2);
            }
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public int mo12818a(View view) {
            if (DrawerLayout.this.m37948g(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public int mo12816a(View view, int i, int i2) {
            if (DrawerLayout.this.m37979a(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public int mo12826b(View view, int i, int i2) {
            return view.getTop();
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: e */
        private static final int f5852e = 1;

        /* renamed from: f */
        private static final int f5853f = 2;

        /* renamed from: g */
        private static final int f5854g = 4;

        /* renamed from: a */
        public int f5855a;

        /* renamed from: b */
        float f5856b;

        /* renamed from: c */
        boolean f5857c;

        /* renamed from: d */
        int f5858d;

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5855a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f5801h);
            this.f5855a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f5855a = 0;
        }

        public LayoutParams(int i, int i2, int i3) {
            this(i, i2);
            this.f5855a = i3;
        }

        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f5855a = 0;
            this.f5855a = layoutParams.f5855a;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5855a = 0;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5855a = 0;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    /* loaded from: classes.dex */
    class C0674a extends AccessibilityDelegateCompat {

        /* renamed from: b */
        private final Rect f5865b = new Rect();

        C0674a() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            if (DrawerLayout.f5802i) {
                super.onInitializeAccessibilityNodeInfo(view, dVar);
            } else {
                AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m38844a(dVar);
                super.onInitializeAccessibilityNodeInfo(view, a);
                dVar.m38825b(view);
                ViewParent q = ViewCompat.m38951q(view);
                if (q instanceof View) {
                    dVar.m38799e((View) q);
                }
                m37934a(dVar, a);
                a.m38734z();
                m37935a(dVar, (ViewGroup) view);
            }
            dVar.m38822b((CharSequence) DrawerLayout.class.getName());
            dVar.m38810c(false);
            dVar.m38802d(false);
            dVar.m38823b(AccessibilityNodeInfoCompat.C0597a.f5300a);
            dVar.m38823b(AccessibilityNodeInfoCompat.C0597a.f5301b);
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
            View c = DrawerLayout.this.m37964c();
            if (c == null) {
                return true;
            }
            CharSequence b = DrawerLayout.this.m37973b(DrawerLayout.this.m37954e(c));
            if (b == null) {
                return true;
            }
            text.add(b);
            return true;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f5802i || DrawerLayout.m37940l(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: a */
        private void m37935a(AccessibilityNodeInfoCompat dVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m37940l(childAt)) {
                    dVar.m38815c(childAt);
                }
            }
        }

        /* renamed from: a */
        private void m37934a(AccessibilityNodeInfoCompat dVar, AccessibilityNodeInfoCompat dVar2) {
            Rect rect = this.f5865b;
            dVar2.m38853a(rect);
            dVar.m38826b(rect);
            dVar2.m38816c(rect);
            dVar.m38807d(rect);
            dVar.m38796e(dVar2.m38758m());
            dVar.m38843a(dVar2.m38740v());
            dVar.m38822b(dVar2.m38738w());
            dVar.m38797e(dVar2.m38735y());
            dVar.m38767j(dVar2.m38748r());
            dVar.m38778h(dVar2.m38752p());
            dVar.m38810c(dVar2.m38766k());
            dVar.m38802d(dVar2.m38762l());
            dVar.m38790f(dVar2.m38756n());
            dVar.m38784g(dVar2.m38754o());
            dVar.m38772i(dVar2.m38750q());
            dVar.m38808d(dVar2.m38795f());
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    /* loaded from: classes.dex */
    static final class C0675b extends AccessibilityDelegateCompat {
        C0675b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            if (!DrawerLayout.m37940l(view)) {
                dVar.m38799e((View) null);
            }
        }
    }
}
