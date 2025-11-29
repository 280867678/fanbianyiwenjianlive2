package com.seven.movie.commonres.recyclerview.decoration;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;

public class GridDecoration extends ItemDecoration {
    private float gapHorizontalDp;
    private float gapVerticalDp;
    private float sectionEdgeHPaddingDp;
    private float sectionEdgeVPaddingDp;
    private int spanCount;

    public GridDecoration(int i, int i2, int i3, int i4, int i5) {
        this.spanCount = i;
        this.gapHorizontalDp = (float) i2;
        this.gapVerticalDp = (float) i3;
        this.sectionEdgeHPaddingDp = (float) i4;
        this.sectionEdgeVPaddingDp = (float) i5;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        view = recyclerView.getChildAdapterPosition(view) % this.spanCount;
        recyclerView = new StringBuilder();
        state = "column:";
        recyclerView.append(state);
        recyclerView.append(view);
        String str = "GGG";
        Log.i(str, recyclerView.toString());
        recyclerView = (int) this.gapHorizontalDp;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(state);
        stringBuilder.append(view);
        stringBuilder.append(" spacing:");
        stringBuilder.append(recyclerView);
        stringBuilder.append(" spanCount:");
        stringBuilder.append(this.spanCount);
        Log.i(str, stringBuilder.toString());
        state = view * recyclerView;
        int i = this.spanCount;
        rect.left = state / i;
        rect.right = recyclerView - (((view + 1) * recyclerView) / i);
        rect.bottom = (int) this.gapHorizontalDp;
        view = new StringBuilder();
        view.append("outRect:");
        view.append(rect);
        Log.i(str, view.toString());
    }
}
