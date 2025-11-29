package com.hex.wanshiwu.v2.nidongde.qiyou.video;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: QiYouVideosAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.video.QiYouVideosAdapter */
/* loaded from: classes2.dex */
public final class QiYouVideosAdapter extends BaseQuickAdapter<QiYouVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31162F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QiYouVideosAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31162F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull QiYouVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        TextView textView = (TextView) holder.getView(R.id.video_title);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText(video.getTitle());
        holder.setText(R.id.video_duration, video.getDurationStr());
        GlideUtil.m14701a(this.f31162F, AppConst.QiYouConfig.f28892f, (ImageView) holder.getView(R.id.video_img), Intrinsics.m3930a("KS_IMG:", (Object) video.getImgUrl()));
    }
}
