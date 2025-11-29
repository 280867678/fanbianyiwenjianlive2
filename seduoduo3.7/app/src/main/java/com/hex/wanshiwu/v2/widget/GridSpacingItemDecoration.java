package com.hex.wanshiwu.v2.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: GridSpacingItemDecoration.kt */
/* renamed from: com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration */
/* loaded from: classes2.dex */
public final class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f32336a;

    /* renamed from: b */
    public final boolean f32337b;

    /* renamed from: c */
    public final int f32338c;

    /* renamed from: d */
    public final int f32339d;

    /* compiled from: GridSpacingItemDecoration.kt */
    /* renamed from: com.hex.wanshiwu.v2.widget.GridSpacingItemDecoration$GridItemData */
    /* loaded from: classes2.dex */
    public static final class GridItemData {

        /* renamed from: a */
        public final int f32340a;

        /* renamed from: b */
        public final int f32341b;

        /* renamed from: c */
        public final int f32342c;

        public GridItemData(int i, int i2, int i3) {
            this.f32340a = i;
            this.f32341b = i2;
            this.f32342c = i3;
        }

        /* renamed from: a */
        public final int m8822a() {
            return this.f32340a;
        }

        /* renamed from: b */
        public final int m8821b() {
            return this.f32341b;
        }

        /* renamed from: c */
        public final int m8820c() {
            return this.f32342c;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GridItemData)) {
                return false;
            }
            GridItemData gridItemData = (GridItemData) obj;
            return this.f32340a == gridItemData.f32340a && this.f32341b == gridItemData.f32341b && this.f32342c == gridItemData.f32342c;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            hashCode = Integer.valueOf(this.f32340a).hashCode();
            hashCode2 = Integer.valueOf(this.f32341b).hashCode();
            hashCode3 = Integer.valueOf(this.f32342c).hashCode();
            return (((hashCode * 31) + hashCode2) * 31) + hashCode3;
        }

        @NotNull
        public String toString() {
            return "GridItemData(spanCount=" + this.f32340a + ", spanIndex=" + this.f32341b + ", spanSize=" + this.f32342c + ')';
        }
    }

    public /* synthetic */ GridSpacingItemDecoration(int i, boolean z, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? true : z, (i4 & 4) != 0 ? i : i2, (i4 & 8) != 0 ? i : i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /* renamed from: a */
    public void mo8803a(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.m3923c(outRect, "outRect");
        Intrinsics.m3923c(view, "view");
        Intrinsics.m3923c(parent, "parent");
        Intrinsics.m3923c(state, "state");
        GridItemData a = m8824a(parent, view);
        int a2 = a.m8822a();
        int b = a.m8821b();
        int c = a.m8820c();
        int f = parent.m37496f(view);
        if (this.f32337b) {
            boolean z = false;
            if (f >= 0 && f < a2) {
                z = true;
            }
            if (z) {
                outRect.top = this.f32338c;
            }
        }
        int i = this.f32336a;
        float f2 = a2;
        outRect.left = (int) (i * ((a2 - b) / f2));
        outRect.right = (int) (i * ((b + c) / f2));
        outRect.bottom = this.f32339d;
    }

    public GridSpacingItemDecoration(int i, boolean z, int i2, int i3) {
        this.f32336a = i;
        this.f32337b = z;
        this.f32338c = i2;
        this.f32339d = i3;
    }

    /* renamed from: a */
    public final GridItemData m8824a(RecyclerView recyclerView, View view) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return m8825a((GridLayoutManager) layoutManager, view);
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return m8823a((StaggeredGridLayoutManager) layoutManager, view);
        }
        throw new UnsupportedOperationException("Bad layout params");
    }

    /* renamed from: a */
    public final GridItemData m8825a(GridLayoutManager gridLayoutManager, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
            return new GridItemData(gridLayoutManager.m37809Y(), layoutParams2.m37791e(), layoutParams2.m37790f());
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
    }

    /* renamed from: a */
    public final GridItemData m8823a(StaggeredGridLayoutManager staggeredGridLayoutManager, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            return new GridItemData(staggeredGridLayoutManager.m37134L(), layoutParams2.m37041e(), layoutParams2.m37040f() ? staggeredGridLayoutManager.m37134L() : 1);
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
    }
}
