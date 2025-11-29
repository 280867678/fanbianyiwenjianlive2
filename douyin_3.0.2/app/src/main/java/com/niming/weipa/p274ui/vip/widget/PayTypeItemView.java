package com.niming.weipa.p274ui.vip.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.L;

/* renamed from: com.niming.weipa.ui.vip.widget.PayTypeItemView */
/* loaded from: classes2.dex */
public class PayTypeItemView extends BaseView<VipListsModel.PaymentBean> {

    /* renamed from: a */
    AbstractC5435a f28867a;

    /* renamed from: b */
    private ImageView f28868b;

    /* renamed from: c */
    private TextView f28869c;

    /* renamed from: d */
    private LinearLayout f28870d;

    /* renamed from: com.niming.weipa.ui.vip.widget.PayTypeItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5435a {
        /* renamed from: a */
        void mo6684a(PayTypeItemView payTypeItemView, VipListsModel.PaymentBean paymentBean);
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
        this.f28868b = (ImageView) findViewById(R.id.iv_icon);
        this.f28869c = (TextView) findViewById(R.id.tv_name);
        this.f28870d = (LinearLayout) findViewById(R.id.ll_root);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f28870d.setSelected(((VipListsModel.PaymentBean) this.data).isSelected());
        this.f28869c.setText(((VipListsModel.PaymentBean) this.data).getName());
        L.m6387a("PayTypeItemView", "data.getImg() = " + ((VipListsModel.PaymentBean) this.data).getImg());
        ImageLoaderUtils.m9148c(this.context, ((VipListsModel.PaymentBean) this.data).getImg(), this.f28868b);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5435a aVar = this.f28867a;
        if (aVar != null) {
            aVar.mo6684a(this, (VipListsModel.PaymentBean) this.data);
        }
    }

    public void setPayTypeItemViewListener(AbstractC5435a aVar) {
        this.f28867a = aVar;
    }
}
