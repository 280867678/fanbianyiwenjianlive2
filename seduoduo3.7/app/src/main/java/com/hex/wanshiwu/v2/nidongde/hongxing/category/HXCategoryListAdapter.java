package com.hex.wanshiwu.v2.nidongde.hongxing.category;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HXCategoryListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.category.HXCategoryListAdapter */
/* loaded from: classes2.dex */
public final class HXCategoryListAdapter extends BaseQuickAdapter<HXVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f29923F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HXCategoryListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29923F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull HXVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        GlideUtil.m14701a(this.f29923F, AppConst.HXConfig.f28798c, (ImageView) holder.getView(R.id.video_img), video.getThumb());
        holder.setText(R.id.video_score, video.getScore());
        holder.setText(R.id.video_duration, video.getDuration());
        holder.getView(R.id.item_root).setBackgroundColor(this.f29923F.m38807G().getColor(R.color.xj_bg));
        holder.getView(R.id.icon_bf).setVisibility(8);
    }
}
