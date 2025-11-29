package com.hex.wanshiwu.v2.nidongde.yumi.video;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiVideoModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: YuMiVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.video.YuMiVideosAdapter */
/* loaded from: classes2.dex */
public final class YuMiVideosAdapter extends BaseQuickAdapter<YuMiVideoModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f32142F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YuMiVideosAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f32142F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull YuMiVideoModel video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        GlideUtil.m14701a(this.f32142F, AppConst.YuMiConfig.f28998b, (ImageView) holder.getView(R.id.video_img), video.getCoverpic());
        holder.setText(R.id.video_score, video.getScorenum());
        holder.setText(R.id.video_duration, video.getDuration());
        holder.getView(R.id.icon_vip).setVisibility(Intrinsics.m3933a((Object) video.getIsvip(), (Object) "1") ? 0 : 4);
    }
}
