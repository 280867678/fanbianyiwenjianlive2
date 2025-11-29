package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.ListView;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ListViewCompat;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements NestedScrollingChild, NestedScrollingParent {

    /* renamed from: A */
    private static final int f8431A = 300;

    /* renamed from: B */
    private static final int f8432B = 200;

    /* renamed from: C */
    private static final int f8433C = 200;

    /* renamed from: D */
    private static final int f8434D = -328966;

    /* renamed from: E */
    private static final int f8435E = 64;

    /* renamed from: V */
    private static final int[] f8436V = {16842766};

    /* renamed from: a */
    public static final int f8437a = 0;

    /* renamed from: b */
    public static final int f8438b = 1;

    /* renamed from: c */
    public static final int f8439c = -1;
    @VisibleForTesting

    /* renamed from: d */
    static final int f8440d = 40;
    @VisibleForTesting

    /* renamed from: e */
    static final int f8441e = 56;

    /* renamed from: s */
    private static final String f8442s = "SwipeRefreshLayout";

    /* renamed from: t */
    private static final int f8443t = 255;

    /* renamed from: u */
    private static final int f8444u = 76;

    /* renamed from: v */
    private static final float f8445v = 2.0f;

    /* renamed from: w */
    private static final int f8446w = -1;

    /* renamed from: x */
    private static final float f8447x = 0.5f;

    /* renamed from: y */
    private static final float f8448y = 0.8f;

    /* renamed from: z */
    private static final int f8449z = 150;

    /* renamed from: F */
    private View f8450F;

    /* renamed from: G */
    private int f8451G;

    /* renamed from: H */
    private float f8452H;

    /* renamed from: I */
    private float f8453I;

    /* renamed from: J */
    private final NestedScrollingParentHelper f8454J;

    /* renamed from: K */
    private final NestedScrollingChildHelper f8455K;

    /* renamed from: L */
    private final int[] f8456L;

    /* renamed from: M */
    private final int[] f8457M;

    /* renamed from: N */
    private boolean f8458N;

    /* renamed from: O */
    private int f8459O;

    /* renamed from: P */
    private float f8460P;

    /* renamed from: Q */
    private float f8461Q;

    /* renamed from: R */
    private boolean f8462R;

    /* renamed from: S */
    private int f8463S;

    /* renamed from: T */
    private boolean f8464T;

    /* renamed from: U */
    private final DecelerateInterpolator f8465U;

    /* renamed from: W */
    private int f8466W;

    /* renamed from: aa */
    private Animation f8467aa;

    /* renamed from: ab */
    private Animation f8468ab;

    /* renamed from: ac */
    private Animation f8469ac;

    /* renamed from: ad */
    private Animation f8470ad;

    /* renamed from: ae */
    private Animation f8471ae;

    /* renamed from: af */
    private int f8472af;

    /* renamed from: ag */
    private AbstractC1119a f8473ag;

    /* renamed from: ah */
    private Animation.AnimationListener f8474ah;

    /* renamed from: ai */
    private final Animation f8475ai;

    /* renamed from: aj */
    private final Animation f8476aj;

    /* renamed from: f */
    AbstractC1120b f8477f;

    /* renamed from: g */
    boolean f8478g;

    /* renamed from: h */
    int f8479h;

    /* renamed from: i */
    boolean f8480i;

    /* renamed from: j */
    CircleImageView f8481j;

    /* renamed from: k */
    protected int f8482k;

    /* renamed from: l */
    float f8483l;

    /* renamed from: m */
    protected int f8484m;

    /* renamed from: n */
    int f8485n;

    /* renamed from: o */
    int f8486o;

    /* renamed from: p */
    CircularProgressDrawable f8487p;

    /* renamed from: q */
    boolean f8488q;

    /* renamed from: r */
    boolean f8489r;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC1119a {
        /* renamed from: a */
        boolean m35717a(@NonNull SwipeRefreshLayout swipeRefreshLayout, @Nullable View view);
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC1120b {
        /* renamed from: a */
        void m35716a();
    }

    /* renamed from: a */
    void m35739a() {
        this.f8481j.clearAnimation();
        this.f8487p.stop();
        this.f8481j.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f8480i) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f8484m - this.f8479h);
        }
        this.f8479h = this.f8481j.getTop();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            m35739a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m35739a();
    }

    private void setColorViewAlpha(int i) {
        this.f8481j.getBackground().setAlpha(i);
        this.f8487p.setAlpha(i);
    }

    /* renamed from: a */
    public void m35731a(boolean z, int i, int i2) {
        this.f8480i = z;
        this.f8484m = i;
        this.f8485n = i2;
        this.f8489r = true;
        m35739a();
        this.f8478g = false;
    }

    public int getProgressViewStartOffset() {
        return this.f8484m;
    }

    public int getProgressViewEndOffset() {
        return this.f8485n;
    }

    /* renamed from: a */
    public void m35732a(boolean z, int i) {
        this.f8485n = i;
        this.f8480i = z;
        this.f8481j.invalidate();
    }

    public void setSlingshotDistance(@AbstractC0059Px int i) {
        this.f8486o = i;
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.f8472af = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f8472af = (int) (displayMetrics.density * 40.0f);
            }
            this.f8481j.setImageDrawable(null);
            this.f8487p.m35802a(i);
            this.f8481j.setImageDrawable(this.f8487p);
        }
    }

    public SwipeRefreshLayout(@NonNull Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8478g = false;
        this.f8452H = -1.0f;
        this.f8456L = new int[2];
        this.f8457M = new int[2];
        this.f8463S = -1;
        this.f8466W = -1;
        this.f8474ah = new Animation.AnimationListener() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (SwipeRefreshLayout.this.f8478g) {
                    SwipeRefreshLayout.this.f8487p.setAlpha(255);
                    SwipeRefreshLayout.this.f8487p.start();
                    if (SwipeRefreshLayout.this.f8488q && SwipeRefreshLayout.this.f8477f != null) {
                        SwipeRefreshLayout.this.f8477f.m35716a();
                    }
                    SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                    swipeRefreshLayout.f8479h = swipeRefreshLayout.f8481j.getTop();
                    return;
                }
                SwipeRefreshLayout.this.m35739a();
            }
        };
        this.f8475ai = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.6
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                int i;
                if (!SwipeRefreshLayout.this.f8489r) {
                    i = SwipeRefreshLayout.this.f8485n - Math.abs(SwipeRefreshLayout.this.f8484m);
                } else {
                    i = SwipeRefreshLayout.this.f8485n;
                }
                SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((SwipeRefreshLayout.this.f8482k + ((int) ((i - SwipeRefreshLayout.this.f8482k) * f))) - SwipeRefreshLayout.this.f8481j.getTop());
                SwipeRefreshLayout.this.f8487p.m35792c(1.0f - f);
            }
        };
        this.f8476aj = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.7
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.m35738a(f);
            }
        };
        this.f8451G = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f8459O = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f8465U = new DecelerateInterpolator(f8445v);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f8472af = (int) (displayMetrics.density * 40.0f);
        m35722d();
        setChildrenDrawingOrderEnabled(true);
        this.f8485n = (int) (displayMetrics.density * 64.0f);
        this.f8452H = this.f8485n;
        this.f8454J = new NestedScrollingParentHelper(this);
        this.f8455K = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        int i = -this.f8472af;
        this.f8479h = i;
        this.f8484m = i;
        m35738a(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8436V);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f8466W;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    /* renamed from: d */
    private void m35722d() {
        this.f8481j = new CircleImageView(getContext(), f8434D);
        this.f8487p = new CircularProgressDrawable(getContext());
        this.f8487p.m35802a(1);
        this.f8481j.setImageDrawable(this.f8487p);
        this.f8481j.setVisibility(8);
        addView(this.f8481j);
    }

    public void setOnRefreshListener(@Nullable AbstractC1120b bVar) {
        this.f8477f = bVar;
    }

    public void setRefreshing(boolean z) {
        int i;
        if (!z || this.f8478g == z) {
            m35730a(z, false);
            return;
        }
        this.f8478g = z;
        if (!this.f8489r) {
            i = this.f8485n + this.f8484m;
        } else {
            i = this.f8485n;
        }
        setTargetOffsetTopAndBottom(i - this.f8479h);
        this.f8488q = false;
        m35726b(this.f8474ah);
    }

    /* renamed from: b */
    private void m35726b(Animation.AnimationListener animationListener) {
        this.f8481j.setVisibility(0);
        this.f8487p.setAlpha(255);
        this.f8467aa = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(f);
            }
        };
        this.f8467aa.setDuration(this.f8459O);
        if (animationListener != null) {
            this.f8481j.m35713a(animationListener);
        }
        this.f8481j.clearAnimation();
        this.f8481j.startAnimation(this.f8467aa);
    }

    void setAnimationProgress(float f) {
        this.f8481j.setScaleX(f);
        this.f8481j.setScaleY(f);
    }

    /* renamed from: a */
    private void m35730a(boolean z, boolean z2) {
        if (this.f8478g != z) {
            this.f8488q = z2;
            m35718g();
            this.f8478g = z;
            if (this.f8478g) {
                m35736a(this.f8479h, this.f8474ah);
            } else {
                m35734a(this.f8474ah);
            }
        }
    }

    /* renamed from: a */
    void m35734a(Animation.AnimationListener animationListener) {
        this.f8468ab = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
            }
        };
        this.f8468ab.setDuration(150L);
        this.f8481j.m35713a(animationListener);
        this.f8481j.clearAnimation();
        this.f8481j.startAnimation(this.f8468ab);
    }

    /* renamed from: e */
    private void m35720e() {
        this.f8469ac = m35737a(this.f8487p.getAlpha(), 76);
    }

    /* renamed from: f */
    private void m35719f() {
        this.f8470ad = m35737a(this.f8487p.getAlpha(), 255);
    }

    /* renamed from: a */
    private Animation m35737a(final int i, final int i2) {
        Animation animation = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                CircularProgressDrawable circularProgressDrawable = SwipeRefreshLayout.this.f8487p;
                int i3 = i;
                circularProgressDrawable.setAlpha((int) (i3 + ((i2 - i3) * f)));
            }
        };
        animation.setDuration(300L);
        this.f8481j.m35713a((Animation.AnimationListener) null);
        this.f8481j.clearAnimation();
        this.f8481j.startAnimation(animation);
        return animation;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i) {
        setProgressBackgroundColorSchemeColor(ContextCompat.m39724c(getContext(), i));
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i) {
        this.f8481j.setBackgroundColor(i);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.m39724c(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        m35718g();
        this.f8487p.m35799a(iArr);
    }

    /* renamed from: b */
    public boolean m35729b() {
        return this.f8478g;
    }

    /* renamed from: g */
    private void m35718g() {
        if (this.f8450F == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f8481j)) {
                    this.f8450F = childAt;
                    return;
                }
            }
        }
    }

    public void setDistanceToTriggerSync(int i) {
        this.f8452H = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f8450F == null) {
                m35718g();
            }
            View view = this.f8450F;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.f8481j.getMeasuredWidth();
                int measuredHeight2 = this.f8481j.getMeasuredHeight();
                int i5 = measuredWidth / 2;
                int i6 = measuredWidth2 / 2;
                int i7 = this.f8479h;
                this.f8481j.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f8450F == null) {
            m35718g();
        }
        View view = this.f8450F;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.f8481j.measure(View.MeasureSpec.makeMeasureSpec(this.f8472af, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f8472af, 1073741824));
            this.f8466W = -1;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if (getChildAt(i3) == this.f8481j) {
                    this.f8466W = i3;
                    return;
                }
            }
        }
    }

    public int getProgressCircleDiameter() {
        return this.f8472af;
    }

    /* renamed from: c */
    public boolean m35725c() {
        AbstractC1119a aVar = this.f8473ag;
        if (aVar != null) {
            return aVar.m35717a(this, this.f8450F);
        }
        View view = this.f8450F;
        if (view instanceof ListView) {
            return ListViewCompat.m38169b((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    public void setOnChildScrollUpCallback(@Nullable AbstractC1119a aVar) {
        this.f8473ag = aVar;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m35718g();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f8464T && actionMasked == 0) {
            this.f8464T = false;
        }
        if (!isEnabled() || this.f8464T || m35725c() || this.f8478g || this.f8458N) {
            return false;
        }
        if (actionMasked != 6) {
            switch (actionMasked) {
                case 0:
                    setTargetOffsetTopAndBottom(this.f8484m - this.f8481j.getTop());
                    this.f8463S = motionEvent.getPointerId(0);
                    this.f8462R = false;
                    int findPointerIndex = motionEvent.findPointerIndex(this.f8463S);
                    if (findPointerIndex >= 0) {
                        this.f8461Q = motionEvent.getY(findPointerIndex);
                        break;
                    } else {
                        return false;
                    }
                case 1:
                case 3:
                    this.f8462R = false;
                    this.f8463S = -1;
                    break;
                case 2:
                    int i = this.f8463S;
                    if (i != -1) {
                        int findPointerIndex2 = motionEvent.findPointerIndex(i);
                        if (findPointerIndex2 >= 0) {
                            m35721d(motionEvent.getY(findPointerIndex2));
                            break;
                        } else {
                            return false;
                        }
                    } else {
                        Log.e(f8442s, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
            }
        } else {
            m35735a(motionEvent);
        }
        return this.f8462R;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.f8450F instanceof AbsListView)) {
            View view = this.f8450F;
            if (view == null || ViewCompat.m39039ac(view)) {
                super.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return isEnabled() && !this.f8464T && !this.f8478g && (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f8454J.m38320a(view, view2, i);
        startNestedScroll(i & 2);
        this.f8453I = 0.0f;
        this.f8458N = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.f8453I;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.f8453I = 0.0f;
                } else {
                    this.f8453I = f - f2;
                    iArr[1] = i2;
                }
                m35728b(this.f8453I);
            }
        }
        if (this.f8489r && i2 > 0 && this.f8453I == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.f8481j.setVisibility(8);
        }
        int[] iArr2 = this.f8456L;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f8454J.m38323a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        this.f8454J.m38322a(view);
        this.f8458N = false;
        float f = this.f8453I;
        if (f > 0.0f) {
            m35724c(f);
            this.f8453I = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        dispatchNestedScroll(i, i2, i3, i4, this.f8457M);
        if (i4 + this.f8457M[1] < 0 && !m35725c()) {
            this.f8453I += Math.abs(i5);
            m35728b(this.f8453I);
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.f8455K.m38332a(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f8455K.m38344a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return this.f8455K.m38330b(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.f8455K.m38328c();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.f8455K.m38331b();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f8455K.m38339a(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f8455K.m38336a(i, i2, iArr, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f8455K.m38342a(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f8455K.m38343a(f, f2);
    }

    /* renamed from: a */
    private boolean m35733a(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    /* renamed from: b */
    private void m35728b(float f) {
        this.f8487p.m35800a(true);
        float min = Math.min(1.0f, Math.abs(f / this.f8452H));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f8452H;
        int i = this.f8486o;
        if (i <= 0) {
            i = this.f8489r ? this.f8485n - this.f8484m : this.f8485n;
        }
        float f2 = i;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * f8445v) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * f8445v;
        int i2 = this.f8484m + ((int) ((f2 * min) + (f2 * pow * f8445v)));
        if (this.f8481j.getVisibility() != 0) {
            this.f8481j.setVisibility(0);
        }
        if (!this.f8480i) {
            this.f8481j.setScaleX(1.0f);
            this.f8481j.setScaleY(1.0f);
        }
        if (this.f8480i) {
            setAnimationProgress(Math.min(1.0f, f / this.f8452H));
        }
        if (f < this.f8452H) {
            if (this.f8487p.getAlpha() > 76 && !m35733a(this.f8469ac)) {
                m35720e();
            }
        } else if (this.f8487p.getAlpha() < 255 && !m35733a(this.f8470ad)) {
            m35719f();
        }
        this.f8487p.m35796b(0.0f, Math.min((float) f8448y, max * f8448y));
        this.f8487p.m35792c(Math.min(1.0f, max));
        this.f8487p.m35790d((((max * 0.4f) - 0.25f) + (pow * f8445v)) * 0.5f);
        setTargetOffsetTopAndBottom(i2 - this.f8479h);
    }

    /* renamed from: c */
    private void m35724c(float f) {
        if (f > this.f8452H) {
            m35730a(true, true);
            return;
        }
        this.f8478g = false;
        this.f8487p.m35796b(0.0f, 0.0f);
        Animation.AnimationListener animationListener = null;
        if (!this.f8480i) {
            animationListener = new Animation.AnimationListener() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (!SwipeRefreshLayout.this.f8480i) {
                        SwipeRefreshLayout.this.m35734a((Animation.AnimationListener) null);
                    }
                }
            };
        }
        m35727b(this.f8479h, animationListener);
        this.f8487p.m35800a(false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f8464T && actionMasked == 0) {
            this.f8464T = false;
        }
        if (!isEnabled() || this.f8464T || m35725c() || this.f8478g || this.f8458N) {
            return false;
        }
        switch (actionMasked) {
            case 0:
                this.f8463S = motionEvent.getPointerId(0);
                this.f8462R = false;
                return true;
            case 1:
                int findPointerIndex = motionEvent.findPointerIndex(this.f8463S);
                if (findPointerIndex < 0) {
                    Log.e(f8442s, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f8462R) {
                    this.f8462R = false;
                    m35724c((motionEvent.getY(findPointerIndex) - this.f8460P) * 0.5f);
                }
                this.f8463S = -1;
                return false;
            case 2:
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f8463S);
                if (findPointerIndex2 < 0) {
                    Log.e(f8442s, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y = motionEvent.getY(findPointerIndex2);
                m35721d(y);
                if (!this.f8462R) {
                    return true;
                }
                float f = (y - this.f8460P) * 0.5f;
                if (f <= 0.0f) {
                    return false;
                }
                m35728b(f);
                return true;
            case 3:
                return false;
            case 4:
            default:
                return true;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f8442s, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f8463S = motionEvent.getPointerId(actionIndex);
                return true;
            case 6:
                m35735a(motionEvent);
                return true;
        }
    }

    /* renamed from: d */
    private void m35721d(float f) {
        float f2 = this.f8461Q;
        int i = this.f8451G;
        if (f - f2 > i && !this.f8462R) {
            this.f8460P = f2 + i;
            this.f8462R = true;
            this.f8487p.setAlpha(76);
        }
    }

    /* renamed from: a */
    private void m35736a(int i, Animation.AnimationListener animationListener) {
        this.f8482k = i;
        this.f8475ai.reset();
        this.f8475ai.setDuration(200L);
        this.f8475ai.setInterpolator(this.f8465U);
        if (animationListener != null) {
            this.f8481j.m35713a(animationListener);
        }
        this.f8481j.clearAnimation();
        this.f8481j.startAnimation(this.f8475ai);
    }

    /* renamed from: b */
    private void m35727b(int i, Animation.AnimationListener animationListener) {
        if (this.f8480i) {
            m35723c(i, animationListener);
            return;
        }
        this.f8482k = i;
        this.f8476aj.reset();
        this.f8476aj.setDuration(200L);
        this.f8476aj.setInterpolator(this.f8465U);
        if (animationListener != null) {
            this.f8481j.m35713a(animationListener);
        }
        this.f8481j.clearAnimation();
        this.f8481j.startAnimation(this.f8476aj);
    }

    /* renamed from: a */
    void m35738a(float f) {
        int i = this.f8482k;
        setTargetOffsetTopAndBottom((i + ((int) ((this.f8484m - i) * f))) - this.f8481j.getTop());
    }

    /* renamed from: c */
    private void m35723c(int i, Animation.AnimationListener animationListener) {
        this.f8482k = i;
        this.f8483l = this.f8481j.getScaleX();
        this.f8471ae = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.8
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(SwipeRefreshLayout.this.f8483l + ((-SwipeRefreshLayout.this.f8483l) * f));
                SwipeRefreshLayout.this.m35738a(f);
            }
        };
        this.f8471ae.setDuration(150L);
        if (animationListener != null) {
            this.f8481j.m35713a(animationListener);
        }
        this.f8481j.clearAnimation();
        this.f8481j.startAnimation(this.f8471ae);
    }

    void setTargetOffsetTopAndBottom(int i) {
        this.f8481j.bringToFront();
        ViewCompat.m38957n((View) this.f8481j, i);
        this.f8479h = this.f8481j.getTop();
    }

    /* renamed from: a */
    private void m35735a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f8463S) {
            this.f8463S = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }
}
