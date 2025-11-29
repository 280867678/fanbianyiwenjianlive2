package com.hex.wanshiwu.v2.nidongde.wqsq.recommend;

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
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQRecommendSection;
import com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQVideo;
import com.hex.wanshiwu.util.GlideUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WQSQRecommendVideoAdapter.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.recommend.WQSQRecommendVideoAdapter */
/* loaded from: classes2.dex */
public final class WQSQRecommendVideoAdapter extends BaseSectionQuickAdapter<CommonIndexSectionModel, BaseViewHolder> implements LoadMoreModule {
    @NotNull

    /* renamed from: H */
    public final Fragment f31667H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQSQRecommendVideoAdapter(@NotNull Fragment fragment, int i, int i2) {
        super(i, i2, null, 4, null);
        Intrinsics.m3923c(fragment, "fragment");
        this.f31667H = fragment;
        m31984a(R.id.header_more);
    }

    /* renamed from: b */
    public void mo9223a(@NotNull BaseViewHolder helper, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(helper, "helper");
        Intrinsics.m3923c(item, "item");
        TextView textView = (TextView) helper.getView(R.id.header_content);
        textView.setText(((WQSQRecommendSection) item.m11901c()).getName());
        textView.setTextColor(-7829368);
        ((TextView) helper.getView(R.id.header_more)).setTextColor(-7829368);
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setCompoundDrawableTintList(ColorStateList.valueOf(-7829368));
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull CommonIndexSectionModel item) {
        Intrinsics.m3923c(holder, "holder");
        Intrinsics.m3923c(item, "item");
        WQSQVideo wQSQVideo = (WQSQVideo) item.m11901c();
        holder.setText(R.id.video_title, wQSQVideo.getName());
        GlideUtil.m14701a(this.f31667H, AppConst.WoWoConfig.f28936c, (ImageView) holder.getView(R.id.video_img), wQSQVideo.getLogo());
    }
}
