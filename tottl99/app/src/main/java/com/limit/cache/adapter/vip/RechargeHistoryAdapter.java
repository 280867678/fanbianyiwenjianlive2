package com.limit.cache.adapter.vip;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.vip.PayHistoryItemEntity;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1456s;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class RechargeHistoryAdapter extends BaseQuickAdapter<PayHistoryItemEntity, BaseViewHolder> {

    /* renamed from: a */
    private int f20656a;

    public RechargeHistoryAdapter(int i, List<? extends PayHistoryItemEntity> list) {
        super(i, list);
    }

    /* renamed from: b */
    private final void m23597b(TextView textView, String str) {
        double d;
        String m30324v;
        try {
            d = Double.parseDouble(str);
        } catch (Exception e) {
            C1441g.f6854a.mo6766b("RechargeHistoryAdapter", e.toString());
            d = 0.0d;
        }
        m30324v = C7095p.m30324v(C1456s.m7413c(Double.valueOf(d)), "-", "", false, 4, null);
        C1444i.m7378k(C7234l.m30623k(this.f20656a == 1 ? "+" : "-", m30324v), textView);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: d */
    private final void m23598d(int i, TextView textView) {
        String str;
        int i2 = this.f20656a;
        if (i2 != 1) {
            if (i2 == 2) {
                str = i == 1 ? "转入欧宝钱包" : "";
            } else if (i2 != 3) {
                return;
            } else {
                if (i == 1) {
                    str = "购买VIP";
                } else if (i != 2) {
                    return;
                } else {
                    str = "购买影片";
                }
            }
        } else if (i == 1) {
            str = "平台充值";
        } else if (i == 2) {
            str = "代理充值";
        } else if (i != 3) {
            return;
        } else {
            str = "平台赠送";
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, PayHistoryItemEntity payHistoryItemEntity) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(payHistoryItemEntity, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_item_recharge_history_title);
        int type = payHistoryItemEntity.getType();
        C7234l.m30616d(textView, "tvTitle");
        m23598d(type, textView);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_item_recharge_history_money);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_item_recharge_history_status);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_item_recharge_history_time);
        C7234l.m30616d(textView2, "tvMoney");
        String amount = payHistoryItemEntity.getAmount();
        C7234l.m30616d(amount, "item.amount");
        m23597b(textView2, amount);
        C1444i.m7378k(payHistoryItemEntity.getStatus() == 0 ? "成功" : "等待", textView3);
        C1444i.m7378k(payHistoryItemEntity.getAddtime(), textView4);
    }

    /* renamed from: c */
    public final void mo19359c(int i) {
        this.f20656a = i;
    }
}
