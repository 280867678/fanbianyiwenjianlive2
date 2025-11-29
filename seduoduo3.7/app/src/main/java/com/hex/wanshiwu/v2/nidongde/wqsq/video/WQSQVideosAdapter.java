package com.hex.wanshiwu.v2.nidongde.wqsq.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WQSQVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.video.WQSQVideosAdapter */
/* loaded from: classes2.dex */
public final class WQSQVideosAdapter extends BaseQuickAdapter<WQSQVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31684F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQSQVideosAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31684F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull WQSQVideo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getName());
        GlideUtil.m14701a(this.f31684F, AppConst.WoWoConfig.f28936c, (ImageView) holder.getView(R.id.video_img), item.getLogo());
    }
}
