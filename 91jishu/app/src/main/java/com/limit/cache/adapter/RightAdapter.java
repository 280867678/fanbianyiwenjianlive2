package com.limit.cache.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MyVipEntity;
import com.p481cw.p482x173d658.R;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1454b0;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class RightAdapter extends BaseQuickAdapter<MyVipEntity.MyVipInfoEntity, BaseViewHolder> {
    public RightAdapter() {
        super((int) R.layout.item_right2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyVipEntity.MyVipInfoEntity myVipInfoEntity) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(myVipInfoEntity, "item");
        C1445c.f6845a.m20702f((ImageView) baseViewHolder.getView(R.id.iv_right), myVipInfoEntity.getCover());
        baseViewHolder.setText(R.id.tv_title, myVipInfoEntity.getTitle());
        baseViewHolder.itemView.getLayoutParams().width = C1454b0.m20689a(this.mContext, 276) / getItemCount();
    }
}
