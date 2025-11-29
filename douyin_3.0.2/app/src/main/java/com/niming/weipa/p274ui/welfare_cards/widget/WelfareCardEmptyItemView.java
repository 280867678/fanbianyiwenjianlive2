package com.niming.weipa.p274ui.welfare_cards.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;

/* renamed from: com.niming.weipa.ui.welfare_cards.widget.WelfareCardEmptyItemView */
/* loaded from: classes2.dex */
public class WelfareCardEmptyItemView extends BaseView<String> {

    /* renamed from: a */
    private ImageView f28976a;

    /* renamed from: b */
    private TextView f28977b;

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
        this.f28976a = (ImageView) findViewById(R.id.iv_icon);
        this.f28977b = (TextView) findViewById(R.id.tv_tip);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f28977b.setText((CharSequence) this.data);
    }
}
