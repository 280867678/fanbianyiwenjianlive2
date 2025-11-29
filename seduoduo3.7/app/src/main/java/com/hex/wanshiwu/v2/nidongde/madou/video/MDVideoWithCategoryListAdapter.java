package com.hex.wanshiwu.v2.nidongde.madou.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideo;
import com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDVideoWithCategory;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MDVideoWithCategoryListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.video.MDVideoWithCategoryListAdapter */
/* loaded from: classes2.dex */
public final class MDVideoWithCategoryListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f30910H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDVideoWithCategoryListAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30910H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        MDVideoWithCategory mDVideoWithCategory = (MDVideoWithCategory) item.m11901c();
        ((TextView) helper.getView(R.id.header_content)).setText(mDVideoWithCategory.getNav_title());
        ((TextView) helper.getView(R.id.header_more)).setText(' ' + mDVideoWithCategory.getNav_amount() + "部 ");
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        MDVideo mDVideo = (MDVideo) item.m11901c();
        holder.setText(R.id.video_title, mDVideo.getVod_name());
        holder.setText(R.id.video_duration, mDVideo.getVod_length());
        GlideUtil.m14701a(this.f30910H, AppConst.HGConfig.f28795j, (ImageView) holder.getView(R.id.video_img), mDVideo.getImageUrl());
    }
}
