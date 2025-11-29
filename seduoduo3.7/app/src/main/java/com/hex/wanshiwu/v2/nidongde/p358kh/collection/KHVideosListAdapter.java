package com.hex.wanshiwu.v2.nidongde.p358kh.collection;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KHVideosListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.collection.KHVideosListAdapter */
/* loaded from: classes2.dex */
public final class KHVideosListAdapter extends BaseQuickAdapter<KHVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30022F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHVideosListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30022F = fragment;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull KHVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        GlideUtil.m14701a(this.f30022F, AppConst.KHConfig.f28807i, (ImageView) holder.getView(R.id.video_img), video.getCover());
        holder.setText(R.id.video_score, KHUtil.m13051a(video.getVisits()));
        holder.setText(R.id.video_duration, video.getTimes());
    }
}
