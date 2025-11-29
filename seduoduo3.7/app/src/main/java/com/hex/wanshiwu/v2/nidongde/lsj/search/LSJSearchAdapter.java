package com.hex.wanshiwu.v2.nidongde.lsj.search;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJVideo;
import com.hex.wanshiwu.v2.nidongde.lsj.util.LSJDescUtil;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LSJSearchAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.search.LSJSearchAdapter */
/* loaded from: classes2.dex */
public final class LSJSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {

    /* renamed from: H */
    public final int f30571H;
    @NotNull

    /* renamed from: I */
    public final Fragment f30572I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJSearchAdapter(int i, @NotNull Fragment fragment, int i2, int i3) {
        super(i2, i3, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30571H = i;
        this.f30572I = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        ((TextView) helper.getView(R.id.header_content)).setText((String) item.m11901c());
        helper.getView(R.id.header_more).setVisibility(4);
        helper.getView(R.id.header_more_icon).setVisibility(4);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        LSJVideo lSJVideo = (LSJVideo) item.m11901c();
        ((TextView) holder.getView(R.id.like_times)).setText(LSJDescUtil.f30580a.m12460a(lSJVideo.getFakeLikes()));
        ((TextView) holder.getView(R.id.video_title)).setText(lSJVideo.getTitle());
        GlideUtil.m14701a(this.f30572I, this.f30571H == Platform.LSJ.f31561ua ? AppConst.LSJConfig.f28824i : AppConst.CLConfig.f28766a, (ImageView) holder.getView(R.id.video_img), lSJVideo.getVideoImg());
    }
}
