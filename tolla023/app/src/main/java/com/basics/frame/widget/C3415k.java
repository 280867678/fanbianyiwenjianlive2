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

/* renamed from: com.basics.frame.widget.k */
/* loaded from: classes.dex */
public class C3415k extends RecyclerView.AbstractC0690o {

    /* renamed from: a */
    private static final int[] f13814a = {16843284};

    /* renamed from: b */
    private Drawable f13815b;

    /* renamed from: c */
    private int f13816c;

    /* renamed from: d */
    private int f13817d;

    /* renamed from: e */
    private boolean f13818e = false;

    /* renamed from: f */
    private boolean f13819f = false;

    /* renamed from: g */
    private boolean f13820g = false;

    /* renamed from: h */
    private boolean f13821h = true;

    /* renamed from: i */
    private int f13822i = 1;

    public C3415k(Context context, int i, float f, float f2) {
        this.f13815b = new ColorDrawable(i);
        this.f13817d = (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
        this.f13816c = (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: i */
    private void m15474i(Canvas canvas, RecyclerView recyclerView) {
        int m15471l = m15471l(recyclerView);
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
            int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin;
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin + this.f13817d;
            if (i == recyclerView.getChildCount() - 1 && !this.f13818e) {
                right -= this.f13817d;
            }
            if (m15470m(recyclerView, c0691p.m24565n(), m15471l) && this.f13818e) {
                left -= this.f13817d;
            }
            if (!this.f13819f) {
                if (m15467p(recyclerView, c0691p.m24565n(), m15471l, recyclerView.getAdapter().getItemCount())) {
                }
            } else if (m15469n(recyclerView, c0691p.m24565n(), m15471l)) {
                int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
                int i2 = this.f13816c;
                int i3 = top - i2;
                this.f13815b.setBounds(left, i3, right, i2 + i3);
                this.f13815b.draw(canvas);
            }
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
            this.f13815b.setBounds(left, bottom, right, this.f13816c + bottom);
            this.f13815b.draw(canvas);
        }
    }

    /* renamed from: j */
    private void m15473j(Canvas canvas, RecyclerView recyclerView) {
        int m15471l = m15471l(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
            if (this.f13822i == 1) {
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
                if (this.f13819f) {
                    if (m15469n(recyclerView, c0691p.m24565n(), m15471l)) {
                        int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
                        int i2 = this.f13816c;
                        int i3 = top - i2;
                        this.f13815b.setBounds(left, i3, right, i2 + i3);
                        this.f13815b.draw(canvas);
                    }
                } else if (m15467p(recyclerView, c0691p.m24565n(), m15471l, itemCount)) {
                }
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
                this.f13815b.setBounds(left, bottom, right, this.f13816c + bottom);
                this.f13815b.draw(canvas);
            } else {
                int top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
                int bottom2 = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
                if (this.f13818e) {
                    if (m15470m(recyclerView, c0691p.m24565n(), m15471l)) {
                        int left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin;
                        int i4 = this.f13817d;
                        int i5 = left2 - i4;
                        this.f13815b.setBounds(i5, top2, i4 + i5, bottom2);
                        this.f13815b.draw(canvas);
                    }
                } else if (m15468o(recyclerView, c0691p.m24565n(), m15471l, itemCount)) {
                }
                int right2 = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
                this.f13815b.setBounds(right2, top2, this.f13817d + right2, bottom2);
                this.f13815b.draw(canvas);
            }
        }
        int i6 = this.f13822i;
        if (i6 == 1) {
            if (!this.f13818e) {
                return;
            }
            int paddingTop = recyclerView.getPaddingTop();
            int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            int paddingLeft = recyclerView.getPaddingLeft();
            this.f13815b.setBounds(paddingLeft, paddingTop, this.f13817d + paddingLeft, height);
            this.f13815b.draw(canvas);
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int i7 = this.f13817d;
            int i8 = width - i7;
            this.f13815b.setBounds(i8, paddingTop, i7 + i8, height);
        } else if (i6 != 0 || !this.f13819f) {
            return;
        } else {
            int paddingLeft2 = recyclerView.getPaddingLeft();
            int width2 = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int paddingTop2 = recyclerView.getPaddingTop();
            this.f13815b.setBounds(paddingLeft2, paddingTop2, width2, this.f13816c + paddingTop2);
            this.f13815b.draw(canvas);
            int height2 = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            int i9 = this.f13816c;
            int i10 = height2 - i9;
            this.f13815b.setBounds(paddingLeft2, i10, width2, i9 + i10);
        }
        this.f13815b.draw(canvas);
    }

    /* renamed from: k */
    private void m15472k(Canvas canvas, RecyclerView recyclerView) {
        int m15471l = m15471l(recyclerView);
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0691p c0691p = (RecyclerView.C0691p) childAt.getLayoutParams();
            int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0691p).topMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0691p).bottomMargin;
            if (!this.f13818e) {
                if (m15468o(recyclerView, c0691p.m24565n(), m15471l, recyclerView.getAdapter().getItemCount())) {
                }
            } else if (m15470m(recyclerView, c0691p.m24565n(), m15471l)) {
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0691p).leftMargin;
                int i2 = this.f13817d;
                int i3 = left - i2;
                this.f13815b.setBounds(i3, top, i2 + i3, bottom);
                this.f13815b.draw(canvas);
            }
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0691p).rightMargin;
            this.f13815b.setBounds(right, top, this.f13817d + right, bottom);
            this.f13815b.draw(canvas);
        }
    }

    /* renamed from: l */
    private int m15471l(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).m24920h3();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        return ((StaggeredGridLayoutManager) layoutManager).m24484D2();
    }

    /* renamed from: m */
    private boolean m15470m(RecyclerView recyclerView, int i, int i2) {
        if (this.f13821h) {
            return this.f13822i == 1 || i == 0;
        }
        GridLayoutManager.AbstractC0659c m24916l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).m24916l3();
        return this.f13822i == 1 ? m24916l3.getSpanIndex(i, i2) == 0 : m24916l3.getSpanGroupIndex(i, i2) == 0;
    }

    /* renamed from: n */
    private boolean m15469n(RecyclerView recyclerView, int i, int i2) {
        if (this.f13821h) {
            return this.f13822i != 1 || i == 0;
        }
        GridLayoutManager.AbstractC0659c m24916l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).m24916l3();
        return this.f13822i == 1 ? m24916l3.getSpanGroupIndex(i, i2) == 0 : m24916l3.getSpanIndex(i, i2) == 0;
    }

    /* renamed from: o */
    private boolean m15468o(RecyclerView recyclerView, int i, int i2, int i3) {
        if (this.f13821h) {
            return this.f13822i == 1 || i == i3 - 1;
        }
        GridLayoutManager.AbstractC0659c m24916l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).m24916l3();
        int spanIndex = m24916l3.getSpanIndex(i, i2);
        if (this.f13822i == 1) {
            return spanIndex == i2 + (-1) || i2 == m24916l3.getSpanSize(i) || i == i3 - 1;
        }
        return m24916l3.getSpanGroupIndex(i, i2) == m24916l3.getSpanGroupIndex(i3 - 1, i2);
    }

    /* renamed from: p */
    private boolean m15467p(RecyclerView recyclerView, int i, int i2, int i3) {
        if (this.f13821h) {
            return this.f13822i != 1 || i == i3 - 1;
        }
        GridLayoutManager.AbstractC0659c m24916l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).m24916l3();
        int spanIndex = m24916l3.getSpanIndex(i, i2);
        if (this.f13822i != 1) {
            return spanIndex == i2 + (-1) || i2 == m24916l3.getSpanSize(i) || i == i3 - 1;
        }
        int i4 = i3 - 1;
        if (m24916l3.getSpanIndex(i4, i2) != i2 - 1) {
            m24916l3.getSpanSize(i4);
        }
        return m24916l3.getSpanGroupIndex(i, i2) == m24916l3.getSpanGroupIndex(i4, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    @SuppressLint({"WrongConstant"})
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo8193d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        int m24485C2;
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
            this.f13821h = z2;
            if (z2) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else if (!(layoutManager instanceof GridLayoutManager)) {
                m24485C2 = ((StaggeredGridLayoutManager) layoutManager).m24485C2();
                this.f13822i = m24485C2;
                int m15471l = m15471l(recyclerView);
                int itemCount = recyclerView.getAdapter().getItemCount();
                int m24565n = ((RecyclerView.C0691p) view.getLayoutParams()).m24565n();
                boolean m15467p = m15467p(recyclerView, m24565n, m15471l, itemCount);
                boolean m15468o = m15468o(recyclerView, m24565n, m15471l, itemCount);
                boolean m15469n = m15469n(recyclerView, m24565n, m15471l);
                boolean m15470m = m15470m(recyclerView, m24565n, m15471l);
                if (!this.f13821h) {
                    int i9 = this.f13822i;
                    if (i9 == 1) {
                        i5 = this.f13816c;
                        int i10 = (!m15467p || this.f13819f) ? i5 : 0;
                        if (!m15469n || !this.f13819f) {
                            i5 = 0;
                        }
                        if (this.f13818e) {
                            i8 = this.f13817d;
                            i4 = i10;
                            i3 = i8;
                        } else {
                            i4 = i10;
                            i3 = 0;
                        }
                    } else {
                        if (i9 == 0) {
                            int i11 = this.f13817d;
                            int i12 = (!m15468o || this.f13818e) ? i11 : 0;
                            if (!m15470m || !this.f13818e) {
                                i11 = 0;
                            }
                            if (this.f13819f) {
                                i3 = i12;
                                i4 = this.f13816c;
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
                GridLayoutManager.AbstractC0659c m24916l3 = ((GridLayoutManager) layoutManager).m24916l3();
                int spanIndex = m24916l3.getSpanIndex(m24565n, m15471l);
                int spanSize = (spanIndex - 1) + m24916l3.getSpanSize(m24565n);
                int i13 = this.f13822i;
                if (i13 == 1) {
                    if (this.f13818e) {
                        int i14 = this.f13817d;
                        i6 = ((m15471l - spanIndex) * i14) / m15471l;
                        i7 = i14 * (spanSize + 1);
                    } else {
                        int i15 = this.f13817d;
                        i6 = (spanIndex * i15) / m15471l;
                        i7 = i15 * ((m15471l - spanSize) - 1);
                    }
                    i3 = i7 / m15471l;
                    if (this.f13819f) {
                        if (m24916l3.getSpanGroupIndex(m24565n, m15471l) == 0) {
                            i8 = this.f13816c;
                        }
                        i4 = this.f13816c;
                        i5 = i8;
                        i8 = i6;
                    } else {
                        i4 = m15467p ? 0 : this.f13816c;
                        i8 = i6;
                        i5 = 0;
                    }
                } else {
                    if (i13 == 0) {
                        if (this.f13819f) {
                            int i16 = this.f13816c;
                            i = ((m15471l - spanIndex) * i16) / m15471l;
                            i2 = i16 * (spanSize + 1);
                        } else {
                            int i17 = this.f13816c;
                            i = (spanIndex * i17) / m15471l;
                            i2 = i17 * ((m15471l - spanSize) - 1);
                        }
                        int i18 = i2 / m15471l;
                        if (this.f13818e) {
                            if (m15470m) {
                                i8 = this.f13817d;
                            }
                        } else if (m15468o) {
                            i3 = 0;
                            int i19 = i;
                            i4 = i18;
                            i5 = i19;
                        }
                        i3 = this.f13817d;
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
            m24485C2 = linearLayoutManager.m24858y2();
            this.f13822i = m24485C2;
            int m15471l2 = m15471l(recyclerView);
            int itemCount2 = recyclerView.getAdapter().getItemCount();
            int m24565n2 = ((RecyclerView.C0691p) view.getLayoutParams()).m24565n();
            boolean m15467p2 = m15467p(recyclerView, m24565n2, m15471l2, itemCount2);
            boolean m15468o2 = m15468o(recyclerView, m24565n2, m15471l2, itemCount2);
            boolean m15469n2 = m15469n(recyclerView, m24565n2, m15471l2);
            boolean m15470m2 = m15470m(recyclerView, m24565n2, m15471l2);
            if (!this.f13821h) {
            }
            i4 = 0;
            rect.set(i8, i5, i3, i4);
            return;
        }
        throw new IllegalStateException("The LayoutManager must be LinearLayoutManager or it's subclass!!!");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0690o
    /* renamed from: h */
    public void mo8192h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0) {
        if (this.f13820g) {
            return;
        }
        if (this.f13821h) {
            m15473j(canvas, recyclerView);
            return;
        }
        m15474i(canvas, recyclerView);
        m15472k(canvas, recyclerView);
    }
}
