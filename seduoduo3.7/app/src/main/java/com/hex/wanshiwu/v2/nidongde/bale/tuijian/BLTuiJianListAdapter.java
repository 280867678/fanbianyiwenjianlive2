package com.hex.wanshiwu.v2.nidongde.bale.tuijian;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideo;
import com.hex.wanshiwu.v2.nidongde.bale.util.BLUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BLTuiJianListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.tuijian.BLTuiJianListAdapter */
/* loaded from: classes2.dex */
public final class BLTuiJianListAdapter extends BaseQuickAdapter<BLVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f29512F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BLTuiJianListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29512F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull BLVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        GlideUtil.m14701a(this.f29512F, AppConst.BaLeConfig.f28765b, (ImageView) holder.getView(R.id.video_img), BLUtil.f29521a.m13963a(video.getCoverbase64().getUrl()));
    }
}
