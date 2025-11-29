package com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiongMaoDSPVideosListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.dsp.video_list.XiongMaoDSPVideosListAdapter */
/* loaded from: classes2.dex */
public final class XiongMaoDSPVideosListAdapter extends BaseQuickAdapter<XiongMaoVideo, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31963F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoDSPVideosListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31963F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull XiongMaoVideo video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        GlideUtil.m14701a(this.f31963F, AppConst.XiongMaoConfig.f28968q, (ImageView) holder.getView(R.id.video_img), XiongMaoImgUtil.f31973a.m9756b(video.getImg()));
    }
}
