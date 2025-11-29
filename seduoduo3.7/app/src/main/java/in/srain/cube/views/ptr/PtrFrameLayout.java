package in.srain.cube.views.ptr;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import in.srain.cube.views.ptr.indicator.PtrIndicator;
import in.srain.cube.views.ptr.util.PtrCLog;

/* loaded from: classes2.dex */
public class PtrFrameLayout extends ViewGroup {

    /* renamed from: a */
    public static boolean f35354a = false;

    /* renamed from: b */
    public static int f35355b = 1;

    /* renamed from: c */
    public static byte f35356c = 2;

    /* renamed from: d */
    public static byte f35357d = 4;

    /* renamed from: e */
    public static byte f35358e = 8;

    /* renamed from: f */
    public static byte f35359f = 3;

    /* renamed from: A */
    public int f35360A;

    /* renamed from: B */
    public long f35361B;

    /* renamed from: C */
    public PtrIndicator f35362C;

    /* renamed from: D */
    public boolean f35363D;

    /* renamed from: E */
    public Runnable f35364E;

    /* renamed from: g */
    public byte f35365g;

    /* renamed from: h */
    public final String f35366h;

    /* renamed from: i */
    public View f35367i;

    /* renamed from: j */
    public int f35368j;

    /* renamed from: k */
    public int f35369k;

    /* renamed from: l */
    public int f35370l;

    /* renamed from: m */
    public int f35371m;

    /* renamed from: n */
    public boolean f35372n;

    /* renamed from: o */
    public boolean f35373o;

    /* renamed from: p */
    public View f35374p;

    /* renamed from: q */
    public PtrUIHandlerHolder f35375q;

    /* renamed from: r */
    public PtrHandler f35376r;

    /* renamed from: s */
    public ScrollChecker f35377s;

    /* renamed from: t */
    public int f35378t;

    /* renamed from: u */
    public int f35379u;

    /* renamed from: v */
    public boolean f35380v;

    /* renamed from: w */
    public int f35381w;

    /* renamed from: x */
    public boolean f35382x;

    /* renamed from: y */
    public MotionEvent f35383y;

    /* renamed from: z */
    public PtrUIHandlerHook f35384z;

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class ScrollChecker implements Runnable {

        /* renamed from: a */
        public int f35385a;

        /* renamed from: b */
        public Scroller f35386b;

        /* renamed from: c */
        public boolean f35387c = false;

        /* renamed from: d */
        public int f35388d;

        /* renamed from: e */
        public int f35389e;

        public ScrollChecker() {
            this.f35386b = new Scroller(PtrFrameLayout.this.getContext());
        }

        /* renamed from: c */
        public final void m5889c() {
            if (PtrFrameLayout.f35354a) {
                PtrFrameLayout ptrFrameLayout = PtrFrameLayout.this;
                PtrCLog.m5761c(ptrFrameLayout.f35366h, "finish, currentPos:%s", Integer.valueOf(ptrFrameLayout.f35362C.m5795c()));
            }
            m5888d();
            PtrFrameLayout.this.m5906h();
        }

        /* renamed from: d */
        public final void m5888d() {
            this.f35387c = false;
            this.f35385a = 0;
            PtrFrameLayout.this.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = !this.f35386b.computeScrollOffset() || this.f35386b.isFinished();
            int currY = this.f35386b.getCurrY();
            int i = currY - this.f35385a;
            if (PtrFrameLayout.f35354a && i != 0) {
                PtrCLog.m5761c(PtrFrameLayout.this.f35366h, "scroll: %s, start: %s, to: %s, currentPos: %s, current :%s, last: %s, delta: %s", Boolean.valueOf(z), Integer.valueOf(this.f35388d), Integer.valueOf(this.f35389e), Integer.valueOf(PtrFrameLayout.this.f35362C.m5795c()), Integer.valueOf(currY), Integer.valueOf(this.f35385a), Integer.valueOf(i));
            }
            if (!z) {
                this.f35385a = currY;
                PtrFrameLayout.this.m5924a(i);
                PtrFrameLayout.this.post(this);
                return;
            }
            m5889c();
        }

        /* renamed from: a */
        public void m5894a() {
            if (this.f35387c) {
                if (!this.f35386b.isFinished()) {
                    this.f35386b.forceFinished(true);
                }
                PtrFrameLayout.this.m5907g();
                m5888d();
            }
        }

        /* renamed from: b */
        public final void m5891b() {
            m5888d();
            if (!this.f35386b.isFinished()) {
                this.f35386b.forceFinished(true);
            }
        }

        /* renamed from: a */
        public void m5893a(int i, int i2) {
            if (!PtrFrameLayout.this.f35362C.m5801a(i)) {
                this.f35388d = PtrFrameLayout.this.f35362C.m5795c();
                this.f35389e = i;
                int i3 = this.f35388d;
                int i4 = i - i3;
                if (PtrFrameLayout.f35354a) {
                    PtrCLog.m5765a(PtrFrameLayout.this.f35366h, "tryToScrollTo: start: %s, distance:%s, to:%s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i));
                }
                PtrFrameLayout.this.removeCallbacks(this);
                this.f35385a = 0;
                if (!this.f35386b.isFinished()) {
                    this.f35386b.forceFinished(true);
                }
                this.f35386b.startScroll(0, 0, 0, i4, i2);
                PtrFrameLayout.this.post(this);
                this.f35387c = true;
            }
        }
    }

    public PtrFrameLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m5915a(boolean z, byte b, PtrIndicator ptrIndicator) {
    }

    /* renamed from: c */
    public boolean m5911c() {
        return (this.f35381w & f35357d) > 0;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: d */
    public boolean m5910d() {
        return (this.f35381w & f35358e) > 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
        if (r0 != 3) goto L54;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: in.srain.cube.views.ptr.PtrFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: e */
    public boolean m5909e() {
        return this.f35373o;
    }

    /* renamed from: f */
    public final void m5908f() {
        int c = this.f35362C.m5795c();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        View view = this.f35374p;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i = marginLayoutParams.leftMargin + paddingLeft;
            int i2 = ((marginLayoutParams.topMargin + paddingTop) + c) - this.f35379u;
            int measuredWidth = this.f35374p.getMeasuredWidth() + i;
            int measuredHeight = this.f35374p.getMeasuredHeight() + i2;
            this.f35374p.layout(i, i2, measuredWidth, measuredHeight);
            if (f35354a) {
                PtrCLog.m5765a(this.f35366h, "onLayout header: %s %s %s %s", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight));
            }
        }
        if (this.f35367i != null) {
            if (m5910d()) {
                c = 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f35367i.getLayoutParams();
            int i3 = paddingLeft + marginLayoutParams2.leftMargin;
            int i4 = paddingTop + marginLayoutParams2.topMargin + c;
            int measuredWidth2 = this.f35367i.getMeasuredWidth() + i3;
            int measuredHeight2 = this.f35367i.getMeasuredHeight() + i4;
            if (f35354a) {
                PtrCLog.m5765a(this.f35366h, "onLayout content: %s %s %s %s", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(measuredWidth2), Integer.valueOf(measuredHeight2));
            }
            this.f35367i.layout(i3, i4, measuredWidth2, measuredHeight2);
        }
    }

    /* renamed from: g */
    public void m5907g() {
        if (this.f35362C.m5781o() && m5914b()) {
            if (f35354a) {
                PtrCLog.m5766a(this.f35366h, "call onRelease after scroll abort");
            }
            m5912b(true);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public View getContentView() {
        return this.f35367i;
    }

    public float getDurationToClose() {
        return this.f35370l;
    }

    public long getDurationToCloseHeader() {
        return this.f35371m;
    }

    public int getHeaderHeight() {
        return this.f35379u;
    }

    public View getHeaderView() {
        return this.f35374p;
    }

    public int getOffsetToKeepHeaderWhileLoading() {
        return this.f35362C.mo5771e();
    }

    public int getOffsetToRefresh() {
        return this.f35362C.mo5770f();
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.f35362C.m5787i();
    }

    public float getResistance() {
        return this.f35362C.m5786j();
    }

    /* renamed from: h */
    public void m5906h() {
        if (this.f35362C.m5781o() && m5914b()) {
            if (f35354a) {
                PtrCLog.m5766a(this.f35366h, "call onRelease after scroll finish");
            }
            m5912b(true);
        }
    }

    /* renamed from: i */
    public final boolean m5905i() {
        return (this.f35381w & f35359f) == f35356c;
    }

    /* renamed from: j */
    public final void m5904j() {
        this.f35361B = System.currentTimeMillis();
        if (this.f35375q.m5881c()) {
            this.f35375q.mo5814c(this);
            if (f35354a) {
                PtrCLog.m5762c(this.f35366h, "PtrUIHandler: onUIRefreshBegin");
            }
        }
        PtrHandler ptrHandler = this.f35376r;
        if (ptrHandler != null) {
            ptrHandler.m5887a(this);
        }
    }

    /* renamed from: k */
    public final void m5903k() {
        this.f35365g = (byte) 4;
        if (!this.f35377s.f35387c || !m5914b()) {
            m5916a(false);
        } else if (f35354a) {
            PtrCLog.m5765a(this.f35366h, "performRefreshComplete do nothing, scrolling: %s, auto refresh: %s", Boolean.valueOf(this.f35377s.f35387c), Integer.valueOf(this.f35381w));
        }
    }

    /* renamed from: l */
    public final void m5902l() {
        if (f35354a) {
            PtrCLog.m5766a(this.f35366h, "send cancel event");
        }
        MotionEvent motionEvent = this.f35383y;
        if (motionEvent != null) {
            m5922a(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime() + ViewConfiguration.getLongPressTimeout(), 3, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
        }
    }

    /* renamed from: m */
    public final void m5901m() {
        if (f35354a) {
            PtrCLog.m5766a(this.f35366h, "send down event");
        }
        MotionEvent motionEvent = this.f35383y;
        m5922a(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 0, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
    }

    /* renamed from: n */
    public final void m5900n() {
        if (!this.f35362C.m5776t()) {
            this.f35377s.m5893a(0, this.f35371m);
        }
    }

    /* renamed from: o */
    public final void m5899o() {
        m5900n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ScrollChecker scrollChecker = this.f35377s;
        if (scrollChecker != null) {
            scrollChecker.m5891b();
        }
        Runnable runnable = this.f35364E;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int childCount = getChildCount();
        if (childCount <= 2) {
            if (childCount == 2) {
                int i = this.f35368j;
                if (i != 0 && this.f35374p == null) {
                    this.f35374p = findViewById(i);
                }
                int i2 = this.f35369k;
                if (i2 != 0 && this.f35367i == null) {
                    this.f35367i = findViewById(i2);
                }
                if (this.f35367i == null || this.f35374p == null) {
                    View childAt = getChildAt(0);
                    View childAt2 = getChildAt(1);
                    if (childAt instanceof PtrUIHandler) {
                        this.f35374p = childAt;
                        this.f35367i = childAt2;
                    } else if (childAt2 instanceof PtrUIHandler) {
                        this.f35374p = childAt2;
                        this.f35367i = childAt;
                    } else if (this.f35367i == null && this.f35374p == null) {
                        this.f35374p = childAt;
                        this.f35367i = childAt2;
                    } else {
                        View view = this.f35374p;
                        if (view == null) {
                            if (this.f35367i == childAt) {
                                childAt = childAt2;
                            }
                            this.f35374p = childAt;
                        } else {
                            if (view == childAt) {
                                childAt = childAt2;
                            }
                            this.f35367i = childAt;
                        }
                    }
                }
            } else if (childCount == 1) {
                this.f35367i = getChildAt(0);
            } else {
                TextView textView = new TextView(getContext());
                textView.setClickable(true);
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText("The content view in PtrFrameLayout is empty. Do you forget to specify its id in xml layout file?");
                this.f35367i = textView;
                addView(this.f35367i);
            }
            View view2 = this.f35374p;
            if (view2 != null) {
                view2.bringToFront();
            }
            super.onFinishInflate();
            return;
        }
        throw new IllegalStateException("PtrFrameLayout only can host 2 elements");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m5908f();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (f35354a) {
            PtrCLog.m5765a(this.f35366h, "onMeasure frame: width: %s, height: %s, padding: %s %s %s %s", Integer.valueOf(getMeasuredHeight()), Integer.valueOf(getMeasuredWidth()), Integer.valueOf(getPaddingLeft()), Integer.valueOf(getPaddingRight()), Integer.valueOf(getPaddingTop()), Integer.valueOf(getPaddingBottom()));
        }
        View view = this.f35374p;
        if (view != null) {
            measureChildWithMargins(view, i, 0, i2, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f35374p.getLayoutParams();
            this.f35379u = this.f35374p.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            this.f35362C.mo5772c(this.f35379u);
        }
        View view2 = this.f35367i;
        if (view2 != null) {
            m5921a(view2, i, i2);
            if (f35354a) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f35367i.getLayoutParams();
                PtrCLog.m5765a(this.f35366h, "onMeasure content, width: %s, height: %s, margin: %s %s %s %s", Integer.valueOf(getMeasuredWidth()), Integer.valueOf(getMeasuredHeight()), Integer.valueOf(marginLayoutParams2.leftMargin), Integer.valueOf(marginLayoutParams2.topMargin), Integer.valueOf(marginLayoutParams2.rightMargin), Integer.valueOf(marginLayoutParams2.bottomMargin));
                PtrCLog.m5765a(this.f35366h, "onMeasure, currentPos: %s, lastPos: %s, top: %s", Integer.valueOf(this.f35362C.m5795c()), Integer.valueOf(this.f35362C.m5793d()), Integer.valueOf(this.f35367i.getTop()));
            }
        }
    }

    /* renamed from: p */
    public final void m5898p() {
        m5900n();
    }

    /* renamed from: q */
    public final void m5897q() {
        m5900n();
    }

    /* renamed from: r */
    public final boolean m5896r() {
        byte b = this.f35365g;
        if ((b != 4 && b != 2) || !this.f35362C.m5779q()) {
            return false;
        }
        if (this.f35375q.m5881c()) {
            this.f35375q.mo5812d(this);
            if (f35354a) {
                PtrCLog.m5762c(this.f35366h, "PtrUIHandler: onUIReset");
            }
        }
        this.f35365g = (byte) 1;
        m5925a();
        return true;
    }

    /* renamed from: s */
    public final boolean m5895s() {
        if (this.f35365g != 2) {
            return false;
        }
        if ((this.f35362C.m5778r() && m5914b()) || this.f35362C.m5777s()) {
            this.f35365g = (byte) 3;
            m5904j();
        }
        return false;
    }

    public void setDurationToClose(int i) {
        this.f35370l = i;
    }

    public void setDurationToCloseHeader(int i) {
        this.f35371m = i;
    }

    public void setEnabledNextPtrAtOnce(boolean z) {
        if (z) {
            this.f35381w |= f35357d;
        } else {
            this.f35381w &= ~f35357d;
        }
    }

    public void setHeaderView(View view) {
        View view2 = this.f35374p;
        if (!(view2 == null || view == null || view2 == view)) {
            removeView(view2);
        }
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new LayoutParams(-1, -2));
        }
        this.f35374p = view;
        addView(view);
    }

    @Deprecated
    public void setInterceptEventWhileWorking(boolean z) {
    }

    public void setKeepHeaderWhenRefresh(boolean z) {
        this.f35372n = z;
    }

    public void setLoadingMinTime(int i) {
        this.f35360A = i;
    }

    public void setOffsetToKeepHeaderWhileLoading(int i) {
        this.f35362C.m5792d(i);
    }

    public void setOffsetToRefresh(int i) {
        this.f35362C.m5791e(i);
    }

    public void setPinContent(boolean z) {
        if (z) {
            this.f35381w |= f35358e;
        } else {
            this.f35381w &= ~f35358e;
        }
    }

    public void setPtrHandler(PtrHandler ptrHandler) {
        this.f35376r = ptrHandler;
    }

    public void setPtrIndicator(PtrIndicator ptrIndicator) {
        PtrIndicator ptrIndicator2 = this.f35362C;
        if (!(ptrIndicator2 == null || ptrIndicator2 == ptrIndicator)) {
            ptrIndicator.m5799a(ptrIndicator2);
        }
        this.f35362C = ptrIndicator;
    }

    public void setPullToRefresh(boolean z) {
        this.f35373o = z;
    }

    public void setRatioOfHeaderHeightToRefresh(float f) {
        this.f35362C.m5803a(f);
    }

    public void setRefreshCompleteHook(PtrUIHandlerHook ptrUIHandlerHook) {
        this.f35384z = ptrUIHandlerHook;
        ptrUIHandlerHook.m5879a(new Runnable() { // from class: in.srain.cube.views.ptr.PtrFrameLayout.2
            @Override // java.lang.Runnable
            public void run() {
                if (PtrFrameLayout.f35354a) {
                    PtrCLog.m5766a(PtrFrameLayout.this.f35366h, "mRefreshCompleteHook resume.");
                }
                PtrFrameLayout.this.m5916a(true);
            }
        });
    }

    public void setResistance(float f) {
        this.f35362C.m5797b(f);
    }

    public PtrFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m5912b(boolean z) {
        m5895s();
        byte b = this.f35365g;
        if (b == 3) {
            if (!this.f35372n) {
                m5897q();
            } else if (this.f35362C.m5778r() && !z) {
                this.f35377s.m5893a(this.f35362C.mo5771e(), this.f35370l);
            }
        } else if (b == 4) {
            m5916a(false);
        } else {
            m5899o();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public PtrFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f35365g = (byte) 1;
        StringBuilder sb = new StringBuilder();
        sb.append("ptr-frame-");
        int i2 = f35355b + 1;
        f35355b = i2;
        sb.append(i2);
        this.f35366h = sb.toString();
        this.f35368j = 0;
        this.f35369k = 0;
        this.f35370l = 200;
        this.f35371m = 1000;
        this.f35372n = true;
        this.f35373o = false;
        this.f35375q = PtrUIHandlerHolder.m5885a();
        this.f35380v = false;
        this.f35381w = 0;
        this.f35382x = false;
        this.f35360A = TbsListener.ErrorCode.INFO_CODE_MINIQB;
        this.f35361B = 0L;
        this.f35363D = false;
        this.f35364E = new Runnable() { // from class: in.srain.cube.views.ptr.PtrFrameLayout.1
            @Override // java.lang.Runnable
            public void run() {
                PtrFrameLayout.this.m5903k();
            }
        };
        this.f35362C = new PtrIndicator();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5142R.styleable.PtrFrameLayout, 0, 0);
        if (obtainStyledAttributes != null) {
            this.f35368j = obtainStyledAttributes.getResourceId(C5142R.styleable.PtrFrameLayout_ptr_header, this.f35368j);
            this.f35369k = obtainStyledAttributes.getResourceId(C5142R.styleable.PtrFrameLayout_ptr_content, this.f35369k);
            PtrIndicator ptrIndicator = this.f35362C;
            ptrIndicator.m5797b(obtainStyledAttributes.getFloat(C5142R.styleable.PtrFrameLayout_ptr_resistance, ptrIndicator.m5786j()));
            this.f35370l = obtainStyledAttributes.getInt(C5142R.styleable.PtrFrameLayout_ptr_duration_to_close, this.f35370l);
            this.f35371m = obtainStyledAttributes.getInt(C5142R.styleable.PtrFrameLayout_ptr_duration_to_close_header, this.f35371m);
            this.f35362C.m5803a(obtainStyledAttributes.getFloat(C5142R.styleable.PtrFrameLayout_ptr_ratio_of_header_height_to_refresh, this.f35362C.m5787i()));
            this.f35372n = obtainStyledAttributes.getBoolean(C5142R.styleable.PtrFrameLayout_ptr_keep_header_when_refresh, this.f35372n);
            this.f35373o = obtainStyledAttributes.getBoolean(C5142R.styleable.PtrFrameLayout_ptr_pull_to_fresh, this.f35373o);
            obtainStyledAttributes.recycle();
        }
        this.f35377s = new ScrollChecker();
        this.f35378t = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2;
    }

    /* renamed from: a */
    public final void m5921a(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin, marginLayoutParams.height));
    }

    /* renamed from: a */
    public boolean m5922a(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public final void m5924a(float f) {
        if (f >= 0.0f || !this.f35362C.m5779q()) {
            int c = ((int) f) + this.f35362C.m5795c();
            if (this.f35362C.m5790f(c)) {
                if (f35354a) {
                    PtrCLog.m5764b(this.f35366h, String.format("over top", new Object[0]));
                }
                c = 0;
            }
            this.f35362C.m5796b(c);
            m5923a(c - this.f35362C.m5793d());
        } else if (f35354a) {
            PtrCLog.m5764b(this.f35366h, String.format("has reached the top", new Object[0]));
        }
    }

    /* renamed from: b */
    public boolean m5914b() {
        return (this.f35381w & f35359f) > 0;
    }

    /* renamed from: a */
    public final void m5923a(int i) {
        if (i != 0) {
            boolean t = this.f35362C.m5776t();
            if (t && !this.f35363D && this.f35362C.m5780p()) {
                this.f35363D = true;
                m5902l();
            }
            if ((this.f35362C.m5783m() && this.f35365g == 1) || (this.f35362C.m5785k() && this.f35365g == 4 && m5911c())) {
                this.f35365g = (byte) 2;
                this.f35375q.mo5817b(this);
                if (f35354a) {
                    PtrCLog.m5763b(this.f35366h, "PtrUIHandler: onUIRefreshPrepare, mFlag %s", Integer.valueOf(this.f35381w));
                }
            }
            if (this.f35362C.m5784l()) {
                m5896r();
                if (t) {
                    m5901m();
                }
            }
            if (this.f35365g == 2) {
                if (t && !m5914b() && this.f35373o && this.f35362C.m5804a()) {
                    m5895s();
                }
                if (m5905i() && this.f35362C.m5782n()) {
                    m5895s();
                }
            }
            if (f35354a) {
                PtrCLog.m5761c(this.f35366h, "updatePos: change: %s, current: %s last: %s, top: %s, headerHeight: %s", Integer.valueOf(i), Integer.valueOf(this.f35362C.m5795c()), Integer.valueOf(this.f35362C.m5793d()), Integer.valueOf(this.f35367i.getTop()), Integer.valueOf(this.f35379u));
            }
            this.f35374p.offsetTopAndBottom(i);
            if (!m5910d()) {
                this.f35367i.offsetTopAndBottom(i);
            }
            invalidate();
            if (this.f35375q.m5881c()) {
                this.f35375q.mo5820a(this, t, this.f35365g, this.f35362C);
            }
            m5915a(t, this.f35365g, this.f35362C);
        }
    }

    /* renamed from: a */
    public final void m5916a(boolean z) {
        if (!this.f35362C.m5781o() || z || this.f35384z == null) {
            if (this.f35375q.m5881c()) {
                if (f35354a) {
                    PtrCLog.m5762c(this.f35366h, "PtrUIHandler: onUIRefreshComplete");
                }
                this.f35375q.mo5821a(this);
            }
            this.f35362C.mo5768v();
            m5898p();
            m5896r();
            return;
        }
        if (f35354a) {
            PtrCLog.m5766a(this.f35366h, "notifyUIRefreshComplete mRefreshCompleteHook run.");
        }
        this.f35384z.m5878b();
    }

    /* renamed from: a */
    public final void m5925a() {
        this.f35381w &= ~f35359f;
    }

    /* renamed from: a */
    public void m5917a(PtrUIHandler ptrUIHandler) {
        PtrUIHandlerHolder.m5883a(this.f35375q, ptrUIHandler);
    }
}
