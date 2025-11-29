package com.slzhibo.library.p018ui.view.widget.swipeview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.R$styleable;
import java.util.ArrayList;

/* renamed from: com.slzhibo.library.ui.view.widget.swipeview.EasySwipeMenuLayout */
/* loaded from: classes2.dex */
public class EasySwipeMenuLayout extends ViewGroup {

    /* renamed from: t */
    public static EasySwipeMenuLayout f9459t;

    /* renamed from: u */
    public static State f9460u;

    /* renamed from: b */
    public final ArrayList<View> f9461b;

    /* renamed from: c */
    public int f9462c;

    /* renamed from: d */
    public int f9463d;

    /* renamed from: e */
    public int f9464e;

    /* renamed from: f */
    public View f9465f;

    /* renamed from: g */
    public View f9466g;

    /* renamed from: h */
    public View f9467h;

    /* renamed from: i */
    public ViewGroup.MarginLayoutParams f9468i;

    /* renamed from: j */
    public boolean f9469j;

    /* renamed from: k */
    public PointF f9470k;

    /* renamed from: l */
    public PointF f9471l;

    /* renamed from: m */
    public float f9472m;

    /* renamed from: n */
    public boolean f9473n;

    /* renamed from: o */
    public boolean f9474o;

    /* renamed from: p */
    public int f9475p;

    /* renamed from: q */
    public Scroller f9476q;

    /* renamed from: r */
    public float f9477r;

    /* renamed from: s */
    public State f9478s;

    public EasySwipeMenuLayout(Context context) {
        this(context, null);
    }

    public static State getStateCache() {
        return f9460u;
    }

    public static EasySwipeMenuLayout getViewCache() {
        return f9459t;
    }

    /* renamed from: a */
    public final void m13267a(Context context, AttributeSet attributeSet, int i) {
        this.f9475p = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f9476q = new Scroller(context);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.EasySwipeMenuLayout, i, 0);
        try {
            try {
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i2 = 0; i2 < indexCount; i2++) {
                    int index = obtainStyledAttributes.getIndex(i2);
                    if (index == R$styleable.EasySwipeMenuLayout_leftMenuView) {
                        this.f9462c = obtainStyledAttributes.getResourceId(R$styleable.EasySwipeMenuLayout_leftMenuView, -1);
                    } else if (index == R$styleable.EasySwipeMenuLayout_rightMenuView) {
                        this.f9463d = obtainStyledAttributes.getResourceId(R$styleable.EasySwipeMenuLayout_rightMenuView, -1);
                    } else if (index == R$styleable.EasySwipeMenuLayout_contentView) {
                        this.f9464e = obtainStyledAttributes.getResourceId(R$styleable.EasySwipeMenuLayout_contentView, -1);
                    } else if (index == R$styleable.EasySwipeMenuLayout_canLeftSwipe) {
                        this.f9473n = obtainStyledAttributes.getBoolean(R$styleable.EasySwipeMenuLayout_canLeftSwipe, true);
                    } else if (index == R$styleable.EasySwipeMenuLayout_canRightSwipe) {
                        this.f9474o = obtainStyledAttributes.getBoolean(R$styleable.EasySwipeMenuLayout_canRightSwipe, true);
                    } else if (index == R$styleable.EasySwipeMenuLayout_fraction) {
                        this.f9472m = obtainStyledAttributes.getFloat(R$styleable.EasySwipeMenuLayout_fraction, 0.5f);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f9476q.computeScrollOffset()) {
            scrollTo(this.f9476q.getCurrX(), this.f9476q.getCurrY());
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
        if (r0 != 3) goto L_0x0138;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.widget.swipeview.EasySwipeMenuLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public float getFraction() {
        return this.f9472m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EasySwipeMenuLayout easySwipeMenuLayout = f9459t;
        if (this == easySwipeMenuLayout) {
            easySwipeMenuLayout.m13266a(f9460u);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        EasySwipeMenuLayout easySwipeMenuLayout = f9459t;
        if (this == easySwipeMenuLayout) {
            easySwipeMenuLayout.m13266a(State.CLOSE);
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000d, code lost:
        if (r0 != 3) goto L_0x0029;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r0 = r4.getAction()
            if (r0 == 0) goto L_0x0029
            r1 = 1
            if (r0 == r1) goto L_0x001e
            r2 = 2
            if (r0 == r2) goto L_0x0010
            r2 = 3
            if (r0 == r2) goto L_0x001e
            goto L_0x0029
        L_0x0010:
            float r0 = r3.f9477r
            float r0 = java.lang.Math.abs(r0)
            int r2 = r3.f9475p
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0029
            return r1
        L_0x001e:
            boolean r0 = r3.f9469j
            if (r0 == 0) goto L_0x0029
            r4 = 0
            r3.f9469j = r4
            r4 = 0
            r3.f9477r = r4
            return r1
        L_0x0029:
            boolean r4 = super.onInterceptTouchEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.p018ui.view.widget.swipeview.EasySwipeMenuLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft() + 0;
        getPaddingLeft();
        int paddingTop = getPaddingTop() + 0;
        getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (this.f9465f == null && childAt.getId() == this.f9462c) {
                this.f9465f = childAt;
                this.f9465f.setClickable(true);
            } else if (this.f9466g == null && childAt.getId() == this.f9463d) {
                this.f9466g = childAt;
                this.f9466g.setClickable(true);
            } else if (this.f9467h == null && childAt.getId() == this.f9464e) {
                this.f9467h = childAt;
                this.f9467h.setClickable(true);
            }
        }
        View view = this.f9467h;
        if (view != null) {
            this.f9468i = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = this.f9468i;
            int i6 = marginLayoutParams.topMargin + paddingTop;
            int i7 = marginLayoutParams.leftMargin;
            this.f9467h.layout(paddingLeft + i7, i6, paddingLeft + i7 + this.f9467h.getMeasuredWidth(), this.f9467h.getMeasuredHeight() + i6);
        }
        View view2 = this.f9465f;
        if (view2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int i8 = marginLayoutParams2.topMargin + paddingTop;
            int i9 = marginLayoutParams2.rightMargin;
            this.f9465f.layout((0 - this.f9465f.getMeasuredWidth()) + marginLayoutParams2.leftMargin + i9, i8, 0 - i9, this.f9465f.getMeasuredHeight() + i8);
        }
        View view3 = this.f9466g;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            int i10 = paddingTop + marginLayoutParams3.topMargin;
            int right = this.f9467h.getRight() + this.f9468i.rightMargin + marginLayoutParams3.leftMargin;
            this.f9466g.layout(right, i10, this.f9466g.getMeasuredWidth() + right, this.f9466g.getMeasuredHeight() + i10);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        setClickable(true);
        int childCount = getChildCount();
        boolean z = (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) ? false : true;
        this.f9461b.clear();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                int max = Math.max(i6, childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                int max2 = Math.max(i7, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                i5 = ViewGroup.combineMeasuredStates(i5, childAt.getMeasuredState());
                if (z && (marginLayoutParams.width == -1 || marginLayoutParams.height == -1)) {
                    this.f9461b.add(childAt);
                }
                i6 = max;
                i7 = max2;
            }
        }
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(i6, getSuggestedMinimumWidth()), i, i5), ViewGroup.resolveSizeAndState(Math.max(i7, getSuggestedMinimumHeight()), i2, i5 << 16));
        int size = this.f9461b.size();
        if (size > 1) {
            for (int i9 = 0; i9 < size; i9++) {
                View view = this.f9461b.get(i9);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (marginLayoutParams2.width == -1) {
                    i3 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredWidth() - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin), AntiCollisionHashMap.MAXIMUM_CAPACITY);
                } else {
                    i3 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, marginLayoutParams2.width);
                }
                if (marginLayoutParams2.height == -1) {
                    i4 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredHeight() - marginLayoutParams2.topMargin) - marginLayoutParams2.bottomMargin), AntiCollisionHashMap.MAXIMUM_CAPACITY);
                } else {
                    i4 = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin, marginLayoutParams2.height);
                }
                view.measure(i3, i4);
            }
        }
    }

    public void setCanLeftSwipe(boolean z) {
        this.f9473n = z;
    }

    public void setCanRightSwipe(boolean z) {
        this.f9474o = z;
    }

    public void setFraction(float f) {
        this.f9472m = f;
    }

    public EasySwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EasySwipeMenuLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9461b = new ArrayList<>(1);
        this.f9472m = 0.3f;
        this.f9473n = true;
        this.f9474o = true;
        m13267a(context, attributeSet, i);
    }

    /* renamed from: a */
    public final void m13266a(State state) {
        if (state == State.LEFTOPEN) {
            this.f9476q.startScroll(getScrollX(), 0, this.f9465f.getLeft() - getScrollX(), 0);
            f9459t = this;
            f9460u = state;
        } else if (state == State.RIGHTOPEN) {
            f9459t = this;
            this.f9476q.startScroll(getScrollX(), 0, ((this.f9466g.getRight() - this.f9467h.getRight()) - this.f9468i.rightMargin) - getScrollX(), 0);
            f9460u = state;
        } else {
            this.f9476q.startScroll(getScrollX(), 0, -getScrollX(), 0);
            f9459t = null;
            f9460u = null;
        }
        invalidate();
    }

    /* renamed from: a */
    public final State m13268a(int i) {
        View view;
        View view2;
        if (this.f9475p >= Math.abs(this.f9477r)) {
            return f9460u;
        }
        Log.i("EasySwipeMenuLayout", ">>>finalyDistanceX:" + this.f9477r);
        float f = this.f9477r;
        if (f < 0.0f) {
            if (getScrollX() < 0 && (view2 = this.f9465f) != null && Math.abs(view2.getWidth() * this.f9472m) < Math.abs(getScrollX())) {
                return State.LEFTOPEN;
            }
            if (getScrollX() > 0 && this.f9466g != null) {
                return State.CLOSE;
            }
        } else if (f > 0.0f) {
            if (getScrollX() > 0 && (view = this.f9466g) != null && Math.abs(view.getWidth() * this.f9472m) < Math.abs(getScrollX())) {
                return State.RIGHTOPEN;
            }
            if (getScrollX() < 0 && this.f9465f != null) {
                return State.CLOSE;
            }
        }
        return State.CLOSE;
    }
}
