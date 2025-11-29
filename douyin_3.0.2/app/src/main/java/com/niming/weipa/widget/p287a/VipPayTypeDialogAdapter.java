package com.niming.weipa.widget.p287a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.widget.adapter_view.VipPayTypeItemView;

/* renamed from: com.niming.weipa.widget.a.a */
/* loaded from: classes2.dex */
public class VipPayTypeDialogAdapter extends BaseAdapter<VipListsModel.PaymentBean> {
    public VipPayTypeDialogAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        VipPayTypeItemView vipPayTypeItemView = new VipPayTypeItemView(context);
        vipPayTypeItemView.addAdapterReference(this);
        return vipPayTypeItemView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VipListsModel.PaymentBean paymentBean) {
        if (view instanceof VipPayTypeItemView) {
            ((VipPayTypeItemView) view).setData(paymentBean);
        }
    }
}
