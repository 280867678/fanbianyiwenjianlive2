package com.hex.wanshiwu.v2.nidongde.xiangjiao.category;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.util.XJUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XJCategoryListAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.category.XJCategoryListAdapter */
/* loaded from: classes2.dex */
public final class XJCategoryListAdapter extends BaseQuickAdapter<XJVideoModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: F */
    public final Fragment f31724F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XJCategoryListAdapter(@NotNull Fragment fragment, int i) {
        super(i, null, 2, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31724F = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull XJVideoModel video) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(video, "video");
        holder.setText(R.id.video_title, video.getTitle());
        GlideUtil.m14701a(this.f31724F, AppConst.XiangJiaoConfig.f28941b, (ImageView) holder.getView(R.id.video_img), video.getCoverpic());
        holder.setText(R.id.video_score, video.getScorenum());
        holder.setText(R.id.video_duration, video.getDuration());
        holder.getView(R.id.item_root).setBackgroundColor(this.f31724F.m38807G().getColor(R.color.xj_bg));
        holder.getView(R.id.icon_bf).setVisibility(8);
        holder.getView(R.id.icon_vip).setVisibility(Intrinsics.m3933a((Object) video.getIsvip(), (Object) "1") ? 0 : 4);
        int b = XJUtil.m10221b(video);
        ImageView imageView = (ImageView) holder.getView(R.id.icon_definition);
        if (b == -1) {
            imageView.setVisibility(4);
            return;
        }
        imageView.setVisibility(0);
        imageView.setImageResource(b);
    }
}
