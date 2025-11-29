package com.limit.cache.adapter.vip;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.cache.bean.vip.PayHistoryItemEntity;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1474s;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class RechargeHistoryAdapter extends BaseQuickAdapter<PayHistoryItemEntity, BaseViewHolder> {

    /* renamed from: a */
    private int f22809a;

    public RechargeHistoryAdapter(int i, List<? extends PayHistoryItemEntity> list) {
        super(i, list);
    }

    /* renamed from: b */
    private final void m7670b(TextView textView, String str) {
        double d;
        String m2136v;
        try {
            d = Double.parseDouble(str);
        } catch (Exception e) {
            C1459g.f6860a.m20682b("RechargeHistoryAdapter", e.toString());
            d = 0.0d;
        }
        m2136v = C7122p.m2136v(C1474s.m20632c(Double.valueOf(d)), "-", "", false, 4, null);
        C1462i.m20662k(C7261l.m1857k(this.f22809a == 1 ? "+" : "-", m2136v), textView);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: d */
    private final void m7668d(int i, TextView textView) {
        String str;
        int i2 = this.f22809a;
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
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(payHistoryItemEntity, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_item_recharge_history_title);
        int type = payHistoryItemEntity.getType();
        C7261l.m1864d(textView, "tvTitle");
        m7668d(type, textView);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_item_recharge_history_money);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_item_recharge_history_status);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_item_recharge_history_time);
        C7261l.m1864d(textView2, "tvMoney");
        String amount = payHistoryItemEntity.getAmount();
        C7261l.m1864d(amount, "item.amount");
        m7670b(textView2, amount);
        C1462i.m20662k(payHistoryItemEntity.getStatus() == 0 ? "成功" : "等待", textView3);
        C1462i.m20662k(payHistoryItemEntity.getAddtime(), textView4);
    }

    /* renamed from: c */
    public final void m7669c(int i) {
        this.f22809a = i;
    }
}
