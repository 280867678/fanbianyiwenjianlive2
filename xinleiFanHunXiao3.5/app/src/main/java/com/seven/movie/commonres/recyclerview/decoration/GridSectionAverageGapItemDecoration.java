package com.seven.movie.commonres.recyclerview.decoration;

import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.SectionEntity;

/* loaded from: classes10.dex */
public class GridSectionAverageGapItemDecoration extends RecyclerView.ItemDecoration {
    private int eachItemHPaddingPx;
    private float gapHorizontalDp;
    private float gapVerticalDp;
    private float sectionEdgeHPaddingDp;
    private int sectionEdgeHPaddingPx;
    private float sectionEdgeVPaddingDp;
    private int sectionEdgeVPaddingPx;
    private int gapHSizePx = -1;
    private int gapVSizePx = -1;
    private Rect preRect = new Rect();
    private boolean isPreItemHeader = false;
    private int sectionStartItemPos = 0;
    private int sectionEndItemPos = 0;
    private int sectionItemCount = 0;

    public GridSectionAverageGapItemDecoration(float f, float f2, float f3, float f4) {
        this.gapHorizontalDp = f;
        this.gapVerticalDp = f2;
        this.sectionEdgeHPaddingDp = f3;
        this.sectionEdgeVPaddingDp = f4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager) || !(recyclerView.getAdapter() instanceof BaseSectionQuickAdapter)) {
            super.getItemOffsets(rect, view, recyclerView, state);
            return;
        }
        BaseSectionQuickAdapter baseSectionQuickAdapter = (BaseSectionQuickAdapter) recyclerView.getAdapter();
        int spanCount = ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanCount();
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        SectionEntity item = baseSectionQuickAdapter.getItem(childAdapterPosition);
        if (item == null || !item.isHeader) {
            if (this.isPreItemHeader) {
                this.sectionStartItemPos = childAdapterPosition;
                this.sectionEndItemPos = findSectionLastItemPos(childAdapterPosition, baseSectionQuickAdapter);
                this.sectionItemCount = (this.sectionEndItemPos - this.sectionStartItemPos) + 1;
            }
            if (this.gapHSizePx < 0 || this.gapVSizePx < 0) {
                transformGapDefinition(recyclerView, spanCount);
            }
            rect.top = this.gapVSizePx;
            rect.bottom = 0;
            int i = (childAdapterPosition + 1) - this.sectionStartItemPos;
            int i2 = i % spanCount;
            if (i2 == 1) {
                int i3 = this.sectionEdgeHPaddingPx;
                rect.left = i3;
                rect.right = this.eachItemHPaddingPx - i3;
            } else if (i2 == 0) {
                int i4 = this.eachItemHPaddingPx;
                int i5 = this.sectionEdgeHPaddingPx;
                rect.left = i4 - i5;
                rect.right = i5;
            } else {
                rect.left = this.gapHSizePx - this.preRect.right;
                rect.right = this.eachItemHPaddingPx - rect.left;
            }
            if (i - spanCount <= 0) {
                rect.top = this.sectionEdgeVPaddingPx;
            }
            if (isLastRow(i, spanCount, this.sectionItemCount)) {
                rect.bottom = this.sectionEdgeVPaddingPx;
            }
            this.preRect = new Rect(rect);
            this.isPreItemHeader = false;
            return;
        }
        this.isPreItemHeader = true;
        rect.set(0, 0, 0, 0);
    }

    private void transformGapDefinition(RecyclerView recyclerView, int i) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            recyclerView.getDisplay().getMetrics(displayMetrics);
        }
        this.gapHSizePx = (int) TypedValue.applyDimension(1, this.gapHorizontalDp, displayMetrics);
        this.gapVSizePx = (int) TypedValue.applyDimension(1, this.gapVerticalDp, displayMetrics);
        this.sectionEdgeHPaddingPx = (int) TypedValue.applyDimension(1, this.sectionEdgeHPaddingDp, displayMetrics);
        this.sectionEdgeVPaddingPx = (int) TypedValue.applyDimension(1, this.sectionEdgeVPaddingDp, displayMetrics);
        this.eachItemHPaddingPx = ((this.sectionEdgeHPaddingPx * 2) + (this.gapHSizePx * (i - 1))) / i;
    }

    private int findSectionLastItemPos(int i, BaseQuickAdapter<SectionEntity, BaseViewHolder> baseQuickAdapter) {
        int itemCount = baseQuickAdapter.getItemCount();
        int i2 = i + 1;
        if (itemCount == i2) {
            return i;
        }
        while (i2 < itemCount) {
            SectionEntity item = baseQuickAdapter.getItem(i2);
            if (item != null && item.isHeader) {
                return i2 - 1;
            }
            i2++;
        }
        return itemCount - 1;
    }

    private boolean isLastRow(int i, int i2, int i3) {
        int i4 = i3 % i2;
        if (i4 != 0) {
            i2 = i4;
        }
        return i > i3 - i2;
    }
}
