package com.hex.wanshiwu.v2.nidongde.p357hg.shouye;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGShouYeSectionModel;
import com.hex.wanshiwu.v2.nidongde.p357hg.api.model.HGVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HGShouYeTabListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hg.shouye.HGShouYeTabListAdapter */
/* loaded from: classes2.dex */
public final class HGShouYeTabListAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f29896H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HGShouYeTabListAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29896H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        ((TextView) helper.getView(R.id.header_content)).setText(((HGShouYeSectionModel) item.m11901c()).getName());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        HGVideo hGVideo = (HGVideo) item.m11901c();
        holder.setText(R.id.video_title, hGVideo.getMovName());
        holder.setText(R.id.video_duration, hGVideo.getMins());
        GlideUtil.m14701a(this.f29896H, AppConst.HGConfig.f28795j, (ImageView) holder.getView(R.id.video_img), Intrinsics.m3930a(AppConst.HGConfig.f28791f, (Object) hGVideo.getCover()));
    }
}
