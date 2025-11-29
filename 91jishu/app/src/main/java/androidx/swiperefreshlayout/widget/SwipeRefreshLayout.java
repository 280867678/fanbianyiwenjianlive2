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
import androidx.core.content.C0464b;
import androidx.core.widget.C0505g;
import p006b.p028g.p038l.AbstractC1138k;
import p006b.p028g.p038l.AbstractC1142o;
import p006b.p028g.p038l.C1139l;
import p006b.p028g.p038l.C1143p;
import p006b.p028g.p038l.C1150w;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements AbstractC1142o, AbstractC1138k {

    /* renamed from: a */
    private static final String f3925a = SwipeRefreshLayout.class.getSimpleName();

    /* renamed from: b */
    private static final int[] f3926b = {16842766};

    /* renamed from: A */
    protected int f3927A;

    /* renamed from: B */
    int f3928B;

    /* renamed from: C */
    int f3929C;

    /* renamed from: D */
    C0806b f3930D;

    /* renamed from: G */
    private Animation f3931G;

    /* renamed from: H */
    private Animation f3932H;

    /* renamed from: I */
    private Animation f3933I;

    /* renamed from: J */
    private Animation f3934J;

    /* renamed from: K */
    private Animation f3935K;

    /* renamed from: L */
    boolean f3936L;

    /* renamed from: M */
    private int f3937M;

    /* renamed from: N */
    boolean f3938N;

    /* renamed from: O */
    private AbstractC0802i f3939O;

    /* renamed from: P */
    private Animation.AnimationListener f3940P;

    /* renamed from: Q */
    private final Animation f3941Q;

    /* renamed from: R */
    private final Animation f3942R;

    /* renamed from: c */
    private View f3943c;

    /* renamed from: d */
    AbstractC0803j f3944d;

    /* renamed from: e */
    boolean f3945e;

    /* renamed from: f */
    private int f3946f;

    /* renamed from: g */
    private float f3947g;

    /* renamed from: h */
    private float f3948h;

    /* renamed from: i */
    private final C1143p f3949i;

    /* renamed from: j */
    private final C1139l f3950j;

    /* renamed from: k */
    private final int[] f3951k;

    /* renamed from: l */
    private final int[] f3952l;

    /* renamed from: m */
    private boolean f3953m;

    /* renamed from: n */
    private int f3954n;

    /* renamed from: o */
    int f3955o;

    /* renamed from: p */
    private float f3956p;

    /* renamed from: q */
    private float f3957q;

    /* renamed from: r */
    private boolean f3958r;

    /* renamed from: s */
    private int f3959s;

    /* renamed from: t */
    boolean f3960t;

    /* renamed from: u */
    private boolean f3961u;

    /* renamed from: v */
    private final DecelerateInterpolator f3962v;

    /* renamed from: w */
    C0804a f3963w;

    /* renamed from: x */
    private int f3964x;

    /* renamed from: y */
    protected int f3965y;

    /* renamed from: z */
    float f3966z;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a  reason: invalid class name */
    /* loaded from: classes.dex */
    class animationAnimation$AnimationListenerC0794a implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC0794a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractC0803j abstractC0803j;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f3945e) {
                swipeRefreshLayout.m22997q();
                return;
            }
            swipeRefreshLayout.f3930D.setAlpha(255);
            SwipeRefreshLayout.this.f3930D.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.f3936L && (abstractC0803j = swipeRefreshLayout2.f3944d) != null) {
                abstractC0803j.m22985a();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f3955o = swipeRefreshLayout3.f3963w.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$b */
    /* loaded from: classes.dex */
    public class C0795b extends Animation {
        C0795b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C0796c extends Animation {
        C0796c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C0797d extends Animation {

        /* renamed from: a */
        final /* synthetic */ int f3970a;

        /* renamed from: b */
        final /* synthetic */ int f3971b;

        C0797d(int i, int i2) {
            this.f3970a = i;
            this.f3971b = i2;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            C0806b c0806b = SwipeRefreshLayout.this.f3930D;
            int i = this.f3970a;
            c0806b.setAlpha((int) (i + ((this.f3971b - i) * f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$e  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC0798e implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC0798e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f3960t) {
                swipeRefreshLayout.m22989w(null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$f */
    /* loaded from: classes.dex */
    class C0799f extends Animation {
        C0799f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int abs = !swipeRefreshLayout.f3938N ? swipeRefreshLayout.f3928B - Math.abs(swipeRefreshLayout.f3927A) : swipeRefreshLayout.f3928B;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i = swipeRefreshLayout2.f3965y;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i + ((int) ((abs - i) * f))) - swipeRefreshLayout2.f3963w.getTop());
            SwipeRefreshLayout.this.f3930D.m22977e(1.0f - f);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$g */
    /* loaded from: classes.dex */
    class C0800g extends Animation {
        C0800g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.m22999j(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$h */
    /* loaded from: classes.dex */
    public class C0801h extends Animation {
        C0801h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f2 = swipeRefreshLayout.f3966z;
            swipeRefreshLayout.setAnimationProgress(f2 + ((-f2) * f));
            SwipeRefreshLayout.this.m22999j(f);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$i */
    /* loaded from: classes.dex */
    public interface AbstractC0802i {
        /* renamed from: a */
        boolean m22986a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j */
    /* loaded from: classes.dex */
    public interface AbstractC0803j {
        /* renamed from: a */
        void m22985a();
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3945e = false;
        this.f3947g = -1.0f;
        this.f3951k = new int[2];
        this.f3952l = new int[2];
        this.f3959s = -1;
        this.f3964x = -1;
        this.f3940P = new animationAnimation$AnimationListenerC0794a();
        this.f3941Q = new C0799f();
        this.f3942R = new C0800g();
        this.f3946f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f3954n = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f3962v = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f3937M = (int) (displayMetrics.density * 40.0f);
        m23004d();
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.f3928B = i;
        this.f3947g = i;
        this.f3949i = new C1143p(this);
        this.f3950j = new C1139l(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.f3937M;
        this.f3955o = i2;
        this.f3927A = i2;
        m22999j(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3926b);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m23007a(int i, Animation.AnimationListener animationListener) {
        this.f3965y = i;
        this.f3941Q.reset();
        this.f3941Q.setDuration(200L);
        this.f3941Q.setInterpolator(this.f3962v);
        if (animationListener != null) {
            this.f3963w.m22983b(animationListener);
        }
        this.f3963w.clearAnimation();
        this.f3963w.startAnimation(this.f3941Q);
    }

    /* renamed from: b */
    private void m23006b(int i, Animation.AnimationListener animationListener) {
        if (this.f3960t) {
            m22988x(i, animationListener);
            return;
        }
        this.f3965y = i;
        this.f3942R.reset();
        this.f3942R.setDuration(200L);
        this.f3942R.setInterpolator(this.f3962v);
        if (animationListener != null) {
            this.f3963w.m22983b(animationListener);
        }
        this.f3963w.clearAnimation();
        this.f3963w.startAnimation(this.f3942R);
    }

    /* renamed from: d */
    private void m23004d() {
        this.f3963w = new C0804a(getContext(), -328966);
        C0806b c0806b = new C0806b(getContext());
        this.f3930D = c0806b;
        c0806b.m22970l(1);
        this.f3963w.setImageDrawable(this.f3930D);
        this.f3963w.setVisibility(8);
        addView(this.f3963w);
    }

    /* renamed from: f */
    private void m23003f() {
        if (this.f3943c == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f3963w)) {
                    this.f3943c = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    private void m23002g(float f) {
        if (f > this.f3947g) {
            m22996r(true, true);
            return;
        }
        this.f3945e = false;
        this.f3930D.m22972j(0.0f, 0.0f);
        animationAnimation$AnimationListenerC0798e animationanimation_animationlistenerc0798e = null;
        if (!this.f3960t) {
            animationanimation_animationlistenerc0798e = new animationAnimation$AnimationListenerC0798e();
        }
        m23006b(this.f3955o, animationanimation_animationlistenerc0798e);
        this.f3930D.m22978d(false);
    }

    /* renamed from: h */
    private boolean m23001h(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    /* renamed from: i */
    private void m23000i(float f) {
        this.f3930D.m22978d(true);
        float min = Math.min(1.0f, Math.abs(f / this.f3947g));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f3947g;
        int i = this.f3929C;
        if (i <= 0) {
            i = this.f3938N ? this.f3928B - this.f3927A : this.f3928B;
        }
        float f2 = i;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i2 = this.f3927A + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        if (this.f3963w.getVisibility() != 0) {
            this.f3963w.setVisibility(0);
        }
        if (!this.f3960t) {
            this.f3963w.setScaleX(1.0f);
            this.f3963w.setScaleY(1.0f);
        }
        if (this.f3960t) {
            setAnimationProgress(Math.min(1.0f, f / this.f3947g));
        }
        if (f < this.f3947g) {
            if (this.f3930D.getAlpha() > 76 && !m23001h(this.f3933I)) {
                m22990v();
            }
        } else if (this.f3930D.getAlpha() < 255 && !m23001h(this.f3934J)) {
            m22991u();
        }
        this.f3930D.m22972j(0.0f, Math.min(0.8f, max * 0.8f));
        this.f3930D.m22977e(Math.min(1.0f, max));
        this.f3930D.m22975g((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i2 - this.f3955o);
    }

    /* renamed from: p */
    private void m22998p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3959s) {
            this.f3959s = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    /* renamed from: r */
    private void m22996r(boolean z, boolean z2) {
        if (this.f3945e != z) {
            this.f3936L = z2;
            m23003f();
            this.f3945e = z;
            if (z) {
                m23007a(this.f3955o, this.f3940P);
            } else {
                m22989w(this.f3940P);
            }
        }
    }

    /* renamed from: s */
    private Animation m22995s(int i, int i2) {
        C0797d c0797d = new C0797d(i, i2);
        c0797d.setDuration(300L);
        this.f3963w.m22983b(null);
        this.f3963w.clearAnimation();
        this.f3963w.startAnimation(c0797d);
        return c0797d;
    }

    private void setColorViewAlpha(int i) {
        this.f3963w.getBackground().setAlpha(i);
        this.f3930D.setAlpha(i);
    }

    /* renamed from: t */
    private void m22992t(float f) {
        float f2 = this.f3957q;
        int i = this.f3946f;
        if (f - f2 <= i || this.f3958r) {
            return;
        }
        this.f3956p = f2 + i;
        this.f3958r = true;
        this.f3930D.setAlpha(76);
    }

    /* renamed from: u */
    private void m22991u() {
        this.f3934J = m22995s(this.f3930D.getAlpha(), 255);
    }

    /* renamed from: v */
    private void m22990v() {
        this.f3933I = m22995s(this.f3930D.getAlpha(), 76);
    }

    /* renamed from: x */
    private void m22988x(int i, Animation.AnimationListener animationListener) {
        this.f3965y = i;
        this.f3966z = this.f3963w.getScaleX();
        C0801h c0801h = new C0801h();
        this.f3935K = c0801h;
        c0801h.setDuration(150L);
        if (animationListener != null) {
            this.f3963w.m22983b(animationListener);
        }
        this.f3963w.clearAnimation();
        this.f3963w.startAnimation(this.f3935K);
    }

    /* renamed from: y */
    private void m22987y(Animation.AnimationListener animationListener) {
        this.f3963w.setVisibility(0);
        this.f3930D.setAlpha(255);
        C0795b c0795b = new C0795b();
        this.f3931G = c0795b;
        c0795b.setDuration(this.f3954n);
        if (animationListener != null) {
            this.f3963w.m22983b(animationListener);
        }
        this.f3963w.clearAnimation();
        this.f3963w.startAnimation(this.f3931G);
    }

    /* renamed from: c */
    public boolean m23005c() {
        AbstractC0802i abstractC0802i = this.f3939O;
        if (abstractC0802i != null) {
            return abstractC0802i.m22986a(this, this.f3943c);
        }
        View view = this.f3943c;
        return view instanceof ListView ? C0505g.m24443a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f3950j.m21635a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f3950j.m21634b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f3950j.m21633c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f3950j.m21630f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f3964x;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3949i.m21611a();
    }

    public int getProgressCircleDiameter() {
        return this.f3937M;
    }

    public int getProgressViewEndOffset() {
        return this.f3928B;
    }

    public int getProgressViewStartOffset() {
        return this.f3927A;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f3950j.m21626j();
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1138k
    public boolean isNestedScrollingEnabled() {
        return this.f3950j.m21624l();
    }

    /* renamed from: j */
    void m22999j(float f) {
        int i = this.f3965y;
        setTargetOffsetTopAndBottom((i + ((int) ((this.f3927A - i) * f))) - this.f3963w.getTop());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m22997q();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m23003f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3961u && actionMasked == 0) {
            this.f3961u = false;
        }
        if (!isEnabled() || this.f3961u || m23005c() || this.f3945e || this.f3953m) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.f3959s;
                    if (i == -1) {
                        Log.e(f3925a, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    m22992t(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        m22998p(motionEvent);
                    }
                }
            }
            this.f3958r = false;
            this.f3959s = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f3927A - this.f3963w.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f3959s = pointerId;
            this.f3958r = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f3957q = motionEvent.getY(findPointerIndex2);
        }
        return this.f3958r;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f3943c == null) {
            m23003f();
        }
        View view = this.f3943c;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f3963w.getMeasuredWidth();
        int measuredHeight2 = this.f3963w.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.f3955o;
        this.f3963w.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f3943c == null) {
            m23003f();
        }
        View view = this.f3943c;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f3963w.measure(View.MeasureSpec.makeMeasureSpec(this.f3937M, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3937M, 1073741824));
        this.f3964x = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.f3963w) {
                this.f3964x = i3;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.f3948h;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.f3948h = 0.0f;
                } else {
                    this.f3948h = f - f2;
                    iArr[1] = i2;
                }
                m23000i(this.f3948h);
            }
        }
        if (this.f3938N && i2 > 0 && this.f3948h == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.f3963w.setVisibility(8);
        }
        int[] iArr2 = this.f3951k;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.f3952l);
        int i5 = i4 + this.f3952l[1];
        if (i5 >= 0 || m23005c()) {
            return;
        }
        float abs = this.f3948h + Math.abs(i5);
        this.f3948h = abs;
        m23000i(abs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f3949i.m21610b(view, view2, i);
        startNestedScroll(i & 2);
        this.f3948h = 0.0f;
        this.f3953m = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return isEnabled() && !this.f3961u && !this.f3945e && (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1142o
    public void onStopNestedScroll(View view) {
        this.f3949i.m21608d(view);
        this.f3953m = false;
        float f = this.f3948h;
        if (f > 0.0f) {
            m23002g(f);
            this.f3948h = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3961u && actionMasked == 0) {
            this.f3961u = false;
        }
        if (!isEnabled() || this.f3961u || m23005c() || this.f3945e || this.f3953m) {
            return false;
        }
        if (actionMasked == 0) {
            this.f3959s = motionEvent.getPointerId(0);
            this.f3958r = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f3959s);
            if (findPointerIndex < 0) {
                Log.e(f3925a, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f3958r) {
                this.f3958r = false;
                m23002g((motionEvent.getY(findPointerIndex) - this.f3956p) * 0.5f);
            }
            this.f3959s = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.f3959s);
            if (findPointerIndex2 < 0) {
                Log.e(f3925a, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y = motionEvent.getY(findPointerIndex2);
            m22992t(y);
            if (this.f3958r) {
                float f = (y - this.f3956p) * 0.5f;
                if (f <= 0.0f) {
                    return false;
                }
                m23000i(f);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f3925a, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f3959s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m22998p(motionEvent);
            }
        }
        return true;
    }

    /* renamed from: q */
    void m22997q() {
        this.f3963w.clearAnimation();
        this.f3930D.stop();
        this.f3963w.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f3960t) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f3927A - this.f3955o);
        }
        this.f3955o = this.f3963w.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.f3943c instanceof AbsListView)) {
            View view = this.f3943c;
            if (view != null && !C1150w.m21563T(view)) {
                return;
            }
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    void setAnimationProgress(float f) {
        this.f3963w.setScaleX(f);
        this.f3963w.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m23003f();
        this.f3930D.m22976f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = C0464b.m24647b(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f3947g = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            m22997q();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f3950j.m21623m(z);
    }

    public void setOnChildScrollUpCallback(AbstractC0802i abstractC0802i) {
        this.f3939O = abstractC0802i;
    }

    public void setOnRefreshListener(AbstractC0803j abstractC0803j) {
        this.f3944d = abstractC0803j;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        m22993x92c6f499(i);
    }

    /* renamed from: setProgressBackgroundColorSchemeColor */
    public void m22994xe4c5c2b8(int i) {
        this.f3963w.setBackgroundColor(i);
    }

    /* renamed from: setProgressBackgroundColorSchemeResource */
    public void m22993x92c6f499(int i) {
        m22994xe4c5c2b8(C0464b.m24647b(getContext(), i));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.f3945e == z) {
            m22996r(z, false);
            return;
        }
        this.f3945e = z;
        setTargetOffsetTopAndBottom((!this.f3938N ? this.f3928B + this.f3927A : this.f3928B) - this.f3955o);
        this.f3936L = false;
        m22987y(this.f3940P);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            this.f3937M = (int) (getResources().getDisplayMetrics().density * (i == 0 ? 56.0f : 40.0f));
            this.f3963w.setImageDrawable(null);
            this.f3930D.m22970l(i);
            this.f3963w.setImageDrawable(this.f3930D);
        }
    }

    public void setSlingshotDistance(int i) {
        this.f3929C = i;
    }

    void setTargetOffsetTopAndBottom(int i) {
        this.f3963w.bringToFront();
        C1150w.m21558Y(this.f3963w, i);
        this.f3955o = this.f3963w.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.f3950j.m21621o(i);
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1138k
    public void stopNestedScroll() {
        this.f3950j.m21619q();
    }

    /* renamed from: w */
    void m22989w(Animation.AnimationListener animationListener) {
        C0796c c0796c = new C0796c();
        this.f3932H = c0796c;
        c0796c.setDuration(150L);
        this.f3963w.m22983b(animationListener);
        this.f3963w.clearAnimation();
        this.f3963w.startAnimation(this.f3932H);
    }
}
