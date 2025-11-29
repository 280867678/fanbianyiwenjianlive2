package com.niming.weipa.ui.promote.widget;

import android.content.Context;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.RewardRules;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class PromoteAdapterItemView extends BaseView<RewardRules> {
    private TextView o0;
    private TextView p0;

    public PromoteAdapterItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_promote_adapter_item_view;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (TextView) findViewById(R.id.tvInvitePersonNum);
        this.p0 = (TextView) findViewById(R.id.tvVipDays);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView textView = this.o0;
        textView.setText(((RewardRules) this.data).getPerson() + "人");
        TextView textView2 = this.p0;
        textView2.setText(((RewardRules) this.data).getDay() + "天");
    }
}
