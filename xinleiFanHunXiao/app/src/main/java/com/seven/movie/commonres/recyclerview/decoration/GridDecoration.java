package com.seven.movie.commonres.recyclerview.decoration;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public class GridDecoration extends RecyclerView.ItemDecoration {
    private float gapHorizontalDp;
    private float gapVerticalDp;
    private float sectionEdgeHPaddingDp;
    private float sectionEdgeVPaddingDp;
    private int spanCount;

    public GridDecoration(int i, int i2, int i3, int i4, int i5) {
        this.spanCount = i;
        this.gapHorizontalDp = i2;
        this.gapVerticalDp = i3;
        this.sectionEdgeHPaddingDp = i4;
        this.sectionEdgeVPaddingDp = i5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view) % this.spanCount;
        Log.i("GGG", "column:" + childAdapterPosition);
        int i = (int) this.gapHorizontalDp;
        Log.i("GGG", "column:" + childAdapterPosition + " spacing:" + i + " spanCount:" + this.spanCount);
        int i2 = this.spanCount;
        rect.left = (childAdapterPosition * i) / i2;
        rect.right = i - (((childAdapterPosition + 1) * i) / i2);
        rect.bottom = (int) this.gapHorizontalDp;
        Log.i("GGG", "outRect:" + rect);
    }
}
