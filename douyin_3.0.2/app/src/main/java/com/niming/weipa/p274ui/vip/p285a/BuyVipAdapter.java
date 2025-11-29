package com.niming.weipa.p274ui.vip.p285a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.p274ui.vip.widget.BuyVipRecordEmptyView;
import com.niming.weipa.p274ui.vip.widget.BuyVipRecordItemView;

/* renamed from: com.niming.weipa.ui.vip.a.a */
/* loaded from: classes2.dex */
public class BuyVipAdapter extends BaseEmptyAdapter<LogVipOrderModel.DataBean> {
    public BuyVipAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new BuyVipRecordItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new BuyVipRecordEmptyView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, LogVipOrderModel.DataBean dataBean) {
        if (view instanceof BuyVipRecordItemView) {
            ((BuyVipRecordItemView) view).setData(dataBean);
        }
    }
}
