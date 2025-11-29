package com.hex.wanshiwu.v2.nidongde.hongxing.search;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXVideo;
import com.hex.wanshiwu.v2.nidongde.hongxing.util.HXImgUtil;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HXSearchAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.search.HXSearchAdapter */
/* loaded from: classes2.dex */
public final class HXSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f29952H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HXSearchAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29952H = fragment;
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
        HXVideo hXVideo = (HXVideo) item.m11901c();
        holder.setText(R.id.video_title, hXVideo.getTitle());
        GlideUtil.m14701a(this.f29952H, AppConst.HXConfig.f28798c, (ImageView) holder.getView(R.id.video_img), HXImgUtil.m13296d(hXVideo.getThumb()));
        holder.setText(R.id.video_score, hXVideo.getScore());
        holder.setText(R.id.video_duration, hXVideo.getDuration());
        holder.getView(R.id.icon_bf).setVisibility(8);
    }
}
