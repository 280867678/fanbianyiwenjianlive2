package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MyVipEntity;
import com.p486fq.p000x2d5a7ca1.R;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1436b0;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class RightAdapter extends BaseQuickAdapter<MyVipEntity.MyVipInfoEntity, BaseViewHolder> {
    public RightAdapter() {
        super((int) R.layout.item_right2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyVipEntity.MyVipInfoEntity myVipInfoEntity) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(myVipInfoEntity, "item");
        C1427c.f6839a.mo6742f((ImageView) baseViewHolder.getView(R.id.iv_right), myVipInfoEntity.getCover());
        baseViewHolder.setText(R.id.tv_title, myVipInfoEntity.getTitle());
        baseViewHolder.itemView.getLayoutParams().width = C1436b0.m7349a(this.mContext, 276) / getItemCount();
    }
}
