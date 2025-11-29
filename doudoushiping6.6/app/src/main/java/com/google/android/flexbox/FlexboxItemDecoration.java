package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import java.util.List;

/* loaded from: classes4.dex */
public class FlexboxItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public static final int f22833a = 1;

    /* renamed from: b */
    public static final int f22834b = 2;

    /* renamed from: c */
    public static final int f22835c = 3;

    /* renamed from: d */
    private static final int[] f22836d = {16843284};

    /* renamed from: e */
    private Drawable f22837e;

    /* renamed from: f */
    private int f22838f;

    public FlexboxItemDecoration(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f22836d);
        this.f22837e = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        m47338a(3);
    }

    /* renamed from: a */
    public void m47333a(Drawable drawable) {
        if (drawable != null) {
            this.f22837e = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    /* renamed from: a */
    public void m47338a(int i) {
        this.f22838f = i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        m47331b(canvas, recyclerView);
        m47336a(canvas, recyclerView);
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != 0) {
            if (m47339a() || m47332b()) {
                FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
                List<C6901g> flexLines = flexboxLayoutManager.getFlexLines();
                m47334a(rect, childAdapterPosition, flexboxLayoutManager, flexLines, flexboxLayoutManager.getFlexDirection());
                m47335a(rect, childAdapterPosition, flexboxLayoutManager, flexLines);
                return;
            }
            rect.set(0, 0, 0, 0);
        }
    }

    /* renamed from: a */
    private void m47335a(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List<C6901g> list) {
        if (list.size() != 0 && flexboxLayoutManager.m47281c(i) != 0) {
            if (flexboxLayoutManager.mo47171a()) {
                if (!m47339a()) {
                    rect.top = 0;
                    rect.bottom = 0;
                    return;
                }
                rect.top = this.f22837e.getIntrinsicHeight();
                rect.bottom = 0;
            } else if (m47332b()) {
                if (flexboxLayoutManager.m47293b()) {
                    rect.right = this.f22837e.getIntrinsicWidth();
                    rect.left = 0;
                    return;
                }
                rect.left = this.f22837e.getIntrinsicWidth();
                rect.right = 0;
            }
        }
    }

    /* renamed from: a */
    private void m47334a(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List<C6901g> list, int i2) {
        if (!m47337a(i, list, flexboxLayoutManager)) {
            if (flexboxLayoutManager.mo47171a()) {
                if (!m47332b()) {
                    rect.left = 0;
                    rect.right = 0;
                } else if (flexboxLayoutManager.m47293b()) {
                    rect.right = this.f22837e.getIntrinsicWidth();
                    rect.left = 0;
                } else {
                    rect.left = this.f22837e.getIntrinsicWidth();
                    rect.right = 0;
                }
            } else if (!m47339a()) {
                rect.top = 0;
                rect.bottom = 0;
            } else if (i2 == 3) {
                rect.bottom = this.f22837e.getIntrinsicHeight();
                rect.top = 0;
            } else {
                rect.top = this.f22837e.getIntrinsicHeight();
                rect.bottom = 0;
            }
        }
    }

    /* renamed from: a */
    private void m47336a(Canvas canvas, RecyclerView recyclerView) {
        int i;
        int i2;
        int i3;
        int i4;
        int bottom;
        int i5;
        if (m47332b()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top2 = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom2 = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = recyclerView.getChildAt(i6);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexboxLayoutManager.m47293b()) {
                    i2 = childAt.getRight() + layoutParams.rightMargin;
                    i = this.f22837e.getIntrinsicWidth() + i2;
                } else {
                    i = childAt.getLeft() - layoutParams.leftMargin;
                    i2 = i - this.f22837e.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.mo47171a()) {
                    i3 = childAt.getTop() - layoutParams.topMargin;
                    bottom = childAt.getBottom();
                    i5 = layoutParams.bottomMargin;
                } else if (flexDirection == 3) {
                    int min = Math.min(childAt.getBottom() + layoutParams.bottomMargin + this.f22837e.getIntrinsicHeight(), bottom2);
                    i3 = childAt.getTop() - layoutParams.topMargin;
                    i4 = min;
                    this.f22837e.setBounds(i2, i3, i, i4);
                    this.f22837e.draw(canvas);
                } else {
                    i3 = Math.max((childAt.getTop() - layoutParams.topMargin) - this.f22837e.getIntrinsicHeight(), top2);
                    bottom = childAt.getBottom();
                    i5 = layoutParams.bottomMargin;
                }
                i4 = bottom + i5;
                this.f22837e.setBounds(i2, i3, i, i4);
                this.f22837e.draw(canvas);
            }
        }
    }

    /* renamed from: b */
    private void m47331b(Canvas canvas, RecyclerView recyclerView) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (m47339a()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = recyclerView.getChildAt(i7);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    i2 = childAt.getBottom() + layoutParams.bottomMargin;
                    i = this.f22837e.getIntrinsicHeight() + i2;
                } else {
                    i = childAt.getTop() - layoutParams.topMargin;
                    i2 = i - this.f22837e.getIntrinsicHeight();
                }
                if (!flexboxLayoutManager.mo47171a()) {
                    i3 = childAt.getLeft() - layoutParams.leftMargin;
                    i6 = childAt.getRight();
                    i5 = layoutParams.rightMargin;
                } else if (flexboxLayoutManager.m47293b()) {
                    int min = Math.min(childAt.getRight() + layoutParams.rightMargin + this.f22837e.getIntrinsicWidth(), right);
                    i3 = childAt.getLeft() - layoutParams.leftMargin;
                    i4 = min;
                    this.f22837e.setBounds(i3, i2, i4, i);
                    this.f22837e.draw(canvas);
                } else {
                    i3 = Math.max((childAt.getLeft() - layoutParams.leftMargin) - this.f22837e.getIntrinsicWidth(), left);
                    i6 = childAt.getRight();
                    i5 = layoutParams.rightMargin;
                }
                i4 = i6 + i5;
                this.f22837e.setBounds(i3, i2, i4, i);
                this.f22837e.draw(canvas);
            }
        }
    }

    /* renamed from: a */
    private boolean m47339a() {
        return (this.f22838f & 1) > 0;
    }

    /* renamed from: b */
    private boolean m47332b() {
        return (this.f22838f & 2) > 0;
    }

    /* renamed from: a */
    private boolean m47337a(int i, List<C6901g> list, FlexboxLayoutManager flexboxLayoutManager) {
        int c = flexboxLayoutManager.m47281c(i);
        if ((c == -1 || c >= flexboxLayoutManager.getFlexLinesInternal().size() || flexboxLayoutManager.getFlexLinesInternal().get(c).f22976o != i) && i != 0) {
            return list.size() != 0 && list.get(list.size() - 1).f22977p == i - 1;
        }
        return true;
    }
}
