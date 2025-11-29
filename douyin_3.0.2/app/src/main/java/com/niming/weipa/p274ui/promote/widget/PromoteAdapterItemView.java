package com.niming.weipa.p274ui.promote.widget;

import android.content.Context;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.RewardRules;

/* renamed from: com.niming.weipa.ui.promote.widget.PromoteAdapterItemView */
/* loaded from: classes2.dex */
public class PromoteAdapterItemView extends BaseView<RewardRules> {

    /* renamed from: a */
    private TextView f28491a;

    /* renamed from: b */
    private TextView f28492b;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_promote_adapter_item_view;
    }

    public PromoteAdapterItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28491a = (TextView) findViewById(R.id.tvInvitePersonNum);
        this.f28492b = (TextView) findViewById(R.id.tvVipDays);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView textView = this.f28491a;
        textView.setText(((RewardRules) this.data).getPerson() + "人");
        TextView textView2 = this.f28492b;
        textView2.setText(((RewardRules) this.data).getDay() + "天");
    }
}
