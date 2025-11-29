package com.niming.weipa.ui.vip.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.b;
import com.niming.weipa.model.LogVipOrderModel;
import com.niming.weipa.ui.vip.widget.BuyVipRecordEmptyView;
import com.niming.weipa.ui.vip.widget.BuyVipRecordItemView;

/* compiled from: BuyVipAdapter.java */
/* loaded from: classes2.dex */
public class a extends b<LogVipOrderModel.DataBean> {
    public a(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new BuyVipRecordItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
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
