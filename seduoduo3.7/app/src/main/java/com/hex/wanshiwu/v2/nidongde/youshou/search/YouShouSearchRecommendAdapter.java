package com.hex.wanshiwu.v2.nidongde.youshou.search;

import android.content.res.ColorStateList;
import android.os.Build;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.model.CommonIndexSectionModel;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouImgUtil;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: YouShouSearchRecommendAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.search.YouShouSearchRecommendAdapter */
/* loaded from: classes2.dex */
public final class YouShouSearchRecommendAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f32102H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YouShouSearchRecommendAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f32102H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) helper.getView(R.id.header_content);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText((String) item.m11901c());
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setCompoundDrawableTintList(ColorStateList.valueOf(ResUtil.m8910a(R.color.qiyou_indication_selected)));
        }
        ((TextView) helper.getView(R.id.header_more)).setVisibility(8);
        ((ImageView) helper.getView(R.id.header_more_icon)).setVisibility(8);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        YouShouVideo youShouVideo = (YouShouVideo) item.m11901c();
        TextView textView = (TextView) holder.getView(R.id.video_title);
        textView.setTextColor(textView.getContext().getResources().getColor(R.color.white));
        textView.setText(youShouVideo.getName());
        GlideUtil.m14701a(this.f32102H, AppConst.BaLeConfig.f28765b, (ImageView) holder.getView(R.id.video_img), YouShouImgUtil.f32106a.m9443b(youShouVideo.getPic()));
    }
}
