package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;

public class MediaGridInset extends ItemDecoration {
    private boolean mIncludeEdge;
    private int mSpacing;
    private int mSpanCount;

    public MediaGridInset(int i, int i2, boolean z) {
        this.mSpanCount = i;
        this.mSpacing = i2;
        this.mIncludeEdge = z;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        view = recyclerView.getChildAdapterPosition(view);
        View view2 = this.mSpanCount;
        state = view % view2;
        int i;
        if (this.mIncludeEdge) {
            i = this.mSpacing;
            rect.left = i - ((state * i) / view2);
            rect.right = ((state + 1) * i) / view2;
            if (view < view2) {
                rect.top = i;
            }
            rect.bottom = this.mSpacing;
            return;
        }
        i = this.mSpacing;
        rect.left = (state * i) / view2;
        rect.right = i - (((state + 1) * i) / view2);
        if (view >= view2) {
            rect.top = i;
        }
    }
}
