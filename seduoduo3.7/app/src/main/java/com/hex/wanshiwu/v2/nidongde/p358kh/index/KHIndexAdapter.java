package com.hex.wanshiwu.v2.nidongde.p358kh.index;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHChannel;
import com.hex.wanshiwu.v2.nidongde.p358kh.api.model.KHVideo;
import com.hex.wanshiwu.v2.nidongde.p358kh.util.KHUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KHIndexAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.index.KHIndexAdapter */
/* loaded from: classes2.dex */
public final class KHIndexAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f30027H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHIndexAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30027H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        ((TextView) helper.getView(R.id.header_content)).setText(((KHChannel) item.m11901c()).getName());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        KHVideo kHVideo = (KHVideo) item.m11901c();
        holder.setText(R.id.video_title, kHVideo.getTitle());
        GlideUtil.m14701a(this.f30027H, AppConst.KHConfig.f28807i, (ImageView) holder.getView(R.id.video_img), kHVideo.getCover());
        holder.setText(R.id.video_score, KHUtil.m13051a(kHVideo.getVisits()));
        holder.setText(R.id.video_duration, kHVideo.getTimes());
    }
}
