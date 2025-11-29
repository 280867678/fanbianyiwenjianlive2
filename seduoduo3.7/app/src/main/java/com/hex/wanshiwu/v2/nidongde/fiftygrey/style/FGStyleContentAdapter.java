package com.hex.wanshiwu.v2.nidongde.fiftygrey.style;

import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FGStyleContentAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.style.FGStyleContentAdapter */
/* loaded from: classes2.dex */
public final class FGStyleContentAdapter extends BaseQuickAdapter<FGStyle, BaseViewHolder> implements LoadMoreModule {
    public FGStyleContentAdapter(int i) {
        super(i, null, 2, null);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull FGStyle item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        holder.setText(R.id.content, item.getName());
    }
}
