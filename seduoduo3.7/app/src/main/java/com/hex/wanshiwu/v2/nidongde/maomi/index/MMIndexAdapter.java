package com.hex.wanshiwu.v2.nidongde.maomi.index;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionModel;
import com.hex.wanshiwu.v2.nidongde.maomi.model.MMVideo;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MMIndexAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.index.MMIndexAdapter */
/* loaded from: classes2.dex */
public final class MMIndexAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f30990H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMIndexAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f30990H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        helper.setText(R.id.header_content, ((MMCollectionModel) item.m11901c()).getName());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        MMVideo mMVideo = (MMVideo) item.m11901c();
        holder.setText(R.id.video_title, mMVideo.getName());
        GlideUtil.m14701a(this.f30990H, AppConst.MaoMiConfig.f28863b, (ImageView) holder.getView(R.id.video_img), mMVideo.getImage());
        holder.setText(R.id.video_score, String.valueOf(mMVideo.getRate()));
    }
}
