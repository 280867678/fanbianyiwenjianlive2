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
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.core.view.s;
import androidx.core.view.t;
import androidx.core.view.w;
import androidx.core.view.x;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements w, s {
    public static final int c1 = 0;
    public static final int d1 = 1;
    public static final int e1 = -1;
    @VisibleForTesting
    static final int f1 = 40;
    @VisibleForTesting
    static final int g1 = 56;
    private static final int i1 = 255;
    private static final int j1 = 76;
    private static final float k1 = 2.0f;
    private static final int l1 = -1;
    private static final float m1 = 0.5f;
    private static final float n1 = 0.8f;
    private static final int o1 = 150;
    private static final int p1 = 300;
    private static final int q1 = 200;
    private static final int r1 = 200;
    private static final int s1 = -328966;
    private static final int t1 = 64;
    int A0;
    private float B0;
    private float C0;
    private boolean D0;
    private int E0;
    boolean F0;
    private boolean G0;
    private final DecelerateInterpolator H0;
    androidx.swiperefreshlayout.widget.a I0;
    private int J0;
    protected int K0;
    float L0;
    protected int M0;
    int N0;
    int O0;
    CircularProgressDrawable P0;
    private Animation Q0;
    private Animation R0;
    private Animation S0;
    private Animation T0;
    private Animation U0;
    boolean V0;
    private int W0;
    boolean X0;
    private i Y0;
    private Animation.AnimationListener Z0;
    private final Animation a1;
    private final Animation b1;
    private View o0;
    j p0;
    boolean q0;
    private int r0;
    private float s0;
    private float t0;
    private final x u0;
    private final t v0;
    private final int[] w0;
    private final int[] x0;
    private boolean y0;
    private int z0;
    private static final String h1 = SwipeRefreshLayout.class.getSimpleName();
    private static final int[] u1 = {16842766};

    /* loaded from: classes.dex */
    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.q0) {
                swipeRefreshLayout.P0.setAlpha(255);
                SwipeRefreshLayout.this.P0.start();
                SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                if (swipeRefreshLayout2.V0 && (jVar = swipeRefreshLayout2.p0) != null) {
                    jVar.a();
                }
                SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
                swipeRefreshLayout3.A0 = swipeRefreshLayout3.I0.getTop();
                return;
            }
            swipeRefreshLayout.c();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends Animation {
        final /* synthetic */ int o0;
        final /* synthetic */ int p0;

        d(int i, int i2) {
            this.o0 = i;
            this.p0 = i2;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            CircularProgressDrawable circularProgressDrawable = SwipeRefreshLayout.this.P0;
            int i = this.o0;
            circularProgressDrawable.setAlpha((int) (i + ((this.p0 - i) * f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.F0) {
                swipeRefreshLayout.a((Animation.AnimationListener) null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: classes.dex */
    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            int i;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.X0) {
                i = swipeRefreshLayout.N0 - Math.abs(swipeRefreshLayout.M0);
            } else {
                i = swipeRefreshLayout.N0;
            }
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i2 = swipeRefreshLayout2.K0;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i2 + ((int) ((i - i2) * f))) - swipeRefreshLayout2.I0.getTop());
            SwipeRefreshLayout.this.P0.a(1.0f - f);
        }
    }

    /* loaded from: classes.dex */
    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.a(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f2 = swipeRefreshLayout.L0;
            swipeRefreshLayout.setAnimationProgress(f2 + ((-f2) * f));
            SwipeRefreshLayout.this.a(f);
        }
    }

    /* loaded from: classes.dex */
    public interface i {
        boolean a(@NonNull SwipeRefreshLayout swipeRefreshLayout, @Nullable View view);
    }

    /* loaded from: classes.dex */
    public interface j {
        void a();
    }

    public SwipeRefreshLayout(@NonNull Context context) {
        this(context, null);
    }

    private void b(Animation.AnimationListener animationListener) {
        this.I0.setVisibility(0);
        this.P0.setAlpha(255);
        this.Q0 = new b();
        this.Q0.setDuration(this.z0);
        if (animationListener != null) {
            this.I0.a(animationListener);
        }
        this.I0.clearAnimation();
        this.I0.startAnimation(this.Q0);
    }

    private void d() {
        this.I0 = new androidx.swiperefreshlayout.widget.a(getContext(), s1);
        this.P0 = new CircularProgressDrawable(getContext());
        this.P0.b(1);
        this.I0.setImageDrawable(this.P0);
        this.I0.setVisibility(8);
        addView(this.I0);
    }

    private void e() {
        if (this.o0 == null) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (!childAt.equals(this.I0)) {
                    this.o0 = childAt;
                    return;
                }
            }
        }
    }

    private void f() {
        this.T0 = a(this.P0.getAlpha(), 255);
    }

    private void g() {
        this.S0 = a(this.P0.getAlpha(), 76);
    }

    private void setColorViewAlpha(int i2) {
        this.I0.getBackground().setAlpha(i2);
        this.P0.setAlpha(i2);
    }

    public void a(boolean z, int i2, int i3) {
        this.F0 = z;
        this.M0 = i2;
        this.N0 = i3;
        this.X0 = true;
        c();
        this.q0 = false;
    }

    void c() {
        this.I0.clearAnimation();
        this.P0.stop();
        this.I0.setVisibility(8);
        setColorViewAlpha(255);
        if (this.F0) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.M0 - this.A0);
        }
        this.A0 = this.I0.getTop();
    }

    @Override // android.view.View, androidx.core.view.s
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return this.v0.a(f2, f3, z);
    }

    @Override // android.view.View, androidx.core.view.s
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return this.v0.a(f2, f3);
    }

    @Override // android.view.View, androidx.core.view.s
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.v0.a(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View, androidx.core.view.s
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.v0.a(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        int i4 = this.J0;
        return i4 < 0 ? i3 : i3 == i2 + (-1) ? i4 : i3 >= i4 ? i3 + 1 : i3;
    }

    @Override // android.view.ViewGroup, androidx.core.view.w
    public int getNestedScrollAxes() {
        return this.u0.a();
    }

    public int getProgressCircleDiameter() {
        return this.W0;
    }

    public int getProgressViewEndOffset() {
        return this.N0;
    }

    public int getProgressViewStartOffset() {
        return this.M0;
    }

    @Override // android.view.View, androidx.core.view.s
    public boolean hasNestedScrollingParent() {
        return this.v0.a();
    }

    @Override // android.view.View, androidx.core.view.s
    public boolean isNestedScrollingEnabled() {
        return this.v0.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e();
        int actionMasked = motionEvent.getActionMasked();
        if (this.G0 && actionMasked == 0) {
            this.G0 = false;
        }
        if (!isEnabled() || this.G0 || a() || this.q0 || this.y0) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i2 = this.E0;
                    if (i2 == -1) {
                        Log.e(h1, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i2);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    d(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        a(motionEvent);
                    }
                }
            }
            this.D0 = false;
            this.E0 = -1;
        } else {
            setTargetOffsetTopAndBottom(this.M0 - this.I0.getTop());
            this.E0 = motionEvent.getPointerId(0);
            this.D0 = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(this.E0);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.C0 = motionEvent.getY(findPointerIndex2);
        }
        return this.D0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.o0 == null) {
                e();
            }
            View view = this.o0;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                int measuredWidth2 = this.I0.getMeasuredWidth();
                int measuredHeight2 = this.I0.getMeasuredHeight();
                int i6 = measuredWidth / 2;
                int i7 = measuredWidth2 / 2;
                int i8 = this.A0;
                this.I0.layout(i6 - i7, i8, i6 + i7, measuredHeight2 + i8);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.o0 == null) {
            e();
        }
        View view = this.o0;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.I0.measure(View.MeasureSpec.makeMeasureSpec(this.W0, 1073741824), View.MeasureSpec.makeMeasureSpec(this.W0, 1073741824));
            this.J0 = -1;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                if (getChildAt(i4) == this.I0) {
                    this.J0 = i4;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        if (i3 > 0) {
            float f2 = this.t0;
            if (f2 > 0.0f) {
                float f3 = i3;
                if (f3 > f2) {
                    iArr[1] = i3 - ((int) f2);
                    this.t0 = 0.0f;
                } else {
                    this.t0 = f2 - f3;
                    iArr[1] = i3;
                }
                c(this.t0);
            }
        }
        if (this.X0 && i3 > 0 && this.t0 == 0.0f && Math.abs(i3 - iArr[1]) > 0) {
            this.I0.setVisibility(8);
        }
        int[] iArr2 = this.w0;
        if (dispatchNestedPreScroll(i2 - iArr[0], i3 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        int i6;
        dispatchNestedScroll(i2, i3, i4, i5, this.x0);
        if (i5 + this.x0[1] < 0 && !a()) {
            this.t0 += Math.abs(i6);
            c(this.t0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.u0.a(view, view2, i2);
        startNestedScroll(i2 & 2);
        this.t0 = 0.0f;
        this.y0 = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return isEnabled() && !this.G0 && !this.q0 && (i2 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onStopNestedScroll(View view) {
        this.u0.a(view);
        this.y0 = false;
        float f2 = this.t0;
        if (f2 > 0.0f) {
            b(f2);
            this.t0 = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.G0 && actionMasked == 0) {
            this.G0 = false;
        }
        if (!isEnabled() || this.G0 || a() || this.q0 || this.y0) {
            return false;
        }
        if (actionMasked == 0) {
            this.E0 = motionEvent.getPointerId(0);
            this.D0 = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.E0);
            if (findPointerIndex < 0) {
                Log.e(h1, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.D0) {
                this.D0 = false;
                b((motionEvent.getY(findPointerIndex) - this.B0) * 0.5f);
            }
            this.E0 = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.E0);
            if (findPointerIndex2 < 0) {
                Log.e(h1, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y = motionEvent.getY(findPointerIndex2);
            d(y);
            if (this.D0) {
                float f2 = (y - this.B0) * 0.5f;
                if (f2 <= 0.0f) {
                    return false;
                }
                c(f2);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(h1, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.E0 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                a(motionEvent);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.o0 instanceof AbsListView)) {
            View view = this.o0;
            if (view == null || ViewCompat.s0(view)) {
                super.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    void setAnimationProgress(float f2) {
        this.I0.setScaleX(f2);
        this.I0.setScaleY(f2);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        e();
        this.P0.a(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = androidx.core.content.c.a(context, iArr[i2]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i2) {
        this.s0 = i2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            c();
        }
    }

    @Override // android.view.View, androidx.core.view.s
    public void setNestedScrollingEnabled(boolean z) {
        this.v0.a(z);
    }

    public void setOnChildScrollUpCallback(@Nullable i iVar) {
        this.Y0 = iVar;
    }

    public void setOnRefreshListener(@Nullable j jVar) {
        this.p0 = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i2) {
        setProgressBackgroundColorSchemeResource(i2);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i2) {
        this.I0.setBackgroundColor(i2);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i2) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.c.a(getContext(), i2));
    }

    public void setRefreshing(boolean z) {
        int i2;
        if (!z || this.q0 == z) {
            a(z, false);
            return;
        }
        this.q0 = z;
        if (!this.X0) {
            i2 = this.N0 + this.M0;
        } else {
            i2 = this.N0;
        }
        setTargetOffsetTopAndBottom(i2 - this.A0);
        this.V0 = false;
        b(this.Z0);
    }

    public void setSize(int i2) {
        if (i2 == 0 || i2 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i2 == 0) {
                this.W0 = (int) (displayMetrics.density * 56.0f);
            } else {
                this.W0 = (int) (displayMetrics.density * 40.0f);
            }
            this.I0.setImageDrawable(null);
            this.P0.b(i2);
            this.I0.setImageDrawable(this.P0);
        }
    }

    public void setSlingshotDistance(@Px int i2) {
        this.O0 = i2;
    }

    void setTargetOffsetTopAndBottom(int i2) {
        this.I0.bringToFront();
        ViewCompat.h((View) this.I0, i2);
        this.A0 = this.I0.getTop();
    }

    @Override // android.view.View, androidx.core.view.s
    public boolean startNestedScroll(int i2) {
        return this.v0.b(i2);
    }

    @Override // android.view.View, androidx.core.view.s
    public void stopNestedScroll() {
        this.v0.d();
    }

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q0 = false;
        this.s0 = -1.0f;
        this.w0 = new int[2];
        this.x0 = new int[2];
        this.E0 = -1;
        this.J0 = -1;
        this.Z0 = new a();
        this.a1 = new f();
        this.b1 = new g();
        this.r0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.z0 = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.H0 = new DecelerateInterpolator(k1);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.W0 = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        this.N0 = (int) (displayMetrics.density * 64.0f);
        this.s0 = this.N0;
        this.u0 = new x(this);
        this.v0 = new t(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.W0;
        this.A0 = i2;
        this.M0 = i2;
        a(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u1);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    private void d(float f2) {
        float f3 = this.C0;
        int i2 = this.r0;
        if (f2 - f3 > i2 && !this.D0) {
            this.B0 = f3 + i2;
            this.D0 = true;
            this.P0.setAlpha(76);
        }
    }

    public void a(boolean z, int i2) {
        this.N0 = i2;
        this.F0 = z;
        this.I0.invalidate();
    }

    public boolean b() {
        return this.q0;
    }

    private void b(float f2) {
        if (f2 > this.s0) {
            a(true, true);
            return;
        }
        this.q0 = false;
        this.P0.b(0.0f, 0.0f);
        e eVar = null;
        if (!this.F0) {
            eVar = new e();
        }
        b(this.A0, eVar);
        this.P0.a(false);
    }

    private void c(float f2) {
        this.P0.a(true);
        float min = Math.min(1.0f, Math.abs(f2 / this.s0));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f2) - this.s0;
        int i2 = this.O0;
        if (i2 <= 0) {
            i2 = this.X0 ? this.N0 - this.M0 : this.N0;
        }
        float f3 = i2;
        double max2 = Math.max(0.0f, Math.min(abs, f3 * k1) / f3) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * k1;
        int i3 = this.M0 + ((int) ((f3 * min) + (f3 * pow * k1)));
        if (this.I0.getVisibility() != 0) {
            this.I0.setVisibility(0);
        }
        if (!this.F0) {
            this.I0.setScaleX(1.0f);
            this.I0.setScaleY(1.0f);
        }
        if (this.F0) {
            setAnimationProgress(Math.min(1.0f, f2 / this.s0));
        }
        if (f2 < this.s0) {
            if (this.P0.getAlpha() > 76 && !a(this.S0)) {
                g();
            }
        } else if (this.P0.getAlpha() < 255 && !a(this.T0)) {
            f();
        }
        this.P0.b(0.0f, Math.min((float) n1, max * n1));
        this.P0.a(Math.min(1.0f, max));
        this.P0.c((((max * 0.4f) - 0.25f) + (pow * k1)) * 0.5f);
        setTargetOffsetTopAndBottom(i3 - this.A0);
    }

    private void a(boolean z, boolean z2) {
        if (this.q0 != z) {
            this.V0 = z2;
            e();
            this.q0 = z;
            if (this.q0) {
                a(this.A0, this.Z0);
            } else {
                a(this.Z0);
            }
        }
    }

    private void b(int i2, Animation.AnimationListener animationListener) {
        if (this.F0) {
            c(i2, animationListener);
            return;
        }
        this.K0 = i2;
        this.b1.reset();
        this.b1.setDuration(200L);
        this.b1.setInterpolator(this.H0);
        if (animationListener != null) {
            this.I0.a(animationListener);
        }
        this.I0.clearAnimation();
        this.I0.startAnimation(this.b1);
    }

    void a(Animation.AnimationListener animationListener) {
        this.R0 = new c();
        this.R0.setDuration(150L);
        this.I0.a(animationListener);
        this.I0.clearAnimation();
        this.I0.startAnimation(this.R0);
    }

    private Animation a(int i2, int i3) {
        d dVar = new d(i2, i3);
        dVar.setDuration(300L);
        this.I0.a((Animation.AnimationListener) null);
        this.I0.clearAnimation();
        this.I0.startAnimation(dVar);
        return dVar;
    }

    public boolean a() {
        i iVar = this.Y0;
        if (iVar != null) {
            return iVar.a(this, this.o0);
        }
        View view = this.o0;
        if (view instanceof ListView) {
            return androidx.core.widget.h.a((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    private boolean a(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    private void a(int i2, Animation.AnimationListener animationListener) {
        this.K0 = i2;
        this.a1.reset();
        this.a1.setDuration(200L);
        this.a1.setInterpolator(this.H0);
        if (animationListener != null) {
            this.I0.a(animationListener);
        }
        this.I0.clearAnimation();
        this.I0.startAnimation(this.a1);
    }

    private void c(int i2, Animation.AnimationListener animationListener) {
        this.K0 = i2;
        this.L0 = this.I0.getScaleX();
        this.U0 = new h();
        this.U0.setDuration(150L);
        if (animationListener != null) {
            this.I0.a(animationListener);
        }
        this.I0.clearAnimation();
        this.I0.startAnimation(this.U0);
    }

    void a(float f2) {
        int i2 = this.K0;
        setTargetOffsetTopAndBottom((i2 + ((int) ((this.M0 - i2) * f2))) - this.I0.getTop());
    }

    private void a(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.E0) {
            this.E0 = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }
}
