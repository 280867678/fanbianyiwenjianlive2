package com.hex.wanshiwu.v2.nidongde.ningmeng.style;

import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengLabel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NingMengStyleContentAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.style.NingMengStyleContentAdapter */
/* loaded from: classes2.dex */
public final class NingMengStyleContentAdapter extends BaseQuickAdapter<NingMengLabel, BaseViewHolder> implements LoadMoreModule {
    public NingMengStyleContentAdapter(int i) {
        super(i, null, 2, null);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull NingMengLabel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        holder.setText(R.id.content, item.getVlName());
    }
}
