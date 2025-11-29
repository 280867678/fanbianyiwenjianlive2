package com.hex.wanshiwu.v2.nidongde.yingtao.search;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: YTSearchAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.search.YTSearchAdapter */
/* loaded from: classes2.dex */
public final class YTSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f32060H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YTSearchAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f32060H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        ((TextView) helper.getView(R.id.title)).setText((String) item.m11901c());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        YTVideo yTVideo = (YTVideo) item.m11901c();
        ((TextView) holder.getView(R.id.video_title)).setText(yTVideo.getTitle());
        GlideUtil.m14701a(this.f32060H, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.video_img), yTVideo.getImg());
    }
}
