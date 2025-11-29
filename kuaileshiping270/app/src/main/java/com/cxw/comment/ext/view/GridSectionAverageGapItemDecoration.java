package com.cxw.comment.ext.view;

import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.exoplayer2.util.oOO0O0O;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class GridSectionAverageGapItemDecoration extends RecyclerView.ItemDecoration {
    public int OooO;
    public final float OooO00o;
    public final float OooO0O0;
    public final float OooO0OO;
    public final float OooO0Oo;
    public int OooO0oO;
    public int OooO0oo;
    public BaseSectionQuickAdapter OooOO0O;
    public int OooO0o0 = -1;
    public int OooO0o = -1;
    public final List<OooO0O0> OooOO0 = new ArrayList();
    public final RecyclerView.AdapterDataObserver OooOO0o = new OooO00o();

    /* loaded from: classes3.dex */
    public class OooO00o extends RecyclerView.AdapterDataObserver {
        public OooO00o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            GridSectionAverageGapItemDecoration.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            GridSectionAverageGapItemDecoration.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            GridSectionAverageGapItemDecoration.this.OooO0Oo();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            GridSectionAverageGapItemDecoration.this.OooO0Oo();
        }
    }

    public GridSectionAverageGapItemDecoration(float f, float f2, float f3, float f4) {
        this.OooO00o = f;
        this.OooO0O0 = f2;
        this.OooO0OO = f3;
        this.OooO0Oo = f4;
    }

    public final OooO0O0 OooO0O0(int i) {
        for (OooO0O0 oooO0O0 : this.OooOO0) {
            if (oooO0O0.OooO00o(i)) {
                return oooO0O0;
            }
        }
        return null;
    }

    public final boolean OooO0OO(int i, int i2, int i3) {
        int i4 = i3 % i2;
        if (i4 != 0) {
            i2 = i4;
        }
        return i > i3 - i2;
    }

    public final void OooO0Oo() {
        BaseSectionQuickAdapter baseSectionQuickAdapter = this.OooOO0O;
        if (baseSectionQuickAdapter != null) {
            this.OooOO0.clear();
            OooO0O0 oooO0O0 = new OooO0O0(null);
            int size = baseSectionQuickAdapter.OooOOoo().size();
            for (int i = 0; i < size; i++) {
                oOO0O0O ooo0o0o = (oOO0O0O) baseSectionQuickAdapter.getItem(i);
                if (ooo0o0o == null || !ooo0o0o.isHeader()) {
                    oooO0O0.OooO0O0 = i;
                } else {
                    if (i != 0) {
                        oooO0O0.OooO0O0 = i - 1;
                        this.OooOO0.add(oooO0O0);
                    }
                    oooO0O0 = new OooO0O0(null);
                    oooO0O0.OooO00o = i + 1;
                }
            }
            if (!this.OooOO0.contains(oooO0O0)) {
                this.OooOO0.add(oooO0O0);
            }
        }
    }

    public final void OooO0o(RecyclerView recyclerView, int i) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            recyclerView.getDisplay().getMetrics(displayMetrics);
        }
        this.OooO0o0 = (int) TypedValue.applyDimension(1, this.OooO00o, displayMetrics);
        this.OooO0o = (int) TypedValue.applyDimension(1, this.OooO0O0, displayMetrics);
        this.OooO0oO = (int) TypedValue.applyDimension(1, this.OooO0OO, displayMetrics);
        this.OooO = (int) TypedValue.applyDimension(1, this.OooO0Oo, displayMetrics);
        this.OooO0oo = ((this.OooO0oO * 2) + (this.OooO0o0 * (i - 1))) / i;
    }

    public final void OooO0o0(BaseSectionQuickAdapter<oOO0O0O, BaseViewHolder> baseSectionQuickAdapter) {
        BaseSectionQuickAdapter baseSectionQuickAdapter2 = this.OooOO0O;
        if (baseSectionQuickAdapter2 != null) {
            baseSectionQuickAdapter2.unregisterAdapterDataObserver(this.OooOO0o);
        }
        this.OooOO0O = baseSectionQuickAdapter;
        baseSectionQuickAdapter.registerAdapterDataObserver(this.OooOO0o);
        OooO0Oo();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager) || !(recyclerView.getAdapter() instanceof BaseSectionQuickAdapter)) {
            super.getItemOffsets(rect, view, recyclerView, state);
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
        BaseSectionQuickAdapter<oOO0O0O, BaseViewHolder> baseSectionQuickAdapter = (BaseSectionQuickAdapter) recyclerView.getAdapter();
        if (this.OooOO0O != baseSectionQuickAdapter) {
            OooO0o0(baseSectionQuickAdapter);
        }
        int spanCount = gridLayoutManager.getSpanCount();
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view) - baseSectionQuickAdapter.OooOo();
        if (childAdapterPosition >= 0) {
            oOO0O0O ooo0o0o = (oOO0O0O) baseSectionQuickAdapter.getItem(childAdapterPosition);
            if (ooo0o0o == null || ooo0o0o.isHeader()) {
                rect.set(0, 0, 0, 0);
                return;
            }
            OooO0O0 OooO0O02 = OooO0O0(childAdapterPosition);
            if (this.OooO0o0 < 0 || this.OooO0o < 0) {
                OooO0o(recyclerView, spanCount);
            }
            rect.top = this.OooO0o;
            rect.bottom = 0;
            int i = (childAdapterPosition + 1) - OooO0O02.OooO00o;
            int i2 = i % spanCount;
            if (i2 == 1) {
                int i3 = this.OooO0oO;
                rect.left = i3;
                rect.right = this.OooO0oo - i3;
            } else if (i2 == 0) {
                int i4 = this.OooO0oo;
                int i5 = this.OooO0oO;
                rect.left = i4 - i5;
                rect.right = i5;
            } else {
                int i6 = this.OooO0o0;
                int i7 = this.OooO0oo;
                int i8 = i6 - (i7 - this.OooO0oO);
                rect.left = i8;
                rect.right = i7 - i8;
            }
            if (i - spanCount <= 0) {
                rect.top = this.OooO;
            }
            if (OooO0OO(i, spanCount, OooO0O02.OooO0O0())) {
                rect.bottom = this.OooO;
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class OooO0O0 {
        public int OooO00o;
        public int OooO0O0;

        public OooO0O0() {
            this.OooO00o = 0;
            this.OooO0O0 = 0;
        }

        public boolean OooO00o(int i) {
            return i >= this.OooO00o && i <= this.OooO0O0;
        }

        public int OooO0O0() {
            return (this.OooO0O0 - this.OooO00o) + 1;
        }

        public /* synthetic */ OooO0O0(OooO00o oooO00o) {
            this();
        }
    }
}
