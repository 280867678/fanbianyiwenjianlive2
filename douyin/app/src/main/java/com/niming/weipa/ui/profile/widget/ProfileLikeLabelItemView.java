package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.LabelHeaderLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileLikeLabelItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/ProfileLikeLabelItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/LabelTagInfoModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class ProfileLikeLabelItemView extends BaseView<LabelTagInfoModel> {
    private HashMap o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileLikeLabelItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_profile_like_label;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        List<String> cover = ((LabelTagInfoModel) data).getCover();
        Intrinsics.checkExpressionValueIsNotNull(cover, "data.cover");
        ((LabelHeaderLayout) a(com.niming.weipa.R.id.labelHeaderLayout)).setHeaderIcons(cover);
        TextView tvTitle = (TextView) a(com.niming.weipa.R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvTitle.setText(((LabelTagInfoModel) data2).getTitle());
        TextView tvDetail = (TextView) a(com.niming.weipa.R.id.tvDetail);
        Intrinsics.checkExpressionValueIsNotNull(tvDetail, "tvDetail");
        StringBuilder sb = new StringBuilder();
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        sb.append(NumericFormatUtils.a(String.valueOf(((LabelTagInfoModel) data3).getJoin())));
        sb.append("人参");
        sb.append("与·");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        sb.append(NumericFormatUtils.a(String.valueOf(((LabelTagInfoModel) data4).getPlay())));
        sb.append("次播放");
        tvDetail.setText(sb.toString());
    }
}
