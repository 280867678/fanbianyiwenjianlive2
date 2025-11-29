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
    private boolean f33101A;

    /* renamed from: B */
    private int f33102B;

    /* renamed from: C */
    private int f33103C;

    /* renamed from: D */
    private int f33104D;

    /* renamed from: E */
    private boolean f33105E;

    /* renamed from: F */
    private int f33106F;

    /* renamed from: G */
    private AbstractC6634b f33107G;

    /* renamed from: H */
    private ScrollableHelper f33108H;

    /* renamed from: a */
    private Context f33109a;

    /* renamed from: b */
    private Scroller f33110b;

    /* renamed from: c */
    private float f33111c;

    /* renamed from: d */
    private float f33112d;

    /* renamed from: e */
    private float f33113e;

    /* renamed from: f */
    private float f33114f;

    /* renamed from: g */
    private VelocityTracker f33115g;

    /* renamed from: h */
    private int f33116h;

    /* renamed from: i */
    private int f33117i;

    /* renamed from: j */
    private int f33118j;

    /* renamed from: k */
    private boolean f33119k;

    /* renamed from: l */
    private float f33120l;

    /* renamed from: m */
    private float f33121m;

    /* renamed from: n */
    private float f33122n;

    /* renamed from: o */
    private float f33123o;

    /* renamed from: p */
    private float f33124p;

    /* renamed from: q */
    private float f33125q;

    /* renamed from: r */
    private View f33126r;

    /* renamed from: s */
    private ViewPager f33127s;

    /* renamed from: t */
    private EnumC6633a f33128t;

    /* renamed from: u */
    private int f33129u;

    /* renamed from: v */
    private int f33130v;

    /* renamed from: w */
    private int f33131w;

    /* renamed from: x */
    private boolean f33132x;

    /* renamed from: y */
    private boolean f33133y;

    /* renamed from: z */
    private int f33134z;

    /* renamed from: com.niming.weipa.widget.scrollableLayout.ScrollableLayout$a */
    /* loaded from: classes2.dex */
    enum EnumC6633a {
        UP,
        DOWN
    }

    /* renamed from: com.niming.weipa.widget.scrollableLayout.ScrollableLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6634b {
        /* renamed from: a */
        void m6054a(int i, int i2);
    }

    /* renamed from: b */
    private int m6058b(int i, int i2) {
        return i - i2;
    }

    public void setOnScrollListener(AbstractC6634b bVar) {
        this.f33107G = bVar;
    }

    public ScrollableHelper getHelper() {
        return this.f33108H;
    }

    public ScrollableLayout(Context context) {
        this(context, null);
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollableLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f33102B = 0;
        this.f33103C = 0;
        this.f33106F = 10;
        this.f33109a = context;
        this.f33108H = new ScrollableHelper();
        this.f33110b = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f33116h = viewConfiguration.getScaledTouchSlop();
        this.f33117i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f33118j = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f33131w = Build.VERSION.SDK_INT;
        setOrientation(1);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        this.f33126r = getChildAt(0);
        View view = this.f33126r;
        if (view != null) {
            measureChildWithMargins(view, i, 0, 0, 0);
            this.f33103C = this.f33126r.getMeasuredHeight();
            this.f33129u = this.f33126r.getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + this.f33103C, 1073741824));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        View view = this.f33126r;
        if (view != null && !view.isClickable()) {
            this.f33126r.setClickable(true);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && (childAt instanceof ViewPager)) {
                this.f33127s = (ViewPager) childAt;
            }
        }
        super.onFinishInflate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int abs = (int) Math.abs(x - this.f33111c);
        int abs2 = (int) Math.abs(y - this.f33112d);
        switch (motionEvent.getAction()) {
            case 0:
                this.f33101A = false;
                this.f33119k = false;
                this.f33120l = motionEvent.getRawX();
                this.f33121m = motionEvent.getRawY();
                this.f33132x = true;
                this.f33133y = true;
                this.f33111c = x;
                this.f33112d = y;
                this.f33113e = x;
                this.f33114f = y;
                this.f33130v = getScrollY();
                m6061a((int) y, this.f33129u, getScrollY());
                m6057c();
                this.f33115g.addMovement(motionEvent);
                this.f33110b.forceFinished(true);
                break;
            case 1:
                if (this.f33133y && abs2 > abs && abs2 > this.f33116h) {
                    this.f33115g.computeCurrentVelocity(1000, this.f33118j);
                    float f = -this.f33115g.getYVelocity();
                    if (Math.abs(f) > this.f33117i) {
                        this.f33128t = f > 0.0f ? EnumC6633a.UP : EnumC6633a.DOWN;
                        if (this.f33128t != EnumC6633a.UP || !m6063a()) {
                            this.f33110b.fling(0, getScrollY(), 0, (int) f, 0, 0, -2147483647, Integer.MAX_VALUE);
                            this.f33110b.computeScrollOffset();
                            this.f33134z = getScrollY();
                            invalidate();
                        }
                    }
                    if (this.f33105E || !m6063a()) {
                        int action = motionEvent.getAction();
                        motionEvent.setAction(3);
                        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                        motionEvent.setAction(action);
                        return dispatchTouchEvent;
                    }
                }
                break;
            case 2:
                if (!this.f33101A) {
                    m6056d();
                    this.f33115g.addMovement(motionEvent);
                    float f2 = this.f33114f - y;
                    if (this.f33132x) {
                        if (abs > this.f33116h && abs > abs2) {
                            this.f33132x = false;
                            this.f33133y = false;
                        } else if (abs2 > this.f33116h && abs2 > abs) {
                            this.f33132x = false;
                            this.f33133y = true;
                        }
                    }
                    if (this.f33133y && abs2 > this.f33116h && abs2 > abs && (!m6063a() || this.f33108H.m6053a())) {
                        ViewPager viewPager = this.f33127s;
                        if (viewPager != null) {
                            viewPager.requestDisallowInterceptTouchEvent(true);
                        }
                        scrollBy(0, (int) (f2 + 0.5d));
                    }
                    this.f33113e = x;
                    this.f33114f = y;
                    this.f33122n = motionEvent.getRawX();
                    this.f33123o = motionEvent.getRawY();
                    this.f33124p = (int) (this.f33122n - this.f33120l);
                    this.f33125q = (int) (this.f33123o - this.f33121m);
                    if (Math.abs(this.f33125q) > this.f33106F && Math.abs(this.f33125q) * 0.1d > Math.abs(this.f33124p)) {
                        this.f33119k = false;
                        break;
                    } else {
                        this.f33119k = true;
                        break;
                    }
                }
                break;
            case 3:
                if (this.f33133y && this.f33105E && (abs > (i = this.f33116h) || abs2 > i)) {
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
    private int m6062a(int i, int i2) {
        Scroller scroller = this.f33110b;
        if (scroller == null) {
            return 0;
        }
        if (this.f33131w >= 14) {
            return (int) scroller.getCurrVelocity();
        }
        return i / i2;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f33110b.computeScrollOffset()) {
            int currY = this.f33110b.getCurrY();
            if (this.f33128t != EnumC6633a.UP) {
                if (this.f33108H.m6053a()) {
                    scrollTo(0, getScrollY() + (currY - this.f33134z));
                    if (this.f33104D <= this.f33102B) {
                        this.f33110b.forceFinished(true);
                        return;
                    }
                }
                invalidate();
            } else if (m6063a()) {
                int finalY = this.f33110b.getFinalY() - currY;
                int b = m6058b(this.f33110b.getDuration(), this.f33110b.timePassed());
                this.f33108H.m6052a(m6062a(finalY, b), finalY, b);
                this.f33110b.forceFinished(true);
                return;
            } else {
                scrollTo(0, currY);
            }
            this.f33134z = currY;
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        int scrollY = getScrollY();
        int i3 = i2 + scrollY;
        int i4 = this.f33103C;
        if (i3 < i4 && i3 > (i4 = this.f33102B)) {
            i4 = i3;
        }
        super.scrollBy(i, i4 - scrollY);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        int i3 = this.f33103C;
        if (i2 < i3 && i2 > (i3 = this.f33102B)) {
            i3 = i2;
        }
        this.f33104D = i3;
        AbstractC6634b bVar = this.f33107G;
        if (bVar != null) {
            bVar.m6054a(i3, this.f33103C);
        }
        super.scrollTo(i, i3);
    }

    /* renamed from: c */
    private void m6057c() {
        VelocityTracker velocityTracker = this.f33115g;
        if (velocityTracker == null) {
            this.f33115g = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* renamed from: d */
    private void m6056d() {
        if (this.f33115g == null) {
            this.f33115g = VelocityTracker.obtain();
        }
    }

    /* renamed from: e */
    private void m6055e() {
        VelocityTracker velocityTracker = this.f33115g;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f33115g = null;
        }
    }

    /* renamed from: a */
    private void m6061a(int i, int i2, int i3) {
        this.f33105E = i + i3 <= i2;
    }

    /* renamed from: a */
    public void m6060a(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f33101A = z;
    }

    /* renamed from: a */
    public boolean m6063a() {
        return this.f33104D == this.f33103C;
    }

    public int getMaxY() {
        return this.f33103C;
    }

    public void setScrollMinY(int i) {
        this.f33106F = i;
    }

    /* renamed from: b */
    public boolean m6059b() {
        return getScrollY() <= 0 && this.f33108H.m6053a() && !this.f33119k;
    }
}
