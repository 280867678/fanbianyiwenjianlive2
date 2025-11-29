package com.slzhibo.library.p018ui.view.widget.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexLine;

/* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxItemDecoration */
/* loaded from: classes2.dex */
public class FlexboxItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: c */
    public static final int[] f8543c = {16843284};

    /* renamed from: a */
    public Drawable f8544a;

    /* renamed from: b */
    public int f8545b;

    public FlexboxItemDecoration(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f8543c);
        this.f8544a = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setOrientation(3);
    }

    /* renamed from: a */
    public final void m14041a(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List<FlexLine> list) {
        if (list.size() != 0 && flexboxLayoutManager.m13987e(i) != 0) {
            if (flexboxLayoutManager.mo2216a()) {
                if (!m14044a()) {
                    rect.top = 0;
                    rect.bottom = 0;
                    return;
                }
                rect.top = this.f8544a.getIntrinsicHeight();
                rect.bottom = 0;
            } else if (m14039b()) {
                if (flexboxLayoutManager.m13988e()) {
                    rect.right = this.f8544a.getIntrinsicWidth();
                    rect.left = 0;
                    return;
                }
                rect.left = this.f8544a.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    /* renamed from: b */
    public final void m14038b(Canvas canvas, RecyclerView recyclerView) {
        int i;
        int i2;
        int i3;
        int i4;
        int bottom;
        int i5;
        if (m14039b()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = recyclerView.getChildAt(i6);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexboxLayoutManager.m13988e()) {
                    i2 = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                    i = this.f8544a.getIntrinsicWidth() + i2;
                } else {
                    i = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    i2 = i - this.f8544a.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.mo2216a()) {
                    i3 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    bottom = childAt.getBottom();
                    i5 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else if (flexDirection == 3) {
                    int min = Math.min(childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.f8544a.getIntrinsicHeight(), bottom2);
                    i3 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i4 = min;
                    this.f8544a.setBounds(i2, i3, i, i4);
                    this.f8544a.draw(canvas);
                } else {
                    i3 = Math.max((childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f8544a.getIntrinsicHeight(), top);
                    bottom = childAt.getBottom();
                    i5 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                i4 = bottom + i5;
                this.f8544a.setBounds(i2, i3, i, i4);
                this.f8544a.draw(canvas);
            }
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != 0) {
            if (m14044a() || m14039b()) {
                FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
                List<FlexLine> d = flexboxLayoutManager.m13992d();
                m14040a(rect, childAdapterPosition, flexboxLayoutManager, d, flexboxLayoutManager.getFlexDirection());
                m14041a(rect, childAdapterPosition, flexboxLayoutManager, d);
                return;
            }
            rect.set(0, 0, 0, 0);
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        m14042a(canvas, recyclerView);
        m14038b(canvas, recyclerView);
    }

    public void setDrawable(Drawable drawable) {
        if (drawable != null) {
            this.f8544a = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void setOrientation(int i) {
        this.f8545b = i;
    }

    /* renamed from: a */
    public final void m14040a(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List<FlexLine> list, int i2) {
        if (!m14043a(i, list, flexboxLayoutManager)) {
            if (flexboxLayoutManager.mo2216a()) {
                if (!m14039b()) {
                    rect.left = 0;
                    rect.right = 0;
                } else if (flexboxLayoutManager.m13988e()) {
                    rect.right = this.f8544a.getIntrinsicWidth();
                    rect.left = 0;
                } else {
                    rect.left = this.f8544a.getIntrinsicWidth();
                    rect.right = 0;
                }
            } else if (!m14044a()) {
                rect.top = 0;
                rect.bottom = 0;
            } else if (i2 == 3) {
                rect.bottom = this.f8544a.getIntrinsicHeight();
                rect.top = 0;
            } else {
                rect.top = this.f8544a.getIntrinsicHeight();
                rect.bottom = 0;
            }
        }
    }

    /* renamed from: b */
    public final boolean m14039b() {
        return (this.f8545b & 2) > 0;
    }

    /* renamed from: a */
    public final void m14042a(Canvas canvas, RecyclerView recyclerView) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (m14044a()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = recyclerView.getChildAt(i7);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    i2 = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    i = this.f8544a.getIntrinsicHeight() + i2;
                } else {
                    i = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i2 = i - this.f8544a.getIntrinsicHeight();
                }
                if (!flexboxLayoutManager.mo2216a()) {
                    i3 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    i6 = childAt.getRight();
                    i5 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                } else if (flexboxLayoutManager.m13988e()) {
                    int min = Math.min(childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + this.f8544a.getIntrinsicWidth(), right);
                    i3 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    i4 = min;
                    this.f8544a.setBounds(i3, i2, i4, i);
                    this.f8544a.draw(canvas);
                } else {
                    i3 = Math.max((childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f8544a.getIntrinsicWidth(), left);
                    i6 = childAt.getRight();
                    i5 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                }
                i4 = i6 + i5;
                this.f8544a.setBounds(i3, i2, i4, i);
                this.f8544a.draw(canvas);
            }
        }
    }

    /* renamed from: a */
    public final boolean m14044a() {
        return (this.f8545b & 1) > 0;
    }

    /* renamed from: a */
    public final boolean m14043a(int i, List<FlexLine> list, FlexboxLayoutManager flexboxLayoutManager) {
        int e = flexboxLayoutManager.m13987e(i);
        if ((e == -1 || e >= flexboxLayoutManager.getFlexLinesInternal().size() || flexboxLayoutManager.getFlexLinesInternal().get(e).f19604o != i) && i != 0) {
            return list.size() != 0 && list.get(list.size() - 1).f19605p == i - 1;
        }
        return true;
    }
}
