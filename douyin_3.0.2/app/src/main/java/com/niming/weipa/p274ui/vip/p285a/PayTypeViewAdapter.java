package com.niming.weipa.p274ui.vip.p285a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p274ui.vip.widget.PayTypeItemView;

/* renamed from: com.niming.weipa.ui.vip.a.d */
/* loaded from: classes2.dex */
public class PayTypeViewAdapter extends BaseAdapter<VipListsModel.PaymentBean> {
    public PayTypeViewAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PayTypeItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VipListsModel.PaymentBean paymentBean) {
        if (view instanceof PayTypeItemView) {
            PayTypeItemView payTypeItemView = (PayTypeItemView) view;
            payTypeItemView.setPayTypeItemViewListener(new PayTypeItemView.AbstractC5435a() { // from class: com.niming.weipa.ui.vip.a.d.1
                @Override // com.niming.weipa.p274ui.vip.widget.PayTypeItemView.AbstractC5435a
                /* renamed from: a */
                public void mo6684a(PayTypeItemView payTypeItemView2, VipListsModel.PaymentBean paymentBean2) {
                    PayTypeViewAdapter.this.m6712a(payTypeItemView2, paymentBean2);
                }
            });
            payTypeItemView.setData(paymentBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6712a(PayTypeItemView payTypeItemView, VipListsModel.PaymentBean paymentBean) {
        for (VipListsModel.PaymentBean paymentBean2 : getData()) {
            if (paymentBean2.getId().equals(paymentBean.getId())) {
                paymentBean2.setSelected(true);
            } else {
                paymentBean2.setSelected(false);
            }
        }
        notifyDataSetHasChanged();
    }

    /* renamed from: a */
    public VipListsModel.PaymentBean m6715a() {
        for (VipListsModel.PaymentBean paymentBean : getData()) {
            if (paymentBean.isSelected()) {
                return paymentBean;
            }
        }
        return null;
    }
}
