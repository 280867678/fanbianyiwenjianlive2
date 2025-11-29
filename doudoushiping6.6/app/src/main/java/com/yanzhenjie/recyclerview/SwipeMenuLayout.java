package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.TextView;
import com.yanzhenjie.recyclerview.AbstractC17286d;

/* loaded from: classes5.dex */
public class SwipeMenuLayout extends FrameLayout implements AbstractC17285c {

    /* renamed from: a */
    public static final int f54867a = 200;

    /* renamed from: b */
    private int f54868b;

    /* renamed from: c */
    private int f54869c;

    /* renamed from: d */
    private int f54870d;

    /* renamed from: e */
    private float f54871e;

    /* renamed from: f */
    private int f54872f;

    /* renamed from: g */
    private int f54873g;

    /* renamed from: h */
    private int f54874h;

    /* renamed from: i */
    private int f54875i;

    /* renamed from: j */
    private int f54876j;

    /* renamed from: k */
    private int f54877k;

    /* renamed from: l */
    private View f54878l;

    /* renamed from: m */
    private C17288e f54879m;

    /* renamed from: n */
    private C17292i f54880n;

    /* renamed from: o */
    private AbstractC17286d f54881o;

    /* renamed from: p */
    private boolean f54882p;

    /* renamed from: q */
    private boolean f54883q;

    /* renamed from: r */
    private boolean f54884r;

    /* renamed from: s */
    private OverScroller f54885s;

    /* renamed from: t */
    private VelocityTracker f54886t;

    /* renamed from: u */
    private int f54887u;

    /* renamed from: v */
    private int f54888v;

    public SwipeMenuLayout(Context context) {
        this(context, null);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f54868b = 0;
        this.f54869c = 0;
        this.f54870d = 0;
        this.f54871e = 0.5f;
        this.f54872f = 200;
        this.f54884r = true;
        setClickable(true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C17267R.styleable.SwipeMenuLayout);
        this.f54868b = obtainStyledAttributes.getResourceId(C17267R.styleable.SwipeMenuLayout_leftViewId, this.f54868b);
        this.f54869c = obtainStyledAttributes.getResourceId(C17267R.styleable.SwipeMenuLayout_contentViewId, this.f54869c);
        this.f54870d = obtainStyledAttributes.getResourceId(C17267R.styleable.SwipeMenuLayout_rightViewId, this.f54870d);
        obtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f54873g = viewConfiguration.getScaledTouchSlop();
        this.f54887u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f54888v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f54885s = new OverScroller(getContext());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f54868b;
        if (i != 0 && this.f54879m == null) {
            this.f54879m = new C17288e(findViewById(i));
        }
        int i2 = this.f54870d;
        if (i2 != 0 && this.f54880n == null) {
            this.f54880n = new C17292i(findViewById(i2));
        }
        int i3 = this.f54869c;
        if (i3 == 0 || this.f54878l != null) {
            TextView textView = new TextView(getContext());
            textView.setClickable(true);
            textView.setGravity(17);
            textView.setTextSize(16.0f);
            textView.setText("You may not have set the ContentView.");
            this.f54878l = textView;
            addView(this.f54878l);
            return;
        }
        this.f54878l = findViewById(i3);
    }

    public void setSwipeEnable(boolean z) {
        this.f54884r = z;
    }

    /* renamed from: p */
    public boolean m19003p() {
        return this.f54884r;
    }

    public void setOpenPercent(float f) {
        this.f54871e = f;
    }

    public float getOpenPercent() {
        return this.f54871e;
    }

    public void setScrollerDuration(int i) {
        this.f54872f = i;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (!m19003p()) {
            return onInterceptTouchEvent;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            this.f54874h = x;
            this.f54876j = x;
            this.f54877k = (int) motionEvent.getY();
            return false;
        } else if (action == 1) {
            AbstractC17286d dVar = this.f54881o;
            boolean z = dVar != null && dVar.mo18927a(getWidth(), motionEvent.getX());
            if (!mo18952a() || !z) {
                return false;
            }
            mo18937m();
            return true;
        } else if (action == 2) {
            int x2 = (int) (motionEvent.getX() - this.f54876j);
            return Math.abs(x2) > this.f54873g && Math.abs(x2) > Math.abs((int) (motionEvent.getY() - ((float) this.f54877k)));
        } else if (action != 3) {
            return onInterceptTouchEvent;
        } else {
            if (!this.f54885s.isFinished()) {
                this.f54885s.abortAnimation();
            }
            return false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m19003p()) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.f54886t == null) {
            this.f54886t = VelocityTracker.obtain();
        }
        this.f54886t.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f54874h = (int) motionEvent.getX();
            this.f54875i = (int) motionEvent.getY();
        } else if (action == 1) {
            int x = (int) (this.f54876j - motionEvent.getX());
            int y = (int) (this.f54877k - motionEvent.getY());
            this.f54883q = false;
            this.f54886t.computeCurrentVelocity(1000, this.f54888v);
            int xVelocity = (int) this.f54886t.getXVelocity();
            int abs = Math.abs(xVelocity);
            if (abs <= this.f54887u) {
                m19006a(x, y);
            } else if (this.f54881o != null) {
                int a = m19005a(motionEvent, abs);
                if (this.f54881o instanceof C17292i) {
                    if (xVelocity < 0) {
                        m19004d(a);
                    } else {
                        mo18947c(a);
                    }
                } else if (xVelocity > 0) {
                    m19004d(a);
                } else {
                    mo18947c(a);
                }
                ViewCompat.postInvalidateOnAnimation(this);
            }
            this.f54886t.clear();
            this.f54886t.recycle();
            this.f54886t = null;
            if (Math.abs(this.f54876j - motionEvent.getX()) > this.f54873g || Math.abs(this.f54877k - motionEvent.getY()) > this.f54873g || mo18950b() || mo18948c()) {
                motionEvent.setAction(3);
                super.onTouchEvent(motionEvent);
                return true;
            }
        } else if (action == 2) {
            int x2 = (int) (this.f54874h - motionEvent.getX());
            int y2 = (int) (this.f54875i - motionEvent.getY());
            if (!this.f54883q && Math.abs(x2) > this.f54873g && Math.abs(x2) > Math.abs(y2)) {
                this.f54883q = true;
            }
            if (this.f54883q) {
                if (this.f54881o == null || this.f54882p) {
                    if (x2 < 0) {
                        C17288e eVar = this.f54879m;
                        if (eVar != null) {
                            this.f54881o = eVar;
                        } else {
                            this.f54881o = this.f54880n;
                        }
                    } else {
                        C17292i iVar = this.f54880n;
                        if (iVar != null) {
                            this.f54881o = iVar;
                        } else {
                            this.f54881o = this.f54879m;
                        }
                    }
                }
                scrollBy(x2, 0);
                this.f54874h = (int) motionEvent.getX();
                this.f54875i = (int) motionEvent.getY();
                this.f54882p = false;
            }
        } else if (action == 3) {
            this.f54883q = false;
            if (!this.f54885s.isFinished()) {
                this.f54885s.abortAnimation();
            } else {
                m19006a((int) (this.f54876j - motionEvent.getX()), (int) (this.f54877k - motionEvent.getY()));
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private int m19005a(MotionEvent motionEvent, int i) {
        int i2;
        int x = (int) (motionEvent.getX() - getScrollX());
        int d = this.f54881o.m18930d();
        int i3 = d / 2;
        float f = d;
        float f2 = i3;
        float a = f2 + (m19007a(Math.min(1.0f, (Math.abs(x) * 1.0f) / f)) * f2);
        if (i > 0) {
            i2 = Math.round(Math.abs(a / i) * 1000.0f) * 4;
        } else {
            i2 = (int) (((Math.abs(x) / f) + 1.0f) * 100.0f);
        }
        return Math.min(i2, this.f54872f);
    }

    /* renamed from: a */
    float m19007a(float f) {
        double d;
        Double.isNaN(f - 0.5f);
        return (float) Math.sin((float) (d * 0.4712389167638204d));
    }

    /* renamed from: a */
    private void m19006a(int i, int i2) {
        if (this.f54881o == null) {
            return;
        }
        if (Math.abs(getScrollX()) < this.f54881o.m18931c().getWidth() * this.f54871e) {
            mo18937m();
        } else if (Math.abs(i) > this.f54873g || Math.abs(i2) > this.f54873g) {
            if (mo18943g()) {
                mo18937m();
            } else {
                mo18940j();
            }
        } else if (mo18952a()) {
            mo18937m();
        } else {
            mo18940j();
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        AbstractC17286d dVar = this.f54881o;
        if (dVar == null) {
            super.scrollTo(i, i2);
            return;
        }
        AbstractC17286d.C17287a a = dVar.mo18926a(i, i2);
        this.f54882p = a.f54957c;
        if (a.f54955a != getScrollX()) {
            super.scrollTo(a.f54955a, a.f54956b);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        AbstractC17286d dVar;
        if (this.f54885s.computeScrollOffset() && (dVar = this.f54881o) != null) {
            if (dVar instanceof C17292i) {
                scrollTo(Math.abs(this.f54885s.getCurrX()), 0);
                invalidate();
                return;
            }
            scrollTo(-Math.abs(this.f54885s.getCurrX()), 0);
            invalidate();
        }
    }

    /* renamed from: q */
    public boolean m19002q() {
        C17288e eVar = this.f54879m;
        return eVar != null && eVar.m18934a();
    }

    /* renamed from: r */
    public boolean m19001r() {
        C17292i iVar = this.f54880n;
        return iVar != null && iVar.m18934a();
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: a */
    public boolean mo18952a() {
        return mo18950b() || mo18948c();
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: b */
    public boolean mo18950b() {
        C17288e eVar = this.f54879m;
        return eVar != null && eVar.mo18924b(getScrollX());
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: c */
    public boolean mo18948c() {
        C17292i iVar = this.f54880n;
        return iVar != null && iVar.mo18924b(getScrollX());
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: d */
    public boolean mo18946d() {
        return mo18945e() || mo18948c();
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: e */
    public boolean mo18945e() {
        C17288e eVar = this.f54879m;
        return eVar != null && !eVar.m18933a(getScrollX());
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: f */
    public boolean mo18944f() {
        C17292i iVar = this.f54880n;
        return iVar != null && !iVar.m18933a(getScrollX());
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: g */
    public boolean mo18943g() {
        return mo18942h() || mo18941i();
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: h */
    public boolean mo18942h() {
        C17288e eVar = this.f54879m;
        return eVar != null && eVar.mo18922c(getScrollX());
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: i */
    public boolean mo18941i() {
        C17292i iVar = this.f54880n;
        return iVar != null && iVar.mo18922c(getScrollX());
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: j */
    public void mo18940j() {
        m19004d(this.f54872f);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: k */
    public void mo18939k() {
        mo18951a(this.f54872f);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: l */
    public void mo18938l() {
        mo18949b(this.f54872f);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: a */
    public void mo18951a(int i) {
        C17288e eVar = this.f54879m;
        if (eVar != null) {
            this.f54881o = eVar;
            m19004d(i);
        }
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: b */
    public void mo18949b(int i) {
        C17292i iVar = this.f54880n;
        if (iVar != null) {
            this.f54881o = iVar;
            m19004d(i);
        }
    }

    /* renamed from: d */
    private void m19004d(int i) {
        AbstractC17286d dVar = this.f54881o;
        if (dVar != null) {
            dVar.mo18925a(this.f54885s, getScrollX(), i);
            invalidate();
        }
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: m */
    public void mo18937m() {
        mo18947c(this.f54872f);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: n */
    public void mo18936n() {
        C17288e eVar = this.f54879m;
        if (eVar != null) {
            this.f54881o = eVar;
            mo18937m();
        }
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: o */
    public void mo18935o() {
        C17292i iVar = this.f54880n;
        if (iVar != null) {
            this.f54881o = iVar;
            mo18937m();
        }
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC17285c
    /* renamed from: c */
    public void mo18947c(int i) {
        AbstractC17286d dVar = this.f54881o;
        if (dVar != null) {
            dVar.mo18923b(this.f54885s, getScrollX(), i);
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.f54878l;
        if (view != null) {
            int measuredWidthAndState = view.getMeasuredWidthAndState();
            int measuredHeightAndState = this.f54878l.getMeasuredHeightAndState();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop() + ((FrameLayout.LayoutParams) this.f54878l.getLayoutParams()).topMargin;
            this.f54878l.layout(paddingLeft, paddingTop, measuredWidthAndState + paddingLeft, measuredHeightAndState + paddingTop);
        }
        C17288e eVar = this.f54879m;
        if (eVar != null) {
            View c = eVar.m18931c();
            int measuredWidthAndState2 = c.getMeasuredWidthAndState();
            int measuredHeightAndState2 = c.getMeasuredHeightAndState();
            int paddingTop2 = getPaddingTop() + ((FrameLayout.LayoutParams) c.getLayoutParams()).topMargin;
            c.layout(-measuredWidthAndState2, paddingTop2, 0, measuredHeightAndState2 + paddingTop2);
        }
        C17292i iVar = this.f54880n;
        if (iVar != null) {
            View c2 = iVar.m18931c();
            int measuredWidthAndState3 = c2.getMeasuredWidthAndState();
            int measuredHeightAndState3 = c2.getMeasuredHeightAndState();
            int paddingTop3 = getPaddingTop() + ((FrameLayout.LayoutParams) c2.getLayoutParams()).topMargin;
            int measuredWidthAndState4 = getMeasuredWidthAndState();
            c2.layout(measuredWidthAndState4, paddingTop3, measuredWidthAndState3 + measuredWidthAndState4, measuredHeightAndState3 + paddingTop3);
        }
    }
}
