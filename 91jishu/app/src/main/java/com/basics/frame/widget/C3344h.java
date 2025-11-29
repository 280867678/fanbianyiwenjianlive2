package com.basics.frame.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: com.basics.frame.widget.h */
/* loaded from: classes.dex */
public class C3344h extends RecyclerView.AbstractC0690o {

    /* renamed from: a */
    private static final int[] f13649a = {16843284};

    /* renamed from: b */
    private Drawable f13650b;

    /* renamed from: c */
    private int f13651c;

    /* renamed from: d */
    private int f13652d;

    /* renamed from: e */
    private boolean f13653e = false;

    /* renamed from: f */
    private boolean f13654f = false;

    /* renamed from: g */
    private boolean f13655g = false;

    /* renamed from: h */
    private boolean f13656h = true;

    /* renamed from: i */
    private int f13657i = 1;

    public C3344h(Context context, int i, float f, float f2) {
        this.f13650b = new ColorDrawable(i);
        this.f13652d = (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
        this.f13651c = (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: i */
    private void m14550i(Canvas canvas, RecyclerView recyclerView) {
        int m14547l = m14547l(recyclerView);
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
            int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin;
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin + this.f13652d;
            if (i == recyclerView.getChildCount() - 1 && !this.f13653e) {
                right -= this.f13652d;
            }
            if (m14546m(recyclerView, c0691p.m23531l(), m14547l) && this.f13653e) {
                left -= this.f13652d;
            }
            if (!this.f13654f) {
                if (m14543p(recyclerView, c0691p.m23531l(), m14547l, recyclerView.getAdapter().getItemCount())) {
                }
            } else if (m14545n(recyclerView, c0691p.m23531l(), m14547l)) {
                int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
                int i2 = this.f13651c;
                int i3 = top - i2;
                this.f13650b.setBounds(left, i3, right, i2 + i3);
                this.f13650b.draw(canvas);
            }
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
            this.f13650b.setBounds(left, bottom, right, this.f13651c + bottom);
            this.f13650b.draw(canvas);
        }
    }

    /* renamed from: j */
    private void m14549j(Canvas canvas, RecyclerView recyclerView) {
        int m14547l = m14547l(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
            if (this.f13657i == 1) {
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
                if (this.f13654f) {
                    if (m14545n(recyclerView, c0691p.m23531l(), m14547l)) {
                        int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
                        int i2 = this.f13651c;
                        int i3 = top - i2;
                        this.f13650b.setBounds(left, i3, right, i2 + i3);
                        this.f13650b.draw(canvas);
                    }
                } else if (m14543p(recyclerView, c0691p.m23531l(), m14547l, itemCount)) {
                }
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
                this.f13650b.setBounds(left, bottom, right, this.f13651c + bottom);
                this.f13650b.draw(canvas);
            } else {
                int top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
                int bottom2 = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
                if (this.f13653e) {
                    if (m14546m(recyclerView, c0691p.m23531l(), m14547l)) {
                        int left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin;
                        int i4 = this.f13652d;
                        int i5 = left2 - i4;
                        this.f13650b.setBounds(i5, top2, i4 + i5, bottom2);
                        this.f13650b.draw(canvas);
                    }
                } else if (m14544o(recyclerView, c0691p.m23531l(), m14547l, itemCount)) {
                }
                int right2 = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
                this.f13650b.setBounds(right2, top2, this.f13652d + right2, bottom2);
                this.f13650b.draw(canvas);
            }
        }
        int i6 = this.f13657i;
        if (i6 == 1) {
            if (!this.f13653e) {
                return;
            }
            int paddingTop = recyclerView.getPaddingTop();
            int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            int paddingLeft = recyclerView.getPaddingLeft();
            this.f13650b.setBounds(paddingLeft, paddingTop, this.f13652d + paddingLeft, height);
            this.f13650b.draw(canvas);
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int i7 = this.f13652d;
            int i8 = width - i7;
            this.f13650b.setBounds(i8, paddingTop, i7 + i8, height);
        } else if (i6 != 0 || !this.f13654f) {
            return;
        } else {
            int paddingLeft2 = recyclerView.getPaddingLeft();
            int width2 = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int paddingTop2 = recyclerView.getPaddingTop();
            this.f13650b.setBounds(paddingLeft2, paddingTop2, width2, this.f13651c + paddingTop2);
            this.f13650b.draw(canvas);
            int height2 = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            int i9 = this.f13651c;
            int i10 = height2 - i9;
            this.f13650b.setBounds(paddingLeft2, i10, width2, i9 + i10);
        }
        this.f13650b.draw(canvas);
    }

    /* renamed from: k */
    private void m14548k(Canvas canvas, RecyclerView recyclerView) {
        int m14547l = m14547l(recyclerView);
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
            int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
            if (!this.f13653e) {
                if (m14544o(recyclerView, c0691p.m23531l(), m14547l, recyclerView.getAdapter().getItemCount())) {
                }
            } else if (m14546m(recyclerView, c0691p.m23531l(), m14547l)) {
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin;
                int i2 = this.f13652d;
                int i3 = left - i2;
                this.f13650b.setBounds(i3, top, i2 + i3, bottom);
                this.f13650b.draw(canvas);
            }
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
            this.f13650b.setBounds(right, top, this.f13652d + right, bottom);
            this.f13650b.draw(canvas);
        }
    }

    /* renamed from: l */
    private int m14547l(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).m23885h3();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        return ((StaggeredGridLayoutManager) layoutManager).m23450D2();
    }

    /* renamed from: m */
    private boolean m14546m(RecyclerView recyclerView, int i, int i2) {
        if (this.f13656h) {
            return this.f13657i == 1 || i == 0;
        }
        GridLayoutManager.AbstractC0659c m23881l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).m23881l3();
        return this.f13657i == 1 ? m23881l3.getSpanIndex(i, i2) == 0 : m23881l3.getSpanGroupIndex(i, i2) == 0;
    }

    /* renamed from: n */
    private boolean m14545n(RecyclerView recyclerView, int i, int i2) {
        if (this.f13656h) {
            return this.f13657i != 1 || i == 0;
        }
        GridLayoutManager.AbstractC0659c m23881l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).m23881l3();
        return this.f13657i == 1 ? m23881l3.getSpanGroupIndex(i, i2) == 0 : m23881l3.getSpanIndex(i, i2) == 0;
    }

    /* renamed from: o */
    private boolean m14544o(RecyclerView recyclerView, int i, int i2, int i3) {
        if (this.f13656h) {
            return this.f13657i == 1 || i == i3 - 1;
        }
        GridLayoutManager.AbstractC0659c m23881l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).m23881l3();
        int spanIndex = m23881l3.getSpanIndex(i, i2);
        if (this.f13657i == 1) {
            return spanIndex == i2 + (-1) || i2 == m23881l3.getSpanSize(i) || i == i3 - 1;
        }
        return m23881l3.getSpanGroupIndex(i, i2) == m23881l3.getSpanGroupIndex(i3 - 1, i2);
    }

    /* renamed from: p */
    private boolean m14543p(RecyclerView recyclerView, int i, int i2, int i3) {
        if (this.f13656h) {
            return this.f13657i != 1 || i == i3 - 1;
        }
        GridLayoutManager.AbstractC0659c m23881l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).m23881l3();
        int spanIndex = m23881l3.getSpanIndex(i, i2);
        if (this.f13657i != 1) {
            return spanIndex == i2 + (-1) || i2 == m23881l3.getSpanSize(i) || i == i3 - 1;
        }
        int i4 = i3 - 1;
        if (m23881l3.getSpanIndex(i4, i2) != i2 - 1) {
            m23881l3.getSpanSize(i4);
        }
        return m23881l3.getSpanGroupIndex(i, i2) == m23881l3.getSpanGroupIndex(i4, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    @SuppressLint({"WrongConstant"})
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7403d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        int m23451C2;
        LinearLayoutManager linearLayoutManager;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        boolean z = layoutManager instanceof LinearLayoutManager;
        if (z) {
            int i8 = 0;
            boolean z2 = z && !(layoutManager instanceof GridLayoutManager);
            this.f13656h = z2;
            if (z2) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else if (!(layoutManager instanceof GridLayoutManager)) {
                m23451C2 = ((StaggeredGridLayoutManager) layoutManager).m23451C2();
                this.f13657i = m23451C2;
                int m14547l = m14547l(recyclerView);
                int itemCount = recyclerView.getAdapter().getItemCount();
                int m23531l = ((RecyclerView.C0691p) view.getLayoutParams()).m23531l();
                boolean m14543p = m14543p(recyclerView, m23531l, m14547l, itemCount);
                boolean m14544o = m14544o(recyclerView, m23531l, m14547l, itemCount);
                boolean m14545n = m14545n(recyclerView, m23531l, m14547l);
                boolean m14546m = m14546m(recyclerView, m23531l, m14547l);
                if (!this.f13656h) {
                    int i9 = this.f13657i;
                    if (i9 == 1) {
                        i5 = this.f13651c;
                        int i10 = (!m14543p || this.f13654f) ? i5 : 0;
                        if (!m14545n || !this.f13654f) {
                            i5 = 0;
                        }
                        if (this.f13653e) {
                            i8 = this.f13652d;
                            i4 = i10;
                            i3 = i8;
                        } else {
                            i4 = i10;
                            i3 = 0;
                        }
                    } else {
                        if (i9 == 0) {
                            int i11 = this.f13652d;
                            int i12 = (!m14544o || this.f13653e) ? i11 : 0;
                            if (!m14546m || !this.f13653e) {
                                i11 = 0;
                            }
                            if (this.f13654f) {
                                i3 = i12;
                                i4 = this.f13651c;
                                i8 = i11;
                                i5 = i4;
                            } else {
                                i8 = i11;
                                i3 = i12;
                                i5 = 0;
                            }
                        }
                        i5 = 0;
                        i3 = 0;
                    }
                    rect.set(i8, i5, i3, i4);
                    return;
                }
                GridLayoutManager.AbstractC0659c m23881l3 = ((GridLayoutManager) layoutManager).m23881l3();
                int spanIndex = m23881l3.getSpanIndex(m23531l, m14547l);
                int spanSize = (spanIndex - 1) + m23881l3.getSpanSize(m23531l);
                int i13 = this.f13657i;
                if (i13 == 1) {
                    if (this.f13653e) {
                        int i14 = this.f13652d;
                        i6 = ((m14547l - spanIndex) * i14) / m14547l;
                        i7 = i14 * (spanSize + 1);
                    } else {
                        int i15 = this.f13652d;
                        i6 = (spanIndex * i15) / m14547l;
                        i7 = i15 * ((m14547l - spanSize) - 1);
                    }
                    i3 = i7 / m14547l;
                    if (this.f13654f) {
                        if (m23881l3.getSpanGroupIndex(m23531l, m14547l) == 0) {
                            i8 = this.f13651c;
                        }
                        i4 = this.f13651c;
                        i5 = i8;
                        i8 = i6;
                    } else {
                        i4 = m14543p ? 0 : this.f13651c;
                        i8 = i6;
                        i5 = 0;
                    }
                } else {
                    if (i13 == 0) {
                        if (this.f13654f) {
                            int i16 = this.f13651c;
                            i = ((m14547l - spanIndex) * i16) / m14547l;
                            i2 = i16 * (spanSize + 1);
                        } else {
                            int i17 = this.f13651c;
                            i = (spanIndex * i17) / m14547l;
                            i2 = i17 * ((m14547l - spanSize) - 1);
                        }
                        int i18 = i2 / m14547l;
                        if (this.f13653e) {
                            if (m14546m) {
                                i8 = this.f13652d;
                            }
                        } else if (m14544o) {
                            i3 = 0;
                            int i19 = i;
                            i4 = i18;
                            i5 = i19;
                        }
                        i3 = this.f13652d;
                        int i192 = i;
                        i4 = i18;
                        i5 = i192;
                    }
                    i5 = 0;
                    i3 = 0;
                }
                rect.set(i8, i5, i3, i4);
                return;
                i4 = 0;
                rect.set(i8, i5, i3, i4);
                return;
            } else {
                linearLayoutManager = (GridLayoutManager) layoutManager;
            }
            m23451C2 = linearLayoutManager.m23823y2();
            this.f13657i = m23451C2;
            int m14547l2 = m14547l(recyclerView);
            int itemCount2 = recyclerView.getAdapter().getItemCount();
            int m23531l2 = ((RecyclerView.C0691p) view.getLayoutParams()).m23531l();
            boolean m14543p2 = m14543p(recyclerView, m23531l2, m14547l2, itemCount2);
            boolean m14544o2 = m14544o(recyclerView, m23531l2, m14547l2, itemCount2);
            boolean m14545n2 = m14545n(recyclerView, m23531l2, m14547l2);
            boolean m14546m2 = m14546m(recyclerView, m23531l2, m14547l2);
            if (!this.f13656h) {
            }
            i4 = 0;
            rect.set(i8, i5, i3, i4);
            return;
        }
        throw new IllegalStateException("The LayoutManager must be LinearLayoutManager or it's subclass!!!");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: h */
    public void mo7402h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        if (this.f13655g) {
            return;
        }
        if (this.f13656h) {
            m14549j(canvas, recyclerView);
            return;
        }
        m14550i(canvas, recyclerView);
        m14548k(canvas, recyclerView);
    }
}
