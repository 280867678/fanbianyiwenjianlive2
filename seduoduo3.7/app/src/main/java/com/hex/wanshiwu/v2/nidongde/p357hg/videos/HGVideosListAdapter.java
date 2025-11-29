package com.hex.wanshiwu.v2.nidongde.p357hg.videos;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HGVideosListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.videos.HGVideosListAdapter */
/* loaded from: classes2.dex */
public final class HGVideosListAdapter extends BaseQuickAdapter<HGVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f29903F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HGVideosListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29903F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull HGVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getMovName());
        GlideUtil.m14701a(this.f29903F, AppConst.HGConfig.f28795j, (ImageView) holder.getView(R.id.video_img), Intrinsics.m3930a(AppConst.HGConfig.f28791f, (Object) video.getCover()));
        holder.setText(R.id.video_duration, video.getMins());
    }
}
