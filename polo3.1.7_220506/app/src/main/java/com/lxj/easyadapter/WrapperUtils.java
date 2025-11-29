package com.lxj.easyadapter;

import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import p509g.p514i.p515a.AbstractC6239d;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: WrapperUtils.kt */
/* loaded from: classes.dex */
public final class WrapperUtils {

    /* renamed from: a */
    public static final WrapperUtils f4033a = new WrapperUtils();

    /* renamed from: a */
    public final void m18665a(RecyclerView recyclerView, final AbstractC6239d<? super GridLayoutManager, ? super GridLayoutManager.SpanSizeLookup, ? super Integer, Integer> dVar) {
        Intrinsics.m373b(recyclerView, "recyclerView");
        Intrinsics.m373b(dVar, "fn");
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.lxj.easyadapter.WrapperUtils$onAttachedToRecyclerView$1
                @Override // android.support.p004v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    AbstractC6239d dVar2 = AbstractC6239d.this;
                    RecyclerView.LayoutManager layoutManager2 = layoutManager;
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                    Intrinsics.m377a((Object) spanSizeLookup2, "spanSizeLookup");
                    return ((Number) dVar2.invoke(layoutManager2, spanSizeLookup2, Integer.valueOf(i))).intValue();
                }
            });
            gridLayoutManager.setSpanCount(gridLayoutManager.getSpanCount());
        }
    }

    /* renamed from: a */
    public final void m18666a(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.m373b(viewHolder, "holder");
        View view = viewHolder.itemView;
        Intrinsics.m377a((Object) view, "holder.itemView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }
}
