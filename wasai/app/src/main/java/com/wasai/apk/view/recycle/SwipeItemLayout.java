package com.wasai.apk.view.recycle;

import android.content.Context;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes2.dex */
public class SwipeItemLayout extends ViewGroup {

    /* renamed from: i */
    private static final Interpolator f23382i = new Interpolator() { // from class: com.wasai.apk.view.recycle.SwipeItemLayout.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: b */
    private ViewGroup f23384b;

    /* renamed from: c */
    private ViewGroup f23385c;

    /* renamed from: d */
    private RunnableC6126c f23386d;

    /* renamed from: f */
    private int f23388f;

    /* renamed from: g */
    private boolean f23389g;

    /* renamed from: a */
    private EnumC6124a f23383a = EnumC6124a.RESET;

    /* renamed from: e */
    private int f23387e = 0;

    /* renamed from: h */
    private boolean f23390h = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.view.recycle.SwipeItemLayout$a */
    /* loaded from: classes2.dex */
    public enum EnumC6124a {
        RESET,
        DRAG,
        FLING,
        TAP
    }

    public SwipeItemLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23386d = new RunnableC6126c(context);
    }

    /* renamed from: a */
    public boolean m3533a() {
        return this.f23387e != 0;
    }

    EnumC6124a getTouchMode() {
        return this.f23383a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.view.recycle.SwipeItemLayout$2 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C61232 {

        /* renamed from: a */
        static final /* synthetic */ int[] f23391a = new int[EnumC6124a.values().length];

        static {
            try {
                f23391a[EnumC6124a.FLING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23391a[EnumC6124a.RESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    void setTouchMode(EnumC6124a aVar) {
        if (C61232.f23391a[this.f23383a.ordinal()] == 1) {
            this.f23386d.m3519a();
        }
        this.f23383a = aVar;
    }

    /* renamed from: b */
    public void m3528b() {
        if (this.f23387e == (-this.f23388f)) {
            return;
        }
        if (this.f23383a != EnumC6124a.FLING || !this.f23386d.m3517b()) {
            if (this.f23383a == EnumC6124a.FLING) {
                this.f23386d.m3519a();
            }
            this.f23386d.m3518a(this.f23387e, -this.f23388f);
        }
    }

    /* renamed from: c */
    public void m3525c() {
        if (this.f23387e == 0) {
            return;
        }
        if (this.f23383a != EnumC6124a.FLING || this.f23386d.m3517b()) {
            if (this.f23383a == EnumC6124a.FLING) {
                this.f23386d.m3519a();
            }
            this.f23386d.m3518a(this.f23387e, 0);
        }
    }

    /* renamed from: a */
    void m3532a(int i) {
        this.f23386d.m3516b(this.f23387e, i);
    }

    /* renamed from: d */
    void m3523d() {
        if (this.f23387e < (-this.f23388f) / 2) {
            m3528b();
        } else {
            m3525c();
        }
    }

    /* renamed from: b */
    boolean m3527b(int i) {
        boolean z;
        if (i == 0) {
            return false;
        }
        int i2 = this.f23387e + i;
        if ((i <= 0 || i2 <= 0) && (i >= 0 || i2 >= (-this.f23388f))) {
            z = false;
        } else {
            z = true;
            i2 = Math.max(Math.min(i2, 0), -this.f23388f);
        }
        m3524c(i2 - this.f23387e);
        this.f23387e = i2;
        return z;
    }

    /* renamed from: f */
    private boolean m3521f() {
        if (getChildCount() != 2) {
            return false;
        }
        View childAt = getChildAt(0);
        if (!(childAt instanceof ViewGroup)) {
            return false;
        }
        this.f23384b = (ViewGroup) childAt;
        View childAt2 = getChildAt(1);
        if (!(childAt2 instanceof ViewGroup)) {
            return false;
        }
        this.f23385c = (ViewGroup) childAt2;
        return true;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (m3521f()) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            int paddingLeft = getPaddingLeft() + getPaddingRight();
            int paddingTop = getPaddingTop() + getPaddingBottom();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f23384b.getLayoutParams();
            int i3 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            int i4 = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            measureChildWithMargins(this.f23384b, i, i3 + paddingLeft, i2, i4 + paddingTop);
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(size, this.f23384b.getMeasuredWidth() + i3 + paddingLeft);
            } else if (mode == 0) {
                size = this.f23384b.getMeasuredWidth() + i3 + paddingLeft;
            }
            if (mode2 == Integer.MIN_VALUE) {
                size2 = Math.min(size2, this.f23384b.getMeasuredHeight() + i4 + paddingTop);
            } else if (mode2 == 0) {
                size2 = this.f23384b.getMeasuredHeight() + i4 + paddingTop;
            }
            setMeasuredDimension(size, size2);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f23385c.getLayoutParams();
            this.f23385c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - (marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin)) - paddingTop, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE));
            return;
        }
        throw new RuntimeException("SwipeItemLayout的子视图不符合规定");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (m3521f()) {
            this.f23389g = true;
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = getPaddingRight();
            int paddingBottom = getPaddingBottom();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f23384b.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f23385c.getLayoutParams();
            int width = getWidth() - (paddingRight + marginLayoutParams.rightMargin);
            this.f23384b.layout(paddingLeft + marginLayoutParams.leftMargin, marginLayoutParams.topMargin + paddingTop, width, getHeight() - (marginLayoutParams.bottomMargin + paddingBottom));
            int i5 = width + marginLayoutParams2.leftMargin;
            this.f23385c.layout(i5, paddingTop + marginLayoutParams2.topMargin, marginLayoutParams2.leftMargin + i5 + marginLayoutParams2.rightMargin + this.f23385c.getMeasuredWidth(), getHeight() - (marginLayoutParams2.bottomMargin + paddingBottom));
            this.f23388f = this.f23385c.getWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
            int i6 = this.f23387e;
            int i7 = this.f23388f;
            this.f23387e = i6 < (-i7) / 2 ? -i7 : 0;
            m3524c(this.f23387e);
            this.f23389g = false;
            this.f23390h = true;
            return;
        }
        throw new RuntimeException("SwipeItemLayout的子视图不符合规定");
    }

    /* renamed from: c */
    void m3524c(int i) {
        ViewCompat.m23670f(this.f23384b, i);
        ViewCompat.m23670f(this.f23385c, i);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f23389g) {
            super.requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? layoutParams : new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof ViewGroup.MarginLayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.f23387e;
        if (i == 0 || !this.f23390h) {
            this.f23387e = 0;
            return;
        }
        m3524c(-i);
        this.f23387e = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.f23387e;
        if (i == 0 || !this.f23390h) {
            this.f23387e = 0;
        } else {
            m3524c(-i);
            this.f23387e = 0;
        }
        removeCallbacks(this.f23386d);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                View a = m3531a(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                return (a == null || a != this.f23384b || this.f23387e == 0) ? false : true;
            case 1:
                View a2 = m3531a(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                return a2 != null && a2 == this.f23384b && this.f23383a == EnumC6124a.TAP && this.f23387e != 0;
            case 2:
            case 3:
            default:
                return false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                View a = m3531a(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                return (a == null || a != this.f23384b || this.f23387e == 0) ? false : true;
            case 1:
                View a2 = m3531a(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                if (a2 == null || a2 != this.f23384b || this.f23383a != EnumC6124a.TAP || this.f23387e == 0) {
                    return false;
                }
                m3525c();
                return true;
            case 2:
            case 3:
            default:
                return false;
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (getVisibility() != 0) {
            this.f23387e = 0;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.view.recycle.SwipeItemLayout$c */
    /* loaded from: classes2.dex */
    public class RunnableC6126c implements Runnable {

        /* renamed from: b */
        private Scroller f23407b;

        /* renamed from: d */
        private int f23409d;

        /* renamed from: c */
        private boolean f23408c = false;

        /* renamed from: e */
        private boolean f23410e = false;

        RunnableC6126c(Context context) {
            this.f23407b = new Scroller(context, SwipeItemLayout.f23382i);
            this.f23409d = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        }

        /* renamed from: a */
        void m3518a(int i, int i2) {
            if (i != i2) {
                Log.e("scroll - startX - endX", "" + i + " " + i2);
                SwipeItemLayout.this.setTouchMode(EnumC6124a.FLING);
                boolean z = false;
                this.f23408c = false;
                if (i2 < i) {
                    z = true;
                }
                this.f23410e = z;
                this.f23407b.startScroll(i, 0, i2 - i, 0, TIMGroupMemberRoleType.ROLE_TYPE_OWNER);
                ViewCompat.m23686a(SwipeItemLayout.this, this);
            }
        }

        /* renamed from: b */
        void m3516b(int i, int i2) {
            Log.e("fling - startX", "" + i);
            int i3 = 0;
            if (i2 > this.f23409d && i != 0) {
                m3518a(i, 0);
            } else if (i2 >= (-this.f23409d) || i == (-SwipeItemLayout.this.f23388f)) {
                if (i <= (-SwipeItemLayout.this.f23388f) / 2) {
                    i3 = -SwipeItemLayout.this.f23388f;
                }
                m3518a(i, i3);
            } else {
                m3518a(i, -SwipeItemLayout.this.f23388f);
            }
        }

        /* renamed from: a */
        void m3519a() {
            if (!this.f23408c) {
                this.f23408c = true;
                if (!this.f23407b.isFinished()) {
                    this.f23407b.abortAnimation();
                    SwipeItemLayout.this.removeCallbacks(this);
                }
            }
        }

        /* renamed from: b */
        boolean m3517b() {
            return this.f23410e;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.e("abort", Boolean.toString(this.f23408c));
            if (!this.f23408c) {
                boolean computeScrollOffset = this.f23407b.computeScrollOffset();
                int currX = this.f23407b.getCurrX();
                Log.e("curX", "" + currX);
                SwipeItemLayout swipeItemLayout = SwipeItemLayout.this;
                boolean b = swipeItemLayout.m3527b(currX - swipeItemLayout.f23387e);
                if (!computeScrollOffset || b) {
                    if (b) {
                        SwipeItemLayout.this.removeCallbacks(this);
                        if (!this.f23407b.isFinished()) {
                            this.f23407b.abortAnimation();
                        }
                        SwipeItemLayout.this.setTouchMode(EnumC6124a.RESET);
                    }
                    if (!computeScrollOffset) {
                        SwipeItemLayout.this.setTouchMode(EnumC6124a.RESET);
                        if (SwipeItemLayout.this.f23387e != 0) {
                            if (Math.abs(SwipeItemLayout.this.f23387e) > SwipeItemLayout.this.f23388f / 2) {
                                SwipeItemLayout swipeItemLayout2 = SwipeItemLayout.this;
                                swipeItemLayout2.f23387e = -swipeItemLayout2.f23388f;
                            } else {
                                SwipeItemLayout.this.f23387e = 0;
                            }
                            ViewCompat.m23686a(SwipeItemLayout.this, this);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ViewCompat.m23686a(SwipeItemLayout.this, this);
            }
        }
    }

    /* renamed from: com.wasai.apk.view.recycle.SwipeItemLayout$b */
    /* loaded from: classes2.dex */
    public static class C6125b implements RecyclerView.AbstractC0666m {

        /* renamed from: a */
        private SwipeItemLayout f23397a;

        /* renamed from: b */
        private float f23398b;

        /* renamed from: c */
        private float f23399c;

        /* renamed from: d */
        private VelocityTracker f23400d;

        /* renamed from: f */
        private int f23402f;

        /* renamed from: g */
        private int f23403g;

        /* renamed from: e */
        private int f23401e = -1;

        /* renamed from: h */
        private boolean f23404h = false;

        /* renamed from: i */
        private boolean f23405i = false;

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0666m
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        public C6125b(Context context) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f23402f = viewConfiguration.getScaledTouchSlop();
            this.f23403g = viewConfiguration.getScaledMaximumFlingVelocity();
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0666m
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            SwipeItemLayout swipeItemLayout;
            boolean z;
            boolean z2;
            boolean z3;
            ViewParent parent;
            SwipeItemLayout swipeItemLayout2;
            boolean z4 = false;
            if (this.f23405i) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (this.f23400d == null) {
                this.f23400d = VelocityTracker.obtain();
            }
            this.f23400d.addMovement(motionEvent);
            int i = 1;
            switch (actionMasked) {
                case 0:
                    this.f23401e = motionEvent.getPointerId(0);
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.f23398b = x;
                    this.f23399c = y;
                    View a = SwipeItemLayout.m3531a(recyclerView, (int) x, (int) y);
                    if (a == null || !(a instanceof SwipeItemLayout)) {
                        swipeItemLayout = null;
                        z = true;
                    } else {
                        swipeItemLayout = (SwipeItemLayout) a;
                        z = false;
                    }
                    if (!z && ((swipeItemLayout2 = this.f23397a) == null || swipeItemLayout2 != swipeItemLayout)) {
                        z = true;
                    }
                    if (!z) {
                        if (this.f23397a.getTouchMode() == EnumC6124a.FLING) {
                            this.f23397a.setTouchMode(EnumC6124a.DRAG);
                            z3 = true;
                            z2 = true;
                        } else {
                            this.f23397a.setTouchMode(EnumC6124a.TAP);
                            if (this.f23397a.m3533a()) {
                                z3 = true;
                                z2 = false;
                            } else {
                                z3 = false;
                                z2 = false;
                            }
                        }
                        if (z3 && (parent = recyclerView.getParent()) != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    } else {
                        SwipeItemLayout swipeItemLayout3 = this.f23397a;
                        if (swipeItemLayout3 == null || !swipeItemLayout3.m3533a()) {
                            z2 = false;
                        } else {
                            this.f23397a.m3525c();
                            this.f23397a = null;
                            z2 = true;
                        }
                        if (swipeItemLayout != null) {
                            this.f23397a = swipeItemLayout;
                            this.f23397a.setTouchMode(EnumC6124a.TAP);
                        } else {
                            this.f23397a = null;
                        }
                    }
                    this.f23405i = true;
                    this.f23404h = recyclerView.onInterceptTouchEvent(motionEvent);
                    this.f23405i = false;
                    if (this.f23404h) {
                        return false;
                    }
                    return z2;
                case 1:
                    SwipeItemLayout swipeItemLayout4 = this.f23397a;
                    if (swipeItemLayout4 != null && swipeItemLayout4.getTouchMode() == EnumC6124a.DRAG) {
                        VelocityTracker velocityTracker = this.f23400d;
                        velocityTracker.computeCurrentVelocity(AidConstants.EVENT_REQUEST_STARTED, this.f23403g);
                        this.f23397a.m3532a((int) velocityTracker.getXVelocity(this.f23401e));
                        z4 = true;
                    }
                    m3520a();
                    return z4;
                case 2:
                    int findPointerIndex = motionEvent.findPointerIndex(this.f23401e);
                    if (findPointerIndex == -1) {
                        return false;
                    }
                    if (this.f23404h) {
                        SwipeItemLayout swipeItemLayout5 = this.f23397a;
                        if (swipeItemLayout5 != null && swipeItemLayout5.m3533a()) {
                            this.f23397a.m3525c();
                        }
                        return false;
                    }
                    float x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int i2 = (int) (x2 - this.f23398b);
                    float y2 = (int) (((int) motionEvent.getY(findPointerIndex)) + 0.5f);
                    int abs = Math.abs(i2);
                    int abs2 = Math.abs((int) (y2 - this.f23399c));
                    SwipeItemLayout swipeItemLayout6 = this.f23397a;
                    if (swipeItemLayout6 == null || this.f23404h) {
                        return false;
                    }
                    if (swipeItemLayout6.getTouchMode() == EnumC6124a.TAP) {
                        if (abs <= this.f23402f || abs <= abs2) {
                            this.f23405i = true;
                            boolean onInterceptTouchEvent = recyclerView.onInterceptTouchEvent(motionEvent);
                            this.f23405i = false;
                            if (onInterceptTouchEvent) {
                                this.f23404h = true;
                                this.f23397a.m3525c();
                            }
                        } else {
                            this.f23397a.setTouchMode(EnumC6124a.DRAG);
                            recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
                            i2 = i2 > 0 ? i2 - this.f23402f : i2 + this.f23402f;
                        }
                    }
                    if (this.f23397a.getTouchMode() != EnumC6124a.DRAG) {
                        return false;
                    }
                    this.f23398b = x2;
                    this.f23399c = y2;
                    this.f23397a.m3527b(i2);
                    return true;
                case 3:
                    SwipeItemLayout swipeItemLayout7 = this.f23397a;
                    if (swipeItemLayout7 != null) {
                        swipeItemLayout7.m3523d();
                    }
                    m3520a();
                    return false;
                case 4:
                default:
                    return false;
                case 5:
                    int actionIndex = motionEvent.getActionIndex();
                    this.f23401e = motionEvent.getPointerId(actionIndex);
                    this.f23398b = motionEvent.getX(actionIndex);
                    this.f23399c = motionEvent.getY(actionIndex);
                    return false;
                case 6:
                    int actionIndex2 = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex2) != this.f23401e) {
                        return false;
                    }
                    if (actionIndex2 != 0) {
                        i = 0;
                    }
                    this.f23401e = motionEvent.getPointerId(i);
                    this.f23398b = motionEvent.getX(i);
                    this.f23399c = motionEvent.getY(i);
                    return false;
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0666m
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            int actionIndex = motionEvent.getActionIndex();
            if (this.f23400d == null) {
                this.f23400d = VelocityTracker.obtain();
            }
            this.f23400d.addMovement(motionEvent);
            switch (actionMasked) {
                case 1:
                    SwipeItemLayout swipeItemLayout = this.f23397a;
                    if (swipeItemLayout != null && swipeItemLayout.getTouchMode() == EnumC6124a.DRAG) {
                        VelocityTracker velocityTracker = this.f23400d;
                        velocityTracker.computeCurrentVelocity(AidConstants.EVENT_REQUEST_STARTED, this.f23403g);
                        this.f23397a.m3532a((int) velocityTracker.getXVelocity(this.f23401e));
                    }
                    m3520a();
                    return;
                case 2:
                    int findPointerIndex = motionEvent.findPointerIndex(this.f23401e);
                    if (findPointerIndex != -1) {
                        float x = motionEvent.getX(findPointerIndex);
                        float y = (int) motionEvent.getY(findPointerIndex);
                        int i = (int) (x - this.f23398b);
                        SwipeItemLayout swipeItemLayout2 = this.f23397a;
                        if (swipeItemLayout2 != null && swipeItemLayout2.getTouchMode() == EnumC6124a.DRAG) {
                            this.f23398b = x;
                            this.f23399c = y;
                            this.f23397a.m3527b(i);
                            return;
                        }
                        return;
                    }
                    return;
                case 3:
                    SwipeItemLayout swipeItemLayout3 = this.f23397a;
                    if (swipeItemLayout3 != null) {
                        swipeItemLayout3.m3523d();
                    }
                    m3520a();
                    return;
                case 4:
                default:
                    return;
                case 5:
                    this.f23401e = motionEvent.getPointerId(actionIndex);
                    this.f23398b = motionEvent.getX(actionIndex);
                    this.f23399c = motionEvent.getY(actionIndex);
                    return;
                case 6:
                    if (motionEvent.getPointerId(actionIndex) == this.f23401e) {
                        int i2 = actionIndex == 0 ? 1 : 0;
                        this.f23401e = motionEvent.getPointerId(i2);
                        this.f23398b = motionEvent.getX(i2);
                        this.f23399c = motionEvent.getY(i2);
                        return;
                    }
                    return;
            }
        }

        /* renamed from: a */
        void m3520a() {
            this.f23404h = false;
            this.f23401e = -1;
            VelocityTracker velocityTracker = this.f23400d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f23400d = null;
            }
        }
    }

    /* renamed from: a */
    static View m3531a(ViewGroup viewGroup, int i, int i2) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }
}
