package com.hex.wanshiwu.v2.nidongde.p363mt.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response.MTV2Video;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MTVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.video.MTVideosAdapter */
/* loaded from: classes2.dex */
public final class MTVideosAdapter extends BaseQuickAdapter<MTV2Video, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31035F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTVideosAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31035F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull MTV2Video item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getVod_name());
        GlideUtil.m14701a(this.f31035F, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.video_img), item.getVod_pic());
    }
}
