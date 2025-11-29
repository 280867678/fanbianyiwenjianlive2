package com.seven.movie.commonres.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.State;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.HashMap;
import java.util.Map;

public class GridLayoutDecoration extends ItemDecoration {
    boolean log = false;
    int mDividerBottom;
    int mDividerWidth;
    int offset = 0;
    Map<Integer, Integer> positionMap = new HashMap();
    int sum = 0;
    int totalSpanSize;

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

    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull State state) {
        int i;
        super.getItemOffsets(rect, view, recyclerView, state);
        view = ((LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
        recyclerView = getSpanCount(recyclerView, view);
        state = this.totalSpanSize / recyclerView;
        if (this.positionMap.containsKey(Integer.valueOf(view))) {
            view = ((Integer) this.positionMap.get(Integer.valueOf(view))).intValue();
        } else {
            this.sum += recyclerView;
            int i2 = this.offset;
            i = (view - i2) % state;
            if (this.sum == this.totalSpanSize) {
                this.offset = i2 + state;
                this.sum = 0;
            }
            this.positionMap.put(Integer.valueOf(view), Integer.valueOf(i));
            view = i;
        }
        Rect rect2 = new Rect();
        i = (this.totalSpanSize / recyclerView) - 1;
        recyclerView = this.mDividerWidth;
        i = (i * recyclerView) / state;
        rect2.left = (view % state) * (recyclerView - i);
        rect2.right = i - rect2.left;
        view = this.mDividerBottom;
        if (view != null) {
            rect2.bottom = view;
        }
        rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
    }

    private int getSpanCount(RecyclerView recyclerView, int i) {
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            return ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanSizeLookup().getSpanSize(i);
        }
        return (recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager) != 0 ? ((StaggeredGridLayoutManager) recyclerView.getLayoutManager()).getSpanCount() : -1;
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
