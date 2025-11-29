package com.niming.weipa.p298ui.promote.widget;

import android.content.Context;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.RewardRules;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.promote.widget.PromoteAdapterItemView */
/* loaded from: classes2.dex */
public class PromoteAdapterItemView extends BaseView<RewardRules> {

    /* renamed from: a */
    private TextView f31671a;

    /* renamed from: b */
    private TextView f31672b;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_promote_adapter_item_view;
    }

    public PromoteAdapterItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f31671a = (TextView) findViewById(R.id.tvInvitePersonNum);
        this.f31672b = (TextView) findViewById(R.id.tvVipDays);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView textView = this.f31671a;
        textView.setText(((RewardRules) this.data).getPerson() + "人");
        TextView textView2 = this.f31672b;
        textView2.setText(((RewardRules) this.data).getDay() + "天");
    }
}
