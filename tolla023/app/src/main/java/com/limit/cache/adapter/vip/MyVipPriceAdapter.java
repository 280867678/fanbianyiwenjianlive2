package com.limit.cache.adapter.vip;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MyVipEntity;
import com.p490wr.p491xf0493707.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1479k;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class MyVipPriceAdapter extends BaseQuickAdapter<MyVipEntity.MyVipItemEntity, BaseViewHolder> {
    public MyVipPriceAdapter(int i, List<? extends MyVipEntity.MyVipItemEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MyVipEntity.MyVipItemEntity myVipItemEntity) {
        StringBuilder sb;
        String m21678a;
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(myVipItemEntity, "item");
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.lly_my_vip_price_bg);
        TextView textView = (TextView) baseViewHolder.getView(R.id.item_my_vip_price_title);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_original);
        baseViewHolder.setText(R.id.item_my_vip_price_number, C1479k.m21678a(myVipItemEntity.getPrice()));
        ((TextView) baseViewHolder.getView(R.id.item_my_vip_price_title)).setText(myVipItemEntity.getVip_text());
        int i = 0;
        if (!(myVipItemEntity.getOriginal_price() == 0.0d)) {
            baseViewHolder.setVisible(R.id.tv_original, true);
            baseViewHolder.setText(R.id.tv_original, C7603l.m1974k("原价¥", Double.valueOf(myVipItemEntity.getOriginal_price())));
            sb = new StringBuilder();
            sb.append((char) 65509);
            m21678a = myVipItemEntity.getMonth_price();
        } else {
            baseViewHolder.setVisible(R.id.tv_original, false);
            sb = new StringBuilder();
            sb.append((char) 65509);
            m21678a = C1479k.m21678a(myVipItemEntity.getPrice());
        }
        sb.append((Object) m21678a);
        sb.append("/月");
        baseViewHolder.setText(R.id.item_my_vip_price_hint, sb.toString());
        textView.setBackgroundResource(myVipItemEntity.getType() == 5 ? R.drawable.shape_purple_r5_tl_br : R.drawable.shape_pink_r5_tl_br);
        linearLayout.setBackgroundResource(myVipItemEntity.isChecked() ? R.drawable.shape_yellow_r5 : R.drawable.shape_gray_eee_r5);
        textView2.setBackgroundResource(myVipItemEntity.isChecked() ? R.drawable.shape_yellow_r5_bl_br : R.drawable.shape_gray_ccc_r5_bl_br);
        View view = baseViewHolder.getView(R.id.item_my_vip_price_icon);
        if (!myVipItemEntity.isChecked()) {
            i = 4;
        }
        view.setVisibility(i);
    }
}
