package com.lxj.easyadapter;

import android.support.p001v4.util.SparseArrayCompat;
import android.support.p004v7.widget.GridLayoutManager;
import kotlin.jvm.internal.Lambda;
import p509g.p514i.p515a.AbstractC6239d;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: MultiItemTypeAdapter.kt */
/* loaded from: classes.dex */
public final class MultiItemTypeAdapter$onAttachedToRecyclerView$1 extends Lambda implements AbstractC6239d<GridLayoutManager, GridLayoutManager.SpanSizeLookup, Integer, Integer> {
    public final /* synthetic */ MultiItemTypeAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiItemTypeAdapter$onAttachedToRecyclerView$1(MultiItemTypeAdapter multiItemTypeAdapter) {
        super(3);
        this.this$0 = multiItemTypeAdapter;
    }

    @Override // p509g.p514i.p515a.AbstractC6239d
    public /* bridge */ /* synthetic */ Integer invoke(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup, Integer num) {
        return Integer.valueOf(invoke(gridLayoutManager, spanSizeLookup, num.intValue()));
    }

    public final int invoke(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup, int i) {
        SparseArrayCompat sparseArrayCompat;
        SparseArrayCompat sparseArrayCompat2;
        Intrinsics.m373b(gridLayoutManager, "layoutManager");
        Intrinsics.m373b(spanSizeLookup, "oldLookup");
        int itemViewType = this.this$0.getItemViewType(i);
        sparseArrayCompat = this.this$0.f4020a;
        if (sparseArrayCompat.get(itemViewType) != null) {
            return gridLayoutManager.getSpanCount();
        }
        sparseArrayCompat2 = this.this$0.f4021b;
        return sparseArrayCompat2.get(itemViewType) != null ? gridLayoutManager.getSpanCount() : spanSizeLookup.getSpanSize(i);
    }
}
