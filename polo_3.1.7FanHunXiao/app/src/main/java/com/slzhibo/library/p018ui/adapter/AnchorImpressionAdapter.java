package com.slzhibo.library.p018ui.adapter;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.ColorRes;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.AnchorImpressionAdapter */
/* loaded from: classes2.dex */
public class AnchorImpressionAdapter extends BaseQuickAdapter<ImpressionEntity, BaseViewHolder> {

    /* renamed from: a */
    public List<String> f5662a = new ArrayList();

    /* renamed from: b */
    public List<String> f5663b = new ArrayList();
    @ColorRes

    /* renamed from: c */
    public int[] f5664c = {R$color.fq_achieve_impression_0, R$color.fq_achieve_impression_1, R$color.fq_achieve_impression_2, R$color.fq_achieve_impression_3, R$color.fq_achieve_impression_4, R$color.fq_achieve_impression_5, R$color.fq_achieve_impression_6, R$color.fq_achieve_impression_7, R$color.fq_achieve_impression_8};

    public AnchorImpressionAdapter(int i, @Nullable List<ImpressionEntity> list) {
        super(i, list);
    }

    /* renamed from: a */
    public void m17080a(String str, ImpressionEntity impressionEntity) {
        if (this.f5662a.contains(str)) {
            this.f5662a.remove(str);
            this.f5663b.remove(impressionEntity.impressionId);
        } else {
            if (this.f5662a.size() == 3) {
                this.f5662a.remove(0);
                this.f5663b.remove(0);
            }
            this.f5662a.add(str);
            this.f5663b.add(impressionEntity.impressionId);
        }
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m17079a(String str, String str2) {
        if (!this.f5663b.contains(str2)) {
            this.f5662a.add(str);
            this.f5663b.add(str2);
        }
    }

    /* renamed from: a */
    public List<String> m17082a() {
        return this.f5663b;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, ImpressionEntity impressionEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        boolean contains = this.f5662a.contains(String.valueOf(adapterPosition));
        int i = this.f5664c[adapterPosition % 9];
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_menu_title);
        textView.setText(impressionEntity.impressionName);
        textView.setBackground(m17078a(contains, i));
        Context context = this.mContext;
        if (contains) {
            i = R$color.fq_colorWhite;
        }
        textView.setTextColor(ContextCompat.getColor(context, i));
    }

    /* renamed from: a */
    public final GradientDrawable m17078a(boolean z, @ColorRes int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.mContext.getResources().getDimensionPixelOffset(R$dimen.fq_achieve_radius_30));
        if (z) {
            gradientDrawable.setColor(ContextCompat.getColor(this.mContext, i));
        } else {
            gradientDrawable.setStroke(1, ContextCompat.getColor(this.mContext, i));
            gradientDrawable.setColor(ContextCompat.getColor(this.mContext, R$color.fq_colorWhite));
        }
        return gradientDrawable;
    }
}
