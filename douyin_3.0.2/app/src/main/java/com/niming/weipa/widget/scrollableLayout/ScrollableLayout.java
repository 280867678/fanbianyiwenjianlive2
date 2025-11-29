package com.niming.weipa.widget.scrollableLayout;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes2.dex */
public class ScrollableLayout extends LinearLayout {

    /* renamed from: A */
    private boolean f29469A;

    /* renamed from: B */
    private int f29470B;

    /* renamed from: C */
    private int f29471C;

    /* renamed from: D */
    private int f29472D;

    /* renamed from: E */
    private boolean f29473E;

    /* renamed from: F */
    private int f29474F;

    /* renamed from: G */
    private AbstractC5568b f29475G;

    /* renamed from: H */
    private ScrollableHelper f29476H;

    /* renamed from: a */
    private Context f29477a;

    /* renamed from: b */
    private Scroller f29478b;

    /* renamed from: c */
    private float f29479c;

    /* renamed from: d */
    private float f29480d;

    /* renamed from: e */
    private float f29481e;

    /* renamed from: f */
    private float f29482f;

    /* renamed from: g */
    private VelocityTracker f29483g;

    /* renamed from: h */
    private int f29484h;

    /* renamed from: i */
    private int f29485i;

    /* renamed from: j */
    private int f29486j;

    /* renamed from: k */
    private boolean f29487k;

    /* renamed from: l */
    private float f29488l;

    /* renamed from: m */
    private float f29489m;

    /* renamed from: n */
    private float f29490n;

    /* renamed from: o */
    private float f29491o;

    /* renamed from: p */
    private float f29492p;

    /* renamed from: q */
    private float f29493q;

    /* renamed from: r */
    private View f29494r;

    /* renamed from: s */
    private ViewPager f29495s;

    /* renamed from: t */
    private EnumC5567a f29496t;

    /* renamed from: u */
    private int f29497u;

    /* renamed from: v */
    private int f29498v;

    /* renamed from: w */
    private int f29499w;

    /* renamed from: x */
    private boolean f29500x;

    /* renamed from: y */
    private boolean f29501y;

    /* renamed from: z */
    private int f29502z;

    /* renamed from: com.niming.weipa.widget.scrollableLayout.ScrollableLayout$a */
    /* loaded from: classes2.dex */
    enum EnumC5567a {
        UP,
        DOWN
    }

    /* renamed from: com.niming.weipa.widget.scrollableLayout.ScrollableLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5568b {
        /* renamed from: a */
        void m6129a(int i, int i2);
    }

    /* renamed from: b */
    private int m6133b(int i, int i2) {
        return i - i2;
    }

    public void setOnScrollListener(AbstractC5568b bVar) {
        this.f29475G = bVar;
    }

    public ScrollableHelper getHelper() {
        return this.f29476H;
    }

    public ScrollableLayout(Context context) {
        this(context, null);
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29470B = 0;
        this.f29471C = 0;
        this.f29474F = 10;
        this.f29477a = context;
        this.f29476H = new ScrollableHelper();
        this.f29478b = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f29484h = viewConfiguration.getScaledTouchSlop();
        this.f29485i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f29486j = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f29499w = Build.VERSION.SDK_INT;
        setOrientation(1);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        this.f29494r = getChildAt(0);
        View view = this.f29494r;
        if (view != null) {
            measureChildWithMargins(view, i, 0, 0, 0);
            this.f29471C = this.f29494r.getMeasuredHeight();
            this.f29497u = this.f29494r.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + this.f29471C, 1073741824));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        View view = this.f29494r;
        if (view != null && !view.isClickable()) {
            this.f29494r.setClickable(true);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && (childAt instanceof ViewPager)) {
                this.f29495s = (ViewPager) childAt;
            }
        }
        super.onFinishInflate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int abs = (int) Math.abs(x - this.f29479c);
        int abs2 = (int) Math.abs(y - this.f29480d);
        switch (motionEvent.getAction()) {
            case 0:
                this.f29469A = false;
                this.f29487k = false;
                this.f29488l = motionEvent.getRawX();
                this.f29489m = motionEvent.getRawY();
                this.f29500x = true;
                this.f29501y = true;
                this.f29479c = x;
                this.f29480d = y;
                this.f29481e = x;
                this.f29482f = y;
                this.f29498v = getScrollY();
                m6136a((int) y, this.f29497u, getScrollY());
                m6132c();
                this.f29483g.addMovement(motionEvent);
                this.f29478b.forceFinished(true);
                break;
            case 1:
                if (this.f29501y && abs2 > abs && abs2 > this.f29484h) {
                    this.f29483g.computeCurrentVelocity(1000, this.f29486j);
                    float f = -this.f29483g.getYVelocity();
                    if (Math.abs(f) > this.f29485i) {
                        this.f29496t = f > 0.0f ? EnumC5567a.UP : EnumC5567a.DOWN;
                        if (this.f29496t != EnumC5567a.UP || !m6138a()) {
                            this.f29478b.fling(0, getScrollY(), 0, (int) f, 0, 0, -2147483647, Integer.MAX_VALUE);
                            this.f29478b.computeScrollOffset();
                            this.f29502z = getScrollY();
                            invalidate();
                        }
                    }
                    if (this.f29473E || !m6138a()) {
                        int action = motionEvent.getAction();
                        motionEvent.setAction(3);
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        motionEvent.setAction(action);
                        return dispatchTouchEvent;
                    }
                }
                break;
            case 2:
                if (!this.f29469A) {
                    m6131d();
                    this.f29483g.addMovement(motionEvent);
                    float f2 = this.f29482f - y;
                    if (this.f29500x) {
                        if (abs > this.f29484h && abs > abs2) {
                            this.f29500x = false;
                            this.f29501y = false;
                        } else if (abs2 > this.f29484h && abs2 > abs) {
                            this.f29500x = false;
                            this.f29501y = true;
                        }
                    }
                    if (this.f29501y && abs2 > this.f29484h && abs2 > abs && (!m6138a() || this.f29476H.m6128a())) {
                        ViewPager viewPager = this.f29495s;
                        if (viewPager != null) {
                            viewPager.requestDisallowInterceptTouchEvent(true);
                        }
                        scrollBy(0, (int) (f2 + 0.5d));
                    }
                    this.f29481e = x;
                    this.f29482f = y;
                    this.f29490n = motionEvent.getRawX();
                    this.f29491o = motionEvent.getRawY();
                    this.f29492p = (int) (this.f29490n - this.f29488l);
                    this.f29493q = (int) (this.f29491o - this.f29489m);
                    if (Math.abs(this.f29493q) > this.f29474F && Math.abs(this.f29493q) * 0.1d > Math.abs(this.f29492p)) {
                        this.f29487k = false;
                        break;
                    } else {
                        this.f29487k = true;
                        break;
                    }
                }
                break;
            case 3:
                if (this.f29501y && this.f29473E && (abs > (i = this.f29484h) || abs2 > i)) {
                    int action2 = motionEvent.getAction();
                    motionEvent.setAction(3);
                    boolean dispatchTouchEvent2 = super.dispatchTouchEvent(motionEvent);
                    motionEvent.setAction(action2);
                    return dispatchTouchEvent2;
                }
                break;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @TargetApi(14)
    /* renamed from: a */
    private int m6137a(int i, int i2) {
        Scroller scroller = this.f29478b;
        if (scroller == null) {
            return 0;
        }
        if (this.f29499w >= 14) {
            return (int) scroller.getCurrVelocity();
        }
        return i / i2;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f29478b.computeScrollOffset()) {
            int currY = this.f29478b.getCurrY();
            if (this.f29496t != EnumC5567a.UP) {
                if (this.f29476H.m6128a()) {
                    scrollTo(0, getScrollY() + (currY - this.f29502z));
                    if (this.f29472D <= this.f29470B) {
                        this.f29478b.forceFinished(true);
                        return;
                    }
                }
                invalidate();
            } else if (m6138a()) {
                int finalY = this.f29478b.getFinalY() - currY;
                int b = m6133b(this.f29478b.getDuration(), this.f29478b.timePassed());
                this.f29476H.m6127a(m6137a(finalY, b), finalY, b);
                this.f29478b.forceFinished(true);
                return;
            } else {
                scrollTo(0, currY);
            }
            this.f29502z = currY;
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        int scrollY = getScrollY();
        int i3 = i2 + scrollY;
        int i4 = this.f29471C;
        if (i3 < i4 && i3 > (i4 = this.f29470B)) {
            i4 = i3;
        }
        super.scrollBy(i, i4 - scrollY);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        int i3 = this.f29471C;
        if (i2 < i3 && i2 > (i3 = this.f29470B)) {
            i3 = i2;
        }
        this.f29472D = i3;
        AbstractC5568b bVar = this.f29475G;
        if (bVar != null) {
            bVar.m6129a(i3, this.f29471C);
        }
        super.scrollTo(i, i3);
    }

    /* renamed from: c */
    private void m6132c() {
        VelocityTracker velocityTracker = this.f29483g;
        if (velocityTracker == null) {
            this.f29483g = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: d */
    private void m6131d() {
        if (this.f29483g == null) {
            this.f29483g = VelocityTracker.obtain();
        }
    }

    /* renamed from: e */
    private void m6130e() {
        VelocityTracker velocityTracker = this.f29483g;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f29483g = null;
        }
    }

    /* renamed from: a */
    private void m6136a(int i, int i2, int i3) {
        this.f29473E = i + i3 <= i2;
    }

    /* renamed from: a */
    public void m6135a(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f29469A = z;
    }

    /* renamed from: a */
    public boolean m6138a() {
        return this.f29472D == this.f29471C;
    }

    public int getMaxY() {
        return this.f29471C;
    }

    public void setScrollMinY(int i) {
        this.f29474F = i;
    }

    /* renamed from: b */
    public boolean m6134b() {
        return getScrollY() <= 0 && this.f29476H.m6128a() && !this.f29487k;
    }
}
