package com.niming.weipa.ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class BuyVipRecordEmptyView extends BaseView<String> {
    private ImageView o0;
    private TextView p0;

    public BuyVipRecordEmptyView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_empty_buy_vip_record;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (ImageView) findViewById(R.id.iv_icon);
        this.p0 = (TextView) findViewById(R.id.tv_tip);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.p0.setText((CharSequence) this.data);
    }
}
