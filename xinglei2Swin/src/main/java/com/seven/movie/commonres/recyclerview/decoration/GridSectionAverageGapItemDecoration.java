package com.seven.movie.commonres.recyclerview.decoration;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.SectionEntity;

public class GridSectionAverageGapItemDecoration extends ItemDecoration {
    private int eachItemHPaddingPx;
    private int gapHSizePx = -1;
    private float gapHorizontalDp;
    private int gapVSizePx = -1;
    private float gapVerticalDp;
    private boolean isPreItemHeader = false;
    private Rect preRect = new Rect();
    private float sectionEdgeHPaddingDp;
    private int sectionEdgeHPaddingPx;
    private float sectionEdgeVPaddingDp;
    private int sectionEdgeVPaddingPx;
    private int sectionEndItemPos = 0;
    private int sectionItemCount = 0;
    private int sectionStartItemPos = 0;

    public GridSectionAverageGapItemDecoration(float f, float f2, float f3, float f4) {
        this.gapHorizontalDp = f;
        this.gapVerticalDp = f2;
        this.sectionEdgeHPaddingDp = f3;
        this.sectionEdgeVPaddingDp = f4;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        if ((recyclerView.getLayoutManager() instanceof GridLayoutManager) && (recyclerView.getAdapter() instanceof BaseSectionQuickAdapter)) {
            BaseSectionQuickAdapter baseSectionQuickAdapter = (BaseSectionQuickAdapter) recyclerView.getAdapter();
            state = ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanCount();
            view = recyclerView.getChildAdapterPosition(view);
            SectionEntity sectionEntity = (SectionEntity) baseSectionQuickAdapter.getItem(view);
            if (sectionEntity == null || !sectionEntity.isHeader) {
                if (this.isPreItemHeader) {
                    this.sectionStartItemPos = view;
                    this.sectionEndItemPos = findSectionLastItemPos(view, baseSectionQuickAdapter);
                    this.sectionItemCount = (this.sectionEndItemPos - this.sectionStartItemPos) + 1;
                }
                if (this.gapHSizePx < 0 || this.gapVSizePx < 0) {
                    transformGapDefinition(recyclerView, state);
                }
                rect.top = this.gapVSizePx;
                rect.bottom = 0;
                view = (view + 1) - this.sectionStartItemPos;
                recyclerView = view % state;
                if (recyclerView == 1) {
                    recyclerView = this.sectionEdgeHPaddingPx;
                    rect.left = recyclerView;
                    rect.right = this.eachItemHPaddingPx - recyclerView;
                } else if (recyclerView == null) {
                    recyclerView = this.eachItemHPaddingPx;
                    int i = this.sectionEdgeHPaddingPx;
                    rect.left = recyclerView - i;
                    rect.right = i;
                } else {
                    rect.left = this.gapHSizePx - this.preRect.right;
                    rect.right = this.eachItemHPaddingPx - rect.left;
                }
                if (view - state <= null) {
                    rect.top = this.sectionEdgeVPaddingPx;
                }
                if (isLastRow(view, state, this.sectionItemCount) != null) {
                    rect.bottom = this.sectionEdgeVPaddingPx;
                }
                this.preRect = new Rect(rect);
                this.isPreItemHeader = false;
            } else {
                this.isPreItemHeader = true;
                rect.set(0, 0, 0, 0);
                return;
            }
        }
        super.getItemOffsets(rect, view, recyclerView, state);
    }

    private void transformGapDefinition(RecyclerView recyclerView, int i) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (VERSION.SDK_INT >= 17) {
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
            SectionEntity sectionEntity = (SectionEntity) baseQuickAdapter.getItem(i2);
            if (sectionEntity != null && sectionEntity.isHeader != 0) {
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
