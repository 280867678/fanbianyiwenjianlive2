package com.hex.wanshiwu.v2.nidongde.wowo.index;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.wowo.api.model.WoWoVideo;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WoWoIndexAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wowo.index.WoWoIndexAdapter */
/* loaded from: classes2.dex */
public final class WoWoIndexAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f31632H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WoWoIndexAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31632H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) helper.getView(R.id.header_content);
        textView.setText((String) item.m11901c());
        textView.setTextColor(ResUtil.m8910a(R.color.black));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        WoWoVideo woWoVideo = (WoWoVideo) item.m11901c();
        holder.setText(R.id.video_title, woWoVideo.getVideoName());
        GlideUtil.m14701a(this.f31632H, AppConst.WoWoConfig.f28936c, (ImageView) holder.getView(R.id.video_img), woWoVideo.getVideoCover());
    }
}
