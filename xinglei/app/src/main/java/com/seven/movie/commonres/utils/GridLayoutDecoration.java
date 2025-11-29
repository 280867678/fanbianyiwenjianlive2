package com.seven.movie.commonres.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class GridLayoutDecoration extends RecyclerView.ItemDecoration {
    int mDividerBottom;
    int mDividerWidth;
    int totalSpanSize;
    int sum = 0;
    int offset = 0;
    Map<Integer, Integer> positionMap = new HashMap();
    boolean log = false;

    private GridLayoutDecoration() {
    }

    public GridLayoutDecoration(int i, int i2) {
        this.mDividerWidth = i;
        this.totalSpanSize = i2;
    }

    public GridLayoutDecoration(int i, int i2, int i3) {
        this.mDividerWidth = i;
        this.totalSpanSize = i2;
        this.mDividerBottom = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int i;
        super.getItemOffsets(rect, view, recyclerView, state);
        int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
        int spanCount = getSpanCount(recyclerView, viewLayoutPosition);
        int i2 = this.totalSpanSize / spanCount;
        if (this.positionMap.containsKey(Integer.valueOf(viewLayoutPosition))) {
            i = this.positionMap.get(Integer.valueOf(viewLayoutPosition)).intValue();
        } else {
            this.sum += spanCount;
            int i3 = this.offset;
            int i4 = (viewLayoutPosition - i3) % i2;
            if (this.sum == this.totalSpanSize) {
                this.offset = i3 + i2;
                this.sum = 0;
            }
            this.positionMap.put(Integer.valueOf(viewLayoutPosition), Integer.valueOf(i4));
            i = i4;
        }
        Rect rect2 = new Rect();
        int i5 = this.mDividerWidth;
        int i6 = (((this.totalSpanSize / spanCount) - 1) * i5) / i2;
        rect2.left = (i % i2) * (i5 - i6);
        rect2.right = i6 - rect2.left;
        int i7 = this.mDividerBottom;
        if (i7 != 0) {
            rect2.bottom = i7;
        }
        rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
    }

    private int getSpanCount(RecyclerView recyclerView, int i) {
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            return ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanSizeLookup().getSpanSize(i);
        }
        if (recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) recyclerView.getLayoutManager()).getSpanCount();
        }
        return -1;
    }

    public void setLog(boolean z) {
        this.log = z;
    }

    public void reset() {
        this.sum = 0;
        this.offset = 0;
        this.positionMap.clear();
    }
}
