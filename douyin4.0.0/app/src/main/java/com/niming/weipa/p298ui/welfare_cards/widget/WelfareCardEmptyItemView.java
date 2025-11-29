package com.niming.weipa.p298ui.welfare_cards.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.welfare_cards.widget.WelfareCardEmptyItemView */
/* loaded from: classes2.dex */
public class WelfareCardEmptyItemView extends BaseView<String> {

    /* renamed from: a */
    private ImageView f32463a;

    /* renamed from: b */
    private TextView f32464b;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_empty_welfare_card;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public WelfareCardEmptyItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32463a = (ImageView) findViewById(R.id.iv_icon);
        this.f32464b = (TextView) findViewById(R.id.tv_tip);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f32464b.setText((CharSequence) this.data);
    }
}
