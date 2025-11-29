package com.hex.wanshiwu.v2.nidongde.loufeng.main;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.loufeng.api.LFInfo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LFListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.main.LFListAdapter */
/* loaded from: classes2.dex */
public final class LFListAdapter extends BaseQuickAdapter<LFInfo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30430F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LFListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30430F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull LFInfo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getArea_name() + '|' + video.getCity_name() + '\n' + video.getTitle());
        GlideUtil.m14701a(this.f30430F, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.video_img), video.getPic());
    }
}
