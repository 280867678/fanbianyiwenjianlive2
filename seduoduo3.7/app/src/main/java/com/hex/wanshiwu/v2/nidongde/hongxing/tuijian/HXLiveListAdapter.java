package com.hex.wanshiwu.v2.nidongde.hongxing.tuijian;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveModel;
import com.hex.wanshiwu.v2.nidongde.hongxing.util.HXImgUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HXLiveListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.tuijian.HXLiveListAdapter */
/* loaded from: classes2.dex */
public final class HXLiveListAdapter extends BaseQuickAdapter<HXLiveModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f29959F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HXLiveListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29959F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull HXLiveModel video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        holder.setText(R.id.online_num, String.valueOf(video.getOnline_num()));
        GlideUtil.m14701a(this.f29959F, AppConst.HXConfig.f28798c, (ImageView) holder.getView(R.id.video_img), HXImgUtil.m13296d(video.getThumb()));
    }
}
