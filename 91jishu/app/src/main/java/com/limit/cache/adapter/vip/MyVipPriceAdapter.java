package com.limit.cache.adapter.vip;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MyVipEntity;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1463j;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class MyVipPriceAdapter extends BaseQuickAdapter<MyVipEntity.MyVipItemEntity, BaseViewHolder> {
    public MyVipPriceAdapter(int i, List<? extends MyVipEntity.MyVipItemEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyVipEntity.MyVipItemEntity myVipItemEntity) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(myVipItemEntity, "item");
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.lly_my_vip_price_bg);
        TextView textView = (TextView) baseViewHolder.getView(R.id.item_my_vip_price_title);
        baseViewHolder.setText(R.id.item_my_vip_price_number, C1463j.m20661a(myVipItemEntity.getPrice()));
        textView.setText(myVipItemEntity.getVip_text());
        int i = 0;
        if (!(myVipItemEntity.getCheap() == 0.0d)) {
            baseViewHolder.setVisible(R.id.tv_cheap, true);
            baseViewHolder.setText(R.id.tv_cheap, C7261l.m1857k("已优惠¥", Double.valueOf(myVipItemEntity.getCheap())));
        } else {
            baseViewHolder.setVisible(R.id.tv_cheap, false);
        }
        linearLayout.setBackgroundResource(myVipItemEntity.isChecked() ? R.drawable.bg_my_vip_price_bg_checked : R.drawable.bg_my_vip_price_bg_un_checked);
        textView.setBackgroundResource(myVipItemEntity.isChecked() ? R.drawable.tv_bg_my_vip_price_checked : R.drawable.tv_bg_my_vip_price_un_checked);
        View view = baseViewHolder.getView(R.id.item_my_vip_price_icon);
        if (!myVipItemEntity.isChecked()) {
            i = 8;
        }
        view.setVisibility(i);
    }
}
