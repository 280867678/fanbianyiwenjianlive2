package com.hex.wanshiwu.v2.nidongde.xiangjiao.search;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XJSearchAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.search.XJSearchAdapter */
/* loaded from: classes2.dex */
public final class XJSearchAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> {
    @NotNull

    /* renamed from: H */
    public final Fragment f31768H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XJSearchAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31768H = fragment;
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
        XJVideoModel xJVideoModel = (XJVideoModel) item.m11901c();
        holder.setText(R.id.video_title, xJVideoModel.getTitle());
        GlideUtil.m14701a(this.f31768H, AppConst.XiangJiaoConfig.f28941b, (ImageView) holder.getView(R.id.video_img), xJVideoModel.getCoverpic());
        holder.setText(R.id.video_score, xJVideoModel.getScorenum());
        holder.setText(R.id.video_duration, xJVideoModel.getDuration());
        holder.getView(R.id.icon_bf).setVisibility(8);
        holder.getView(R.id.icon_vip).setVisibility(Intrinsics.m3933a((Object) xJVideoModel.getIsvip(), (Object) "1") ? 0 : 4);
        int b = XJUtil.m10221b(xJVideoModel);
        ImageView imageView = (ImageView) holder.getView(R.id.icon_definition);
        if (b == -1) {
            imageView.setVisibility(4);
            return;
        }
        imageView.setVisibility(0);
        imageView.setImageResource(b);
    }
}
