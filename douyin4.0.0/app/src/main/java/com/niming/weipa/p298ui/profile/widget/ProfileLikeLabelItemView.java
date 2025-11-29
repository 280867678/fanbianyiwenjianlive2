package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.LabelHeaderLayout;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileLikeLabelItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/ProfileLikeLabelItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/LabelTagInfoModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.ProfileLikeLabelItemView */
/* loaded from: classes2.dex */
public final class ProfileLikeLabelItemView extends BaseView<LabelTagInfoModel> {

    /* renamed from: a */
    private HashMap f31576a;

    /* renamed from: a */
    public View m7938a(int i) {
        if (this.f31576a == null) {
            this.f31576a = new HashMap();
        }
        View view = (View) this.f31576a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31576a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7939a() {
        HashMap hashMap = this.f31576a;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileLikeLabelItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        List<String> cover = ((LabelTagInfoModel) data).getCover();
        Intrinsics.checkExpressionValueIsNotNull(cover, "data.cover");
        ((LabelHeaderLayout) m7938a(C5205R.C5207id.labelHeaderLayout)).setHeaderIcons(cover);
        TextView tvTitle = (TextView) m7938a(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvTitle.setText(((LabelTagInfoModel) data2).getTitle());
        TextView tvDetail = (TextView) m7938a(C5205R.C5207id.tvDetail);
        Intrinsics.checkExpressionValueIsNotNull(tvDetail, "tvDetail");
        StringBuilder sb = new StringBuilder();
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        sb.append(NumericFormatUtils.m6673a(String.valueOf(((LabelTagInfoModel) data3).getJoin())));
        sb.append("人参");
        sb.append("与·");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        sb.append(NumericFormatUtils.m6673a(String.valueOf(((LabelTagInfoModel) data4).getPlay())));
        sb.append("次播放");
        tvDetail.setText(sb.toString());
    }
}
