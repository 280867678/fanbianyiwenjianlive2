package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.vip.widget.PayTypeItemView */
/* loaded from: classes2.dex */
public class PayTypeItemView extends BaseView<VipListsModel.PaymentBean> {

    /* renamed from: a */
    AbstractC6470a f32351a;

    /* renamed from: b */
    private ImageView f32352b;

    /* renamed from: c */
    private TextView f32353c;

    /* renamed from: d */
    private LinearLayout f32354d;

    /* renamed from: com.niming.weipa.ui.vip.widget.PayTypeItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6470a {
        /* renamed from: a */
        void mo6864a(PayTypeItemView payTypeItemView, VipListsModel.PaymentBean paymentBean);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_vip_pay_type_item;
    }

    public PayTypeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32352b = (ImageView) findViewById(R.id.iv_icon);
        this.f32353c = (TextView) findViewById(R.id.tv_name);
        this.f32354d = (LinearLayout) findViewById(R.id.ll_root);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f32354d.setSelected(((VipListsModel.PaymentBean) this.data).isSelected());
        this.f32353c.setText(((VipListsModel.PaymentBean) this.data).getName());
        L.m6439a("PayTypeItemView", "data.getImg() = " + ((VipListsModel.PaymentBean) this.data).getImg());
        ImageLoaderUtils.m11504c(this.context, ((VipListsModel.PaymentBean) this.data).getImg(), this.f32352b);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6470a aVar = this.f32351a;
        if (aVar != null) {
            aVar.mo6864a(this, (VipListsModel.PaymentBean) this.data);
        }
    }

    public void setPayTypeItemViewListener(AbstractC6470a aVar) {
        this.f32351a = aVar;
    }
}
