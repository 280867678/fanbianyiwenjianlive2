package com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFVideo;
import com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.AVFYuanChuangModel;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AVFYuanChuangAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.yuanchuang.AVFYuanChuangAdapter */
/* loaded from: classes2.dex */
public final class AVFYuanChuangAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f29466H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AVFYuanChuangAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f29466H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        AVFYuanChuangModel aVFYuanChuangModel = (AVFYuanChuangModel) item.m11901c();
        GlideUtil.m14701a(this.f29466H, AppConst.AVFConfig.f28761i, (ImageView) holder.getView(R.id.actor_img), aVFYuanChuangModel.getActorImg());
        TextView textView = (TextView) holder.getView(R.id.actor_name);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText(aVFYuanChuangModel.getContentName());
        TextView textView2 = (TextView) holder.getView(R.id.actor_info);
        textView2.setTextColor(textView2.getContext().getResources().getColor(R.color.white));
        textView2.setText(aVFYuanChuangModel.getInfo());
        TextView textView3 = (TextView) holder.getView(R.id.header_more);
        textView3.setTextColor(textView3.getContext().getResources().getColor(R.color.xj_header_more_color));
        textView3.setText(aVFYuanChuangModel.getVideoNum() + "部影片");
        ((ImageView) holder.getView(R.id.header_more_icon)).setImageTintList(ColorStateList.valueOf(m31954i().getResources().getColor(R.color.xj_header_more_color)));
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        AVFVideo aVFVideo = (AVFVideo) item.m11901c();
        holder.setText(R.id.video_title, aVFVideo.getTitle());
        GlideUtil.m14701a(this.f29466H, AppConst.AVFConfig.f28761i, (ImageView) holder.getView(R.id.video_img), aVFVideo.getVideoImg());
    }
}
