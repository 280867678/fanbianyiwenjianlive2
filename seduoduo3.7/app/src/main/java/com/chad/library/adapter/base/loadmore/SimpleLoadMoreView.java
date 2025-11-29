package com.chad.library.adapter.base.loadmore;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.C2887R;
import com.chad.library.adapter.base.util.AdapterUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleLoadMoreView.kt */
/* loaded from: classes.dex */
public final class SimpleLoadMoreView extends BaseLoadMoreView {
    @Override // com.chad.library.adapter.base.loadmore.BaseLoadMoreView
    @NotNull
    /* renamed from: a */
    public View mo31853a(@NotNull ViewGroup parent) {
        Intrinsics.m3921d(parent, "parent");
        return AdapterUtils.m31787a(parent, C2887R.C2892layout.brvah_quick_view_load_more);
    }

    @Override // com.chad.library.adapter.base.loadmore.BaseLoadMoreView
    @NotNull
    /* renamed from: b */
    public View mo31851b(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        return holder.getView(C2887R.C2891id.load_more_load_end_view);
    }

    @Override // com.chad.library.adapter.base.loadmore.BaseLoadMoreView
    @NotNull
    /* renamed from: c */
    public View mo31850c(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        return holder.getView(C2887R.C2891id.load_more_load_fail_view);
    }

    @Override // com.chad.library.adapter.base.loadmore.BaseLoadMoreView
    @NotNull
    /* renamed from: d */
    public View mo31849d(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        return holder.getView(C2887R.C2891id.load_more_loading_view);
    }

    @Override // com.chad.library.adapter.base.loadmore.BaseLoadMoreView
    @NotNull
    /* renamed from: a */
    public View mo31852a(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        return holder.getView(C2887R.C2891id.load_more_load_complete_view);
    }
}
