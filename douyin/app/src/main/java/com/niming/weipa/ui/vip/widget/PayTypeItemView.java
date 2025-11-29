package com.niming.weipa.ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.utils.u;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class PayTypeItemView extends BaseView<VipListsModel.PaymentBean> {
    private ImageView o0;
    private TextView p0;
    private LinearLayout q0;
    a r0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(PayTypeItemView payTypeItemView, VipListsModel.PaymentBean paymentBean);
    }

    public PayTypeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_vip_pay_type_item;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (ImageView) findViewById(R.id.iv_icon);
        this.p0 = (TextView) findViewById(R.id.tv_name);
        this.q0 = (LinearLayout) findViewById(R.id.ll_root);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.r0;
        if (aVar != null) {
            aVar.a(this, (VipListsModel.PaymentBean) this.data);
        }
    }

    public void setPayTypeItemViewListener(a aVar) {
        this.r0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.q0.setSelected(((VipListsModel.PaymentBean) this.data).isSelected());
        this.p0.setText(((VipListsModel.PaymentBean) this.data).getName());
        u.a("PayTypeItemView", "data.getImg() = " + ((VipListsModel.PaymentBean) this.data).getImg());
        com.niming.weipa.c.a.b(this.context, ((VipListsModel.PaymentBean) this.data).getImg(), this.o0);
    }
}
