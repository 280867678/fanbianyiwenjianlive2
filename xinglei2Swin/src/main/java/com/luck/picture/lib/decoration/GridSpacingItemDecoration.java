package com.luck.picture.lib.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;

public class GridSpacingItemDecoration extends ItemDecoration {
    private boolean includeEdge;
    private int spacing;
    private int spanCount;

    public GridSpacingItemDecoration(int i, int i2, boolean z) {
        this.spanCount = i;
        this.spacing = i2;
        this.includeEdge = z;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        view = recyclerView.getChildAdapterPosition(view);
        View view2 = this.spanCount;
        state = view % view2;
        int i;
        if (this.includeEdge) {
            i = this.spacing;
            rect.left = i - ((state * i) / view2);
            rect.right = ((state + 1) * i) / view2;
            if (view < view2) {
                rect.top = i;
            }
            rect.bottom = this.spacing;
            return;
        }
        i = this.spacing;
        rect.left = (state * i) / view2;
        rect.right = i - (((state + 1) * i) / view2);
        if (view < view2) {
            rect.top = i;
        }
        rect.bottom = this.spacing;
    }
}
