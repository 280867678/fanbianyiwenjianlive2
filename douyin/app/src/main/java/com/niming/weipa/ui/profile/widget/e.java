package com.niming.weipa.ui.profile.widget;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.LabelHeaderLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LabelBinder.kt */
/* loaded from: classes2.dex */
public final class e extends c<LabelTagInfoModel> {
    public e() {
        a(R.id.labelRootView);
    }

    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_label;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull LabelTagInfoModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        ((TextView) holder.getView(R.id.tvTitle)).setText(data.getTitle());
        List<String> cover = data.getCover();
        Intrinsics.checkExpressionValueIsNotNull(cover, "data.cover");
        ((LabelHeaderLayout) holder.getView(R.id.ivImage)).setHeaderIcons(cover);
        ((TextView) holder.getView(R.id.tvDescribe)).setText(NumericFormatUtils.a(String.valueOf(data.getJoin())) + "人参与 · " + NumericFormatUtils.a(String.valueOf(data.getPlay())) + "次播放");
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull LabelTagInfoModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.a((e) holder, view, (View) data, i);
        DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
        dataBean.setKeys_title(data.getTitle());
        dataBean.setKey_id(data.getId());
        DiscoveredDetailActivity2.u0.a(d(), dataBean);
    }
}
