package com.limit.cache.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MyShareHistoryItemEntity;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p093l.C1478j;

/* loaded from: classes.dex */
public class MyShareAdapter extends BaseQuickAdapter<MyShareHistoryItemEntity, BaseViewHolder> {
    public MyShareAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyShareHistoryItemEntity myShareHistoryItemEntity) {
        C1478j.m21679o(myShareHistoryItemEntity.getAccount(), (TextView) baseViewHolder.getView(R.id.tv_item_share_number_phone));
        C1478j.m21679o(myShareHistoryItemEntity.getCreate_time(), (TextView) baseViewHolder.getView(R.id.tv_item_share_number_time));
        C1478j.m21679o("+" + myShareHistoryItemEntity.getContent(), (TextView) baseViewHolder.getView(R.id.tv_item_share_number_number));
    }
}
