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
public class C3326h extends RecyclerView.AbstractC0673o {

    /* renamed from: a */
    private static final int[] f13643a = {16843284};

    /* renamed from: b */
    private Drawable f13644b;

    /* renamed from: c */
    private int f13645c;

    /* renamed from: d */
    private int f13646d;

    /* renamed from: e */
    private boolean f13647e = false;

    /* renamed from: f */
    private boolean f13648f = false;

    /* renamed from: g */
    private boolean f13649g = false;

    /* renamed from: h */
    private boolean f13650h = true;

    /* renamed from: i */
    private int f13651i = 1;

    public C3326h(Context context, int i, float f, float f2) {
        this.f13644b = new ColorDrawable(i);
        this.f13646d = (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
        this.f13645c = (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: i */
    private void m15258i(Canvas canvas, RecyclerView recyclerView) {
        int m15261l = m15261l(recyclerView);
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) childAt.getLayoutParams();
            int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0674p).leftMargin;
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin + this.f13646d;
            if (i == recyclerView.getChildCount() - 1 && !this.f13647e) {
                right -= this.f13646d;
            }
            if (m15262m(recyclerView, c0674p.mo4192l(), m15261l) && this.f13647e) {
                left -= this.f13646d;
            }
            if (!this.f13648f) {
                if (m15265p(recyclerView, c0674p.mo4192l(), m15261l, recyclerView.getAdapter().getItemCount())) {
                }
            } else if (m15263n(recyclerView, c0674p.mo4192l(), m15261l)) {
                int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0674p).topMargin;
                int i2 = this.f13645c;
                int i3 = top - i2;
                this.f13644b.setBounds(left, i3, right, i2 + i3);
                this.f13644b.draw(canvas);
            }
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin;
            this.f13644b.setBounds(left, bottom, right, this.f13645c + bottom);
            this.f13644b.draw(canvas);
        }
    }

    /* renamed from: j */
    private void m15259j(Canvas canvas, RecyclerView recyclerView) {
        int m15261l = m15261l(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) childAt.getLayoutParams();
            if (this.f13651i == 1) {
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0674p).leftMargin;
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin;
                if (this.f13648f) {
                    if (m15263n(recyclerView, c0674p.mo4192l(), m15261l)) {
                        int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0674p).topMargin;
                        int i2 = this.f13645c;
                        int i3 = top - i2;
                        this.f13644b.setBounds(left, i3, right, i2 + i3);
                        this.f13644b.draw(canvas);
                    }
                } else if (m15265p(recyclerView, c0674p.mo4192l(), m15261l, itemCount)) {
                }
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin;
                this.f13644b.setBounds(left, bottom, right, this.f13645c + bottom);
                this.f13644b.draw(canvas);
            } else {
                int top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0674p).topMargin;
                int bottom2 = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin;
                if (this.f13647e) {
                    if (m15262m(recyclerView, c0674p.mo4192l(), m15261l)) {
                        int left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0674p).leftMargin;
                        int i4 = this.f13646d;
                        int i5 = left2 - i4;
                        this.f13644b.setBounds(i5, top2, i4 + i5, bottom2);
                        this.f13644b.draw(canvas);
                    }
                } else if (m15264o(recyclerView, c0674p.mo4192l(), m15261l, itemCount)) {
                }
                int right2 = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin;
                this.f13644b.setBounds(right2, top2, this.f13646d + right2, bottom2);
                this.f13644b.draw(canvas);
            }
        }
        int i6 = this.f13651i;
        if (i6 == 1) {
            if (!this.f13647e) {
                return;
            }
            int paddingTop = recyclerView.getPaddingTop();
            int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            int paddingLeft = recyclerView.getPaddingLeft();
            this.f13644b.setBounds(paddingLeft, paddingTop, this.f13646d + paddingLeft, height);
            this.f13644b.draw(canvas);
            int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int i7 = this.f13646d;
            int i8 = width - i7;
            this.f13644b.setBounds(i8, paddingTop, i7 + i8, height);
        } else if (i6 != 0 || !this.f13648f) {
            return;
        } else {
            int paddingLeft2 = recyclerView.getPaddingLeft();
            int width2 = recyclerView.getWidth() - recyclerView.getPaddingRight();
            int paddingTop2 = recyclerView.getPaddingTop();
            this.f13644b.setBounds(paddingLeft2, paddingTop2, width2, this.f13645c + paddingTop2);
            this.f13644b.draw(canvas);
            int height2 = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            int i9 = this.f13645c;
            int i10 = height2 - i9;
            this.f13644b.setBounds(paddingLeft2, i10, width2, i9 + i10);
        }
        this.f13644b.draw(canvas);
    }

    /* renamed from: k */
    private void m15260k(Canvas canvas, RecyclerView recyclerView) {
        int m15261l = m15261l(recyclerView);
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.C0674p c0674p = (RecyclerView.C0674p) childAt.getLayoutParams();
            int top = childAt.getTop() - ((ViewGroup.MarginLayoutParams) c0674p).topMargin;
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) c0674p).bottomMargin;
            if (!this.f13647e) {
                if (m15264o(recyclerView, c0674p.mo4192l(), m15261l, recyclerView.getAdapter().getItemCount())) {
                }
            } else if (m15262m(recyclerView, c0674p.mo4192l(), m15261l)) {
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) c0674p).leftMargin;
                int i2 = this.f13646d;
                int i3 = left - i2;
                this.f13644b.setBounds(i3, top, i2 + i3, bottom);
                this.f13644b.draw(canvas);
            }
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) c0674p).rightMargin;
            this.f13644b.setBounds(right, top, this.f13646d + right, bottom);
            this.f13644b.draw(canvas);
        }
    }

    /* renamed from: l */
    private int m15261l(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).mo3668h3();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        return ((StaggeredGridLayoutManager) layoutManager).mo4279D2();
    }

    /* renamed from: m */
    private boolean m15262m(RecyclerView recyclerView, int i, int i2) {
        if (this.f13650h) {
            return this.f13651i == 1 || i == 0;
        }
        GridLayoutManager.AbstractC0642c mo3669l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).mo3669l3();
        return this.f13651i == 1 ? mo3669l3.getSpanIndex(i, i2) == 0 : mo3669l3.getSpanGroupIndex(i, i2) == 0;
    }

    /* renamed from: n */
    private boolean m15263n(RecyclerView recyclerView, int i, int i2) {
        if (this.f13650h) {
            return this.f13651i != 1 || i == 0;
        }
        GridLayoutManager.AbstractC0642c mo3669l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).mo3669l3();
        return this.f13651i == 1 ? mo3669l3.getSpanGroupIndex(i, i2) == 0 : mo3669l3.getSpanIndex(i, i2) == 0;
    }

    /* renamed from: o */
    private boolean m15264o(RecyclerView recyclerView, int i, int i2, int i3) {
        if (this.f13650h) {
            return this.f13651i == 1 || i == i3 - 1;
        }
        GridLayoutManager.AbstractC0642c mo3669l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).mo3669l3();
        int spanIndex = mo3669l3.getSpanIndex(i, i2);
        if (this.f13651i == 1) {
            return spanIndex == i2 + (-1) || i2 == mo3669l3.getSpanSize(i) || i == i3 - 1;
        }
        return mo3669l3.getSpanGroupIndex(i, i2) == mo3669l3.getSpanGroupIndex(i3 - 1, i2);
    }

    /* renamed from: p */
    private boolean m15265p(RecyclerView recyclerView, int i, int i2, int i3) {
        if (this.f13650h) {
            return this.f13651i != 1 || i == i3 - 1;
        }
        GridLayoutManager.AbstractC0642c mo3669l3 = ((GridLayoutManager) recyclerView.getLayoutManager()).mo3669l3();
        int spanIndex = mo3669l3.getSpanIndex(i, i2);
        if (this.f13651i != 1) {
            return spanIndex == i2 + (-1) || i2 == mo3669l3.getSpanSize(i) || i == i3 - 1;
        }
        int i4 = i3 - 1;
        if (mo3669l3.getSpanIndex(i4, i2) != i2 - 1) {
            mo3669l3.getSpanSize(i4);
        }
        return mo3669l3.getSpanGroupIndex(i, i2) == mo3669l3.getSpanGroupIndex(i4, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0673o
    @SuppressLint({"WrongConstant"})
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo4184d(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0) {
        int mo4278C2;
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
            this.f13650h = z2;
            if (z2) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else if (!(layoutManager instanceof GridLayoutManager)) {
                mo4278C2 = ((StaggeredGridLayoutManager) layoutManager).mo4278C2();
                this.f13651i = mo4278C2;
                int m15261l = m15261l(recyclerView);
                int itemCount = recyclerView.getAdapter().getItemCount();
                int mo4192l = ((RecyclerView.C0674p) view.getLayoutParams()).mo4192l();
                boolean m15265p = m15265p(recyclerView, mo4192l, m15261l, itemCount);
                boolean m15264o = m15264o(recyclerView, mo4192l, m15261l, itemCount);
                boolean m15263n = m15263n(recyclerView, mo4192l, m15261l);
                boolean m15262m = m15262m(recyclerView, mo4192l, m15261l);
                if (!this.f13650h) {
                    int i9 = this.f13651i;
                    if (i9 == 1) {
                        i5 = this.f13645c;
                        int i10 = (!m15265p || this.f13648f) ? i5 : 0;
                        if (!m15263n || !this.f13648f) {
                            i5 = 0;
                        }
                        if (this.f13647e) {
                            i8 = this.f13646d;
                            i4 = i10;
                            i3 = i8;
                        } else {
                            i4 = i10;
                            i3 = 0;
                        }
                    } else {
                        if (i9 == 0) {
                            int i11 = this.f13646d;
                            int i12 = (!m15264o || this.f13647e) ? i11 : 0;
                            if (!m15262m || !this.f13647e) {
                                i11 = 0;
                            }
                            if (this.f13648f) {
                                i3 = i12;
                                i4 = this.f13645c;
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
                GridLayoutManager.AbstractC0642c mo3669l3 = ((GridLayoutManager) layoutManager).mo3669l3();
                int spanIndex = mo3669l3.getSpanIndex(mo4192l, m15261l);
                int spanSize = (spanIndex - 1) + mo3669l3.getSpanSize(mo4192l);
                int i13 = this.f13651i;
                if (i13 == 1) {
                    if (this.f13647e) {
                        int i14 = this.f13646d;
                        i6 = ((m15261l - spanIndex) * i14) / m15261l;
                        i7 = i14 * (spanSize + 1);
                    } else {
                        int i15 = this.f13646d;
                        i6 = (spanIndex * i15) / m15261l;
                        i7 = i15 * ((m15261l - spanSize) - 1);
                    }
                    i3 = i7 / m15261l;
                    if (this.f13648f) {
                        if (mo3669l3.getSpanGroupIndex(mo4192l, m15261l) == 0) {
                            i8 = this.f13645c;
                        }
                        i4 = this.f13645c;
                        i5 = i8;
                        i8 = i6;
                    } else {
                        i4 = m15265p ? 0 : this.f13645c;
                        i8 = i6;
                        i5 = 0;
                    }
                } else {
                    if (i13 == 0) {
                        if (this.f13648f) {
                            int i16 = this.f13645c;
                            i = ((m15261l - spanIndex) * i16) / m15261l;
                            i2 = i16 * (spanSize + 1);
                        } else {
                            int i17 = this.f13645c;
                            i = (spanIndex * i17) / m15261l;
                            i2 = i17 * ((m15261l - spanSize) - 1);
                        }
                        int i18 = i2 / m15261l;
                        if (this.f13647e) {
                            if (m15262m) {
                                i8 = this.f13646d;
                            }
                        } else if (m15264o) {
                            i3 = 0;
                            int i19 = i;
                            i4 = i18;
                            i5 = i19;
                        }
                        i3 = this.f13646d;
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
            mo4278C2 = linearLayoutManager.mo3724y2();
            this.f13651i = mo4278C2;
            int m15261l2 = m15261l(recyclerView);
            int itemCount2 = recyclerView.getAdapter().getItemCount();
            int mo4192l2 = ((RecyclerView.C0674p) view.getLayoutParams()).mo4192l();
            boolean m15265p2 = m15265p(recyclerView, mo4192l2, m15261l2, itemCount2);
            boolean m15264o2 = m15264o(recyclerView, mo4192l2, m15261l2, itemCount2);
            boolean m15263n2 = m15263n(recyclerView, mo4192l2, m15261l2);
            boolean m15262m2 = m15262m(recyclerView, mo4192l2, m15261l2);
            if (!this.f13650h) {
            }
            i4 = 0;
            rect.set(i8, i5, i3, i4);
            return;
        }
        throw new IllegalStateException("The LayoutManager must be LinearLayoutManager or it's subclass!!!");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0673o
    /* renamed from: h */
    public void mo4188h(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0) {
        if (this.f13649g) {
            return;
        }
        if (this.f13650h) {
            m15259j(canvas, recyclerView);
            return;
        }
        m15258i(canvas, recyclerView);
        m15260k(canvas, recyclerView);
    }
}
