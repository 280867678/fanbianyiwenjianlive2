package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.FeedbackReplyBotModel;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeedbackReceiveBootChildItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/feedback/widget/FeedbackReceiveBootChildItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/FeedbackReplyBotModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackReceiveBootChildItemView */
/* loaded from: classes2.dex */
public final class FeedbackReceiveBootChildItemView extends BaseView<FeedbackReplyBotModel> {

    /* renamed from: a */
    private HashMap f29737a;

    /* renamed from: a */
    public View m10707a(int i) {
        if (this.f29737a == null) {
            this.f29737a = new HashMap();
        }
        View view = (View) this.f29737a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29737a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m10708a() {
        HashMap hashMap = this.f29737a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_feed_back_boot_child;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackReceiveBootChildItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvTips = (TextView) m10707a(C5205R.C5207id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvTips.setText(((FeedbackReplyBotModel) data).getTitle());
    }
}
