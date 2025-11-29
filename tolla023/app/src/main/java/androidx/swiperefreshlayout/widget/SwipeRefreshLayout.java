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
import p006b.p028g.p038l.AbstractC1146k;
import p006b.p028g.p038l.AbstractC1150o;
import p006b.p028g.p038l.C1147l;
import p006b.p028g.p038l.C1151p;
import p006b.p028g.p038l.C1158w;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements AbstractC1150o, AbstractC1146k {

    /* renamed from: a */
    private static final String f3970a = SwipeRefreshLayout.class.getSimpleName();

    /* renamed from: b */
    private static final int[] f3971b = {16842766};

    /* renamed from: A */
    protected int f3972A;

    /* renamed from: B */
    int f3973B;

    /* renamed from: C */
    int f3974C;

    /* renamed from: D */
    C0813b f3975D;

    /* renamed from: G */
    private Animation f3976G;

    /* renamed from: H */
    private Animation f3977H;

    /* renamed from: I */
    private Animation f3978I;

    /* renamed from: J */
    private Animation f3979J;

    /* renamed from: K */
    private Animation f3980K;

    /* renamed from: L */
    boolean f3981L;

    /* renamed from: M */
    private int f3982M;

    /* renamed from: N */
    boolean f3983N;

    /* renamed from: O */
    private AbstractC0809i f3984O;

    /* renamed from: P */
    private Animation.AnimationListener f3985P;

    /* renamed from: Q */
    private final Animation f3986Q;

    /* renamed from: R */
    private final Animation f3987R;

    /* renamed from: c */
    private View f3988c;

    /* renamed from: d */
    AbstractC0810j f3989d;

    /* renamed from: e */
    boolean f3990e;

    /* renamed from: f */
    private int f3991f;

    /* renamed from: g */
    private float f3992g;

    /* renamed from: h */
    private float f3993h;

    /* renamed from: i */
    private final C1151p f3994i;

    /* renamed from: j */
    private final C1147l f3995j;

    /* renamed from: k */
    private final int[] f3996k;

    /* renamed from: l */
    private final int[] f3997l;

    /* renamed from: m */
    private boolean f3998m;

    /* renamed from: n */
    private int f3999n;

    /* renamed from: o */
    int f4000o;

    /* renamed from: p */
    private float f4001p;

    /* renamed from: q */
    private float f4002q;

    /* renamed from: r */
    private boolean f4003r;

    /* renamed from: s */
    private int f4004s;

    /* renamed from: t */
    boolean f4005t;

    /* renamed from: u */
    private boolean f4006u;

    /* renamed from: v */
    private final DecelerateInterpolator f4007v;

    /* renamed from: w */
    C0811a f4008w;

    /* renamed from: x */
    private int f4009x;

    /* renamed from: y */
    protected int f4010y;

    /* renamed from: z */
    float f4011z;

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$a  reason: invalid class name */
    /* loaded from: classes.dex */
    class animationAnimation$AnimationListenerC0801a implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC0801a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractC0810j abstractC0810j;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f3990e) {
                swipeRefreshLayout.m23999q();
                return;
            }
            swipeRefreshLayout.f3975D.setAlpha(255);
            SwipeRefreshLayout.this.f3975D.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.f3981L && (abstractC0810j = swipeRefreshLayout2.f3989d) != null) {
                abstractC0810j.mo6824O();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.f4000o = swipeRefreshLayout3.f4008w.getTop();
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
    public class C0802b extends Animation {
        C0802b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$c */
    /* loaded from: classes.dex */
    public class C0803c extends Animation {
        C0803c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$d */
    /* loaded from: classes.dex */
    public class C0804d extends Animation {

        /* renamed from: a */
        final /* synthetic */ int f4015a;

        /* renamed from: b */
        final /* synthetic */ int f4016b;

        C0804d(int i, int i2) {
            this.f4015a = i;
            this.f4016b = i2;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            C0813b c0813b = SwipeRefreshLayout.this.f3975D;
            int i = this.f4015a;
            c0813b.setAlpha((int) (i + ((this.f4016b - i) * f)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$e  reason: invalid class name */
    /* loaded from: classes.dex */
    public class animationAnimation$AnimationListenerC0805e implements Animation.AnimationListener {
        animationAnimation$AnimationListenerC0805e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f4005t) {
                swipeRefreshLayout.m23991w(null);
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
    class C0806f extends Animation {
        C0806f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int abs = !swipeRefreshLayout.f3983N ? swipeRefreshLayout.f3973B - Math.abs(swipeRefreshLayout.f3972A) : swipeRefreshLayout.f3973B;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i = swipeRefreshLayout2.f4010y;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i + ((int) ((abs - i) * f))) - swipeRefreshLayout2.f4008w.getTop());
            SwipeRefreshLayout.this.f3975D.m23980e(1.0f - f);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$g */
    /* loaded from: classes.dex */
    class C0807g extends Animation {
        C0807g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.m24001j(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$h */
    /* loaded from: classes.dex */
    public class C0808h extends Animation {
        C0808h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f2 = swipeRefreshLayout.f4011z;
            swipeRefreshLayout.setAnimationProgress(f2 + ((-f2) * f));
            SwipeRefreshLayout.this.m24001j(f);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$i */
    /* loaded from: classes.dex */
    public interface AbstractC0809i {
        /* renamed from: a */
        boolean m23988a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    /* renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$j */
    /* loaded from: classes.dex */
    public interface AbstractC0810j {
        /* renamed from: O */
        void mo6824O();
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3990e = false;
        this.f3992g = -1.0f;
        this.f3996k = new int[2];
        this.f3997l = new int[2];
        this.f4004s = -1;
        this.f4009x = -1;
        this.f3985P = new animationAnimation$AnimationListenerC0801a();
        this.f3986Q = new C0806f();
        this.f3987R = new C0807g();
        this.f3991f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f3999n = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f4007v = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f3982M = (int) (displayMetrics.density * 40.0f);
        m24006d();
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.f3973B = i;
        this.f3992g = i;
        this.f3994i = new C1151p(this);
        this.f3995j = new C1147l(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.f3982M;
        this.f4000o = i2;
        this.f3972A = i2;
        m24001j(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3971b);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m24009a(int i, Animation.AnimationListener animationListener) {
        this.f4010y = i;
        this.f3986Q.reset();
        this.f3986Q.setDuration(200L);
        this.f3986Q.setInterpolator(this.f4007v);
        if (animationListener != null) {
            this.f4008w.m23986b(animationListener);
        }
        this.f4008w.clearAnimation();
        this.f4008w.startAnimation(this.f3986Q);
    }

    /* renamed from: b */
    private void m24008b(int i, Animation.AnimationListener animationListener) {
        if (this.f4005t) {
            m23990x(i, animationListener);
            return;
        }
        this.f4010y = i;
        this.f3987R.reset();
        this.f3987R.setDuration(200L);
        this.f3987R.setInterpolator(this.f4007v);
        if (animationListener != null) {
            this.f4008w.m23986b(animationListener);
        }
        this.f4008w.clearAnimation();
        this.f4008w.startAnimation(this.f3987R);
    }

    /* renamed from: d */
    private void m24006d() {
        this.f4008w = new C0811a(getContext(), -328966);
        C0813b c0813b = new C0813b(getContext());
        this.f3975D = c0813b;
        c0813b.m23973l(1);
        this.f4008w.setImageDrawable(this.f3975D);
        this.f4008w.setVisibility(8);
        addView(this.f4008w);
    }

    /* renamed from: f */
    private void m24005f() {
        if (this.f3988c == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f4008w)) {
                    this.f3988c = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: g */
    private void m24004g(float f) {
        if (f > this.f3992g) {
            m23998r(true, true);
            return;
        }
        this.f3990e = false;
        this.f3975D.m23975j(0.0f, 0.0f);
        animationAnimation$AnimationListenerC0805e animationanimation_animationlistenerc0805e = null;
        if (!this.f4005t) {
            animationanimation_animationlistenerc0805e = new animationAnimation$AnimationListenerC0805e();
        }
        m24008b(this.f4000o, animationanimation_animationlistenerc0805e);
        this.f3975D.m23981d(false);
    }

    /* renamed from: h */
    private boolean m24003h(Animation animation) {
        return animation != null && animation.hasStarted() && !animation.hasEnded();
    }

    /* renamed from: i */
    private void m24002i(float f) {
        this.f3975D.m23981d(true);
        float min = Math.min(1.0f, Math.abs(f / this.f3992g));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f3992g;
        int i = this.f3974C;
        if (i <= 0) {
            i = this.f3983N ? this.f3973B - this.f3972A : this.f3973B;
        }
        float f2 = i;
        double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i2 = this.f3972A + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        if (this.f4008w.getVisibility() != 0) {
            this.f4008w.setVisibility(0);
        }
        if (!this.f4005t) {
            this.f4008w.setScaleX(1.0f);
            this.f4008w.setScaleY(1.0f);
        }
        if (this.f4005t) {
            setAnimationProgress(Math.min(1.0f, f / this.f3992g));
        }
        if (f < this.f3992g) {
            if (this.f3975D.getAlpha() > 76 && !m24003h(this.f3978I)) {
                m23992v();
            }
        } else if (this.f3975D.getAlpha() < 255 && !m24003h(this.f3979J)) {
            m23993u();
        }
        this.f3975D.m23975j(0.0f, Math.min(0.8f, max * 0.8f));
        this.f3975D.m23980e(Math.min(1.0f, max));
        this.f3975D.m23978g((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i2 - this.f4000o);
    }

    /* renamed from: p */
    private void m24000p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f4004s) {
            this.f4004s = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    /* renamed from: r */
    private void m23998r(boolean z, boolean z2) {
        if (this.f3990e != z) {
            this.f3981L = z2;
            m24005f();
            this.f3990e = z;
            if (z) {
                m24009a(this.f4000o, this.f3985P);
            } else {
                m23991w(this.f3985P);
            }
        }
    }

    /* renamed from: s */
    private Animation m23997s(int i, int i2) {
        C0804d c0804d = new C0804d(i, i2);
        c0804d.setDuration(300L);
        this.f4008w.m23986b(null);
        this.f4008w.clearAnimation();
        this.f4008w.startAnimation(c0804d);
        return c0804d;
    }

    private void setColorViewAlpha(int i) {
        this.f4008w.getBackground().setAlpha(i);
        this.f3975D.setAlpha(i);
    }

    /* renamed from: t */
    private void m23994t(float f) {
        float f2 = this.f4002q;
        int i = this.f3991f;
        if (f - f2 <= i || this.f4003r) {
            return;
        }
        this.f4001p = f2 + i;
        this.f4003r = true;
        this.f3975D.setAlpha(76);
    }

    /* renamed from: u */
    private void m23993u() {
        this.f3979J = m23997s(this.f3975D.getAlpha(), 255);
    }

    /* renamed from: v */
    private void m23992v() {
        this.f3978I = m23997s(this.f3975D.getAlpha(), 76);
    }

    /* renamed from: x */
    private void m23990x(int i, Animation.AnimationListener animationListener) {
        this.f4010y = i;
        this.f4011z = this.f4008w.getScaleX();
        C0808h c0808h = new C0808h();
        this.f3980K = c0808h;
        c0808h.setDuration(150L);
        if (animationListener != null) {
            this.f4008w.m23986b(animationListener);
        }
        this.f4008w.clearAnimation();
        this.f4008w.startAnimation(this.f3980K);
    }

    /* renamed from: y */
    private void m23989y(Animation.AnimationListener animationListener) {
        this.f4008w.setVisibility(0);
        this.f3975D.setAlpha(255);
        C0802b c0802b = new C0802b();
        this.f3976G = c0802b;
        c0802b.setDuration(this.f3999n);
        if (animationListener != null) {
            this.f4008w.m23986b(animationListener);
        }
        this.f4008w.clearAnimation();
        this.f4008w.startAnimation(this.f3976G);
    }

    /* renamed from: c */
    public boolean m24007c() {
        AbstractC0809i abstractC0809i = this.f3984O;
        if (abstractC0809i != null) {
            return abstractC0809i.m23988a(this, this.f3988c);
        }
        View view = this.f3988c;
        return view instanceof ListView ? C0505g.m25478a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f3995j.m22680a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.f3995j.m22679b(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f3995j.m22678c(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f3995j.m22675f(i, i2, i3, i4, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f4009x;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3994i.m22656a();
    }

    public int getProgressCircleDiameter() {
        return this.f3982M;
    }

    public int getProgressViewEndOffset() {
        return this.f3973B;
    }

    public int getProgressViewStartOffset() {
        return this.f3972A;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f3995j.m22671j();
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1146k
    public boolean isNestedScrollingEnabled() {
        return this.f3995j.m22669l();
    }

    /* renamed from: j */
    void m24001j(float f) {
        int i = this.f4010y;
        setTargetOffsetTopAndBottom((i + ((int) ((this.f3972A - i) * f))) - this.f4008w.getTop());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m23999q();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m24005f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4006u && actionMasked == 0) {
            this.f4006u = false;
        }
        if (!isEnabled() || this.f4006u || m24007c() || this.f3990e || this.f3998m) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.f4004s;
                    if (i == -1) {
                        Log.e(f3970a, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    m23994t(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        m24000p(motionEvent);
                    }
                }
            }
            this.f4003r = false;
            this.f4004s = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f3972A - this.f4008w.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f4004s = pointerId;
            this.f4003r = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f4002q = motionEvent.getY(findPointerIndex2);
        }
        return this.f4003r;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f3988c == null) {
            m24005f();
        }
        View view = this.f3988c;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f4008w.getMeasuredWidth();
        int measuredHeight2 = this.f4008w.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.f4000o;
        this.f4008w.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f3988c == null) {
            m24005f();
        }
        View view = this.f3988c;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f4008w.measure(View.MeasureSpec.makeMeasureSpec(this.f3982M, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f3982M, 1073741824));
        this.f4009x = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.f4008w) {
                this.f4009x = i3;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.f3993h;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.f3993h = 0.0f;
                } else {
                    this.f3993h = f - f2;
                    iArr[1] = i2;
                }
                m24002i(this.f3993h);
            }
        }
        if (this.f3983N && i2 > 0 && this.f3993h == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.f4008w.setVisibility(8);
        }
        int[] iArr2 = this.f3996k;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.f3997l);
        int i5 = i4 + this.f3997l[1];
        if (i5 >= 0 || m24007c()) {
            return;
        }
        float abs = this.f3993h + Math.abs(i5);
        this.f3993h = abs;
        m24002i(abs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f3994i.m22655b(view, view2, i);
        startNestedScroll(i & 2);
        this.f3993h = 0.0f;
        this.f3998m = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return isEnabled() && !this.f4006u && !this.f3990e && (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onStopNestedScroll(View view) {
        this.f3994i.m22653d(view);
        this.f3998m = false;
        float f = this.f3993h;
        if (f > 0.0f) {
            m24004g(f);
            this.f3993h = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4006u && actionMasked == 0) {
            this.f4006u = false;
        }
        if (!isEnabled() || this.f4006u || m24007c() || this.f3990e || this.f3998m) {
            return false;
        }
        if (actionMasked == 0) {
            this.f4004s = motionEvent.getPointerId(0);
            this.f4003r = false;
        } else if (actionMasked == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f4004s);
            if (findPointerIndex < 0) {
                Log.e(f3970a, "Got ACTION_UP event but don't have an active pointer id.");
                return false;
            }
            if (this.f4003r) {
                this.f4003r = false;
                m24004g((motionEvent.getY(findPointerIndex) - this.f4001p) * 0.5f);
            }
            this.f4004s = -1;
            return false;
        } else if (actionMasked == 2) {
            int findPointerIndex2 = motionEvent.findPointerIndex(this.f4004s);
            if (findPointerIndex2 < 0) {
                Log.e(f3970a, "Got ACTION_MOVE event but have an invalid active pointer id.");
                return false;
            }
            float y = motionEvent.getY(findPointerIndex2);
            m23994t(y);
            if (this.f4003r) {
                float f = (y - this.f4001p) * 0.5f;
                if (f <= 0.0f) {
                    return false;
                }
                m24002i(f);
            }
        } else if (actionMasked == 3) {
            return false;
        } else {
            if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(f3970a, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f4004s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m24000p(motionEvent);
            }
        }
        return true;
    }

    /* renamed from: q */
    void m23999q() {
        this.f4008w.clearAnimation();
        this.f3975D.stop();
        this.f4008w.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f4005t) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f3972A - this.f4000o);
        }
        this.f4000o = this.f4008w.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.f3988c instanceof AbsListView)) {
            View view = this.f3988c;
            if (view != null && !C1158w.m22608T(view)) {
                return;
            }
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    void setAnimationProgress(float f) {
        this.f4008w.setScaleX(f);
        this.f4008w.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m24005f();
        this.f3975D.m23979f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = C0464b.m25682b(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f3992g = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            m23999q();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.f3995j.m22668m(z);
    }

    public void setOnChildScrollUpCallback(AbstractC0809i abstractC0809i) {
        this.f3984O = abstractC0809i;
    }

    public void setOnRefreshListener(AbstractC0810j abstractC0810j) {
        this.f3989d = abstractC0810j;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        m23995x92c6f499(i);
    }

    /* renamed from: setProgressBackgroundColorSchemeColor */
    public void m23996xe4c5c2b8(int i) {
        this.f4008w.setBackgroundColor(i);
    }

    /* renamed from: setProgressBackgroundColorSchemeResource */
    public void m23995x92c6f499(int i) {
        m23996xe4c5c2b8(C0464b.m25682b(getContext(), i));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.f3990e == z) {
            m23998r(z, false);
            return;
        }
        this.f3990e = z;
        setTargetOffsetTopAndBottom((!this.f3983N ? this.f3973B + this.f3972A : this.f3973B) - this.f4000o);
        this.f3981L = false;
        m23989y(this.f3985P);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            this.f3982M = (int) (getResources().getDisplayMetrics().density * (i == 0 ? 56.0f : 40.0f));
            this.f4008w.setImageDrawable(null);
            this.f3975D.m23973l(i);
            this.f4008w.setImageDrawable(this.f3975D);
        }
    }

    public void setSlingshotDistance(int i) {
        this.f3974C = i;
    }

    void setTargetOffsetTopAndBottom(int i) {
        this.f4008w.bringToFront();
        C1158w.m22603Y(this.f4008w, i);
        this.f4000o = this.f4008w.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.f3995j.m22666o(i);
    }

    @Override // android.view.View, p006b.p028g.p038l.AbstractC1146k
    public void stopNestedScroll() {
        this.f3995j.m22664q();
    }

    /* renamed from: w */
    void m23991w(Animation.AnimationListener animationListener) {
        C0803c c0803c = new C0803c();
        this.f3977H = c0803c;
        c0803c.setDuration(150L);
        this.f4008w.m23986b(animationListener);
        this.f4008w.clearAnimation();
        this.f4008w.startAnimation(this.f3977H);
    }
}
