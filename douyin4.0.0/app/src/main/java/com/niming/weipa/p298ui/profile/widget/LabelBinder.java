package com.niming.weipa.p298ui.profile.widget;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.p298ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.LabelHeaderLayout;
import com.wechat.gogogo_0423.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LabelBinder.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J(\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u000f"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/LabelBinder;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/LabelTagInfoModel;", "()V", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onChildClick", "view", "Landroid/view/View;", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LabelBinder extends QuickItemBinder<LabelTagInfoModel> {
    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_label;
    }

    public LabelBinder() {
        m27150a(R.id.labelRootView);
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull LabelTagInfoModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        ((TextView) holder.getView(R.id.tvTitle)).setText(data.getTitle());
        List<String> cover = data.getCover();
        Intrinsics.checkExpressionValueIsNotNull(cover, "data.cover");
        ((LabelHeaderLayout) holder.getView(R.id.ivImage)).setHeaderIcons(cover);
        ((TextView) holder.getView(R.id.tvDescribe)).setText(NumericFormatUtils.m6673a(String.valueOf(data.getJoin())) + "人参与 · " + NumericFormatUtils.m6673a(String.valueOf(data.getPlay())) + "次播放");
    }

    /* renamed from: a */
    public void mo6121c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull LabelTagInfoModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo6121c(holder, view, data, i);
        DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
        dataBean.setKeys_title(data.getTitle());
        dataBean.setKey_id(data.getId());
        DiscoveredDetailActivity2.f29447c.m10961a(m27143d(), dataBean);
    }
}
