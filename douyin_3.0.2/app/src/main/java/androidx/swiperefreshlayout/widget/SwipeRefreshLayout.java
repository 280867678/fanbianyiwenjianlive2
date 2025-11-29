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
    private static final int f7045A = 300;

    /* renamed from: B */
    private static final int f7046B = 200;

    /* renamed from: C */
    private static final int f7047C = 200;

    /* renamed from: D */
    private static final int f7048D = -328966;

    /* renamed from: E */
    private static final int f7049E = 64;

    /* renamed from: V */
    private static final int[] f7050V = {16842766};

    /* renamed from: a */
    public static final int f7051a = 0;

    /* renamed from: b */
    public static final int f7052b = 1;

    /* renamed from: c */
    public static final int f7053c = -1;
    @VisibleForTesting

    /* renamed from: d */
    static final int f7054d = 40;
    @VisibleForTesting

    /* renamed from: e */
    static final int f7055e = 56;

    /* renamed from: s */
    private static final String f7056s = "SwipeRefreshLayout";

    /* renamed from: t */
    private static final int f7057t = 255;

    /* renamed from: u */
    private static final int f7058u = 76;

    /* renamed from: v */
    private static final float f7059v = 2.0f;

    /* renamed from: w */
    private static final int f7060w = -1;

    /* renamed from: x */
    private static final float f7061x = 0.5f;

    /* renamed from: y */
    private static final float f7062y = 0.8f;

    /* renamed from: z */
    private static final int f7063z = 150;

    /* renamed from: F */
    private View f7064F;

    /* renamed from: G */
    private int f7065G;

    /* renamed from: H */
    private float f7066H;

    /* renamed from: I */
    private float f7067I;

    /* renamed from: J */
    private final NestedScrollingParentHelper f7068J;

    /* renamed from: K */
    private final NestedScrollingChildHelper f7069K;

    /* renamed from: L */
    private final int[] f7070L;

    /* renamed from: M */
    private final int[] f7071M;

    /* renamed from: N */
    private boolean f7072N;

    /* renamed from: O */
    private int f7073O;

    /* renamed from: P */
    private float f7074P;

    /* renamed from: Q */
    private float f7075Q;

    /* renamed from: R */
    private boolean f7076R;

    /* renamed from: S */
    private int f7077S;

    /* renamed from: T */
    private boolean f7078T;

    /* renamed from: U */
    private final DecelerateInterpolator f7079U;

    /* renamed from: W */
    private int f7080W;

    /* renamed from: aa */
    private Animation f7081aa;

    /* renamed from: ab */
    private Animation f7082ab;

    /* renamed from: ac */
    private Animation f7083ac;

    /* renamed from: ad */
    private Animation f7084ad;

    /* renamed from: ae */
    private Animation f7085ae;

    /* renamed from: af */
    private int f7086af;

    /* renamed from: ag */
    private AbstractC0958a f7087ag;

    /* renamed from: ah */
    private Animation.AnimationListener f7088ah;

    /* renamed from: ai */
    private final Animation f7089ai;

    /* renamed from: aj */
    private final Animation f7090aj;

    /* renamed from: f */
    AbstractC0959b f7091f;

    /* renamed from: g */
    boolean f7092g;

    /* renamed from: h */
    int f7093h;

    /* renamed from: i */
    boolean f7094i;

    /* renamed from: j */
    CircleImageView f7095j;

    /* renamed from: k */
    protected int f7096k;

    /* renamed from: l */
    float f7097l;

    /* renamed from: m */
    protected int f7098m;

    /* renamed from: n */
    int f7099n;

    /* renamed from: o */
    int f7100o;

    /* renamed from: p */
    CircularProgressDrawable f7101p;

    /* renamed from: q */
    boolean f7102q;

    /* renamed from: r */
    boolean f7103r;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0958a {
        /* renamed from: a */
        boolean m31731a(@NonNull SwipeRefreshLayout swipeRefreshLayout, @Nullable View view);
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC0959b {
        /* renamed from: a */
        void m31730a();
    }

    /* renamed from: a */
    void m31753a() {
        this.f7095j.clearAnimation();
        this.f7101p.stop();
        this.f7095j.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f7094i) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f7098m - this.f7093h);
        }
        this.f7093h = this.f7095j.getTop();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            m31753a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m31753a();
    }

    private void setColorViewAlpha(int i) {
        this.f7095j.getBackground().setAlpha(i);
        this.f7101p.setAlpha(i);
    }

    /* renamed from: a */
    public void m31745a(boolean z, int i, int i2) {
        this.f7094i = z;
        this.f7098m = i;
        this.f7099n = i2;
        this.f7103r = true;
        m31753a();
        this.f7092g = false;
    }

    public int getProgressViewStartOffset() {
        return this.f7098m;
    }

    public int getProgressViewEndOffset() {
        return this.f7099n;
    }

    /* renamed from: a */
    public void m31746a(boolean z, int i) {
        this.f7099n = i;
        this.f7094i = z;
        this.f7095j.invalidate();
    }

    public void setSlingshotDistance(@AbstractC0059Px int i) {
        this.f7100o = i;
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.f7086af = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f7086af = (int) (displayMetrics.density * 40.0f);
            }
            this.f7095j.setImageDrawable(null);
            this.f7101p.m31816a(i);
            this.f7095j.setImageDrawable(this.f7101p);
        }
    }

    public SwipeRefreshLayout(@NonNull Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7092g = false;
        this.f7066H = -1.0f;
        this.f7070L = new int[2];
        this.f7071M = new int[2];
        this.f7077S = -1;
        this.f7080W = -1;
        this.f7088ah = new Animation.AnimationListener() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (SwipeRefreshLayout.this.f7092g) {
                    SwipeRefreshLayout.this.f7101p.setAlpha(255);
                    SwipeRefreshLayout.this.f7101p.start();
                    if (SwipeRefreshLayout.this.f7102q && SwipeRefreshLayout.this.f7091f != null) {
                        SwipeRefreshLayout.this.f7091f.m31730a();
                    }
                    SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                    swipeRefreshLayout.f7093h = swipeRefreshLayout.f7095j.getTop();
                    return;
                }
                SwipeRefreshLayout.this.m31753a();
            }
        };
        this.f7089ai = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.6
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                int i;
                if (!SwipeRefreshLayout.this.f7103r) {
                    i = SwipeRefreshLayout.this.f7099n - Math.abs(SwipeRefreshLayout.this.f7098m);
                } else {
                    i = SwipeRefreshLayout.this.f7099n;
                }
                SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((SwipeRefreshLayout.this.f7096k + ((int) ((i - SwipeRefreshLayout.this.f7096k) * f))) - SwipeRefreshLayout.this.f7095j.getTop());
                SwipeRefreshLayout.this.f7101p.m31806c(1.0f - f);
            }
        };
        this.f7090aj = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.7
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.m31752a(f);
            }
        };
        this.f7065G = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f7073O = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f7079U = new DecelerateInterpolator(f7059v);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f7086af = (int) (displayMetrics.density * 40.0f);
        m31736d();
        setChildrenDrawingOrderEnabled(true);
        this.f7099n = (int) (displayMetrics.density * 64.0f);
        this.f7066H = this.f7099n;
        this.f7068J = new NestedScrollingParentHelper(this);
        this.f7069K = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        int i = -this.f7086af;
        this.f7093h = i;
        this.f7098m = i;
        m31752a(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7050V);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f7080W;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    /* renamed from: d */
    private void m31736d() {
        this.f7095j = new CircleImageView(getContext(), f7048D);
        this.f7101p = new CircularProgressDrawable(getContext());
        this.f7101p.m31816a(1);
        this.f7095j.setImageDrawable(this.f7101p);
        this.f7095j.setVisibility(8);
        addView(this.f7095j);
    }

    public void setOnRefreshListener(@Nullable AbstractC0959b bVar) {
        this.f7091f = bVar;
    }

    public void setRefreshing(boolean z) {
        int i;
        if (!z || this.f7092g == z) {
            m31744a(z, false);
            return;
        }
        this.f7092g = z;
        if (!this.f7103r) {
            i = this.f7099n + this.f7098m;
        } else {
            i = this.f7099n;
        }
        setTargetOffsetTopAndBottom(i - this.f7093h);
        this.f7102q = false;
        m31740b(this.f7088ah);
    }

    /* renamed from: b */
    private void m31740b(Animation.AnimationListener animationListener) {
        this.f7095j.setVisibility(0);
        this.f7101p.setAlpha(255);
        this.f7081aa = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(f);
            }
        };
        this.f7081aa.setDuration(this.f7073O);
        if (animationListener != null) {
            this.f7095j.m31727a(animationListener);
        }
        this.f7095j.clearAnimation();
        this.f7095j.startAnimation(this.f7081aa);
    }

    void setAnimationProgress(float f) {
        this.f7095j.setScaleX(f);
        this.f7095j.setScaleY(f);
    }

    /* renamed from: a */
    private void m31744a(boolean z, boolean z2) {
        if (this.f7092g != z) {
            this.f7102q = z2;
            m31732g();
            this.f7092g = z;
            if (this.f7092g) {
                m31750a(this.f7093h, this.f7088ah);
            } else {
                m31748a(this.f7088ah);
            }
        }
    }

    /* renamed from: a */
    void m31748a(Animation.AnimationListener animationListener) {
        this.f7082ab = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
            }
        };
        this.f7082ab.setDuration(150L);
        this.f7095j.m31727a(animationListener);
        this.f7095j.clearAnimation();
        this.f7095j.startAnimation(this.f7082ab);
    }

    /* renamed from: e */
    private void m31734e() {
        this.f7083ac = m31751a(this.f7101p.getAlpha(), 76);
    }

    /* renamed from: f */
    private void m31733f() {
        this.f7084ad = m31751a(this.f7101p.getAlpha(), 255);
    }

    /* renamed from: a */
    private Animation m31751a(final int i, final int i2) {
        Animation animation = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                CircularProgressDrawable circularProgressDrawable = SwipeRefreshLayout.this.f7101p;
                int i3 = i;
                circularProgressDrawable.setAlpha((int) (i3 + ((i2 - i3) * f)));
            }
        };
        animation.setDuration(300L);
        this.f7095j.m31727a((Animation.AnimationListener) null);
        this.f7095j.clearAnimation();
        this.f7095j.startAnimation(animation);
        return animation;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i) {
        setProgressBackgroundColorSchemeColor(ContextCompat.m35928c(getContext(), i));
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i) {
        this.f7095j.setBackgroundColor(i);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = ContextCompat.m35928c(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        m31732g();
        this.f7101p.m31813a(iArr);
    }

    /* renamed from: b */
    public boolean m31743b() {
        return this.f7092g;
    }

    /* renamed from: g */
    private void m31732g() {
        if (this.f7064F == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f7095j)) {
                    this.f7064F = childAt;
                    return;
                }
            }
        }
    }

    public void setDistanceToTriggerSync(int i) {
        this.f7066H = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f7064F == null) {
                m31732g();
            }
            View view = this.f7064F;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.f7095j.getMeasuredWidth();
                int measuredHeight2 = this.f7095j.getMeasuredHeight();
                int i5 = measuredWidth / 2;
                int i6 = measuredWidth2 / 2;
                int i7 = this.f7093h;
                this.f7095j.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f7064F == null) {
            m31732g();
        }
        View view = this.f7064F;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.f7095j.measure(View.MeasureSpec.makeMeasureSpec(this.f7086af, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f7086af, 1073741824));
            this.f7080W = -1;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if (getChildAt(i3) == this.f7095j) {
                    this.f7080W = i3;
                    return;
                }
            }
        }
    }

    public int getProgressCircleDiameter() {
        return this.f7086af;
    }

    /* renamed from: c */
    public boolean m31739c() {
        AbstractC0958a aVar = this.f7087ag;
        if (aVar != null) {
            return aVar.m31731a(this, this.f7064F);
        }
        View view = this.f7064F;
        if (view instanceof ListView) {
            return ListViewCompat.m34465b((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    public void setOnChildScrollUpCallback(@Nullable AbstractC0958a aVar) {
        this.f7087ag = aVar;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m31732g();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f7078T && actionMasked == 0) {
            this.f7078T = false;
        }
        if (!isEnabled() || this.f7078T || m31739c() || this.f7092g || this.f7072N) {
            return false;
        }
        if (actionMasked != 6) {
            switch (actionMasked) {
                case 0:
                    setTargetOffsetTopAndBottom(this.f7098m - this.f7095j.getTop());
                    this.f7077S = motionEvent.getPointerId(0);
                    this.f7076R = false;
                    int findPointerIndex = motionEvent.findPointerIndex(this.f7077S);
                    if (findPointerIndex >= 0) {
                        this.f7075Q = motionEvent.getY(findPointerIndex);
                        break;
                    } else {
                        return false;
                    }
                case 1:
                case 3:
                    this.f7076R = false;
                    this.f7077S = -1;
                    break;
                case 2:
                    int i = this.f7077S;
                    if (i != -1) {
                        int findPointerIndex2 = motionEvent.findPointerIndex(i);
                        if (findPointerIndex2 >= 0) {
                            m31735d(motionEvent.getY(findPointerIndex2));
                            break;
                        } else {
                            return false;
                        }
                    } else {
                        Log.e(f7056s, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
            }
        } else {
            m31749a(motionEvent);
        }
        return this.f7076R;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.f7064F instanceof AbsListView)) {
            View view = this.f7064F;
            if (view == null || ViewCompat.m35278aa(view)) {
                super.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return isEnabled() && !this.f7078T && !this.f7092g && (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f7068J.m34616a(view, view2, i);
        startNestedScroll(i & 2);
        this.f7067I = 0.0f;
        this.f7072N = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.f7067I;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.f7067I = 0.0f;
                } else {
                    this.f7067I = f - f2;
                    iArr[1] = i2;
                }
                m31742b(this.f7067I);
            }
        }
        if (this.f7103r && i2 > 0 && this.f7067I == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.f7095j.setVisibility(8);
        }
        int[] iArr2 = this.f7070L;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f7068J.m34619a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        this.f7068J.m34618a(view);
        this.f7072N = false;
        float f = this.f7067I;
        if (f > 0.0f) {
            m31738c(f);
            this.f7067I = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        dispatchNestedScroll(i, i2, i3, i4, this.f7071M);
        if (i4 + this.f7071M[1] < 0 && !m31739c()) {
            this.f7067I += Math.abs(i5);
            m31742b(this.f7067I);
        }
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        this.f7069K.m34628a(z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return this.f7069K.m34640a();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean startNestedScroll(int i) {
        return this.f7069K.m34626b(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        this.f7069K.m34624c();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean hasNestedScrollingParent() {
        return this.f7069K.m34627b();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f7069K.m34635a(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f7069K.m34632a(i, i2, iArr, iArr2);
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
        return this.f7069K.m34638a(f, f2, z);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f7069K.m34639a(f, f2);
    }

    /* renamed from: a */
    private boolean m31747a(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    /* renamed from: b */
    private void m31742b(float f) {
        this.f7101p.m31814a(true);
        float min = Math.min(1.0f, Math.abs(f / this.f7066H));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f7066H;
        int i = this.f7100o;
        if (i <= 0) {
            i = this.f7103r ? this.f7099n - this.f7098m : this.f7099n;
        }
        float f2 = i;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * f7059v) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * f7059v;
        int i2 = this.f7098m + ((int) ((f2 * min) + (f2 * pow * f7059v)));
        if (this.f7095j.getVisibility() != 0) {
            this.f7095j.setVisibility(0);
        }
        if (!this.f7094i) {
            this.f7095j.setScaleX(1.0f);
            this.f7095j.setScaleY(1.0f);
        }
        if (this.f7094i) {
            setAnimationProgress(Math.min(1.0f, f / this.f7066H));
        }
        if (f < this.f7066H) {
            if (this.f7101p.getAlpha() > 76 && !m31747a(this.f7083ac)) {
                m31734e();
            }
        } else if (this.f7101p.getAlpha() < 255 && !m31747a(this.f7084ad)) {
            m31733f();
        }
        this.f7101p.m31810b(0.0f, Math.min((float) f7062y, max * f7062y));
        this.f7101p.m31806c(Math.min(1.0f, max));
        this.f7101p.m31804d((((max * 0.4f) - 0.25f) + (pow * f7059v)) * 0.5f);
        setTargetOffsetTopAndBottom(i2 - this.f7093h);
    }

    /* renamed from: c */
    private void m31738c(float f) {
        if (f > this.f7066H) {
            m31744a(true, true);
            return;
        }
        this.f7092g = false;
        this.f7101p.m31810b(0.0f, 0.0f);
        Animation.AnimationListener animationListener = null;
        if (!this.f7094i) {
            animationListener = new Animation.AnimationListener() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (!SwipeRefreshLayout.this.f7094i) {
                        SwipeRefreshLayout.this.m31748a((Animation.AnimationListener) null);
                    }
                }
            };
        }
        m31741b(this.f7093h, animationListener);
        this.f7101p.m31814a(false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f7078T && actionMasked == 0) {
            this.f7078T = false;
        }
        if (!isEnabled() || this.f7078T || m31739c() || this.f7092g || this.f7072N) {
            return false;
        }
        switch (actionMasked) {
            case 0:
                this.f7077S = motionEvent.getPointerId(0);
                this.f7076R = false;
                return true;
            case 1:
                int findPointerIndex = motionEvent.findPointerIndex(this.f7077S);
                if (findPointerIndex < 0) {
                    Log.e(f7056s, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f7076R) {
                    this.f7076R = false;
                    m31738c((motionEvent.getY(findPointerIndex) - this.f7074P) * 0.5f);
                }
                this.f7077S = -1;
                return false;
            case 2:
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f7077S);
                if (findPointerIndex2 < 0) {
                    Log.e(f7056s, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y = motionEvent.getY(findPointerIndex2);
                m31735d(y);
                if (!this.f7076R) {
                    return true;
                }
                float f = (y - this.f7074P) * 0.5f;
                if (f <= 0.0f) {
                    return false;
                }
                m31742b(f);
                return true;
            case 3:
                return false;
            case 4:
            default:
                return true;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f7056s, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f7077S = motionEvent.getPointerId(actionIndex);
                return true;
            case 6:
                m31749a(motionEvent);
                return true;
        }
    }

    /* renamed from: d */
    private void m31735d(float f) {
        float f2 = this.f7075Q;
        int i = this.f7065G;
        if (f - f2 > i && !this.f7076R) {
            this.f7074P = f2 + i;
            this.f7076R = true;
            this.f7101p.setAlpha(76);
        }
    }

    /* renamed from: a */
    private void m31750a(int i, Animation.AnimationListener animationListener) {
        this.f7096k = i;
        this.f7089ai.reset();
        this.f7089ai.setDuration(200L);
        this.f7089ai.setInterpolator(this.f7079U);
        if (animationListener != null) {
            this.f7095j.m31727a(animationListener);
        }
        this.f7095j.clearAnimation();
        this.f7095j.startAnimation(this.f7089ai);
    }

    /* renamed from: b */
    private void m31741b(int i, Animation.AnimationListener animationListener) {
        if (this.f7094i) {
            m31737c(i, animationListener);
            return;
        }
        this.f7096k = i;
        this.f7090aj.reset();
        this.f7090aj.setDuration(200L);
        this.f7090aj.setInterpolator(this.f7079U);
        if (animationListener != null) {
            this.f7095j.m31727a(animationListener);
        }
        this.f7095j.clearAnimation();
        this.f7095j.startAnimation(this.f7090aj);
    }

    /* renamed from: a */
    void m31752a(float f) {
        int i = this.f7096k;
        setTargetOffsetTopAndBottom((i + ((int) ((this.f7098m - i) * f))) - this.f7095j.getTop());
    }

    /* renamed from: c */
    private void m31737c(int i, Animation.AnimationListener animationListener) {
        this.f7096k = i;
        this.f7097l = this.f7095j.getScaleX();
        this.f7085ae = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.8
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(SwipeRefreshLayout.this.f7097l + ((-SwipeRefreshLayout.this.f7097l) * f));
                SwipeRefreshLayout.this.m31752a(f);
            }
        };
        this.f7085ae.setDuration(150L);
        if (animationListener != null) {
            this.f7095j.m31727a(animationListener);
        }
        this.f7095j.clearAnimation();
        this.f7095j.startAnimation(this.f7085ae);
    }

    void setTargetOffsetTopAndBottom(int i) {
        this.f7095j.bringToFront();
        ViewCompat.m35195n((View) this.f7095j, i);
        this.f7093h = this.f7095j.getTop();
    }

    /* renamed from: a */
    private void m31749a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f7077S) {
            this.f7077S = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }
}
