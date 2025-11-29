package com.limit.cache.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MyShareHistoryItemEntity;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class MyPromoAdapter extends BaseQuickAdapter<MyShareHistoryItemEntity, BaseViewHolder> {
    public MyPromoAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyShareHistoryItemEntity myShareHistoryItemEntity) {
        C1478j.m21679o(myShareHistoryItemEntity.getAccount(), (TextView) baseViewHolder.getView(R.id.card_put_promo_t1));
        C1478j.m21679o(myShareHistoryItemEntity.getMobile(), (TextView) baseViewHolder.getView(R.id.card_put_promo_t2));
        C1478j.m21679o(myShareHistoryItemEntity.getCreate_time(), (TextView) baseViewHolder.getView(R.id.card_put_promo_t3));
    }
}
