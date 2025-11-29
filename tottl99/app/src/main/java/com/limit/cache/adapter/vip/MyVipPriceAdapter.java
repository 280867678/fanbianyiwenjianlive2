package com.limit.cache.adapter.vip;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.MyVipEntity;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1445j;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class MyVipPriceAdapter extends BaseQuickAdapter<MyVipEntity.MyVipItemEntity, BaseViewHolder> {
    public MyVipPriceAdapter(int i, List<? extends MyVipEntity.MyVipItemEntity> list) {
        super(i, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0088  */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void convert(BaseViewHolder baseViewHolder, MyVipEntity.MyVipItemEntity myVipItemEntity) {
        String str;
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(myVipItemEntity, "item");
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.lly_my_vip_price_bg);
        TextView textView = (TextView) baseViewHolder.getView(R.id.item_my_vip_price_title);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_svip_tip);
        int i = 0;
        if (myVipItemEntity.getType() == 4) {
            textView2.setVisibility(0);
            str = "永久";
        } else {
            textView2.setVisibility(4);
            if (myVipItemEntity.getCheap() == 0.0d) {
                baseViewHolder.setVisible(R.id.item_my_vip_price_hint, false);
                baseViewHolder.setText(R.id.item_my_vip_price_number, C1445j.m7379a(myVipItemEntity.getPrice()));
                textView.setText(myVipItemEntity.getVip_text());
                if (myVipItemEntity.getCheap() != 0.0d) {
                    baseViewHolder.setVisible(R.id.tv_cheap, true);
                    baseViewHolder.setText(R.id.tv_cheap, C7234l.m30623k("已优惠¥", Double.valueOf(myVipItemEntity.getCheap())));
                } else {
                    baseViewHolder.setVisible(R.id.tv_cheap, false);
                }
                linearLayout.setBackgroundResource(!myVipItemEntity.isChecked() ? R.drawable.bg_my_vip_price_bg_checked : R.drawable.bg_my_vip_price_bg_un_checked);
                textView.setBackgroundResource(!myVipItemEntity.isChecked() ? R.drawable.tv_bg_my_vip_price_checked : R.drawable.tv_bg_my_vip_price_un_checked);
                View view = baseViewHolder.getView(R.id.item_my_vip_price_icon);
                if (!myVipItemEntity.isChecked()) {
                    i = 8;
                }
                view.setVisibility(i);
            }
            str = (char) 65509 + ((Object) myVipItemEntity.getMonth_price()) + "/月";
        }
        baseViewHolder.setText(R.id.item_my_vip_price_hint, str);
        baseViewHolder.setText(R.id.item_my_vip_price_number, C1445j.m7379a(myVipItemEntity.getPrice()));
        textView.setText(myVipItemEntity.getVip_text());
        if (myVipItemEntity.getCheap() != 0.0d) {
        }
        linearLayout.setBackgroundResource(!myVipItemEntity.isChecked() ? R.drawable.bg_my_vip_price_bg_checked : R.drawable.bg_my_vip_price_bg_un_checked);
        textView.setBackgroundResource(!myVipItemEntity.isChecked() ? R.drawable.tv_bg_my_vip_price_checked : R.drawable.tv_bg_my_vip_price_un_checked);
        View view2 = baseViewHolder.getView(R.id.item_my_vip_price_icon);
        if (!myVipItemEntity.isChecked()) {
        }
        view2.setVisibility(i);
    }
}
