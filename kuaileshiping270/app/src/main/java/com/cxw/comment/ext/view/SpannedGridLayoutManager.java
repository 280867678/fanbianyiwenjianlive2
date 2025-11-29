package com.cxw.comment.ext.view;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class SpannedGridLayoutManager extends RecyclerView.LayoutManager {
    public int OooO;
    public OooO0OO OooO00o;
    public int OooO0O0;
    public float OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int[] OooO0o0;
    public int OooO0oO;
    public int OooO0oo;
    public boolean OooOO0;
    public SparseArray<OooO0O0> OooOO0O;
    public List<Integer> OooOO0o;
    public final Rect OooOOO;
    public int OooOOO0;

    /* loaded from: classes3.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public int OooO00o;
        public int OooO0O0;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* loaded from: classes3.dex */
    public class OooO00o extends LinearSmoothScroller {
        public OooO00o(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public PointF computeScrollVectorForPosition(int i) {
            return new PointF(0.0f, (SpannedGridLayoutManager.this.OooOO0O(i) - SpannedGridLayoutManager.this.OooO0oo) * SpannedGridLayoutManager.this.OooO0Oo);
        }
    }

    /* loaded from: classes3.dex */
    public static class OooO0O0 {
        public final int OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;

        public OooO0O0(int i, int i2, int i3, int i4) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = i3;
            this.OooO0Oo = i4;
        }
    }

    /* loaded from: classes3.dex */
    public interface OooO0OO {
        OooO0o OooO00o(int i);
    }

    /* loaded from: classes3.dex */
    public static class OooO0o {
        public static final OooO0o OooO0OO = new OooO0o(1, 1);
        public int OooO00o;
        public int OooO0O0;

        public OooO0o(int i, int i2) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }
    }

    public final int OooO() {
        int ceil = ((int) Math.ceil(getHeight() / this.OooO0Oo)) + 1;
        int i = this.OooOOO0;
        if (i < ceil) {
            return 0;
        }
        return OooOO0O(OooO0oO(i - ceil));
    }

    public final void OooO0Oo() {
        int i;
        int i2 = 1;
        this.OooO0o0 = new int[this.OooO0O0 + 1];
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i3 = 0;
        this.OooO0o0[0] = paddingLeft;
        int i4 = this.OooO0O0;
        int i5 = width / i4;
        int i6 = width % i4;
        while (true) {
            int i7 = this.OooO0O0;
            if (i2 <= i7) {
                i3 += i6;
                if (i3 <= 0 || i7 - i3 >= i6) {
                    i = i5;
                } else {
                    i = i5 + 1;
                    i3 -= i7;
                }
                paddingLeft += i;
                this.OooO0o0[i2] = paddingLeft;
                i2++;
            } else {
                return;
            }
        }
    }

    public final void OooO0o() {
        this.OooO0Oo = (int) Math.floor(((int) Math.floor(((getWidth() - getPaddingLeft()) - getPaddingRight()) / this.OooO0O0)) * (1.0f / this.OooO0OO));
        OooO0Oo();
    }

    public final void OooO0o0(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        OooO0o oooO0o;
        int itemCount = state.getItemCount();
        this.OooOO0O = new SparseArray<>(itemCount);
        this.OooOO0o = new ArrayList();
        OooOOo0(0, 0);
        int i2 = this.OooO0O0;
        int[] iArr = new int[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = 1;
            if (i3 >= itemCount) {
                break;
            }
            int convertPreLayoutPositionToPostLayout = recycler.convertPreLayoutPositionToPostLayout(i3);
            if (convertPreLayoutPositionToPostLayout != -1) {
                oooO0o = this.OooO00o.OooO00o(convertPreLayoutPositionToPostLayout);
            } else {
                oooO0o = OooOO0o(i3);
            }
            int i6 = oooO0o.OooO00o;
            int i7 = this.OooO0O0;
            if (i6 > i7) {
                oooO0o.OooO00o = i7;
            }
            if (oooO0o.OooO00o + i4 > this.OooO0O0) {
                i5++;
                OooOOo0(i5, i3);
                i4 = 0;
            }
            while (iArr[i4] > i5) {
                i4++;
                if (oooO0o.OooO00o + i4 > this.OooO0O0) {
                    i5++;
                    OooOOo0(i5, i3);
                    i4 = 0;
                }
            }
            this.OooOO0O.put(i3, new OooO0O0(i5, oooO0o.OooO0O0, i4, oooO0o.OooO00o));
            for (int i8 = 0; i8 < oooO0o.OooO00o; i8++) {
                iArr[i4 + i8] = oooO0o.OooO0O0 + i5;
            }
            if (oooO0o.OooO0O0 > 1) {
                int OooO0oO = OooO0oO(i5);
                while (i < oooO0o.OooO0O0) {
                    OooOOo0(i5 + i, OooO0oO);
                    i++;
                }
            }
            i4 += oooO0o.OooO00o;
            i3++;
        }
        this.OooOOO0 = iArr[0];
        while (i < i2) {
            if (iArr[i] > this.OooOOO0) {
                this.OooOOO0 = iArr[i];
            }
            i++;
        }
    }

    public final int OooO0oO(int i) {
        return this.OooOO0o.get(i).intValue();
    }

    public final int OooO0oo(int i, RecyclerView.State state) {
        int i2;
        int OooOO0 = OooOO0(i);
        if (OooOO0 != OooOOO0()) {
            i2 = OooO0oO(OooOO0);
        } else {
            i2 = state.getItemCount();
        }
        return i2 - 1;
    }

    public final int OooOO0(int i) {
        int OooO0oO = OooO0oO(i);
        do {
            i++;
            if (i >= OooOOO0()) {
                break;
            }
        } while (OooO0oO(i) == OooO0oO);
        return i;
    }

    public final int OooOO0O(int i) {
        if (i < this.OooOO0O.size()) {
            return this.OooOO0O.get(i).OooO00o;
        }
        return -1;
    }

    public final OooO0o OooOO0o(int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (i == getPosition(childAt)) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                return new OooO0o(layoutParams.OooO00o, layoutParams.OooO0O0);
            }
        }
        return OooO0o.OooO0OO;
    }

    public final void OooOOO(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
    }

    public final int OooOOO0() {
        return this.OooOO0o.size();
    }

    public final int OooOOOO(int i, int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int OooO0oO = OooO0oO(i);
        int OooO0oo = OooO0oo(i, state);
        int childCount = i < this.OooO0oo ? 0 : getChildCount();
        int i3 = OooO0oO;
        boolean z = false;
        while (i3 <= OooO0oo) {
            View viewForPosition = recycler.getViewForPosition(i3);
            LayoutParams layoutParams = (LayoutParams) viewForPosition.getLayoutParams();
            z |= layoutParams.isItemRemoved();
            OooO0O0 oooO0O0 = this.OooOO0O.get(i3);
            addView(viewForPosition, childCount);
            int[] iArr = this.OooO0o0;
            int i4 = oooO0O0.OooO0OO;
            OooOOOo(viewForPosition, RecyclerView.LayoutManager.getChildMeasureSpec(iArr[oooO0O0.OooO0Oo + i4] - iArr[i4], 1073741824, 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.getChildMeasureSpec(oooO0O0.OooO0O0 * this.OooO0Oo, 1073741824, 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, true));
            int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + this.OooO0o0[oooO0O0.OooO0OO];
            int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + i2 + (oooO0O0.OooO00o * this.OooO0Oo);
            layoutDecorated(viewForPosition, i5, i6, i5 + getDecoratedMeasuredWidth(viewForPosition), i6 + getDecoratedMeasuredHeight(viewForPosition));
            layoutParams.OooO00o = oooO0O0.OooO0Oo;
            layoutParams.OooO0O0 = oooO0O0.OooO0O0;
            i3++;
            childCount++;
        }
        if (OooO0oO < this.OooO0o) {
            this.OooO0o = OooO0oO;
            this.OooO0oo = OooOO0O(OooO0oO);
        }
        if (OooO0oo > this.OooO0oO) {
            this.OooO0oO = OooO0oo;
            this.OooO = OooOO0O(OooO0oo);
        }
        if (z) {
            return 0;
        }
        OooO0O0 oooO0O02 = this.OooOO0O.get(OooO0oo);
        return ((oooO0O02.OooO00o + oooO0O02.OooO0O0) - this.OooOO0O.get(OooO0oO).OooO00o) * this.OooO0Oo;
    }

    public final void OooOOOo(View view, int i, int i2) {
        calculateItemDecorationsForChild(view, this.OooOOO);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.OooOOO;
        int updateSpecWithExtra = updateSpecWithExtra(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.OooOOO;
        view.measure(updateSpecWithExtra, updateSpecWithExtra(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom));
    }

    public final void OooOOo(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int OooO0oO = OooO0oO(i);
        int OooO0oo = OooO0oo(i, state);
        for (int i2 = OooO0oo; i2 >= OooO0oO; i2--) {
            removeAndRecycleViewAt(i2 - this.OooO0o, recycler);
        }
        if (i == this.OooO0oo) {
            int i3 = OooO0oo + 1;
            this.OooO0o = i3;
            this.OooO0oo = OooOO0O(i3);
        }
        if (i == this.OooO) {
            int i4 = OooO0oO - 1;
            this.OooO0oO = i4;
            this.OooO = OooOO0O(i4);
        }
    }

    public final void OooOOo0(int i, int i2) {
        if (OooOOO0() < i + 1) {
            this.OooOO0o.add(Integer.valueOf(i2));
        }
    }

    public final void OooOOoo() {
        this.OooOO0O = null;
        this.OooOO0o = null;
        this.OooO0o = 0;
        this.OooO0oo = 0;
        this.OooO0oO = 0;
        this.OooO = 0;
        this.OooO0Oo = 0;
        this.OooOO0 = false;
    }

    public final void OooOo00() {
        int OooO = OooO();
        if (this.OooO0oo > OooO) {
            this.OooO0oo = OooO;
        }
        int OooO0oO = OooO0oO(this.OooO0oo);
        this.OooO0o = OooO0oO;
        this.OooO = this.OooO0oo;
        this.OooO0oO = OooO0oO;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return (getPaddingTop() + (this.OooO0oo * this.OooO0Oo)) - getDecoratedTop(getChildAt(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return (OooOOO0() * this.OooO0Oo) + getPaddingTop() + getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i) {
        int i2 = this.OooO0o;
        if (i < i2 || i > this.OooO0oO) {
            return null;
        }
        return getChildAt(i - i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
        OooOOoo();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        OooO0o();
        OooO0o0(recycler, state);
        int i = 0;
        if (state.getItemCount() == 0) {
            detachAndScrapAttachedViews(recycler);
            this.OooO0oo = 0;
            OooOo00();
            return;
        }
        int paddingTop = getPaddingTop();
        if (this.OooOO0) {
            paddingTop = -(this.OooO0oo * this.OooO0Oo);
            this.OooOO0 = false;
        } else if (getChildCount() != 0) {
            i = getDecoratedTop(getChildAt(0));
            paddingTop = i - (this.OooO0oo * this.OooO0Oo);
            OooOo00();
        }
        detachAndScrapAttachedViews(recycler);
        int i2 = this.OooO0oo;
        int height = getHeight() - i;
        int itemCount = state.getItemCount() - 1;
        while (height > 0 && this.OooO0oO < itemCount) {
            height -= OooOOOO(i2, paddingTop, recycler, state);
            i2 = OooOO0(i2);
        }
        OooOOO(recycler, state, paddingTop);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        if (i >= getItemCount()) {
            i = getItemCount() - 1;
        }
        this.OooO0oo = OooOO0O(i);
        OooOo00();
        this.OooOO0 = true;
        removeAllViews();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i2;
        int i3;
        int i4;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        int decoratedTop = getDecoratedTop(getChildAt(0));
        if (i < 0) {
            if (this.OooO0oo == 0) {
                i = Math.max(i, -(getPaddingTop() - decoratedTop));
            }
            if (decoratedTop - i >= 0 && (i3 = this.OooO0oo) - 1 >= 0) {
                OooOOOO(i4, decoratedTop - (i3 * this.OooO0Oo), recycler, state);
            }
            if (getDecoratedTop(getChildAt(OooO0oO(this.OooO) - this.OooO0o)) - i > getHeight()) {
                OooOOo(this.OooO, recycler, state);
            }
        } else {
            int decoratedBottom = getDecoratedBottom(getChildAt(getChildCount() - 1));
            if (this.OooO0oO == getItemCount() - 1) {
                i = Math.min(i, Math.max((decoratedBottom - getHeight()) + getPaddingBottom(), 0));
            }
            if (decoratedBottom - i < getHeight() && (i2 = this.OooO + 1) < OooOOO0()) {
                OooOOOO(i2, decoratedTop - (this.OooO0oo * this.OooO0Oo), recycler, state);
            }
            if (getDecoratedBottom(getChildAt(OooO0oo(this.OooO0oo, state) - this.OooO0o)) - i < 0) {
                OooOOo(this.OooO0oo, recycler, state);
            }
        }
        offsetChildrenVertical(-i);
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        if (i >= getItemCount()) {
            i = getItemCount() - 1;
        }
        OooO00o oooO00o = new OooO00o(recyclerView.getContext());
        oooO00o.setTargetPosition(i);
        startSmoothScroll(oooO00o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return true;
    }

    public final int updateSpecWithExtra(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - i2) - i3, mode) : i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }
}
