package com.hex.wanshiwu.v2.nidongde.yingtao.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: YTVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.video.YTVideosAdapter */
/* loaded from: classes2.dex */
public final class YTVideosAdapter extends BaseQuickAdapter<YTVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f32067F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YTVideosAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f32067F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull YTVideo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getTitle());
        GlideUtil.m14701a(this.f32067F, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.video_img), item.getImg());
    }
}
