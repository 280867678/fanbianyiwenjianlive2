package com.hex.wanshiwu.v2.nidongde.fiftygrey.home;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.glide.p347fg.FGImageUtil;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FGHomeVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.home.FGHomeVideosAdapter */
/* loaded from: classes2.dex */
public final class FGHomeVideosAdapter extends BaseQuickAdapter<FGVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f29720F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FGHomeVideosAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29720F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull FGVideo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.video_title)).setText(item.getTitle());
        GlideUtil.m14701a(this.f29720F, AppConst.FGConfig.f28783j, (ImageView) holder.getView(R.id.video_img), FGImageUtil.m14582b(item.getThumb_cover()));
    }
}
