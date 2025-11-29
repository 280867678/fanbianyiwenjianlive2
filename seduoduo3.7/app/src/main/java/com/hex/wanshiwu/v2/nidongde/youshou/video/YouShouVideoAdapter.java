package com.hex.wanshiwu.v2.nidongde.youshou.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouImgUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: YouShouVideoAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.video.YouShouVideoAdapter */
/* loaded from: classes2.dex */
public final class YouShouVideoAdapter extends BaseQuickAdapter<YouShouVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f32108F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouShouVideoAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f32108F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull YouShouVideo item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) holder.getView(R.id.video_title);
        textView.setText(item.getName());
        textView.setTextColor(textView.getResources().getColor(R.color.you_shou_indicator_normal));
        GlideUtil.m14701a(this.f32108F, AppConst.BaLeConfig.f28765b, (ImageView) holder.getView(R.id.video_img), YouShouImgUtil.f32106a.m9443b(item.getPic()));
    }
}
