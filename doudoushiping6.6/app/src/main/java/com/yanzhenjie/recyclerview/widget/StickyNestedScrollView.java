package com.yanzhenjie.recyclerview.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.p019v4.widget.NestedScrollView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class StickyNestedScrollView extends NestedScrollView {

    /* renamed from: a */
    public static final String f55002a = "sticky";

    /* renamed from: b */
    public static final String f55003b = "-nonconstant";

    /* renamed from: c */
    public static final String f55004c = "-hastransparency";

    /* renamed from: d */
    private static final int f55005d = 10;

    /* renamed from: e */
    private ArrayList<View> f55006e;

    /* renamed from: f */
    private View f55007f;

    /* renamed from: g */
    private float f55008g;

    /* renamed from: h */
    private final Runnable f55009h;

    /* renamed from: i */
    private int f55010i;

    /* renamed from: j */
    private boolean f55011j;

    /* renamed from: k */
    private boolean f55012k;

    /* renamed from: l */
    private boolean f55013l;

    /* renamed from: m */
    private int f55014m;

    /* renamed from: n */
    private Drawable f55015n;

    /* renamed from: o */
    private boolean f55016o;

    /* renamed from: p */
    private List<AbstractC17303a> f55017p;

    /* renamed from: com.yanzhenjie.recyclerview.widget.StickyNestedScrollView$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17303a {
        /* renamed from: a */
        void m18833a(View view);

        /* renamed from: b */
        void m18832b(View view);
    }

    public StickyNestedScrollView(Context context) {
        this(context, null);
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842880);
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f55009h = new Runnable() { // from class: com.yanzhenjie.recyclerview.widget.StickyNestedScrollView.1
            @Override // java.lang.Runnable
            public void run() {
                if (StickyNestedScrollView.this.f55007f != null) {
                    StickyNestedScrollView stickyNestedScrollView = StickyNestedScrollView.this;
                    int a = stickyNestedScrollView.m18852a(stickyNestedScrollView.f55007f);
                    StickyNestedScrollView stickyNestedScrollView2 = StickyNestedScrollView.this;
                    int d = stickyNestedScrollView2.m18841d(stickyNestedScrollView2.f55007f);
                    StickyNestedScrollView stickyNestedScrollView3 = StickyNestedScrollView.this;
                    StickyNestedScrollView.this.invalidate(a, d, stickyNestedScrollView3.m18844c(stickyNestedScrollView3.f55007f), (int) (StickyNestedScrollView.this.getScrollY() + StickyNestedScrollView.this.f55007f.getHeight() + StickyNestedScrollView.this.f55008g));
                }
                StickyNestedScrollView.this.postDelayed(this, 16L);
            }
        };
        this.f55014m = 10;
        this.f55016o = true;
        setup();
    }

    public void addOnViewStickyListener(AbstractC17303a aVar) {
        if (this.f55017p == null) {
            this.f55017p = new ArrayList();
        }
        this.f55017p.add(aVar);
    }

    public void removeOnViewStickyListener(AbstractC17303a aVar) {
        List<AbstractC17303a> list = this.f55017p;
        if (list != null) {
            list.remove(aVar);
        }
    }

    /* renamed from: a */
    public void m18853a() {
        List<AbstractC17303a> list = this.f55017p;
        if (list != null) {
            list.clear();
        }
    }

    public void setShadowHeight(int i) {
        this.f55014m = i;
    }

    public void setShadowDrawable(Drawable drawable) {
        this.f55015n = drawable;
    }

    public void setup() {
        this.f55006e = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m18852a(View view) {
        int left = view.getLeft();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            left += view.getLeft();
        }
        return left;
    }

    /* renamed from: b */
    private int m18848b(View view) {
        int top2 = view.getTop();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top2 += view.getTop();
        }
        return top2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int m18844c(View view) {
        int right = view.getRight();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            right += view.getRight();
        }
        return right;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public int m18841d(View view) {
        int bottom = view.getBottom();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            bottom += view.getBottom();
        }
        return bottom;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.f55013l) {
            this.f55012k = true;
        }
        m18840e();
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
        this.f55012k = z;
        this.f55013l = true;
    }

    @Override // android.support.p019v4.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        m18838f(view);
    }

    @Override // android.support.p019v4.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        super.addView(view, i);
        m18838f(view);
    }

    @Override // android.support.p019v4.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        m18838f(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        super.addView(view, i, i2);
        m18838f(view);
    }

    @Override // android.support.p019v4.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        m18838f(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f55007f != null) {
            canvas.save();
            canvas.translate(getPaddingLeft() + this.f55010i, getScrollY() + this.f55008g + (this.f55012k ? getPaddingTop() : 0));
            canvas.clipRect(0.0f, this.f55012k ? -this.f55008g : 0.0f, getWidth() - this.f55010i, this.f55007f.getHeight() + this.f55014m + 1);
            if (this.f55015n != null) {
                this.f55015n.setBounds(0, this.f55007f.getHeight(), this.f55007f.getWidth(), this.f55007f.getHeight() + this.f55014m);
                this.f55015n.draw(canvas);
            }
            canvas.clipRect(0.0f, this.f55012k ? -this.f55008g : 0.0f, getWidth(), this.f55007f.getHeight());
            if (m18836h(this.f55007f).contains(f55004c)) {
                m18834j(this.f55007f);
                this.f55007f.draw(canvas);
                m18835i(this.f55007f);
            } else {
                this.f55007f.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = true;
        if (motionEvent.getAction() == 0) {
            this.f55011j = true;
        }
        if (this.f55011j) {
            this.f55011j = this.f55007f != null;
            if (this.f55011j) {
                if (motionEvent.getY() > this.f55007f.getHeight() + this.f55008g || motionEvent.getX() < m18852a(this.f55007f) || motionEvent.getX() > m18844c(this.f55007f)) {
                    z = false;
                }
                this.f55011j = z;
            }
        } else if (this.f55007f == null) {
            this.f55011j = false;
        }
        if (this.f55011j) {
            motionEvent.offsetLocation(0.0f, ((getScrollY() + this.f55008g) - m18848b(this.f55007f)) * (-1.0f));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.support.p019v4.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f55011j) {
            motionEvent.offsetLocation(0.0f, (getScrollY() + this.f55008g) - m18848b(this.f55007f));
        }
        if (motionEvent.getAction() == 0) {
            this.f55016o = false;
        }
        if (this.f55016o) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(0);
            super.onTouchEvent(obtain);
            this.f55016o = false;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f55016o = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        m18845c();
    }

    /* renamed from: c */
    private void m18845c() {
        float f;
        Iterator<View> it2 = this.f55006e.iterator();
        View view = null;
        View view2 = null;
        while (true) {
            int i = 0;
            if (!it2.hasNext()) {
                break;
            }
            View next = it2.next();
            int b = (m18848b(next) - getScrollY()) + (this.f55012k ? 0 : getPaddingTop());
            if (b <= 0) {
                if (view != null) {
                    int b2 = m18848b(view) - getScrollY();
                    if (!this.f55012k) {
                        i = getPaddingTop();
                    }
                    if (b > b2 + i) {
                    }
                }
                view = next;
            } else {
                if (view2 != null) {
                    int b3 = m18848b(view2) - getScrollY();
                    if (!this.f55012k) {
                        i = getPaddingTop();
                    }
                    if (b < b3 + i) {
                    }
                }
                view2 = next;
            }
        }
        if (view != null) {
            if (view2 == null) {
                f = 0.0f;
            } else {
                f = Math.min(0, ((m18848b(view2) - getScrollY()) + (this.f55012k ? 0 : getPaddingTop())) - view.getHeight());
            }
            this.f55008g = f;
            View view3 = this.f55007f;
            if (view != view3) {
                if (view3 != null) {
                    List<AbstractC17303a> list = this.f55017p;
                    if (list != null) {
                        for (AbstractC17303a aVar : list) {
                            aVar.m18832b(this.f55007f);
                        }
                    }
                    m18842d();
                }
                this.f55010i = m18852a(view);
                m18839e(view);
                List<AbstractC17303a> list2 = this.f55017p;
                if (list2 != null) {
                    for (AbstractC17303a aVar2 : list2) {
                        aVar2.m18833a(this.f55007f);
                    }
                }
            }
        } else if (this.f55007f != null) {
            List<AbstractC17303a> list3 = this.f55017p;
            if (list3 != null) {
                for (AbstractC17303a aVar3 : list3) {
                    aVar3.m18832b(this.f55007f);
                }
            }
            m18842d();
        }
    }

    /* renamed from: e */
    private void m18839e(View view) {
        this.f55007f = view;
        View view2 = this.f55007f;
        if (view2 != null) {
            if (m18836h(view2).contains(f55004c)) {
                m18835i(this.f55007f);
            }
            if (m18836h(this.f55007f).contains(f55003b)) {
                post(this.f55009h);
            }
        }
    }

    /* renamed from: d */
    private void m18842d() {
        if (m18836h(this.f55007f).contains(f55004c)) {
            m18834j(this.f55007f);
        }
        this.f55007f = null;
        removeCallbacks(this.f55009h);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f55009h);
        super.onDetachedFromWindow();
    }

    /* renamed from: b */
    public void m18849b() {
        m18840e();
    }

    /* renamed from: e */
    private void m18840e() {
        if (this.f55007f != null) {
            m18842d();
        }
        this.f55006e.clear();
        m18838f(getChildAt(0));
        m18845c();
        invalidate();
    }

    /* renamed from: f */
    private void m18838f(View view) {
        if (!m18837g(view) && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m18838f(viewGroup.getChildAt(i));
            }
        }
    }

    /* renamed from: g */
    private boolean m18837g(View view) {
        if (!m18836h(view).contains(f55002a)) {
            return false;
        }
        this.f55006e.add(view);
        return true;
    }

    /* renamed from: h */
    private String m18836h(View view) {
        return String.valueOf(view.getTag());
    }

    /* renamed from: i */
    private void m18835i(View view) {
        view.setAlpha(0.0f);
    }

    /* renamed from: j */
    private void m18834j(View view) {
        view.setAlpha(1.0f);
    }
}
