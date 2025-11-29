package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MyVipEntity;
import com.p490wr.p491xf0493707.R;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1471d0;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class RightAdapter extends BaseQuickAdapter<MyVipEntity.MyVipInfoEntity, BaseViewHolder> {
    public RightAdapter() {
        super((int) R.layout.item_right2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyVipEntity.MyVipInfoEntity myVipInfoEntity) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(myVipInfoEntity, "item");
        C1457d.f6844a.m21745f((ImageView) baseViewHolder.getView(R.id.iv_right), myVipInfoEntity.getCover());
        baseViewHolder.setText(R.id.tv_title, myVipInfoEntity.getTitle());
        baseViewHolder.itemView.getLayoutParams().width = C1471d0.m21710a(this.mContext, 276) / getItemCount();
    }
}
