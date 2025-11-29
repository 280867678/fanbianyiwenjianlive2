package com.hex.wanshiwu.v2.nidongde.tjj.home;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentModel;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TJJHomeAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tjj.home.TJJHomeAdapter */
/* loaded from: classes2.dex */
public final class TJJHomeAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f31441H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TJJHomeAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31441H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        ((TextView) holder.getView(R.id.header_content)).setText(((TJJHomeContentModel) item.m11901c()).getStationName());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        AVFVideo aVFVideo = (AVFVideo) item.m11901c();
        holder.setText(R.id.video_title, aVFVideo.getTitle());
        GlideUtil.m14701a(this.f31441H, AppConst.TJJConfig.f28920f, (ImageView) holder.getView(R.id.video_img), aVFVideo.getVideoImg());
    }
}
