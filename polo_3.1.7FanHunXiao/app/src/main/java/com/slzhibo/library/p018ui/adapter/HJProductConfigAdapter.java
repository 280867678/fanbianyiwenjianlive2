package com.slzhibo.library.p018ui.adapter;

import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.HJProductConfigAdapter */
/* loaded from: classes2.dex */
public class HJProductConfigAdapter extends BaseQuickAdapter<HJProductEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5671a;

    /* renamed from: b */
    public List<HJProductEntity> f5672b = new ArrayList();

    public HJProductConfigAdapter(int i, boolean z) {
        super(i);
        this.f5671a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, HJProductEntity hJProductEntity) {
        int i = 0;
        baseViewHolder.setText(R$id.tv_product_name, hJProductEntity.formatProductNameStr()).setText(R$id.tv_price, AppUtils.formatDisplayPrice(hJProductEntity.getPurchasedPrice(), false)).setGone(R$id.tv_rebate, hJProductEntity.isPromotionFlag()).setVisible(R$id.tv_promotion, hJProductEntity.isPromotionFlag()).setVisible(R$id.iv_more, !this.f5671a).setGone(R$id.iv_sort_choose, this.f5671a).addOnClickListener(R$id.iv_sort_choose).addOnClickListener(R$id.iv_more);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_rebate_price);
        TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_product_status);
        TextView textView3 = (TextView) baseViewHolder.getView(R$id.tv_tag);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_sort_choose);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_cover);
        textView.getPaint().setAntiAlias(true);
        textView.getPaint().setFlags(17);
        textView.setText(AppUtils.formatMoneyUnitStr(this.mContext, hJProductEntity.getOriginalPrice(), false));
        textView.setVisibility(hJProductEntity.isPromotionFlag() ? 0 : 4);
        imageView.setSelected(m17026d(hJProductEntity));
        textView2.setText(m17031b(hJProductEntity));
        textView2.setTextColor(ContextCompat.getColor(this.mContext, m17028c(hJProductEntity)));
        GlideUtils.loadRoundCornersImage(this.mContext, imageView2, hJProductEntity.image, 6, R$drawable.fq_ic_hj_cover_default);
        if (TextUtils.isEmpty(hJProductEntity.tag)) {
            i = 4;
        }
        textView3.setVisibility(i);
        textView3.setText(hJProductEntity.tag);
    }

    /* renamed from: b */
    public void m17030b(boolean z) {
        if (z) {
            this.f5672b = new ArrayList(getData());
            notifyDataSetChanged();
            return;
        }
        m17036a();
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public int m17029c() {
        return this.f5672b.size();
    }

    /* renamed from: d */
    public boolean m17026d(HJProductEntity hJProductEntity) {
        return this.f5672b.contains(hJProductEntity);
    }

    /* renamed from: e */
    public boolean m17025e() {
        return this.f5671a;
    }

    @ColorRes
    /* renamed from: c */
    public final int m17028c(HJProductEntity hJProductEntity) {
        return hJProductEntity.isPutAwayFlag() ? R$color.fq_hj_status_green : R$color.fq_hj_status_yellow;
    }

    /* renamed from: d */
    public List<HJProductEntity> m17027d() {
        return this.f5672b;
    }

    /* renamed from: b */
    public List<String> m17032b() {
        ArrayList arrayList = new ArrayList();
        for (HJProductEntity hJProductEntity : this.f5672b) {
            arrayList.add(hJProductEntity.f4637id);
        }
        return arrayList;
    }

    /* renamed from: b */
    public final String m17031b(HJProductEntity hJProductEntity) {
        if (hJProductEntity.isForbiddenFlag()) {
            return this.mContext.getString(R$string.fq_hj_shelf_status_freeze);
        }
        return this.mContext.getString(hJProductEntity.isPutAwayFlag() ? R$string.fq_hj_shelf_status_up : R$string.fq_hj_shelf_status_down);
    }

    /* renamed from: a */
    public void m17035a(HJProductEntity hJProductEntity) {
        if (this.f5672b == null) {
            this.f5672b = new ArrayList();
        }
        if (this.f5672b.contains(hJProductEntity)) {
            this.f5672b.remove(hJProductEntity);
        } else {
            this.f5672b.add(hJProductEntity);
        }
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m17036a() {
        this.f5672b.clear();
    }

    /* renamed from: a */
    public void m17033a(boolean z) {
        this.f5671a = z;
        notifyDataSetChanged();
    }
}
