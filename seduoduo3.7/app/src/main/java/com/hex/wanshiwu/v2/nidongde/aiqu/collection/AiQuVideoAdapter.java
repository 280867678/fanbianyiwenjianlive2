package com.hex.wanshiwu.v2.nidongde.aiqu.collection;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AiQuVideoAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.collection.AiQuVideoAdapter */
/* loaded from: classes2.dex */
public final class AiQuVideoAdapter extends BaseQuickAdapter<AiQuVideoModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f29294F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiQuVideoAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29294F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull AiQuVideoModel video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getName());
        GlideUtil.m14701a(this.f29294F, AppConst.AiQuConfig.f28763b, (ImageView) holder.getView(R.id.video_img), video.getCover());
    }
}
