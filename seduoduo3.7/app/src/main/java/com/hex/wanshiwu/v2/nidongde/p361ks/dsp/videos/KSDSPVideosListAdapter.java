package com.hex.wanshiwu.v2.nidongde.p361ks.dsp.videos;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KSDSPVideosListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.dsp.videos.KSDSPVideosListAdapter */
/* loaded from: classes2.dex */
public final class KSDSPVideosListAdapter extends BaseQuickAdapter<KSVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f30221F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KSDSPVideosListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30221F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull KSVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        GlideUtil.m14701a(this.f30221F, AppConst.XiongMaoConfig.f28968q, (ImageView) holder.getView(R.id.video_img), Intrinsics.m3930a("KS_IMG:", (Object) video.getThumbImg()));
    }
}
