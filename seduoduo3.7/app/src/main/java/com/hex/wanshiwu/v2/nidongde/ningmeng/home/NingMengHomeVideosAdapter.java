package com.hex.wanshiwu.v2.nidongde.ningmeng.home;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NingMengHomeVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.home.NingMengHomeVideosAdapter */
/* loaded from: classes2.dex */
public final class NingMengHomeVideosAdapter extends BaseQuickAdapter<NingMengVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31060F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NingMengHomeVideosAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31060F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull NingMengVideo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getTitle());
        GlideUtil.m14701a(this.f31060F, AppConst.NingMengConfig.f28883f, (ImageView) holder.getView(R.id.video_img), item.getCover());
    }
}
