package com.chad.library.adapter.base.decoration;

import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.SectionEntity;

/* loaded from: classes6.dex */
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void getItemOffsets(android.graphics.Rect r3, android.view.View r4, androidx.recyclerview.widget.RecyclerView r5, androidx.recyclerview.widget.RecyclerView.State r6) {
        /*
            r2 = this;
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.getLayoutManager()
            boolean r0 = r0 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r0 == 0) goto L_0x0073
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r5.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r6 = (androidx.recyclerview.widget.GridLayoutManager) r6
            int r6 = r6.getSpanCount()
            int r4 = r5.getChildAdapterPosition(r4)
            int r0 = r2.gapHSizePx
            if (r0 < 0) goto L_0x001e
            int r0 = r2.gapVSizePx
            if (r0 >= 0) goto L_0x0021
        L_0x001e:
            r2.transformGapDefinition(r5, r6)
        L_0x0021:
            int r5 = r2.gapVSizePx
            r3.top = r5
            r5 = 0
            r3.bottom = r5
            r0 = 1
            int r4 = r4 + r0
            int r1 = r2.sectionStartItemPos
            int r4 = r4 - r1
            int r1 = r4 % r6
            if (r1 != r0) goto L_0x003b
            int r0 = r2.sectionEdgeHPaddingPx
            r3.left = r0
            int r1 = r2.eachItemHPaddingPx
            int r1 = r1 - r0
        L_0x0038:
            r3.right = r1
            goto L_0x0055
        L_0x003b:
            if (r1 != 0) goto L_0x0045
            int r0 = r2.eachItemHPaddingPx
            int r1 = r2.sectionEdgeHPaddingPx
            int r0 = r0 - r1
            r3.left = r0
            goto L_0x0038
        L_0x0045:
            int r0 = r2.gapHSizePx
            android.graphics.Rect r1 = r2.preRect
            int r1 = r1.right
            int r0 = r0 - r1
            r3.left = r0
            int r0 = r2.eachItemHPaddingPx
            int r1 = r3.left
            int r0 = r0 - r1
            r3.right = r0
        L_0x0055:
            int r0 = r4 - r6
            if (r0 > 0) goto L_0x005d
            int r0 = r2.sectionEdgeVPaddingPx
            r3.top = r0
        L_0x005d:
            int r0 = r2.sectionItemCount
            boolean r4 = r2.isLastRow(r4, r6, r0)
            if (r4 == 0) goto L_0x0069
            int r4 = r2.sectionEdgeVPaddingPx
            r3.bottom = r4
        L_0x0069:
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>(r3)
            r2.preRect = r4
            r2.isPreItemHeader = r5
            goto L_0x0076
        L_0x0073:
            super.getItemOffsets(r3, r4, r5, r6)
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.chad.library.adapter.base.decoration.GridSectionAverageGapItemDecoration.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
