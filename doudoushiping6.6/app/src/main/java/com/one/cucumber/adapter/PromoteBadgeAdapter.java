package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.PromoBean;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10708m;

/* loaded from: classes4.dex */
public class PromoteBadgeAdapter extends QuickListRecyclerAdapter<PromoBean.PromoItem> {

    /* renamed from: a */
    private final int[] f28196a = {C8607R.C8609drawable.badge1_getting_started, C8607R.C8609drawable.badge1_advanced, C8607R.C8609drawable.badge1_talent, C8607R.C8609drawable.badge1_expert, C8607R.C8609drawable.badge1_professor};

    public PromoteBadgeAdapter() {
        super(C8607R.C8611layout.item_promote_badge);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, PromoBean.PromoItem promoItem) {
        ((ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_badge)).setImageResource(this.f28196a[Math.max(0, Math.min(this.f28196a.length, promoItem.getLevel()) - 1)]);
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_name)).setText(recyclerViewHolder.m40606a(C8607R.string.f_promote_badge_name, promoItem.getTitle()));
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_desc)).setText(C10708m.m36146b(recyclerViewHolder.m40606a(C8607R.string.f_promote_badge_desc, Integer.valueOf(promoItem.getPersonNum()), Integer.valueOf(promoItem.getDailyViewNum()), Integer.valueOf(promoItem.getDailyShortViewNum()))));
    }
}
