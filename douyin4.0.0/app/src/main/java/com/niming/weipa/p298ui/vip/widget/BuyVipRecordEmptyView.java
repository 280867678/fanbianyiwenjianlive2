package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.vip.widget.BuyVipRecordEmptyView */
/* loaded from: classes2.dex */
public class BuyVipRecordEmptyView extends BaseView<String> {

    /* renamed from: a */
    private ImageView f32319a;

    /* renamed from: b */
    private TextView f32320b;

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_empty_buy_vip_record;
    }

    public BuyVipRecordEmptyView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32319a = (ImageView) findViewById(R.id.iv_icon);
        this.f32320b = (TextView) findViewById(R.id.tv_tip);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f32320b.setText((CharSequence) this.data);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
    }
}
