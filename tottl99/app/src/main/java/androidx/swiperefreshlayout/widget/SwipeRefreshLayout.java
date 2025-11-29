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
import androidx.core.content.C0453b;
import androidx.core.widget.C0494g;
import p006b.p028g.p038l.AbstractC1120k;
import p006b.p028g.p038l.AbstractC1124o;
import p006b.p028g.p038l.C1121l;
import p006b.p028g.p038l.C1125p;
import p006b.p028g.p038l.C1132w;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements AbstractC1124o, AbstractC1120k {

    /* renamed from: a */
    private static final String f3919a = SwipeRefreshLayout.class.getSimpleName();

    /* renamed from: b */
    private static final int[] f3920b = {16842766};

    /* renamed from: A */
    protected int f3921A;

    /* renamed from: B */
    int f3922B;

    /* renamed from: C */
    int f3923C;

    /* renamed from: D */
    C0789b f3924D;

    /* renamed from: G */
    private Animation f3925G;

    /* renamed from: H */
    private Animation f3926H;

    /* renamed from: I */
    private Animation f3927I;

    /* renamed from: J */
    private Animation f3928J;

    /* renamed from: K */
    private Animation f3929K;

    /* renamed from: L */
    boolean f3930L;

    /* renamed from: M */
    private int f3931M;

    /* renamed from: N */
    boolean f3932N;

    /* renamed from: O */
    private AbstractC0785i f3933O;

    /* renamed from: P */
    private Animation.AnimationListener f3934P;

    /* renamed from: Q */
    private final Animation f3935Q;

    /* renamed from: R */
    private final Animation f3936R;

    /* renamed from: c */
    private View f3937c;

    /* renamed from: d */
    AbstractC0786j f3938d;

    /* renamed from: e */
    boolean f3939e;

    /* renamed from: f */
    private int f3940f;

    /* renamed from: g */
    private float f3941g;

    /* renamed from: h */
    private float f3942h;

    /* renamed from: i */
    private final C1125p f3943i;

    /* renamed from: j */
    private final C1121l f3944j;

    /* renamed from: k */
    private final int[] f3945k;

    /* renamed from: l */
    private final int[] f3946l;

    /* renamed from: m */
    private boolean f3947m;

    /* renamed from: n */
    private int f3948n;

    /* renamed from: o */
    int f3949o;

    /* renamed from: p */
    private float f3950p;

    /* renamed from: q */
    private float f3951q;

    /* renamed from: r */
    private boolean f3952r;

    /* renamed from: s */
    private int f3953s;

    /* renamed from: t */
    boolean f3954t;

    /* renamed from: u */
    private boolean f3955u;

    /* renamed from: v */
    private final DecelerateInterpolator f3956v;

    /* renamed from: w */
    C0787a f3957w;

    /* renamed from: x */
    private int f3958x;

    /* renamed from: y */
    protected int f3959y;

    /* renamed from: z */
    float f3960z;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a  reason: invalid class name */
    /* loaded from: classes.dex */
    class animationAnimation$AnimationListenerC0777a implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC0777a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractC0786j abstractC0786j;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f3939e) {
                swipeRefreshLayout.mo4683q();
                return;
            }
            swipeRefreshLayout.f3924D.setAlpha(255);
            SwipeRefreshLayout.this.f3924D.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.f3930L && (abstractC0786j = swipeRefreshLayout2.f3938d) != null) {
                abstractC0786j.mo4716a();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f3949o = swipeRefreshLayout3.f3957w.getTop();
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
    public class C0778b extends Animation {
        C0778b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C0779c extends Animation {
        C0779c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C0780d extends Animation {

        /* renamed from: a */
        final /* synthetic */ int f3964a;

        /* renamed from: b */
        final /* synthetic */ int f3965b;

        C0780d(int i, int i2) {
            this.f3964a = i;
            this.f3965b = i2;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            C0789b c0789b = SwipeRefreshLayout.this.f3924D;
            int i = this.f3964a;
            c0789b.setAlpha((int) (i + ((this.f3965b - i) * f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$e  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC0781e implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC0781e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f3954t) {
                swipeRefreshLayout.mo4702w(null);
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
    class C0782f extends Animation {
        C0782f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int abs = !swipeRefreshLayout.f3932N ? swipeRefreshLayout.f3922B - Math.abs(swipeRefreshLayout.f3921A) : swipeRefreshLayout.f3922B;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i = swipeRefreshLayout2.f3959y;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i + ((int) ((abs - i) * f))) - swipeRefreshLayout2.f3957w.getTop());
            SwipeRefreshLayout.this.f3924D.mo4727e(1.0f - f);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$g */
    /* loaded from: classes.dex */
    class C0783g extends Animation {
        C0783g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.mo4677j(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$h */
    /* loaded from: classes.dex */
    public class C0784h extends Animation {
        C0784h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f2 = swipeRefreshLayout.f3960z;
            swipeRefreshLayout.setAnimationProgress(f2 + ((-f2) * f));
            SwipeRefreshLayout.this.mo4677j(f);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$i */
    /* loaded from: classes.dex */
    public interface AbstractC0785i {
        /* renamed from: a */
        boolean mo4715a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j */
    /* loaded from: classes.dex */
    public interface AbstractC0786j {
        /* renamed from: a */
        void mo4716a();
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3939e = false;
        this.f3941g = -1.0f;
        this.f3945k = new int[2];
        this.f3946l = new int[2];
        this.f3953s = -1;
        this.f3958x = -1;
        this.f3934P = new animationAnimation$AnimationListenerC0777a();
        this.f3935Q = new C0782f();
        this.f3936R = new C0783g();
        this.f3940f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f3948n = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f3956v = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f3931M = (int) (displayMetrics.density * 40.0f);
        m4522d();
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.f3922B = i;
        this.f3941g = i;
        this.f3943i = new C1125p(this);
        this.f3944j = new C1121l(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.f3931M;
        this.f3949o = i2;
        this.f3921A = i2;
        mo4677j(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3920b);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m4520a(int i, Animation.AnimationListener animationListener) {
        this.f3959y = i;
        this.f3935Q.reset();
        this.f3935Q.setDuration(200L);
        this.f3935Q.setInterpolator(this.f3956v);
        if (animationListener != null) {
            this.f3957w.mo4717b(animationListener);
        }
        this.f3957w.clearAnimation();
        this.f3957w.startAnimation(this.f3935Q);
    }

    /* renamed from: b */
    private void m4521b(int i, Animation.AnimationListener animationListener) {
        if (this.f3954t) {
            m4533x(i, animationListener);
            return;
        }
        this.f3959y = i;
        this.f3936R.reset();
        this.f3936R.setDuration(200L);
        this.f3936R.setInterpolator(this.f3956v);
        if (animationListener != null) {
            this.f3957w.mo4717b(animationListener);
        }
        this.f3957w.clearAnimation();
        this.f3957w.startAnimation(this.f3936R);
    }

    /* renamed from: d */
    private void m4522d() {
        this.f3957w = new C0787a(getContext(), -328966);
        C0789b c0789b = new C0789b(getContext());
        this.f3924D = c0789b;
        c0789b.mo4735l(1);
        this.f3957w.setImageDrawable(this.f3924D);
        this.f3957w.setVisibility(8);
        addView(this.f3957w);
    }

    /* renamed from: f */
    private void m4523f() {
        if (this.f3937c == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f3957w)) {
                    this.f3937c = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    private void m4524g(float f) {
        if (f > this.f3941g) {
            m4528r(true, true);
            return;
        }
        this.f3939e = false;
        this.f3924D.mo4733j(0.0f, 0.0f);
        animationAnimation$AnimationListenerC0781e animationanimation_animationlistenerc0781e = null;
        if (!this.f3954t) {
            animationanimation_animationlistenerc0781e = new animationAnimation$AnimationListenerC0781e();
        }
        m4521b(this.f3949o, animationanimation_animationlistenerc0781e);
        this.f3924D.mo4725d(false);
    }

    /* renamed from: h */
    private boolean m4525h(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    /* renamed from: i */
    private void m4526i(float f) {
        this.f3924D.mo4725d(true);
        float min = Math.min(1.0f, Math.abs(f / this.f3941g));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f3941g;
        int i = this.f3923C;
        if (i <= 0) {
            i = this.f3932N ? this.f3922B - this.f3921A : this.f3922B;
        }
        float f2 = i;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i2 = this.f3921A + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        if (this.f3957w.getVisibility() != 0) {
            this.f3957w.setVisibility(0);
        }
        if (!this.f3954t) {
            this.f3957w.setScaleX(1.0f);
            this.f3957w.setScaleY(1.0f);
        }
        if (this.f3954t) {
            setAnimationProgress(Math.min(1.0f, f / this.f3941g));
        }
        if (f < this.f3941g) {
            if (this.f3924D.getAlpha() > 76 && !m4525h(this.f3927I)) {
                m4532v();
            }
        } else if (this.f3924D.getAlpha() < 255 && !m4525h(this.f3928J)) {
            m4531u();
        }
        this.f3924D.mo4733j(0.0f, Math.min(0.8f, max * 0.8f));
        this.f3924D.mo4727e(Math.min(1.0f, max));
        this.f3924D.mo4729g((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i2 - this.f3949o);
    }

    /* renamed from: p */
    private void m4527p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3953s) {
            this.f3953s = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    /* renamed from: r */
    private void m4528r(boolean z, boolean z2) {
        if (this.f3939e != z) {
            this.f3930L = z2;
            m4523f();
            this.f3939e = z;
            if (z) {
                m4520a(this.f3949o, this.f3934P);
            } else {
                mo4702w(this.f3934P);
            }
        }
    }

    /* renamed from: s */
    private Animation m4529s(int i, int i2) {
        C0780d c0780d = new C0780d(i, i2);
        c0780d.setDuration(300L);
        this.f3957w.mo4717b(null);
        this.f3957w.clearAnimation();
        this.f3957w.startAnimation(c0780d);
        return c0780d;
    }

    private void setColorViewAlpha(int i) {
        this.f3957w.getBackground().setAlpha(i);
        this.f3924D.setAlpha(i);
    }

    /* renamed from: t */
    private void m4530t(float f) {
        float f2 = this.f3951q;
        int i = this.f3940f;
        if (f - f2 <= i || this.f3952r) {
            return;
        }
        this.f3950p = f2 + i;
        this.f3952r = true;
        this.f3924D.setAlpha(76);
    }

    /* renamed from: u */
    private void m4531u() {
        this.f3928J = m4529s(this.f3924D.getAlpha(), 255);
    }

    /* renamed from: v */
    private void m4532v() {
        this.f3927I = m4529s(this.f3924D.getAlpha(), 76);
    }

    /* renamed from: x */
    private void m4533x(int i, Animation.AnimationListener animationListener) {
        this.f3959y = i;
        this.f3960z = this.f3957w.getScaleX();
        C0784h c0784h = new C0784h();
        this.f3929K = c0784h;
        c0784h.setDuration(150L);
        if (animationListener != null) {
            this.f3957w.mo4717b(animationListener);
        }
        this.f3957w.clearAnimation();
        this.f3957w.startAnimation(this.f3929K);
    }

    /* renamed from: y */
    private void m4534y(Animation.AnimationListener animationListener) {
        this.f3957w.setVisibility(0);
        this.f3924D.setAlpha(255);
        C0778b c0778b = new C0778b();
        this.f3925G = c0778b;
        c0778b.setDuration(this.f3948n);
        if (animationListener != null) {
            this.f3957w.mo4717b(animationListener);
        }
        this.f3957w.clearAnimation();
        this.f3957w.startAnimation(this.f3925G);
    }

    /* renamed from: c */
    public boolean mo4666c() {
        AbstractC0785i abstractC0785i = this.f3933O;
        if (abstractC0785i != null) {
            return abstractC0785i.mo4715a(this, this.f3937c);
        }
        View view = this.f3937c;
        return view instanceof ListView ? C0494g.m2687a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f3944j.mo6075a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f3944j.mo6076b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f3944j.mo6077c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f3944j.mo6080f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f3958x;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3943i.mo6089a();
    }

    public int getProgressCircleDiameter() {
        return this.f3931M;
    }

    public int getProgressViewEndOffset() {
        return this.f3922B;
    }

    public int getProgressViewStartOffset() {
        return this.f3921A;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f3944j.mo6081j();
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1120k
    public boolean isNestedScrollingEnabled() {
        return this.f3944j.mo6083l();
    }

    /* renamed from: j */
    void mo4677j(float f) {
        int i = this.f3959y;
        setTargetOffsetTopAndBottom((i + ((int) ((this.f3921A - i) * f))) - this.f3957w.getTop());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo4683q();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m4523f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3955u && actionMasked == 0) {
            this.f3955u = false;
        }
        if (!isEnabled() || this.f3955u || mo4666c() || this.f3939e || this.f3947m) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.f3953s;
                    if (i == -1) {
                        Log.e(f3919a, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    m4530t(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        m4527p(motionEvent);
                    }
                }
            }
            this.f3952r = false;
            this.f3953s = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f3921A - this.f3957w.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f3953s = pointerId;
            this.f3952r = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f3951q = motionEvent.getY(findPointerIndex2);
        }
        return this.f3952r;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f3937c == null) {
            m4523f();
        }
        View view = this.f3937c;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f3957w.getMeasuredWidth();
        int measuredHeight2 = this.f3957w.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.f3949o;
        this.f3957w.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f3937c == null) {
            m4523f();
        }
        View view = this.f3937c;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f3957w.measure(View.MeasureSpec.makeMeasureSpec(this.f3931M, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3931M, 1073741824));
        this.f3958x = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.f3957w) {
                this.f3958x = i3;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.f3942h;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.f3942h = 0.0f;
                } else {
                    this.f3942h = f - f2;
                    iArr[1] = i2;
                }
                m4526i(this.f3942h);
            }
        }
        if (this.f3932N && i2 > 0 && this.f3942h == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.f3957w.setVisibility(8);
        }
        int[] iArr2 = this.f3945k;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.f3946l);
        int i5 = i4 + this.f3946l[1];
        if (i5 >= 0 || mo4666c()) {
            return;
        }
        float abs = this.f3942h + Math.abs(i5);
        this.f3942h = abs;
        m4526i(abs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f3943i.mo6090b(view, view2, i);
        startNestedScroll(i & 2);
        this.f3942h = 0.0f;
        this.f3947m = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return isEnabled() && !this.f3955u && !this.f3939e && (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onStopNestedScroll(View view) {
        this.f3943i.mo6092d(view);
        this.f3947m = false;
        float f = this.f3942h;
        if (f > 0.0f) {
            m4524g(f);
            this.f3942h = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3955u && actionMasked == 0) {
            this.f3955u = false;
        }
        if (!isEnabled() || this.f3955u || mo4666c() || this.f3939e || this.f3947m) {
            return false;
        }
        if (actionMasked == 0) {
            this.f3953s = motionEvent.getPointerId(0);
            this.f3952r = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f3953s);
            if (findPointerIndex < 0) {
                Log.e(f3919a, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f3952r) {
                this.f3952r = false;
                m4524g((motionEvent.getY(findPointerIndex) - this.f3950p) * 0.5f);
            }
            this.f3953s = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.f3953s);
            if (findPointerIndex2 < 0) {
                Log.e(f3919a, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y = motionEvent.getY(findPointerIndex2);
            m4530t(y);
            if (this.f3952r) {
                float f = (y - this.f3950p) * 0.5f;
                if (f <= 0.0f) {
                    return false;
                }
                m4526i(f);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f3919a, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f3953s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m4527p(motionEvent);
            }
        }
        return true;
    }

    /* renamed from: q */
    void mo4683q() {
        this.f3957w.clearAnimation();
        this.f3924D.stop();
        this.f3957w.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f3954t) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f3921A - this.f3949o);
        }
        this.f3949o = this.f3957w.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.f3937c instanceof AbsListView)) {
            View view = this.f3937c;
            if (view != null && !C1132w.m6285T(view)) {
                return;
            }
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    void setAnimationProgress(float f) {
        this.f3957w.setScaleX(f);
        this.f3957w.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m4523f();
        this.f3924D.mo4728f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = C0453b.m2466b(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f3941g = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            mo4683q();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f3944j.mo6084m(z);
    }

    public void setOnChildScrollUpCallback(AbstractC0785i abstractC0785i) {
        this.f3933O = abstractC0785i;
    }

    public void setOnRefreshListener(AbstractC0786j abstractC0786j) {
        this.f3938d = abstractC0786j;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        m32995x92c6f499(i);
    }

    /* renamed from: setProgressBackgroundColorSchemeColor */
    public void m32996xe4c5c2b8(int i) {
        this.f3957w.setBackgroundColor(i);
    }

    /* renamed from: setProgressBackgroundColorSchemeResource */
    public void m32995x92c6f499(int i) {
        m32996xe4c5c2b8(C0453b.m2466b(getContext(), i));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.f3939e == z) {
            m4528r(z, false);
            return;
        }
        this.f3939e = z;
        setTargetOffsetTopAndBottom((!this.f3932N ? this.f3922B + this.f3921A : this.f3922B) - this.f3949o);
        this.f3930L = false;
        m4534y(this.f3934P);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            this.f3931M = (int) (getResources().getDisplayMetrics().density * (i == 0 ? 56.0f : 40.0f));
            this.f3957w.setImageDrawable(null);
            this.f3924D.mo4735l(i);
            this.f3957w.setImageDrawable(this.f3924D);
        }
    }

    public void setSlingshotDistance(int i) {
        this.f3923C = i;
    }

    void setTargetOffsetTopAndBottom(int i) {
        this.f3957w.bringToFront();
        C1132w.m6290Y(this.f3957w, i);
        this.f3949o = this.f3957w.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.f3944j.mo6085o(i);
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1120k
    public void stopNestedScroll() {
        this.f3944j.mo6087q();
    }

    /* renamed from: w */
    void mo4702w(Animation.AnimationListener animationListener) {
        C0779c c0779c = new C0779c();
        this.f3926H = c0779c;
        c0779c.setDuration(150L);
        this.f3957w.mo4717b(animationListener);
        this.f3957w.clearAnimation();
        this.f3957w.startAnimation(this.f3926H);
    }
}
